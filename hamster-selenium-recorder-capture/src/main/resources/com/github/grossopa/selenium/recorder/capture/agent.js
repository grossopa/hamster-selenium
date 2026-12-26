(function () {
  'use strict';

  var CONFIG = __HAMSTER_RECORDER_CONFIG__;
  var FLUSH_INTERVAL_MILLIS = 500;
  var INPUT_DEBOUNCE_MILLIS = 300;
  var STATE_DEBOUNCE_MILLIS = 150;
  var MAX_TEXT_LENGTH = 80;
  var MAX_VALUE_LENGTH = 200;
  // Self plus ancestors, mirroring the offline component detection depth so e.g. an input inside a
  // MuiTextField container is still recognized by the component class of its container.
  var COMPONENT_CLASS_DEPTH = 6;
  var MASK = '[MASKED]';
  // Semantic overlay containers that represent a temporary UI state of the same page, e.g. dialogs and menus.
  // Framework internals stay transparent to tests: MUI presentation wrappers such as .MuiDialog-root are never
  // recorded as state anchors (the covered Paper exposes role="dialog" instead), and overlays without any
  // semantic identity are ignored on purpose.
  var STATE_ROLES = ['dialog', 'alertdialog', 'menu', 'listbox'];
  var STATE_SELECTOR = [
    '[role="dialog"]', '[role="alertdialog"]', '[role="menu"]', '[role="listbox"]',
    '[aria-modal="true"]', 'dialog[open]'
  ].join(',');
  // Key interactive controls of the page inventory. The selector intentionally mirrors the manual recorder's
  // DefaultElementScanner so both capture paths include the same widgets.
  var INVENTORY_SELECTOR = [
    'button', 'a', 'input', 'select', 'textarea',
    '[role="button"]', '[role="link"]', '[role="textbox"]', '[role="checkbox"]', '[role="radio"]',
    '[role="tab"]', '[role="menuitem"]', '[role="combobox"]', '[role="switch"]', '[role="slider"]'
  ].join(',');
  var MAX_INVENTORY_ELEMENTS = 500;
  // The recorder runs WebDriver scripts in the main world, while this agent lives in an isolated
  // CDP world. A DOM event and a temporary shared attribute form the manual capture bridges.
  var SNAPSHOT_EVENT = 'hamster-recorder-snapshot';
  var SNAPSHOT_ATTRIBUTE = 'data-hamster-recorder-snapshot';
  var INVENTORY_EVENT = 'hamster-recorder-inventory';
  var INVENTORY_ATTRIBUTE = 'data-hamster-recorder-inventory';
  var INVENTORY_SCOPE_ATTRIBUTE = 'data-hamster-recorder-inventory-scope';

  if (window.__hamsterRecorderAgent) {
    return;
  }
  if (!/^https?:$/.test(window.location.protocol)) {
    return;
  }
  window.__hamsterRecorderAgent = true;

  var buffer = [];
  var inputTimers = new WeakMap();

  function normalizeText(value) {
    return String(value || '').replace(/\s+/g, ' ').trim().slice(0, MAX_TEXT_LENGTH);
  }

  function escapeCss(value) {
    if (window.CSS && window.CSS.escape) {
      return window.CSS.escape(value);
    }
    return String(value).replace(/([^a-zA-Z0-9_-])/g, '\\$1');
  }

  function escapeAttribute(value) {
    return String(value).replace(/\\/g, '\\\\').replace(/"/g, '\\"');
  }

  function isSensitive(element) {
    if (!element || element.nodeType !== 1) {
      return false;
    }
    var type = (element.getAttribute('type') || '').toLowerCase();
    if (type === 'password') {
      return true;
    }
    return !!(element.closest && element.closest('[data-sensitive],[data-hamster-sensitive]'));
  }

  function cssPath(element) {
    var parts = [];
    var node = element;
    while (node && node.nodeType === 1 && parts.length < 6) {
      if (node.id) {
        parts.unshift('#' + escapeCss(node.id));
        break;
      }
      var selector = node.tagName.toLowerCase();
      var parent = node.parentElement;
      if (parent) {
        var sameTag = Array.prototype.filter.call(parent.children, function (child) {
          return child.tagName === node.tagName;
        });
        if (sameTag.length > 1) {
          selector += ':nth-of-type(' + (sameTag.indexOf(node) + 1) + ')';
        }
      }
      parts.unshift(selector);
      node = parent;
    }
    return parts.join(' > ');
  }

  function testIdOf(element) {
    return element.getAttribute('data-testid') || element.getAttribute('data-test') || element.getAttribute('data-cy')
      || null;
  }

  function textCandidate(element) {
    var tag = element.tagName.toLowerCase();
    var role = (element.getAttribute('role') || '').toLowerCase();
    if (tag === 'button' || tag === 'a' || tag === 'label' || role === 'button' || role === 'link') {
      // textContent keeps the source casing; innerText applies CSS text-transform (e.g. MUI uppercase buttons).
      var text = String(element.textContent || '').replace(/\s+/g, ' ').trim();
      // Longer texts may be truncated, so an exact xpath must not be derived from them.
      return text && text.length < MAX_TEXT_LENGTH ? text : null;
    }
    return null;
  }

  function locators(element, forState) {
    var found = [];
    var tag = element.tagName.toLowerCase();
    if (element.id) {
      found.push({ type: 'css', value: '#' + escapeCss(element.id) });
    }
    var name = element.getAttribute('name');
    if (name) {
      found.push({ type: 'css', value: tag + '[name="' + escapeAttribute(name) + '"]' });
    }
    ['data-testid', 'data-test', 'data-cy'].forEach(function (attribute) {
      var value = element.getAttribute(attribute);
      if (value) {
        found.push({ type: 'css', value: '[' + attribute + '="' + escapeAttribute(value) + '"]' });
      }
    });
    var ariaLabel = element.getAttribute('aria-label');
    if (ariaLabel) {
      found.push({ type: 'css', value: tag + '[aria-label="' + escapeAttribute(ariaLabel) + '"]' });
    }
    if (forState) {
      var stateRole = (element.getAttribute('role') || '').toLowerCase();
      if (STATE_ROLES.indexOf(stateRole) >= 0) {
        found.push({ type: 'css', value: tag + '[role="' + stateRole + '"]' });
      } else if (tag === 'dialog') {
        found.push({ type: 'css', value: 'dialog[open]' });
      }
    }
    var text = textCandidate(element);
    if (text) {
      found.push({ type: 'text', value: text });
    }
    found.push({ type: 'cssPath', value: cssPath(element) });
    return found;
  }

  // Records the class attribute of the element and its ancestors so the code generator can map the element to
  // its component library type (e.g. MuiButton-root -> MuiButton) without a live browser session.
  function classAttributes(element) {
    var classes = [];
    var current = element;
    var level = 0;
    while (current && current.nodeType === 1 && level < COMPONENT_CLASS_DEPTH) {
      // getAttribute also covers SVG elements whose className is an SVGAnimatedString.
      classes.push(current.getAttribute('class') || '');
      current = current.parentElement;
      level++;
    }
    return classes;
  }

  // The locators of the ancestor elements aligned with the class attributes after the first entry, so the code
  // generator can promote a component detected on an ancestor to that ancestor instead of wrapping the clicked leaf.
  function ancestorInfos(element) {
    var infos = [];
    var current = element.parentElement;
    var level = 1;
    while (current && current.nodeType === 1 && level < COMPONENT_CLASS_DEPTH) {
      infos.push({
        tag: current.tagName.toLowerCase(),
        locators: locators(current)
      });
      current = current.parentElement;
      level++;
    }
    return infos;
  }

  function elementInfo(element) {
    if (!element || element.nodeType !== 1) {
      return null;
    }
    return {
      tag: element.tagName.toLowerCase(),
      id: element.id || null,
      name: element.getAttribute('name') || null,
      testId: testIdOf(element),
      type: element.getAttribute('type') || null,
      role: element.getAttribute('role') || null,
      text: normalizeText(element.textContent) || null,
      sensitive: isSensitive(element),
      classes: classAttributes(element),
      ancestors: ancestorInfos(element),
      locators: locators(element)
    };
  }

  // Native <dialog> elements carry an implicit dialog role without the attribute.
  function stateRoleOf(element) {
    var role = (element.getAttribute('role') || '').toLowerCase();
    if (role) {
      return role;
    }
    return element.tagName.toLowerCase() === 'dialog' ? 'dialog' : null;
  }

  function stateInfo(element) {
    return {
      tag: element.tagName.toLowerCase(),
      id: element.id || null,
      testId: testIdOf(element),
      role: stateRoleOf(element),
      ariaLabel: element.getAttribute('aria-label') || null,
      locators: locators(element, true)
    };
  }

  function isVisibleState(element) {
    if (element.getClientRects().length === 0 || element.getAttribute('aria-hidden') === 'true') {
      return false;
    }
    // Closed overlay portals stay mounted with visibility:hidden; they still report client rects.
    var style = window.getComputedStyle(element);
    return style.visibility !== 'hidden' && style.visibility !== 'collapse';
  }

  // Returns the outermost state container the element belongs to, so nested overlays (e.g. a MUI menu
  // rendered inside a dialog) are grouped into the same state as the outermost anchor.
  function outerStateRoot(element) {
    var node = element;
    var root = null;
    while (node && node.nodeType === 1 && node !== document.body) {
      if (node.matches && node.matches(STATE_SELECTOR)) {
        root = node;
      }
      node = node.parentElement;
    }
    return root;
  }

  function topStateElements() {
    var candidates = Array.prototype.filter.call(document.querySelectorAll(STATE_SELECTOR), isVisibleState);
    return candidates.filter(function (candidate) {
      return !candidates.some(function (other) {
        return other !== candidate && other.contains(candidate);
      });
    });
  }

  function topStateElement() {
    var roots = topStateElements();
    return roots.length ? roots[roots.length - 1] : null;
  }

  function stateHintOf(element) {
    var root = element && element.nodeType === 1 ? outerStateRoot(element) : null;
    return root ? stateInfo(root) : null;
  }

  function isVisibleInventoryElement(element) {
    if (!element || element.getClientRects().length === 0) {
      return false;
    }
    if (element.closest && element.closest('[aria-hidden="true"]')) {
      return false;
    }
    var style = window.getComputedStyle(element);
    return style.display !== 'none' && style.visibility !== 'hidden' && style.visibility !== 'collapse';
  }

  function inventoryElements(scopeRoot) {
    if (!scopeRoot) {
      return document.querySelectorAll(INVENTORY_SELECTOR);
    }
    var elements = [];
    if (scopeRoot.matches && scopeRoot.matches(INVENTORY_SELECTOR)) {
      elements.push(scopeRoot);
    }
    var nested = scopeRoot.querySelectorAll(INVENTORY_SELECTOR);
    for (var index = 0; index < nested.length; index++) {
      elements.push(nested[index]);
    }
    return elements;
  }

  // A scoped inventory includes visible overlays inside the scope plus the visible overlay containing the scope, so
  // controls captured inside a dialog still carry their dialog state even though the dialog is not a descendant of
  // the scoped element. Unrelated overlays outside the scope stay excluded.
  function inventoryStateRoots(scopeRoot) {
    var visibleRoots = topStateElements();
    if (!scopeRoot) {
      return visibleRoots;
    }
    var roots = [];
    var outer = outerStateRoot(scopeRoot);
    if (outer && isVisibleState(outer)) {
      roots.push(outer);
    }
    visibleRoots.forEach(function (candidate) {
      if ((candidate === scopeRoot || scopeRoot.contains(candidate)) && roots.indexOf(candidate) < 0) {
        roots.push(candidate);
      }
    });
    return roots;
  }

  // Captures all key interactive controls of the current page, or only the controls inside the optional scope root,
  // grouped by the visible overlay state they belong to. Visible states without controls are emitted as empty shells
  // so the page object can still model them.
  function inventoryPayload(scopeRoot) {
    var roots = inventoryStateRoots(scopeRoot);
    var buckets = [{ state: null, elements: [] }];
    roots.forEach(function (root) {
      buckets.push({ state: stateInfo(root), elements: [] });
    });

    var total = 0;
    var truncated = false;
    var elements = inventoryElements(scopeRoot);
    for (var index = 0; index < elements.length; index++) {
      var element = elements[index];
      if (!isVisibleInventoryElement(element)) {
        continue;
      }
      var bucket = buckets[0];
      var outer = outerStateRoot(element);
      if (outer) {
        bucket = null;
        for (var stateIndex = 0; stateIndex < roots.length; stateIndex++) {
          if (roots[stateIndex] === outer) {
            bucket = buckets[stateIndex + 1];
            break;
          }
        }
        // The element belongs to an overlay that is not part of the visible state roots; skip it.
        if (!bucket) {
          continue;
        }
      }
      if (total >= MAX_INVENTORY_ELEMENTS) {
        truncated = true;
        break;
      }
      bucket.elements.push(elementInfo(element));
      total++;
    }

    return {
      url: window.location.href,
      title: normalizeText(document.title),
      elements: buckets[0].elements,
      states: buckets.slice(1).map(function (entry) {
        return { state: entry.state, elements: entry.elements };
      }),
      truncated: truncated
    };
  }

  function stateKeyOf(info) {
    if (!info || !info.locators.length) {
      return null;
    }
    // Two plain role="dialog" anchors on the same page must stay distinguishable, so the key also carries the
    // business identity and the container path instead of only the first locator.
    var path = info.locators[info.locators.length - 1];
    var identity = [info.id || '', info.ariaLabel || ''];
    if (info.testId) {
      identity.push(info.testId);
    }
    identity.push(info.role || '');
    identity.push(path.value);
    return identity.join('|');
  }

  function valueOf(element) {
    if (isSensitive(element)) {
      return MASK;
    }
    if (element.type === 'checkbox' || element.type === 'radio') {
      return element.checked ? 'true' : 'false';
    }
    if (typeof element.value === 'string') {
      return element.value.slice(0, MAX_VALUE_LENGTH);
    }
    return null;
  }

  function emit(type, element, value, extra) {
    var event = {
      type: type,
      timestamp: Date.now(),
      url: window.location.href,
      element: elementInfo(element),
      value: value === undefined ? null : value
    };
    var hint = extra && extra.stateHint !== undefined ? extra.stateHint : stateHintOf(element);
    if (hint) {
      event.stateHint = hint;
    }
    if (extra) {
      Object.keys(extra).forEach(function (key) {
        if (key !== 'stateHint') {
          event[key] = extra[key];
        }
      });
    }
    buffer.push(event);
  }

  function sendPayload(payload) {
    try {
      window.fetch(CONFIG.endpoint, {
        method: 'POST',
        mode: 'no-cors',
        keepalive: true,
        body: payload
      }).catch(function () {
        // the collector may already be closed; drop the batch
      });
    } catch (ignored) {
      // the collector may already be closed; drop the batch
    }
  }

  function flush(preferBeacon) {
    if (!buffer.length) {
      return;
    }
    var payload = JSON.stringify({
      token: CONFIG.token,
      frameUrl: window.location.href,
      events: buffer.splice(0, buffer.length)
    });
    if (preferBeacon && navigator.sendBeacon) {
      try {
        if (navigator.sendBeacon(CONFIG.endpoint, payload)) {
          return;
        }
      } catch (ignored) {
        // fall back to fetch
      }
    }
    sendPayload(payload);
  }

  function emitNavigate() {
    emit('navigate', null, window.location.href, { title: normalizeText(document.title) });
  }

  document.addEventListener('click', function (event) {
    if (event.isTrusted === false) {
      return;
    }
    emit('click', event.target, null, { button: event.button });
  }, true);

  document.addEventListener('input', function (event) {
    var target = event.target;
    if (!target || target.nodeType !== 1) {
      return;
    }
    var tag = target.tagName.toLowerCase();
    if (tag !== 'input' && tag !== 'textarea') {
      return;
    }
    if (target.type === 'checkbox' || target.type === 'radio' || target.type === 'file') {
      return;
    }
    var pending = inputTimers.get(target);
    if (pending) {
      clearTimeout(pending);
    }
    var hint = stateHintOf(target);
    inputTimers.set(target, setTimeout(function () {
      inputTimers.delete(target);
      emit('input', target, valueOf(target), { stateHint: hint });
    }, INPUT_DEBOUNCE_MILLIS));
  }, true);

  document.addEventListener('change', function (event) {
    var target = event.target;
    if (!target || target.nodeType !== 1) {
      return;
    }
    var tag = target.tagName.toLowerCase();
    if (tag === 'input') {
      if ((target.getAttribute('type') || '').toLowerCase() === 'file') {
        var files = Array.prototype.map.call(target.files || [], function (file) {
          return { name: file.name, size: file.size };
        });
        emit('file', target, null, { files: files });
        return;
      }
      var type = (target.getAttribute('type') || '').toLowerCase();
      // Only checkable inputs have a meaningful checked state; a text input's checked=false would otherwise be
      // mistaken for a checkbox change during replay.
      emit('change', target, valueOf(target),
          type === 'checkbox' || type === 'radio' ? { checked: !!target.checked } : {});
      return;
    }
    if (tag === 'textarea') {
      emit('change', target, valueOf(target));
      return;
    }
    if (tag === 'select') {
      var option = target.options[target.selectedIndex];
      emit('change', target, valueOf(target), {
        selectedText: option ? normalizeText(option.textContent) : null
      });
    }
  }, true);

  document.addEventListener('submit', function (event) {
    emit('submit', event.target);
  }, true);

  var lastStateKey = null;
  var stateTimer = null;

  function checkStateChange() {
    stateTimer = null;
    var root = topStateElement();
    var info = root ? stateInfo(root) : null;
    var key = stateKeyOf(info);
    if (key === lastStateKey) {
      return;
    }
    lastStateKey = key;
    buffer.push({
      type: 'state',
      timestamp: Date.now(),
      url: window.location.href,
      element: null,
      value: null,
      state: info
    });
  }

  function scheduleStateCheck() {
    if (stateTimer) {
      clearTimeout(stateTimer);
    }
    stateTimer = setTimeout(checkStateChange, STATE_DEBOUNCE_MILLIS);
  }

  function startStateObserver() {
    if (window.MutationObserver && document.documentElement) {
      new MutationObserver(scheduleStateCheck).observe(document.documentElement, {
        childList: true,
        subtree: true,
        attributes: true,
        attributeFilter: ['class', 'style', 'hidden', 'open', 'aria-hidden']
      });
    }
    scheduleStateCheck();
  }

  // Manual capture entry point for the observer: the recorder dispatches SNAPSHOT_EVENT from the
  // main world, reads the shared attribute synchronously and turns the payload into a snapshot.
  document.addEventListener(SNAPSHOT_EVENT, function () {
    var root = topStateElement();
    var payload = {
      url: window.location.href,
      title: normalizeText(document.title),
      state: root ? stateInfo(root) : null
    };
    if (document.documentElement) {
      document.documentElement.setAttribute(SNAPSHOT_ATTRIBUTE, JSON.stringify(payload));
    }
  }, false);

  // Manual inventory entry point: the recorder dispatches INVENTORY_EVENT, optionally after marking one element as
  // the scope root. The agent scans the current page or that subtree and returns the visible key controls grouped by
  // overlay state through the shared attribute.
  document.addEventListener(INVENTORY_EVENT, function () {
    var scopeRoot = document.querySelector('[' + INVENTORY_SCOPE_ATTRIBUTE + ']');
    var payload = inventoryPayload(scopeRoot);
    if (document.documentElement) {
      document.documentElement.setAttribute(INVENTORY_ATTRIBUTE, JSON.stringify(payload));
    }
  }, false);

  if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', startStateObserver, { once: true });
  } else {
    startStateObserver();
  }

  window.addEventListener('pagehide', function () {
    flush(true);
  });

  setInterval(flush, FLUSH_INTERVAL_MILLIS);

  if (document.readyState === 'complete') {
    emitNavigate();
  } else {
    window.addEventListener('load', emitNavigate, { once: true });
  }
})();