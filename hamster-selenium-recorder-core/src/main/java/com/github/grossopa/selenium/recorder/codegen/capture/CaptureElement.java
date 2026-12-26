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

import jakarta.annotation.Nullable;

import java.util.List;

import static java.util.Objects.requireNonNull;

/**
 * The target element of a captured event, including the identifying attributes and the locator candidates calculated
 * by the in-page capture agent.
 *
 * @author Jack Yin
 * @since 1.19
 * @see CaptureEvent
 */
public class CaptureElement {

    private final String tag;
    private final String id;
    private final String name;
    private final String testId;
    private final String text;
    private final List<String> classes;
    private final List<CaptureAncestor> ancestors;
    private final List<CaptureLocator> locators;

    /**
     * Constructs an instance with the element attributes and locator candidates.
     *
     * @param tag the tag name of the element, may be null
     * @param id the id attribute of the element, may be null
     * @param name the name attribute of the element, may be null
     * @param text the visible text of the element, may be null
     * @param classes the class attributes of the element and its ancestors, must not be null
     * @param ancestors the locatable ancestors aligned with the classes after the first entry, must not be null
     * @param locators the locator candidates in priority order, must not be null
     */
    public CaptureElement(@Nullable String tag, @Nullable String id, @Nullable String name, @Nullable String text,
            List<String> classes, List<CaptureAncestor> ancestors, List<CaptureLocator> locators) {
        this(tag, id, name, null, text, classes, ancestors, locators);
    }

    /**
     * Constructs an instance with the element attributes, test id and locator candidates.
     *
     * @param tag the tag name of the element, may be null
     * @param id the id attribute of the element, may be null
     * @param name the name attribute of the element, may be null
     * @param testId the first present test id attribute ({@code data-testid}, {@code data-test} or {@code data-cy}),
     * may be null
     * @param text the visible text of the element, may be null
     * @param classes the class attributes of the element and its ancestors, must not be null
     * @param ancestors the locatable ancestors aligned with the classes after the first entry, must not be null
     * @param locators the locator candidates in priority order, must not be null
     */
    public CaptureElement(@Nullable String tag, @Nullable String id, @Nullable String name, @Nullable String testId,
            @Nullable String text, List<String> classes, List<CaptureAncestor> ancestors,
            List<CaptureLocator> locators) {
        this.tag = tag;
        this.id = id;
        this.name = name;
        this.testId = testId;
        this.text = text;
        this.classes = List.copyOf(requireNonNull(classes));
        this.ancestors = List.copyOf(requireNonNull(ancestors));
        this.locators = List.copyOf(requireNonNull(locators));
    }

    /**
     * Gets the tag name of the element.
     *
     * @return the tag name, null if unknown
     */
    @Nullable
    public String getTag() {
        return tag;
    }

    /**
     * Gets the id attribute of the element.
     *
     * @return the id attribute, null if absent
     */
    @Nullable
    public String getId() {
        return id;
    }

    /**
     * Gets the name attribute of the element.
     *
     * @return the name attribute, null if absent
     */
    @Nullable
    public String getName() {
        return name;
    }

    /**
     * Gets the first present test id attribute of the element.
     *
     * @return the test id, null if absent
     */
    @Nullable
    public String getTestId() {
        return testId;
    }

    /**
     * Gets the visible text of the element.
     *
     * @return the visible text, null if absent
     */
    @Nullable
    public String getText() {
        return text;
    }

    /**
     * Gets the class attributes of the element itself followed by its ancestors. Schema version 3 logs record them so
     * the mapper can map the element to a component library type offline; older logs have an empty list.
     *
     * @return the class attributes, self first
     */
    public List<String> getClasses() {
        return classes;
    }

    /**
     * Gets the locatable ancestors of the element. Entry {@code i} belongs to class index {@code i + 1}; both lists
     * are aligned because the capture agent walks the same ancestor chain. Schema version 4 logs record the
     * ancestors; older logs have an empty list.
     *
     * @return the locatable ancestors, parent first
     */
    public List<CaptureAncestor> getAncestors() {
        return ancestors;
    }

    /**
     * Gets the locator candidates in priority order.
     *
     * @return the locator candidates
     */
    public List<CaptureLocator> getLocators() {
        return locators;
    }
}
