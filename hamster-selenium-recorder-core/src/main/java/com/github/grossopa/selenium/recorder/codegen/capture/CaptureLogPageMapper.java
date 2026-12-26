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
package com.github.grossopa.selenium.recorder.codegen.capture;

import com.github.grossopa.selenium.recorder.codegen.PageObjectNaming;
import com.github.grossopa.selenium.recorder.model.LocatorCandidate;
import com.github.grossopa.selenium.recorder.model.LocatorType;
import com.github.grossopa.selenium.recorder.model.PageElementModel;
import com.github.grossopa.selenium.recorder.model.PageModel;
import com.github.grossopa.selenium.recorder.model.StateModel;
import com.github.grossopa.selenium.recorder.page.PageIdentificationStrategy;
import com.github.grossopa.selenium.recorder.page.PageRegistry;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.util.Objects.requireNonNull;

/**
 * Maps a {@link CaptureLog} into {@link PageModel} instances that can be consumed by the existing page object
 * generator.
 *
 * <p>The page of an event is resolved from its frame url with the configured {@link PageIdentificationStrategy}, so
 * the captured interactions are grouped exactly like the manual recorder groups them. The best css locator of each
 * captured element becomes the page element locator and the field name is derived from the element id, name or
 * visible text. Repeated events on the same element are recorded once.</p>
 *
 * <p>Events carrying a {@code stateHint} are grouped into the {@link StateModel} anchored by the state root locator,
 * so interactions inside a dialog or menu are generated as a nested state page object of the containing page.</p>
 *
 * @author Jack Yin
 * @since 1.19
 * @see CaptureLog
 * @see PageRegistry
 */
public class CaptureLogPageMapper {

    private static final String LOCATOR_TYPE_CSS = "css";
    private static final String LOCATOR_TYPE_CSS_PATH = "cssPath";
    private static final String FALLBACK_FIELD_NAME = "element";
    private static final String FALLBACK_STATE_NAME = "state";
    private static final int MAX_TEXT_FIELD_NAME_LENGTH = 40;
    private static final Pattern SIMPLE_ID_SELECTOR = Pattern.compile("^#([A-Za-z_][A-Za-z0-9_-]*)$");

    /**
     * Maps the capture log into page models with the given page identification strategy.
     *
     * @param log the capture log to map, must not be null
     * @param strategy the strategy resolving which page a captured url belongs to, must not be null
     * @return the collected page models, pages without captured elements have no entry
     */
    public List<PageModel> map(CaptureLog log, PageIdentificationStrategy strategy) {
        requireNonNull(log, "log is required");
        PageRegistry registry = new PageRegistry(requireNonNull(strategy, "strategy is required"));
        for (CaptureEvent event : log.getEvents()) {
            CaptureElement element = event.getElement();
            if (element == null) {
                continue;
            }
            LocatorCandidate locator = chooseLocator(element.getLocators());
            String pageUrl = resolvePageUrl(event);
            if (locator == null || pageUrl == null) {
                continue;
            }
            PageModel page = registry.classify(pageUrl);
            CaptureState hint = event.getStateHint();
            LocatorCandidate anchor = hint == null ? null : chooseLocator(hint.getLocators());
            if (anchor == null) {
                addPageElement(page, element, locator);
            } else {
                StateModel state = stateOf(page, hint, anchor);
                addElement(state.getElements(), state::addElement, element, locator);
            }
        }
        return registry.getPages();
    }

    private static String resolvePageUrl(CaptureEvent event) {
        String url = event.getFrameUrl() != null ? event.getFrameUrl() : event.getUrl();
        if (url == null) {
            return null;
        }
        String lowerCase = url.toLowerCase(Locale.ROOT);
        return lowerCase.startsWith("http://") || lowerCase.startsWith("https://") ? url : null;
    }

    private static LocatorCandidate chooseLocator(List<CaptureLocator> candidates) {
        for (int index = 0; index < candidates.size(); index++) {
            CaptureLocator candidate = candidates.get(index);
            int priority = index * 10;
            if (LOCATOR_TYPE_CSS.equals(candidate.getType())) {
                Matcher idMatcher = SIMPLE_ID_SELECTOR.matcher(candidate.getValue());
                if (idMatcher.matches()) {
                    return new LocatorCandidate(LocatorType.ID, idMatcher.group(1), priority, "captured id");
                }
                return new LocatorCandidate(LocatorType.CSS_SELECTOR, candidate.getValue(), priority, "captured css");
            }
            if (LOCATOR_TYPE_CSS_PATH.equals(candidate.getType())) {
                return new LocatorCandidate(LocatorType.CSS_SELECTOR, candidate.getValue(), priority,
                        "captured css path");
            }
        }
        return null;
    }

    private static StateModel stateOf(PageModel page, CaptureState hint, LocatorCandidate anchor) {
        String stateKey = anchor.getType() + ":" + anchor.getValue();
        StateModel existing = page.findState(stateKey);
        if (existing != null) {
            return existing;
        }
        StateModel state = new StateModel(uniqueStateName(page, baseStateName(hint)), stateKey, anchor);
        page.addState(state);
        return state;
    }

    private static void addPageElement(PageModel page, CaptureElement element, LocatorCandidate locator) {
        String baseName = baseFieldName(element);
        String fieldName = baseName;
        int suffix = 2;
        while (true) {
            String candidateName = fieldName;
            Optional<PageElementModel> existing = page.getElements().stream()
                    .filter(candidate -> candidate.getFieldName().equals(candidateName)).findFirst();
            if (existing.isPresent()) {
                if (existing.get().getLocator().equals(locator)) {
                    return;
                }
            } else if (!stateNameTaken(page, candidateName)) {
                page.addElement(new PageElementModel(candidateName, locator, null));
                return;
            }
            fieldName = baseName + suffix++;
        }
    }

    private static void addElement(List<PageElementModel> elements, Consumer<PageElementModel> adder,
            CaptureElement element, LocatorCandidate locator) {
        String fieldName = resolveFieldName(elements, baseFieldName(element), locator);
        if (fieldName != null) {
            adder.accept(new PageElementModel(fieldName, locator, null));
        }
    }

    private static String resolveFieldName(List<PageElementModel> elements, String baseName,
            LocatorCandidate locator) {
        String fieldName = baseName;
        int suffix = 2;
        while (true) {
            String candidateName = fieldName;
            Optional<PageElementModel> existing = elements.stream()
                    .filter(candidate -> candidate.getFieldName().equals(candidateName)).findFirst();
            if (existing.isEmpty()) {
                return fieldName;
            }
            if (existing.get().getLocator().equals(locator)) {
                return null;
            }
            fieldName = baseName + suffix++;
        }
    }

    private static String baseStateName(CaptureState state) {
        String rawName = StringUtils.firstNonBlank(state.getId(), state.getAriaLabel(), state.getRole());
        return rawName == null ? FALLBACK_STATE_NAME : PageObjectNaming.toMethodName(rawName);
    }

    private static String uniqueStateName(PageModel page, String baseName) {
        String candidate = baseName;
        int suffix = 2;
        while (stateNameTaken(page, candidate)) {
            candidate = baseName + suffix++;
        }
        return candidate;
    }

    private static boolean stateNameTaken(PageModel page, String name) {
        return page.hasField(name) || page.getStates().stream().anyMatch(state -> state.getName().equals(name));
    }

    private static String baseFieldName(CaptureElement element) {
        String rawName = StringUtils.firstNonBlank(element.getId(), element.getName(), shortText(element.getText()));
        return rawName == null ? FALLBACK_FIELD_NAME : PageObjectNaming.toMethodName(rawName);
    }

    private static String shortText(String text) {
        return StringUtils.isNotBlank(text) && text.strip().length() <= MAX_TEXT_FIELD_NAME_LENGTH ? text : null;
    }
}
