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
package com.github.grossopa.selenium.recorder.model;

import jakarta.annotation.Nullable;

import java.util.*;

import static java.util.Comparator.comparingInt;
import static java.util.Objects.requireNonNull;

/**
 * An element scanned from the current page, containing the tag name, the key attribute snapshot, the visible text,
 * the locator candidates sorted by priority and optionally the detected component.
 *
 * @author Jack Yin
 * @since 1.15
 * @see LocatorCandidate
 * @see DetectedComponent
 */
public class ScannedElement {

    private final int index;
    private final String tagName;
    private final Map<String, String> attributes;
    private final String text;
    private final List<LocatorCandidate> locatorCandidates;
    private DetectedComponent detectedComponent;

    /**
     * Constructs an instance with the scanned information.
     *
     * @param index the index of this element in the scan result, also used by the temporary marker attribute
     * @param tagName the tag name of the element, must not be null
     * @param attributes the snapshot of the key attributes (only the present ones), must not be null
     * @param text the visible text of the element, must not be null
     * @param locatorCandidates the locator candidates sorted by priority ascending, must not be null
     */
    public ScannedElement(int index, String tagName, Map<String, String> attributes, String text,
            List<LocatorCandidate> locatorCandidates) {
        this.index = index;
        this.tagName = requireNonNull(tagName);
        this.attributes = new LinkedHashMap<>(requireNonNull(attributes));
        this.text = requireNonNull(text);
        this.locatorCandidates = new ArrayList<>(requireNonNull(locatorCandidates));
    }

    /**
     * Gets the index of this element in the scan result.
     *
     * @return the index of this element in the scan result
     */
    public int getIndex() {
        return index;
    }

    /**
     * Gets the tag name of the element.
     *
     * @return the tag name of the element
     */
    public String getTagName() {
        return tagName;
    }

    /**
     * Gets the snapshot of the key attributes, only the present ones are included.
     *
     * @return the snapshot of the key attributes
     */
    public Map<String, String> getAttributes() {
        return attributes;
    }

    /**
     * Gets the visible text of the element.
     *
     * @return the visible text of the element
     */
    public String getText() {
        return text;
    }

    /**
     * Gets the locator candidates sorted by priority ascending, the first one is the most stable.
     *
     * @return the locator candidates
     */
    public List<LocatorCandidate> getLocatorCandidates() {
        return locatorCandidates;
    }

    /**
     * Gets the best locator candidate, i.e. the one with the lowest priority value.
     *
     * @return the best locator candidate, or null if no candidate exists
     */
    @Nullable
    public LocatorCandidate getBestLocator() {
        return locatorCandidates.stream().min(comparingInt(LocatorCandidate::getPriority)).orElse(null);
    }

    /**
     * Gets the detected component, null if no component is detected for this element.
     *
     * @return the detected component, null if not detected
     */
    @Nullable
    public DetectedComponent getDetectedComponent() {
        return detectedComponent;
    }

    /**
     * Sets the detected component for this element.
     *
     * @param detectedComponent the detected component to set
     */
    public void setDetectedComponent(DetectedComponent detectedComponent) {
        this.detectedComponent = detectedComponent;
    }

    @Override
    public String toString() {
        return "ScannedElement{" + "index=" + index + ", tagName='" + tagName + '\'' + ", attributes=" + attributes
                + ", text='" + text + '\'' + ", detectedComponent=" + detectedComponent + '}';
    }
}
