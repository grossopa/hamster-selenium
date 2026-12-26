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
package com.github.grossopa.selenium.component.mui.v4.lab;

import com.github.grossopa.selenium.component.mui.v4.inputs.MuiButton;
import com.github.grossopa.selenium.core.locator.By2;
import org.openqa.selenium.By;

import java.util.List;
import java.util.function.Function;

import static java.util.Objects.requireNonNull;

/**
 * The locators for locating the previous / next / first / last buttons and page number of each page button.
 *
 * @author Jack Yin
 * @since 1.3
 */
public class MuiPaginationLocators {

    /**
     * THE aria label attribute
     */
    public static final String ARIA_LABEL = "aria-label";

    /**
     * The default previous button finder function
     */
    public static final Function<MuiPagination, MuiButton> DEFAULT_PREVIOUS_BUTTON = pagination -> pagination
            .findComponentAs(By2.attrExact(ARIA_LABEL, "Go to previous page"),
                    c -> new MuiButton(c, pagination.driver(), pagination.config()));

    /**
     * The default next button finder function
     */
    public static final Function<MuiPagination, MuiButton> DEFAULT_NEXT_BUTTON = pagination -> pagination
            .findComponentAs(By2.attrExact(ARIA_LABEL, "Go to next page"),
                    c -> new MuiButton(c, pagination.driver(), pagination.config()));

    /**
     * The default first button finder function
     */
    public static final Function<MuiPagination, MuiButton> DEFAULT_FIRST_BUTTON = pagination -> pagination
            .findComponentAs(By2.attrExact(ARIA_LABEL, "Go to first page"),
                    c -> new MuiButton(c, pagination.driver(), pagination.config()));

    /**
     * The default last button finder function
     */
    public static final Function<MuiPagination, MuiButton> DEFAULT_LAST_BUTTON = pagination -> pagination
            .findComponentAs(By2.attrExact(ARIA_LABEL, "Go to last page"),
                    c -> new MuiButton(c, pagination.driver(), pagination.config()));

    /**
     * The default page buttons finder function
     */
    public static final Function<MuiPagination, List<MuiButton>> DEFAULT_PAGE_BUTTONS = pagination -> pagination
            .findComponentsAs(By.xpath(".//button[contains(@aria-label,'Go to page') or @aria-current='true']"),
                    c -> new MuiButton(c, pagination.driver(), pagination.config()));

    /**
     * The default page index finder function
     */
    public static final Function<MuiButton, Integer> DEFAULT_PAGE_INDEX = button -> Integer.valueOf(button.getText());

    private final Function<MuiPagination, MuiButton> previousButtonFinder;
    private final Function<MuiPagination, MuiButton> nextButtonFinder;
    private final Function<MuiPagination, MuiButton> firstButtonFinder;
    private final Function<MuiPagination, MuiButton> lastButtonFinder;
    private final Function<MuiPagination, List<MuiButton>> pageButtonsFinder;
    private final Function<MuiButton, Integer> pageIndexFinder;

    /**
     * Constructs an instance with all finders
     *
     * @param previousButtonFinder the finder for locating and finding the previous button
     * @param nextButtonFinder the finder for locating and finding the next button
     * @param firstButtonFinder the finder for locating and finding the first button
     * @param lastButtonFinder the finder for locating and finding the last button
     * @param pageButtonsFinder the finder for locating and find the page buttons
     * @param pageIndexFinder the finder for finding the index number from page button
     */
    public MuiPaginationLocators(Function<MuiPagination, MuiButton> previousButtonFinder,
            Function<MuiPagination, MuiButton> nextButtonFinder, Function<MuiPagination, MuiButton> firstButtonFinder,
            Function<MuiPagination, MuiButton> lastButtonFinder,
            Function<MuiPagination, List<MuiButton>> pageButtonsFinder, Function<MuiButton, Integer> pageIndexFinder) {
        requireNonNull(previousButtonFinder);
        requireNonNull(nextButtonFinder);
        requireNonNull(firstButtonFinder);
        requireNonNull(lastButtonFinder);
        requireNonNull(pageButtonsFinder);
        requireNonNull(pageIndexFinder);

        this.previousButtonFinder = previousButtonFinder;
        this.nextButtonFinder = nextButtonFinder;
        this.firstButtonFinder = firstButtonFinder;
        this.lastButtonFinder = lastButtonFinder;
        this.pageButtonsFinder = pageButtonsFinder;
        this.pageIndexFinder = pageIndexFinder;
    }

    /**
     * Gets finder for locating and finding the previous button
     *
     * @return finder for locating and finding the previous button
     */
    public Function<MuiPagination, MuiButton> getPreviousButtonFinder() {
        return previousButtonFinder;
    }

    /**
     * Gets the finder for locating and finding the next button
     *
     * @return the finder for locating and finding the next button
     */
    public Function<MuiPagination, MuiButton> getNextButtonFinder() {
        return nextButtonFinder;
    }

    /**
     * Gets the finder for locating and finding the first button
     *
     * @return the finder for locating and finding the first button
     */
    public Function<MuiPagination, MuiButton> getFirstButtonFinder() {
        return firstButtonFinder;
    }

    /**
     * Gets the finder for locating and finding the last button
     *
     * @return the finder for locating and finding the last button
     */
    public Function<MuiPagination, MuiButton> getLastButtonFinder() {
        return lastButtonFinder;
    }

    /**
     * Gets the finder for locating and finding the page buttons
     *
     * @return the finder for locating and finding the page buttons
     */
    public Function<MuiPagination, List<MuiButton>> getPageButtonsFinder() {
        return pageButtonsFinder;
    }

    /**
     * the finder for finding the index number from page button
     *
     * @return the finder for finding the index number from page button
     */
    public Function<MuiButton, Integer> getPageIndexFinder() {
        return pageIndexFinder;
    }

    /**
     * Creates a default instance with Mui locators.
     *
     * @return the created locators
     */
    public static MuiPaginationLocators createDefault() {
        return new MuiPaginationLocators(DEFAULT_PREVIOUS_BUTTON, DEFAULT_NEXT_BUTTON, DEFAULT_FIRST_BUTTON,
                DEFAULT_LAST_BUTTON, DEFAULT_PAGE_BUTTONS, DEFAULT_PAGE_INDEX);
    }
}
