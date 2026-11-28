(function () {
  'use strict';

  var CONFIG = __HAMSTER_RECORDER_CONFIG__;
  var FLUSH_INTERVAL_MILLIS = 500;
  var INPUT_DEBOUNCE_MILLIS = 300;
  var STATE_DEBOUNCE_MILLIS = 150;
  var MAX_TEXT_LENGTH = 80;
  var MAX_VALUE_LENGTH = 200;
  var MASK = '[MASKED]';
  // Overlay style containers that represent a temporary UI state of the same page, e.g. dialogs and menus.
  var STATE_SELECTOR = [
    '[role="dialog"]', '[role="alertdialog"]', '[aria-modal="true"]', 'dialog[open]',
    '.MuiDialog-root', '.MuiDrawer-root', '.MuiPopover-root', '.MuiMenu-root',
    '.cdk-overlay-pane', '.mat-mdc-dialog-container', '.mat-dialog-container'
  ].join(',');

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

  function textCandidate(element) {
    var tag = element.tagName.toLowerCase();
    var role = (element.getAttribute('role') || '').toLowerCase();
    if (tag === 'button' || tag === 'a' || tag === 'label' || role === 'button' || role === 'link') {
      return normalizeText(element.innerText || element.textContent) || null;
    }
    return null;
  }

  function locators(element) {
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
    var text = textCandidate(element);
    if (text) {
      found.push({ type: 'text', value: text });
    }
    found.push({ type: 'cssPath', value: cssPath(element) });
    return found;
  }

  function elementInfo(element) {
    if (!element || element.nodeType !== 1) {
      return null;
    }
    return {
      tag: element.tagName.toLowerCase(),
      id: element.id || null,
      name: element.getAttribute('name') || null,
      type: element.getAttribute('type') || null,
      role: element.getAttribute('role') || null,
      text: normalizeText(element.innerText || element.textContent) || null,
      sensitive: isSensitive(element),
      locators: locators(element)
    };
  }

  function stateInfo(element) {
    return {
      tag: element.tagName.toLowerCase(),
      id: element.id || null,
      role: element.getAttribute('role') || null,
      ariaLabel: element.getAttribute('aria-label') || null,
      locators: locators(element)
    };
  }

  function isVisibleState(element) {
    return element.getClientRects().length > 0;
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

  function topStateElement() {
    var candidates = Array.prototype.filter.call(document.querySelectorAll(STATE_SELECTOR), isVisibleState);
    var roots = candidates.filter(function (candidate) {
      return !candidates.some(function (other) {
        return other !== candidate && other.contains(candidate);
      });
    });
    return roots.length ? roots[roots.length - 1] : null;
  }

  function stateHintOf(element) {
    var root = element && element.nodeType === 1 ? outerStateRoot(element) : null;
    return root ? stateInfo(root) : null;
  }

  function stateKeyOf(info) {
    if (!info || !info.locators.length) {
      return null;
    }
    return info.locators[0].type + ':' + info.locators[0].value;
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
      emit('change', target, valueOf(target), { checked: !!target.checked });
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