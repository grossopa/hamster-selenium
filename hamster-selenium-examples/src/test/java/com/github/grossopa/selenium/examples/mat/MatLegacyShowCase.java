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
package com.github.grossopa.selenium.examples.mat;

import static com.github.grossopa.selenium.core.driver.WebDriverType.EDGE;

/**
 * Runs all Angular Material v12 (legacy) component test cases and prints a summary report.
 *
 * <p>This is the legacy counterpart of the MDC-based {@link MatShowCase}. It reuses the
 * individual {@code MatLegacyXxxTestCases} classes, each of which inherits test logic from
 * the corresponding MDC test class but targets the v12 documentation site at
 * {@code https://v12.material.angular.dev/} with a legacy {@code MatConfig}.</p>
 *
 * <p>Usage:</p>
 * <pre>{@code
 * // run all legacy tests
 * MatLegacyShowCase.main(new String[]{});
 *
 * // run a single test by name
 * MatLegacyShowCase.main(new String[]{"testButtons"});
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.16
 * @see MatShowCase
 */
@SuppressWarnings("all")
public class MatLegacyShowCase extends MatTestSupport {

    /**
     * Main entry point. Starts the Edge driver, runs all legacy mat component tests and
     * prints a summary report.
     *
     * @param args optional: first argument is the test name filter
     */
    public static void main(String[] args) {
        MatLegacyShowCase runner = new MatLegacyShowCase();
        runner.setUpDriver(EDGE);

        String filter = args.length > 0 ? args[0] : System.getenv("MAT_FILTER");

        // --- Instantiate each legacy test case class ---
        MatLegacyAutocompleteTestCases autocomplete = new MatLegacyAutocompleteTestCases();
        MatLegacyBadgeTestCases badge = new MatLegacyBadgeTestCases();
        MatLegacyBottomSheetTestCases bottomSheet = new MatLegacyBottomSheetTestCases();
        MatLegacyButtonTestCases button = new MatLegacyButtonTestCases();
        MatLegacyButtonToggleTestCases buttonToggle = new MatLegacyButtonToggleTestCases();
        MatLegacyCheckboxTestCases checkbox = new MatLegacyCheckboxTestCases();
        MatLegacyChipListTestCases chipList = new MatLegacyChipListTestCases();
        MatLegacyDialogTestCases dialog = new MatLegacyDialogTestCases();
        MatLegacyExpansionPanelTestCases expansionPanel = new MatLegacyExpansionPanelTestCases();
        MatLegacyFormFieldTestCases formField = new MatLegacyFormFieldTestCases();
        MatLegacyGridTestCases grid = new MatLegacyGridTestCases();
        MatLegacyListTestCases list = new MatLegacyListTestCases();
        MatLegacyMenuItemTestCases menuItem = new MatLegacyMenuItemTestCases();
        MatLegacyProgressBarTestCases progressBar = new MatLegacyProgressBarTestCases();
        MatLegacySlideToggleTestCases slideToggle = new MatLegacySlideToggleTestCases();
        MatLegacySliderTestCases slider = new MatLegacySliderTestCases();
        MatLegacySnackbarTestCases snackbar = new MatLegacySnackbarTestCases();
        MatLegacyNewComponentsTestCases newComponents = new MatLegacyNewComponentsTestCases();

        try {
            // ---- Form Controls ----
            runner.runTestClass("MatLegacyButtonTestCases", () -> {
                runner.runIf(filter, "testButtons", button::testButtons);
            });

            runner.runTestClass("MatLegacyCheckboxTestCases", () -> {
                runner.runIf(filter, "testCheckbox", checkbox::testCheckbox);
            });

            runner.runTestClass("MatLegacySlideToggleTestCases", () -> {
                runner.runIf(filter, "testSliderConfiguration", slideToggle::testSliderConfiguration);
            });

            runner.runTestClass("MatLegacyButtonToggleTestCases", () -> {
                runner.runIf(filter, "testButtonToggleGroup", buttonToggle::testButtonToggleGroup);
            });

            runner.runTestClass("MatLegacySliderTestCases", () -> {
                runner.runIf(filter, "testConfigurableSlider", slider::testConfigurableSlider);
            });

            runner.runTestClass("MatLegacyAutocompleteTestCases", () -> {
                runner.runIf(filter, "testAutocomplete", autocomplete::testAutocomplete);
            });

            // ---- Data Display ----
            runner.runTestClass("MatLegacyBadgeTestCases", () -> {
                runner.runIf(filter, "testBadge", badge::testBadge);
            });

            runner.runTestClass("MatLegacyChipListTestCases", () -> {
                runner.runIf(filter, "testChipList", chipList::testChipList);
            });

            runner.runTestClass("MatLegacyGridTestCases", () -> {
                runner.runIf(filter, "testGrid", grid::testGrid);
            });

            runner.runTestClass("MatLegacyListTestCases", () -> {
                runner.runIf(filter, "testList", list::testList);
                runner.runIf(filter, "testListWithSelection", list::testListWithSelection);
                runner.runIf(filter, "testListWithSingleSelection", list::testListWithSingleSelection);
            });

            runner.runTestClass("MatLegacyProgressBarTestCases", () -> {
                runner.runIf(filter, "testBufferProgressBar", progressBar::testBufferProgressBar);
                runner.runIf(filter, "testConfigurableProgressBar", progressBar::testConfigurableProgressBar);
                runner.runIf(filter, "testIndeterminateProgressBar", progressBar::testIndeterminateProgressBar);
                runner.runIf(filter, "testQueryProgressBar", progressBar::testQueryProgressBar);
            });

            // ---- Layout ----
            runner.runTestClass("MatLegacyExpansionPanelTestCases", () -> {
                runner.runIf(filter, "testExpansionPanel", expansionPanel::testExpansionPanel);
            });

            runner.runTestClass("MatLegacyFormFieldTestCases", () -> {
                runner.runIf(filter, "navigate", formField::navigate);
                runner.runIf(filter, "testAppearance", formField::testAppearance);
                runner.runIf(filter, "testError", formField::testError);
                runner.runIf(filter, "testHints", formField::testHints);
                runner.runIf(filter, "testPrefixSuffix", formField::testPrefixSuffix);
            });

            // ---- Navigation ----
            runner.runTestClass("MatLegacyMenuItemTestCases", () -> {
                runner.runIf(filter, "testMenuWithIcons", menuItem::testMenuWithIcons);
                runner.runIf(filter, "testNestedMenu", menuItem::testNestedMenu);
                runner.runIf(filter, "testNestedMenuComplexActions", menuItem::testNestedMenuComplexActions);
                runner.runIf(filter, "testSelection", menuItem::testSelection);
            });

            // ---- Popups & Modals ----
            runner.runTestClass("MatLegacyDialogTestCases", () -> {
                runner.runIf(filter, "testDialog", dialog::testDialog);
            });

            runner.runTestClass("MatLegacySnackbarTestCases", () -> {
                runner.runIf(filter, "testSliderConfiguration", snackbar::testSliderConfiguration);
            });

            runner.runTestClass("MatLegacyBottomSheetTestCases", () -> {
                runner.runIf(filter, "testBottomSheet", bottomSheet::testBottomSheet);
            });

            // ---- New Components (since 1.16) ----
            runner.runTestClass("MatLegacyNewComponentsTestCases", () -> {
                runner.runIf(filter, "testInput", newComponents::testInput);
                runner.runIf(filter, "testSelect", newComponents::testSelect);
                runner.runIf(filter, "testRadioGroup", newComponents::testRadioGroup);
                runner.runIf(filter, "testCard", newComponents::testCard);
                runner.runIf(filter, "testTabs", newComponents::testTabs);
                runner.runIf(filter, "testStepper", newComponents::testStepper);
                runner.runIf(filter, "testTable", newComponents::testTable);
                runner.runIf(filter, "testPaginator", newComponents::testPaginator);
                runner.runIf(filter, "testSidenav", newComponents::testSidenav);
                runner.runIf(filter, "testTree", newComponents::testTree);
            });

        } finally {
            runner.tearDownAndReport();
        }

        if (runner.anyFailure) {
            System.exit(1);
        }
    }
}
