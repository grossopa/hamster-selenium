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

import org.openqa.selenium.By;

import java.util.Objects;

import static java.util.Objects.requireNonNull;

/**
 * A candidate locator of a scanned element with its priority. The candidates of one element are sorted by priority
 * ascending: the lower value the more stable, e.g. {@code id} based locator is preferred over xpath.
 *
 * @author Jack Yin
 * @since 1.15
 * @see LocatorType
 */
public class LocatorCandidate {

    /**
     * The priority of a locator based on {@code id} attribute.
     */
    public static final int PRIORITY_ID = 0;

    /**
     * The priority of a locator based on {@code name} attribute.
     */
    public static final int PRIORITY_NAME = 10;

    /**
     * The priority of a locator based on a customized key attribute.
     */
    public static final int PRIORITY_CUSTOM_ATTRIBUTE = 20;

    /**
     * The priority of a locator based on an ancestor anchor (id or test id of a parent element).
     *
     * @since 1.16
     */
    public static final int PRIORITY_ANCESTOR = 30;

    /**
     * The priority of a locator based on a sibling list grouping.
     *
     * @since 1.16
     */
    public static final int PRIORITY_SIBLING_LIST = 35;

    /**
     * The priority of a locator based on the sibling index using {@code :nth-of-type()}.
     *
     * @since 1.17
     */
    public static final int PRIORITY_INDEXED_SIBLING = 32;

    /**
     * The priority of a locator based on the visible text.
     */
    public static final int PRIORITY_TEXT = 15;

    /**
     * The priority of the fallback locator based on the temporary marker attribute.
     */
    public static final int PRIORITY_MARKER = 100;

    private final LocatorType type;
    private final String value;
    private final int priority;
    private final String description;
    private final boolean list;

    /**
     * Constructs an instance with locator type, value, priority and description.
     *
     * @param type the locator type, must not be null
     * @param value the locator value, must not be null
     * @param priority the priority of this candidate, the lower the more preferred
     * @param description the human readable description of this candidate, must not be null
     */
    public LocatorCandidate(LocatorType type, String value, int priority, String description) {
        this(type, value, priority, description, false);
    }

    /**
     * Constructs an instance with locator type, value, priority, description and a list flag.
     *
     * <p>When {@code list} is {@code true}, this candidate represents a group of sibling elements rather than a single
     * element. The generated page object method will return a {@code List} of components.</p>
     *
     * @param type the locator type, must not be null
     * @param value the locator value, must not be null
     * @param priority the priority of this candidate, the lower the more preferred
     * @param description the human readable description of this candidate, must not be null
     * @param list whether this candidate targets a list of sibling elements
     * @since 1.16
     */
    public LocatorCandidate(LocatorType type, String value, int priority, String description, boolean list) {
        this.type = requireNonNull(type);
        this.value = requireNonNull(value);
        this.priority = priority;
        this.description = requireNonNull(description);
        this.list = list;
    }

    /**
     * Gets the locator type.
     *
     * @return the locator type
     */
    public LocatorType getType() {
        return type;
    }

    /**
     * Gets the locator value.
     *
     * @return the locator value
     */
    public String getValue() {
        return value;
    }

    /**
     * Gets the priority of this candidate, the lower the more preferred.
     *
     * @return the priority of this candidate
     */
    public int getPriority() {
        return priority;
    }

    /**
     * Gets the human readable description of this candidate.
     *
     * @return the human readable description of this candidate
     */
    public String getDescription() {
        return description;
    }

    /**
     * Whether this candidate targets a list of sibling elements rather than a single element.
     *
     * @return {@code true} if this is a list locator
     * @since 1.16
     */
    public boolean isList() {
        return list;
    }

    /**
     * Builds the {@link By} instance from this candidate.
     *
     * @return the built {@link By} instance
     */
    public By toBy() {
        return type.toBy(value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LocatorCandidate that)) {
            return false;
        }
        return priority == that.priority && type == that.type && value.equals(that.value)
                && description.equals(that.description) && list == that.list;
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, value, priority, description, list);
    }

    @Override
    public String toString() {
        return "LocatorCandidate{" + "type=" + type + ", value='" + value + '\'' + ", priority=" + priority
                + ", description='" + description + '\'' + ", list=" + list + '}';
    }
}
