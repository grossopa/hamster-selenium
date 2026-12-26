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
package com.github.grossopa.selenium.examples.recorder;

import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.recorder.config.ComponentFramework;
import com.github.grossopa.selenium.recorder.config.RecorderConfig;
import com.github.grossopa.selenium.recorder.model.ScannedElement;
import com.github.grossopa.selenium.recorder.session.RecorderSession;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Path;
import java.util.List;

/**
 * The example of recording a local React MUI v5 test application using ChromeDriver directly. It opens the test app
 * running at {@code http://localhost:5173}, scans multiple pages, selects elements by id and generates page objects
 * into {@code target/recorder-generated}.
 *
 * <p>Requires the React MUI test app running at {@code http://localhost:5173} (start via {@code npm run dev} in the
 * {@code hamster-recorder-test-app} directory). Run this class as a normal Java application.</p>
 *
 * @author Jack Yin
 * @since 1.16
 * @see RecorderSession
 */
public class RecorderReactMuiSimpleShowCase {

    private static final String BASE_URL = "http://localhost:5173";

    /**
     * Runs the example.
     *
     * @param args the command line arguments, not used
     */
    public static void main(String[] args) {
        RecorderConfig config = RecorderConfig.builder()
                .framework(ComponentFramework.of("mui"))
                .muiVersion(MuiVersion.V5)
                .keyAttribute("data-testid")
                .extraSelector("table")
                .outputDir(Path.of("hamster-selenium-examples", "target", "recorder-generated"))
                .basePackage("com.example.pageobjects")
                .build();

        // Use ChromeDriver directly with Selenium Manager
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        WebDriver driver = new ChromeDriver(options);

        try (RecorderSession session = new RecorderSession(driver, config)) {

            // ===== Page 1: Inputs =====
            System.out.println("\n===== Recording Inputs Page =====");
            session.getDriver().get(BASE_URL + "/inputs");
            List<ScannedElement> inputs = session.scan();
            RecorderExampleSupport.printScannedElements(inputs);

            selectById(session, inputs, "btn-contained", "containedButton");
            selectById(session, inputs, "btn-outlined", "outlinedButton");
            selectById(session, inputs, "btn-text", "textButton");
            selectById(session, inputs, "btn-disabled", "disabledButton");
            selectById(session, inputs, "btn-with-icon", "sendButton");
            selectById(session, inputs, "fab-primary", "addFab");
            selectById(session, inputs, "fab-extended", "extendedFab");
            selectById(session, inputs, "tf-standard", "standardTextField");
            selectById(session, inputs, "tf-outlined", "outlinedTextField");
            selectById(session, inputs, "tf-filled", "filledTextField");
            selectById(session, inputs, "tf-password", "passwordField");
            selectById(session, inputs, "tf-multiline", "multilineTextField");
            selectById(session, inputs, "tf-error", "errorTextField");
            selectById(session, inputs, "select-framework", "frameworkSelect");
            selectById(session, inputs, "select-size", "sizeSelect");
            selectById(session, inputs, "checkbox-basic", "basicCheckbox");
            selectById(session, inputs, "checkbox-disabled", "disabledCheckbox");
            selectById(session, inputs, "switch-basic", "basicSwitch");
            selectById(session, inputs, "switch-disabled", "disabledSwitch");
            selectById(session, inputs, "slider-basic", "basicSlider");
            selectById(session, inputs, "rating-basic", "basicRating");
            selectById(session, inputs, "rating-readonly", "readonlyRating");

            // ===== Page 2: Data Display =====
            System.out.println("\n===== Recording Data Display Page =====");
            session.getDriver().get(BASE_URL + "/data-display");
            List<ScannedElement> dataDisplay = session.scan();
            RecorderExampleSupport.printScannedElements(dataDisplay);

            selectById(session, dataDisplay, "avatar-image", "imageAvatar");
            selectById(session, dataDisplay, "avatar-letter", "letterAvatar");
            selectById(session, dataDisplay, "avatar-icon", "iconAvatar");
            selectById(session, dataDisplay, "badge-cart", "cartBadge");
            selectById(session, dataDisplay, "badge-dot", "dotBadge");
            selectById(session, dataDisplay, "chip-basic", "basicChip");
            selectById(session, dataDisplay, "chip-color", "primaryChip");
            selectById(session, dataDisplay, "chip-clickable", "clickableChip");
            selectById(session, dataDisplay, "chip-deletable", "deletableChip");
            selectById(session, dataDisplay, "chip-success", "successChip");
            selectById(session, dataDisplay, "chip-error", "errorChip");
            selectById(session, dataDisplay, "list-contacts", "contactsList");
            selectById(session, dataDisplay, "divider-basic", "basicDivider");
            selectById(session, dataDisplay, "users-table", "usersTable");

            // ===== Page 3: Feedback =====
            System.out.println("\n===== Recording Feedback Page =====");
            session.getDriver().get(BASE_URL + "/feedback");
            List<ScannedElement> feedback = session.scan();
            RecorderExampleSupport.printScannedElements(feedback);

            selectById(session, feedback, "btn-open-dialog", "openDialogButton");
            selectById(session, feedback, "dialog-cancel", "dialogCancelButton");
            selectById(session, feedback, "dialog-confirm", "dialogConfirmButton");
            selectById(session, feedback, "btn-open-snackbar", "openSnackbarButton");
            selectById(session, feedback, "alert-success", "successAlert");
            selectById(session, feedback, "alert-info", "infoAlert");
            selectById(session, feedback, "alert-warning", "warningAlert");
            selectById(session, feedback, "alert-error", "errorAlert");
            selectById(session, feedback, "btn-open-backdrop", "openBackdropButton");
            selectById(session, feedback, "circular-default", "defaultCircularProgress");
            selectById(session, feedback, "circular-25", "determinateCircularProgress");
            selectById(session, feedback, "linear-default", "defaultLinearProgress");
            selectById(session, feedback, "linear-50", "determinateLinearProgress");

            // ===== Page 4: Navigation =====
            System.out.println("\n===== Recording Navigation Page =====");
            session.getDriver().get(BASE_URL + "/navigation");
            List<ScannedElement> navigation = session.scan();
            RecorderExampleSupport.printScannedElements(navigation);

            selectById(session, navigation, "basic-tabs", "basicTabs");
            selectById(session, navigation, "tab-overview", "overviewTab");
            selectById(session, navigation, "tab-details", "detailsTab");
            selectById(session, navigation, "tab-settings", "settingsTab");
            selectById(session, navigation, "accordion-personal", "personalAccordion");
            selectById(session, navigation, "accordion-account", "accountAccordion");
            selectById(session, navigation, "accordion-disabled", "disabledAccordion");
            selectById(session, navigation, "btn-open-menu", "openMenuButton");
            selectById(session, navigation, "breadcrumbs-nav", "breadcrumbsNav");
            selectById(session, navigation, "bottom-nav", "bottomNavigation");
            selectById(session, navigation, "test-stepper", "testStepper");
            selectById(session, navigation, "stepper-next", "stepperNextButton");
            selectById(session, navigation, "stepper-back", "stepperBackButton");

            // ===== Page 5: Surfaces =====
            System.out.println("\n===== Recording Surfaces Page =====");
            session.getDriver().get(BASE_URL + "/surfaces");
            List<ScannedElement> surfaces = session.scan();
            RecorderExampleSupport.printScannedElements(surfaces);

            selectById(session, surfaces, "card-basic", "basicCard");
            selectById(session, surfaces, "card-with-media", "mediaCard");
            selectById(session, surfaces, "card-outlined", "outlinedCard");
            selectById(session, surfaces, "card-btn-like", "likeButton");
            selectById(session, surfaces, "card-btn-share", "shareButton");
            selectById(session, surfaces, "toolbar-basic", "basicToolbar");

            // ===== Page 6: Locator Strategies =====
            System.out.println("\n===== Recording Locator Strategies Page =====");
            session.getDriver().get(BASE_URL + "/locator-strategies");
            List<ScannedElement> locators = session.scan();
            RecorderExampleSupport.printScannedElements(locators);

            selectById(session, locators, "unique-submit-btn", "submitBtn");
            selectById(session, locators, "unique-cancel-btn", "cancelBtn");
            selectById(session, locators, "unique-username", "usernameField");
            selectById(session, locators, "unique-email", "emailField");
            selectByTestId(session, locators, "action-save", "saveAction");
            selectByTestId(session, locators, "action-delete", "deleteAction");
            selectByTestId(session, locators, "search-input", "searchInput");
            selectByTestId(session, locators, "status-label", "statusLabel");
            selectById(session, locators, "mixed-1", "primaryActionBtn");
            selectById(session, locators, "mixed-2", "searchQueryField");
            selectById(session, locators, "mixed-3", "termsCheckbox");

            // ===== Page 7: HTML Elements =====
            System.out.println("\n===== Recording HTML Elements Page =====");
            session.getDriver().get(BASE_URL + "/html-elements");
            List<ScannedElement> html = session.scan();
            RecorderExampleSupport.printScannedElements(html);

            selectById(session, html, "html-input-name", "nameInput");
            selectById(session, html, "html-input-email", "emailInput");
            selectById(session, html, "html-input-password", "passwordInput");
            selectById(session, html, "html-textarea", "bioTextarea");
            selectById(session, html, "html-checkbox-terms", "termsCheckbox");
            selectById(session, html, "html-submit-btn", "submitBtn");
            selectById(session, html, "html-reset-btn", "resetBtn");
            selectById(session, html, "html-select-country", "countrySelect");
            selectById(session, html, "html-select-multi", "skillsSelect");
            selectById(session, html, "html-table-products", "productsTable");
            selectById(session, html, "html-link-home", "homeLink");
            selectById(session, html, "html-link-external", "externalLink");

            // ===== Page 8: Dynamic Route =====
            System.out.println("\n===== Recording Dynamic Route Page =====");
            session.getDriver().get(BASE_URL + "/users/1");
            List<ScannedElement> dynamic = session.scan();
            RecorderExampleSupport.printScannedElements(dynamic);

            selectById(session, dynamic, "entity-type-chip", "entityTypeChip");
            selectById(session, dynamic, "entity-id-chip", "entityIdChip");
            selectById(session, dynamic, "btn-save-entity", "saveEntityBtn");
            selectById(session, dynamic, "btn-delete-entity", "deleteEntityBtn");

            // ===== Generate all page objects =====
            System.out.println("\n===== Generating Page Objects =====");
            List<Path> files = session.generate();
            RecorderExampleSupport.printGeneratedFiles(files);

            // ===== Print page summary =====
            System.out.println("\n===== Page Summary =====");
            session.getPages().forEach(page ->
                    System.out.printf("  Page: %s (%d elements)%n", page.getName(), page.getElements().size()));
        }
    }

    private static void selectById(RecorderSession session, List<ScannedElement> elements, String id,
            String fieldName) {
        elements.stream().filter(element -> id.equals(element.getAttributes().get("id"))).findFirst().ifPresentOrElse(
                element -> session.select(element.getIndex(), fieldName),
                () -> System.out.println("  [SKIP] Element with id '" + id + "' not found"));
    }

    private static void selectByTestId(RecorderSession session, List<ScannedElement> elements, String testId,
            String fieldName) {
        elements.stream()
                .filter(element -> testId.equals(element.getAttributes().get("data-testid")))
                .findFirst().ifPresentOrElse(
                        element -> session.select(element.getIndex(), fieldName),
                        () -> System.out.println("  [SKIP] Element with data-testid '" + testId + "' not found"));
    }
}
