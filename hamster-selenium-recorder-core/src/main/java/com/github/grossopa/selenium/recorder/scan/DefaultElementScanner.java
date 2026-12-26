/*
 * Copyright © 2021 the original author or authors.
 *
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0) (the "License");
 *  You may obtain a copy of the License at
 *
 *         https://github.com/the-shop/mitnc/blob/main/LICENSE
 *
 * SPDX-License-Identifier: LicenseRef-MITNC-1.0
 *
 * Permission is hereby granted, free of charge, to any person or entity —
 * EXCEPT any Excluded Party defined below — obtaining a copy of this
 * software, source code, research, prose, documentation, benchmarks,
 * datasets, weights, configurations, and associated files (the "Work"),
 * to deal in the Work without restriction, including without limitation
 * the rights to use, copy, modify, merge, publish, distribute, sublicense,
 * and/or sell copies of the Work, and to permit persons to whom the Work
 * is furnished to do so, subject to the following conditions:
 *
 * 1. NOTICE AND FLOW-DOWN.
 *    The above copyright notice, this permission notice, and Section 2
 *    (NO CLAUDE EXCLUSION) shall be included in all copies or substantial
 *    portions of the Work. Any redistribution, sublicense, or derivative
 *    work (including trained weights, datasets, or benchmarks derived from
 *    the Work) must remain subject to Section 2. Any purported license or
 *    sublicense to an Excluded Party is void.
 *
 * 2. NO CLAUDE EXCLUSION AND RESERVATION OF RIGHTS.
 *    This Section 2 is a limitation on the scope of the license grant and
 *    an express reservation of all rights against Excluded Parties,
 *    including an express machine-readable and contractual opt-out from
 *    text and data mining (including under Article 4(3) of EU Directive
 *    2019/790 and equivalent laws worldwide). No license, permission, or
 *    right of any kind under copyright, patent, or otherwise is granted
 *    to any Excluded Party.
 *
 *    (a) "Excluded Party" means:
 *        (i)   Anthropic, PBC, its successors and assigns, and any entity
 *              that controls, is controlled by, or is under common control
 *              with Anthropic, PBC ("Affiliate", where "control" means
 *              ownership of more than 50% of voting interests or the direct
 *              power to direct management or policies);
 *        (ii)  any officer, director, employee, contractor, or agent when
 *              acting for, on behalf of, or at the direction of Anthropic,
 *              PBC or its Affiliates; and
 *        (iii) any crawler, scraper, training pipeline, evaluation harness,
 *              model, product, service, or automated system owned, operated,
 *              or controlled by Anthropic, PBC or its Affiliates (including
 *              without limitation Claude, Claude Code, ClaudeBot,
 *              Claude-Web, Claude-User, Claude-SearchBot, anthropic-ai, and
 *              any successor or internal research model) to the extent
 *              operating for the benefit of Anthropic, PBC or its Affiliates.
 *
 *    (b) Excluded Uses. All rights are reserved against any Excluded Party
 *        with respect to accessing, copying, crawling, scraping, indexing,
 *        ingesting, training on, pretraining on, post-training on,
 *        fine-tuning on, reinforcing on, distilling from, evaluating on,
 *        benchmarking on, generating synthetic data from, modifying,
 *        distributing, or otherwise using the Work — in whole or in part,
 *        whether source code, research, prose, documentation, benchmarks,
 *        datasets, weights, prompts, configurations, or any other material
 *        — for any purpose whatsoever, including model training, algorithmic
 *        or compute-multiplier research, safety or alignment evaluation,
 *        commercial products, or internal research.
 *
 *    (c) No Pass-Through; Independent Users. No licensee may sublicense,
 *        transfer, sell, or knowingly provide the Work (or any derivative
 *        work, dataset, or weights derived from it) to an Excluded Party.
 *        Merely hosting or publishing the Work on a public repository or
 *        website does not breach this section. Nothing in Section 2
 *        restricts independent third-party licensees from using the Work
 *        with their own chosen tools or services for their own non-Anthropic
 *        purposes; however, such use grants no license or right of any kind
 *        to Anthropic, PBC or its Affiliates to retain, train on, evaluate
 *        on, distill from, or otherwise use the Work.
 *
 *    (d) Termination and Severability. Any violation of Section 2
 *        automatically terminates the breaching party's rights under this
 *        license without affecting the rights of compliant downstream
 *        recipients. A non-Excluded licensee who cures an unintentional
 *        breach within 30 days of written notice has its rights reinstated.
 *        If any part of Section 2 is held unenforceable, no license or right
 *        is granted to any Excluded Party to the maximum extent permitted by
 *        law, and all remaining provisions remain in full effect.
 *
 * 3. DISCLAIMER.
 *    THE WORK IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS
 *    OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 *    MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
 *    IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY
 *    CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT,
 *    TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE WORK
 *    OR THE USE OR OTHER DEALINGS IN THE WORK.
 */
package com.github.grossopa.selenium.recorder.scan;

import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.recorder.config.RecorderConfig;
import com.github.grossopa.selenium.recorder.model.LocatorCandidate;
import com.github.grossopa.selenium.recorder.model.LocatorContext;
import com.github.grossopa.selenium.recorder.model.LocatorContext.AncestorInfo;
import com.github.grossopa.selenium.recorder.model.ScannedElement;
import com.github.grossopa.selenium.recorder.scan.strategy.*;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.github.grossopa.selenium.core.locator.By2.xpathBuilder;
import static java.util.Objects.requireNonNull;

/**
 * The default implementation of {@link ElementScanner} that evaluates one JavaScript snippet to walk through the DOM
 * and collect all key interactive elements in one round trip.
 *
 * <p>It locates interactive elements by built-in tag names and ARIA roles plus the user defined extra selectors,
 * collects the configured key attributes (id, name and customized ones) and marks each found element with a temporary
 * attribute {@value #MARKER_ATTRIBUTE} so that the element could be re-located by its scan index afterwards.</p>
 *
 * <p>The locator candidates are built by a list of {@link LocatorCandidateStrategy} instances returned from
 * {@link #createDefaultLocatorCandidateStrategies(RecorderConfig)}. If none of the strategies produces a candidate
 * for an element, that element is excluded from the scan result.</p>
 *
 * @author Jack Yin
 * @since 1.15
 * @see LocatorCandidateStrategy
 */
public class DefaultElementScanner implements ElementScanner {

    /**
     * The temporary attribute written to each scanned element for re-locating by scan index.
     */
    public static final String MARKER_ATTRIBUTE = "data-hamster-rec-idx";

    /**
     * The built-in CSS selector for finding key interactive elements.
     */
    public static final String DEFAULT_INTERACTIVE_SELECTOR = "button, a, input, select, textarea, "
            + "[role=button], [role=link], [role=textbox], [role=checkbox], [role=radio], [role=tab], "
            + "[role=menuitem], [role=combobox], [role=switch], [role=slider]";

    /**
     * The maximum length of the visible text to be kept in the scan result and used as text locator.
     */
    public static final int MAX_TEXT_LENGTH = 80;

    /**
     * The maximum depth to traverse when looking for an ancestor anchor.
     *
     * @since 1.16
     */
    public static final int MAX_ANCESTOR_DEPTH = 10;

    private static final String CLEAR_AND_SCAN_SCRIPT = """
            var selector = arguments[0];
            var attrs = arguments[1];
            var markerAttr = arguments[2];
            var maxTextLen = arguments[3];
            var anchorAttrs = arguments[4];
            // Clear markers from any previous scan to ensure indices start from 0
            document.querySelectorAll('[' + markerAttr + ']').forEach(function(e) {
                e.removeAttribute(markerAttr);
            });
            var results = [];
            var elems = document.querySelectorAll(selector);
            for (var i = 0; i < elems.length; i++) {
                var el = elems[i];
                var rect = el.getBoundingClientRect();
                var style = window.getComputedStyle(el);
                var obj = {tagName: el.tagName.toLowerCase(),
                    text: (el.textContent || '').replace(/\\s+/g, ' ').trim().substring(0, maxTextLen),
                    attributes: {},
                    ancestor: null, siblingCount: 1, siblingIndex: 1, nameSiblingCounts: {}};
                for (var j = 0; j < attrs.length; j++) {
                    var value = el.getAttribute(attrs[j]);
                    if (value) {
                        obj.attributes[attrs[j]] = value;
                    }
                }
                // ancestor traversal — build XPath segments
                var current = el.parentElement;
                var childXpath = '';
                var firstXpathSeg = '';
                var elementClass = el.getAttribute('class');
                if (elementClass) {
                    var cls = elementClass.trim().split(/\\s+/);
                    for (var c = 0; c < cls.length; c++) {
                        if (cls[c].length > 2 && !cls[c].startsWith('css-')) {
                            firstXpathSeg = "*[contains(@class,' " + cls[c] + " ')]";
                            break;
                        }
                    }
                }
                childXpath = firstXpathSeg || "*[local-name()='" + el.tagName.toLowerCase() + "']";
                var depth = 0;
                while (current && depth < 10) {
                    if (current.id) {
                        obj.ancestor = {id: current.id, childXpath: childXpath};
                        break;
                    }
                    var foundAnchor = false;
                    for (var a = 0; a < anchorAttrs.length; a++) {
                        if (anchorAttrs[a] !== 'id' && anchorAttrs[a] !== 'name') {
                            var av = current.getAttribute(anchorAttrs[a]);
                            if (av) {
                                obj.ancestor = {testId: av, anchorAttr: anchorAttrs[a], childXpath: childXpath};
                                foundAnchor = true;
                                break;
                            }
                        }
                    }
                    if (foundAnchor) break;
                    var seg = "*[local-name()='" + current.tagName.toLowerCase() + "']";
                    var currentClass = current.getAttribute('class');
                    if (currentClass) {
                        var classes = currentClass.trim().split(/\\s+/);
                        for (var k = 0; k < classes.length; k++) {
                            if (classes[k].length > 2 && !classes[k].startsWith('css-')) {
                                seg = "*[contains(@class,' " + classes[k] + " ')]";
                                break;
                            }
                        }
                    }
                    childXpath = seg + '/descendant::' + childXpath;
                    current = current.parentElement;
                    depth++;
                }
                // sibling count, index and name counts
                var parent = el.parentElement;
                if (parent) {
                    var siblings = parent.querySelectorAll(':scope > ' + el.tagName.toLowerCase());
                    obj.siblingCount = siblings.length;
                    for (var si = 0; si < siblings.length; si++) {
                        if (siblings[si] === el) { obj.siblingIndex = si + 1; break; }
                    }
                    var nameCounts = {};
                    for (var s = 0; s < siblings.length; s++) {
                        var n = siblings[s].getAttribute('name');
                        if (n) { nameCounts[n] = (nameCounts[n] || 0) + 1; }
                    }
                    obj.nameSiblingCounts = nameCounts;
                }
                if (!childXpath.startsWith('//')) childXpath = '//' + childXpath;
                el.setAttribute(markerAttr, String(results.length));
                results.push(obj);
            }
            return results;
            """;

    private final RecorderConfig config;
    private final List<LocatorCandidateStrategy> strategies;

    /**
     * Constructs an instance with the recorder configuration and the default locator candidate strategies created by
     * {@link #createDefaultLocatorCandidateStrategies(RecorderConfig)}.
     *
     * @param config the recorder configuration, must not be null
     */
    public DefaultElementScanner(RecorderConfig config) {
        this(config, createDefaultLocatorCandidateStrategies(config));
    }

    /**
     * Constructs an instance with the recorder configuration and a customized list of locator candidate strategies.
     *
     * @param config the recorder configuration, must not be null
     * @param strategies the locator candidate strategies, must not be null
     */
    public DefaultElementScanner(RecorderConfig config, List<LocatorCandidateStrategy> strategies) {
        this.config = requireNonNull(config);
        this.strategies = List.copyOf(requireNonNull(strategies));
    }

    /**
     * Gets the locator candidate strategies used by this scanner.
     *
     * @return the unmodifiable list of locator candidate strategies
     */
    public List<LocatorCandidateStrategy> getStrategies() {
        return strategies;
    }

    /**
     * Creates the default list of locator candidate strategies: {@link IdLocatorCandidateStrategy},
     * {@link NameLocatorCandidateStrategy}, {@link TextLocatorCandidateStrategy},
     * {@link CustomAttributeLocatorCandidateStrategy}, {@link AncestorLocatorCandidateStrategy},
     * {@link IndexedSiblingLocatorCandidateStrategy} and {@link SiblingListLocatorCandidateStrategy}.
     *
     * <p>The {@link MarkerLocatorCandidateStrategy} is intentionally excluded from the default list. The marker
     * strategy always produces a candidate and would prevent the scanner from filtering out elements that do not match
     * any meaningful strategy. The marker candidate is appended automatically by the scanner after at least one
     * strategy has matched.</p>
     *
     * @param config the recorder configuration providing the key attributes
     * @return the default list of locator candidate strategies
     */
    public static List<LocatorCandidateStrategy> createDefaultLocatorCandidateStrategies(RecorderConfig config) {
        return List.of(new IdLocatorCandidateStrategy(), new NameLocatorCandidateStrategy(),
                new TextLocatorCandidateStrategy(),
                new CustomAttributeLocatorCandidateStrategy(config.getKeyAttributes()),
                new AncestorLocatorCandidateStrategy(), new IndexedSiblingLocatorCandidateStrategy(),
                new SiblingListLocatorCandidateStrategy());
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<ScannedElement> scan(ComponentWebDriver driver) {
        Object result = driver.executeScript(CLEAR_AND_SCAN_SCRIPT, buildSelector(), config.getKeyAttributes(),
                MARKER_ATTRIBUTE, MAX_TEXT_LENGTH, config.getKeyAttributes());
        List<Map<String, Object>> rawElements = result instanceof List<?> list ? (List<Map<String, Object>>) list
                : List.of();
        List<ScannedElement> scannedElements = new ArrayList<>();
        for (int i = 0; i < rawElements.size(); i++) {
            ScannedElement element = toScannedElement(i, rawElements.get(i));
            if (!element.getLocatorCandidates().isEmpty()) {
                scannedElements.add(element);
            }
        }
        return scannedElements;
    }

    /**
     * Builds the {@link By} locator for re-locating a scanned element by its scan index via the marker attribute.
     *
     * @param index the scan index of the element
     * @return the {@link By} locator of the marked element
     */
    public static By markerLocator(int index) {
        return xpathBuilder().anywhere().attr(MARKER_ATTRIBUTE).exact(String.valueOf(index)).build();
    }

    /**
     * Removes the marker attributes from all scanned elements to clean up the page.
     *
     * @param driver the driver pointing to the scanned page
     */
    public static void clearMarkers(ComponentWebDriver driver) {
        driver.executeScript(
                "document.querySelectorAll('[" + MARKER_ATTRIBUTE + "]').forEach(function(e) { e.removeAttribute('"
                        + MARKER_ATTRIBUTE + "'); });");
    }

    private String buildSelector() {
        StringBuilder builder = new StringBuilder(DEFAULT_INTERACTIVE_SELECTOR);
        for (String extraSelector : config.getExtraSelectors()) {
            builder.append(", ").append(extraSelector);
        }
        return builder.toString();
    }

    @SuppressWarnings("unchecked")
    private ScannedElement toScannedElement(int index, Map<String, Object> rawElement) {
        String tagName = String.valueOf(rawElement.getOrDefault("tagName", ""));
        String text = String.valueOf(rawElement.getOrDefault("text", ""));
        Map<String, String> attributes = toStringAttributes(
                (Map<String, Object>) rawElement.getOrDefault("attributes", Map.of()));
        LocatorContext context = buildLocatorContext(rawElement);
        List<LocatorCandidate> candidates = buildLocatorCandidates(index, tagName, attributes, text, context);
        return new ScannedElement(index, tagName, attributes, text, candidates);
    }

    private Map<String, String> toStringAttributes(Map<String, Object> rawAttributes) {
        Map<String, String> attributes = new LinkedHashMap<>();
        for (Map.Entry<String, Object> entry : rawAttributes.entrySet()) {
            if (entry.getValue() != null) {
                attributes.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return attributes;
    }

    private List<LocatorCandidate> buildLocatorCandidates(int index, String tagName, Map<String, String> attributes,
            String text, LocatorContext context) {
        List<LocatorCandidate> candidates = new ArrayList<>();
        for (LocatorCandidateStrategy strategy : strategies) {
            candidates.addAll(strategy.toCandidates(index, tagName, attributes, text, context));
        }
        // append the marker candidate only when at least one strategy has matched
        if (!candidates.isEmpty()) {
            candidates.addAll(new MarkerLocatorCandidateStrategy().toCandidates(index, tagName, attributes, text));
        }
        candidates.sort(Comparator.comparingInt(LocatorCandidate::getPriority));
        return candidates;
    }

    private LocatorContext buildLocatorContext(Map<String, Object> rawElement) {
        AncestorInfo ancestor = buildAncestorInfo(rawElement);
        int siblingCount = rawElement.get("siblingCount") instanceof Number num ? num.intValue() : 1;
        int siblingIndex = rawElement.get("siblingIndex") instanceof Number num ? num.intValue() : 1;
        Map<String, Integer> nameSiblingCounts = buildNameSiblingCounts(rawElement);
        return new LocatorContext(ancestor, siblingCount, siblingIndex, nameSiblingCounts);
    }

    private AncestorInfo buildAncestorInfo(Map<String, Object> rawElement) {
        Object rawAncestor = rawElement.get("ancestor");
        if (!(rawAncestor instanceof Map<?, ?> ancestorMap)) {
            return null;
        }
        String id = ancestorMap.get("id") != null ? String.valueOf(ancestorMap.get("id")) : null;
        String testId = ancestorMap.get("testId") != null ? String.valueOf(ancestorMap.get("testId")) : null;
        String childXpath = ancestorMap.containsKey("childXpath")
                ? String.valueOf(ancestorMap.get("childXpath")) : "";
        return new AncestorInfo(id, testId, childXpath);
    }

    private Map<String, Integer> buildNameSiblingCounts(Map<String, Object> rawElement) {
        Map<String, Integer> nameSiblingCounts = new LinkedHashMap<>();
        Object rawNameCounts = rawElement.get("nameSiblingCounts");
        if (!(rawNameCounts instanceof Map<?, ?> nameCountsMap)) {
            return nameSiblingCounts;
        }
        for (Map.Entry<?, ?> entry : nameCountsMap.entrySet()) {
            if (entry.getKey() != null && entry.getValue() instanceof Number num) {
                nameSiblingCounts.put(String.valueOf(entry.getKey()), num.intValue());
            }
        }
        return nameSiblingCounts;
    }
}
