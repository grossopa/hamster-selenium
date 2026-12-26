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

import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.recorder.codegen.PageObjectNaming;
import com.github.grossopa.selenium.recorder.component.AbstractComponentDefinition;
import com.github.grossopa.selenium.recorder.component.ComponentClassMatcher;
import com.github.grossopa.selenium.recorder.component.MatComponentDefinition;
import com.github.grossopa.selenium.recorder.component.MatComponentDefinitions;
import com.github.grossopa.selenium.recorder.component.MuiComponentDefinition;
import com.github.grossopa.selenium.recorder.component.MuiComponentDefinitions;
import com.github.grossopa.selenium.recorder.component.NonMdcMatComponentDefinitions;
import com.github.grossopa.selenium.recorder.config.ComponentFramework;
import com.github.grossopa.selenium.recorder.model.DetectedComponent;
import com.github.grossopa.selenium.recorder.model.LocatorCandidate;
import com.github.grossopa.selenium.recorder.model.LocatorType;
import com.github.grossopa.selenium.recorder.model.PageElementModel;
import com.github.grossopa.selenium.recorder.model.PageModel;
import com.github.grossopa.selenium.recorder.model.StateModel;
import com.github.grossopa.selenium.recorder.page.PageIdentificationStrategy;
import com.github.grossopa.selenium.recorder.page.PageRegistry;
import jakarta.annotation.Nullable;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.github.grossopa.selenium.core.locator.By2.xpathBuilder;
import static java.util.Objects.requireNonNull;

/**
 * Maps a {@link CaptureLog} into {@link PageModel} instances that can be consumed by the existing page object
 * generator.
 *
 * <p>The page of an event is resolved from its frame url with the configured {@link PageIdentificationStrategy}, so
 * the captured interactions are grouped exactly like the manual recorder groups them. The first usable locator
 * candidate of each captured element becomes the page element locator: a simple {@code #id} css candidate maps to
 * {@code By.id}, a {@code text} candidate maps to a {@code normalize-space()} XPath (in the same form as the manual
 * recorder's text strategy) and the positional css path is only the last resort. The field name is derived from the
 * element id, name or visible text. Repeated events on the same element are recorded once.</p>
 *
 * <p>Events carrying a {@code stateHint} are grouped into the {@link StateModel} anchored by the state root locator,
 * so interactions inside a dialog or menu are generated as a nested state page object of the containing page.
 * {@code inventory} events carry the key controls of a page snapshot without requiring an interaction; an inventory
 * event without an element creates the state shell of a visible overlay even when no control inside it was used.</p>
 *
 * <p>State anchors are selected with page-wide uniqueness: a candidate shared by two distinct states (for example
 * the generic {@code div[role="dialog"]} of two untagged dialogs) is skipped in favor of a unique candidate such as
 * the captured css path, so opening one state does not make the other state appear visible.</p>
 *
 * <p>When a component is detected from an ancestor class (e.g. the span clicked inside a {@code MuiListItem-root}),
 * the accessor locator is taken from that ancestor so the typed component wraps the component root instead of the
 * clicked leaf. Schema version 3 logs carry no ancestor locators and therefore only type components whose root class
 * is on the captured element itself.</p>
 *
 * @author Jack Yin
 * @since 1.19
 * @see CaptureLog
 * @see PageRegistry
 */
public class CaptureLogPageMapper {

    private static final String LOCATOR_TYPE_CSS = "css";
    private static final String LOCATOR_TYPE_CSS_PATH = "cssPath";
    private static final String LOCATOR_TYPE_TEXT = "text";
    private static final String FALLBACK_FIELD_NAME = "element";
    private static final String FALLBACK_STATE_NAME = "state";
    private static final int MAX_TEXT_FIELD_NAME_LENGTH = 40;
    // The capture agent truncates recorded text at this length, so a candidate of this length may be incomplete.
    private static final int MAX_TEXT_LOCATOR_LENGTH = 80;
    private static final Pattern SIMPLE_ID_SELECTOR = Pattern.compile("^#([A-Za-z_][A-Za-z0-9_-]*)$");
    private static final MuiConfig MUI_CONFIG = new MuiConfig();
    private static final List<MuiComponentDefinition> MUI_DEFINITIONS = MuiComponentDefinitions.defaults();
    private static final List<MatComponentDefinition> MAT_DEFINITIONS = MatComponentDefinitions.defaults();
    private static final List<MatComponentDefinition> MAT_NON_MDC_DEFINITIONS =
            NonMdcMatComponentDefinitions.defaults();

    /**
     * Maps the capture log into page models without component detection.
     *
     * @param log the capture log to map, must not be null
     * @param strategy the strategy resolving which page a captured url belongs to, must not be null
     * @return the collected page models, pages without captured elements have no entry
     */
    public List<PageModel> map(CaptureLog log, PageIdentificationStrategy strategy) {
        return map(log, strategy, ComponentFramework.HTML);
    }

    /**
     * Maps the capture log into page models with the given page identification strategy.
     *
     * <p>Elements whose captured class attributes match the configured component framework are detected as the
     * corresponding component library type (e.g. {@code MuiButton-root} to {@code MuiButton}), so the page object
     * generator emits typed component accessors instead of plain {@code WebComponent} methods. MUI, MAT and legacy
     * MAT (MAT_NON_MDC) are supported; other frameworks yield plain web components.</p>
     *
     * @param log the capture log to map, must not be null
     * @param strategy the strategy resolving which page a captured url belongs to, must not be null
     * @param framework the component framework used for the offline component detection, must not be null
     * @return the collected page models, pages without captured elements have no entry
     */
    public List<PageModel> map(CaptureLog log, PageIdentificationStrategy strategy, ComponentFramework framework) {
        requireNonNull(log, "log is required");
        requireNonNull(framework, "framework is required");
        PageRegistry registry = new PageRegistry(requireNonNull(strategy, "strategy is required"));
        List<? extends AbstractComponentDefinition> definitions = definitionsOf(framework);
        Function<AbstractComponentDefinition, String> rootCssResolver = rootCssResolver(framework);
        Map<String, Optional<DetectedComponent>> detectionCache = new HashMap<>();
        Map<String, Map<String, LocatorCandidate>> stateAnchors = stateAnchors(log);
        for (CaptureEvent event : log.getEvents()) {
            CaptureElement element = event.getElement();
            if (element == null) {
                addInventoryStateShell(event, registry, stateAnchors);
                continue;
            }
            ComponentMatch match = detect(element, definitions, rootCssResolver, detectionCache);
            LocatorCandidate locator = match == null
                    ? chooseLocator(element.getTag(), element.getLocators())
                    : chooseLocator(match.tag(), match.locators());
            if (locator == null) {
                // The ancestor cannot be located; keep the leaf with a plain web component rather than typing a
                // component that would wrap the wrong element.
                match = null;
                locator = chooseLocator(element.getTag(), element.getLocators());
            }
            String pageUrl = resolvePageUrl(event);
            if (locator == null || pageUrl == null) {
                continue;
            }
            PageModel page = registry.classify(pageUrl);
            CaptureState hint = event.getStateHint();
            LocatorCandidate anchor = hint == null ? null : stateAnchor(pageUrl, hint, stateAnchors);
            DetectedComponent detected = match == null ? null : match.component();
            if (anchor == null) {
                addPageElement(page, element, locator, detected);
            } else {
                StateModel state = stateOf(page, hint, anchor);
                addElement(state.getElements(), state::addElement, element, locator, detected);
            }
        }
        return registry.getPages();
    }

    private static void addInventoryStateShell(CaptureEvent event, PageRegistry registry,
            Map<String, Map<String, LocatorCandidate>> stateAnchors) {
        if (!CaptureEvent.TYPE_INVENTORY.equals(event.getType()) || event.getState() == null) {
            return;
        }
        String pageUrl = resolvePageUrl(event);
        if (pageUrl == null) {
            return;
        }
        LocatorCandidate anchor = stateAnchor(pageUrl, event.getState(), stateAnchors);
        if (anchor != null) {
            stateOf(registry.classify(pageUrl), event.getState(), anchor);
        }
    }

    private static Map<String, Map<String, LocatorCandidate>> stateAnchors(CaptureLog log) {
        Map<String, Map<String, CaptureState>> statesByPage = new LinkedHashMap<>();
        for (CaptureEvent event : log.getEvents()) {
            String pageUrl = resolvePageUrl(event);
            if (pageUrl == null) {
                continue;
            }
            Map<String, CaptureState> states = statesByPage.computeIfAbsent(pageUrl, ignored -> new LinkedHashMap<>());
            addState(states, event.getStateHint());
            addState(states, event.getState());
        }

        Map<String, Map<String, LocatorCandidate>> anchorsByPage = new HashMap<>();
        for (Map.Entry<String, Map<String, CaptureState>> entry : statesByPage.entrySet()) {
            anchorsByPage.put(entry.getKey(), anchorMap(entry.getValue()));
        }
        return anchorsByPage;
    }

    private static Map<String, LocatorCandidate> anchorMap(Map<String, CaptureState> states) {
        Map<String, Integer> candidateCounts = new HashMap<>();
        for (CaptureState state : states.values()) {
            for (CaptureLocator candidate : state.getLocators()) {
                candidateCounts.merge(candidateKey(candidate), 1, Integer::sum);
            }
        }

        Map<String, LocatorCandidate> anchors = new HashMap<>();
        for (Map.Entry<String, CaptureState> entry : states.entrySet()) {
            CaptureState state = entry.getValue();
            List<CaptureLocator> uniqueCandidates = new ArrayList<>();
            for (CaptureLocator candidate : state.getLocators()) {
                if (candidateCounts.get(candidateKey(candidate)) == 1) {
                    uniqueCandidates.add(candidate);
                }
            }
            LocatorCandidate anchor = chooseLocator(state.getTag(), uniqueCandidates);
            if (anchor == null) {
                anchor = chooseLocator(state.getTag(), state.getLocators());
            }
            if (anchor != null) {
                anchors.put(entry.getKey(), anchor);
            }
        }
        return anchors;
    }

    private static void addState(Map<String, CaptureState> states, @Nullable CaptureState state) {
        if (state != null) {
            states.putIfAbsent(stateKey(state), state);
        }
    }

    private static LocatorCandidate stateAnchor(String pageUrl, CaptureState state,
            Map<String, Map<String, LocatorCandidate>> stateAnchors) {
        Map<String, LocatorCandidate> pageAnchors = stateAnchors.get(pageUrl);
        LocatorCandidate anchor = pageAnchors == null ? null : pageAnchors.get(stateKey(state));
        return anchor != null ? anchor : chooseLocator(state.getTag(), state.getLocators());
    }

    private static String candidateKey(CaptureLocator candidate) {
        return candidate.getType() + "|" + candidate.getValue();
    }

    private static List<? extends AbstractComponentDefinition> definitionsOf(ComponentFramework framework) {
        return switch (framework) {
            case MUI -> MUI_DEFINITIONS;
            case MAT -> MAT_DEFINITIONS;
            case MAT_NON_MDC -> MAT_NON_MDC_DEFINITIONS;
            default -> List.of();
        };
    }

    private static Function<AbstractComponentDefinition, String> rootCssResolver(ComponentFramework framework) {
        return switch (framework) {
            case MUI -> definition -> MUI_CONFIG.getRootCss(
                    ((MuiComponentDefinition) definition).getComponentName());
            case MAT, MAT_NON_MDC -> definition -> ((MatComponentDefinition) definition).getRootCssClass();
            default -> definition -> null;
        };
    }

    @Nullable
    private static ComponentMatch detect(CaptureElement element,
            List<? extends AbstractComponentDefinition> definitions,
            Function<AbstractComponentDefinition, String> rootCssResolver,
            Map<String, Optional<DetectedComponent>> detectionCache) {
        if (definitions.isEmpty()) {
            return null;
        }
        List<String> classes = element.getClasses();
        for (int depth = 0; depth < classes.size(); depth++) {
            String classAttribute = classes.get(depth);
            if (StringUtils.isBlank(classAttribute)) {
                continue;
            }
            Optional<DetectedComponent> matched = detectionCache.computeIfAbsent(classAttribute,
                    candidate -> ComponentClassMatcher.match(candidate, definitions, rootCssResolver));
            if (matched.isPresent()) {
                return matchAtDepth(element, matched.get(), depth);
            }
        }
        return null;
    }

    @Nullable
    private static ComponentMatch matchAtDepth(CaptureElement element, DetectedComponent component, int depth) {
        if (depth == 0) {
            return new ComponentMatch(component, element.getTag(), element.getLocators());
        }
        List<CaptureAncestor> ancestors = element.getAncestors();
        if (depth > ancestors.size()) {
            return null;
        }
        CaptureAncestor ancestor = ancestors.get(depth - 1);
        return new ComponentMatch(component, ancestor.getTag(), ancestor.getLocators());
    }

    private static String resolvePageUrl(CaptureEvent event) {
        String url = event.getFrameUrl() != null ? event.getFrameUrl() : event.getUrl();
        if (url == null) {
            return null;
        }
        String lowerCase = url.toLowerCase(Locale.ROOT);
        return lowerCase.startsWith("http://") || lowerCase.startsWith("https://") ? url : null;
    }

    private static LocatorCandidate chooseLocator(@Nullable String tag, List<CaptureLocator> candidates) {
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
            if (LOCATOR_TYPE_TEXT.equals(candidate.getType())) {
                String text = candidate.getValue();
                if (isXPathText(text)) {
                    String xpath = xpathBuilder().anywhere(tag).normalizeSpace().exact(text).xpathString();
                    return new LocatorCandidate(LocatorType.XPATH, xpath, priority, "captured text");
                }
                continue;
            }
            if (LOCATOR_TYPE_CSS_PATH.equals(candidate.getType())) {
                return new LocatorCandidate(LocatorType.CSS_SELECTOR, candidate.getValue(), priority,
                        "captured css path");
            }
        }
        return null;
    }

    /**
     * Text candidates become XPath literals that the quote enrichment cannot represent when the text mixes single and
     * double quotes, so such candidates are skipped like the manual recorder's text strategy does. Candidates that
     * reach the recorded maximum length are skipped as well because they may have been truncated by the capture agent.
     */
    private static boolean isXPathText(String text) {
        return StringUtils.isNotBlank(text) && !(text.contains("'") && text.contains("\""))
                && !text.contains("\n") && !text.contains("\r") && text.length() < MAX_TEXT_LOCATOR_LENGTH;
    }

    private static StateModel stateOf(PageModel page, CaptureState hint, LocatorCandidate anchor) {
        String stateKey = stateKey(hint);
        StateModel existing = page.findState(stateKey);
        if (existing != null) {
            return existing;
        }
        StateModel state = new StateModel(uniqueStateName(page, baseStateName(hint)), stateKey, anchor);
        page.addState(state);
        return state;
    }

    // Mirrors the capture agent's state key: two plain role="dialog" anchors are only the same state when their
    // business identity and container path also match.
    private static String stateKey(CaptureState state) {
        List<CaptureLocator> locators = state.getLocators();
        String path = locators.isEmpty() ? "" : locators.get(locators.size() - 1).getValue();
        List<String> parts = new ArrayList<>();
        parts.add(StringUtils.defaultString(state.getId()));
        parts.add(StringUtils.defaultString(state.getAriaLabel()));
        if (StringUtils.isNotBlank(state.getTestId())) {
            parts.add(state.getTestId());
        }
        parts.add(StringUtils.defaultString(state.getRole()));
        parts.add(StringUtils.defaultString(path));
        return String.join("|", parts);
    }

    private static void addPageElement(PageModel page, CaptureElement element, LocatorCandidate locator,
            @Nullable DetectedComponent detected) {
        String fieldName = resolveFieldName(page.getElements(), baseFieldName(element), locator,
                candidate -> stateNameTaken(page, candidate));
        if (fieldName != null) {
            page.addElement(new PageElementModel(fieldName, locator, detected, false, element.getText()));
        }
    }

    private static void addElement(List<PageElementModel> elements, Consumer<PageElementModel> adder,
            CaptureElement element, LocatorCandidate locator, @Nullable DetectedComponent detected) {
        String fieldName = resolveFieldName(elements, baseFieldName(element), locator, candidate -> false);
        if (fieldName != null) {
            adder.accept(new PageElementModel(fieldName, locator, detected, false, element.getText()));
        }
    }

    private static String resolveFieldName(List<PageElementModel> elements, String baseName,
            LocatorCandidate locator, Predicate<String> nameTaken) {
        // Different leaves inside the same component root collapse into one accessor.
        if (elements.stream().anyMatch(element -> element.getLocator().equals(locator))) {
            return null;
        }
        String fieldName = baseName;
        int suffix = 2;
        while (true) {
            String candidateName = fieldName;
            if (elements.stream().noneMatch(element -> element.getFieldName().equals(candidateName))
                    && !nameTaken.test(candidateName)) {
                return fieldName;
            }
            fieldName = baseName + suffix++;
        }
    }

    private static String baseStateName(CaptureState state) {
        String rawName = StringUtils.firstNonBlank(state.getId(), state.getAriaLabel(), state.getTestId(),
                state.getRole());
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
        String rawName = StringUtils.firstNonBlank(element.getId(), element.getName(), element.getTestId(),
                shortText(element.getText()));
        return rawName == null ? FALLBACK_FIELD_NAME : PageObjectNaming.toMethodName(rawName);
    }

    private static String shortText(String text) {
        return StringUtils.isNotBlank(text) && text.strip().length() <= MAX_TEXT_FIELD_NAME_LENGTH ? text : null;
    }

    private record ComponentMatch(DetectedComponent component, @Nullable String tag,
            List<CaptureLocator> locators) {
    }
}
