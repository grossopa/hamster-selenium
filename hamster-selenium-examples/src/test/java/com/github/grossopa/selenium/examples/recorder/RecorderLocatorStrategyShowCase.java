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
import com.github.grossopa.selenium.examples.StartDriverServiceEdge;
import com.github.grossopa.selenium.recorder.config.ComponentFramework;
import com.github.grossopa.selenium.recorder.config.RecorderConfig;
import com.github.grossopa.selenium.recorder.model.LocatorCandidate;
import com.github.grossopa.selenium.recorder.model.ScannedElement;
import com.github.grossopa.selenium.recorder.session.RecorderSession;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

/**
 * Tests the locator strategies on the local React MUI v5 test app, focusing on verifying the new
 * {@code IndexedSiblingLocatorCandidateStrategy} and the updated {@code TextLocatorCandidateStrategy} priority.
 *
 * <p>Requires the React MUI test app running at {@code http://localhost:5173} (start via {@code npm run dev} in the
 * {@code hamster-recorder-test-app} directory). Run this class as a normal Java application.</p>
 *
 * @author Jack Yin
 * @since 1.17
 */
public class RecorderLocatorStrategyShowCase {

    private static final String BASE_URL = "http://localhost:5173";

    /**
     * Runs the locator strategy verification.
     *
     * @param args the command line arguments, not used
     * @throws IOException if driver resolution fails
     */
    public static void main(String[] args) throws IOException {
        RecorderConfig config = RecorderConfig.builder()
                .framework(ComponentFramework.of("mui"))
                .muiVersion(MuiVersion.V5)
                .keyAttribute("data-testid")
                .outputDir(Path.of("hamster-selenium-examples", "target", "recorder-generated"))
                .basePackage("com.example.pageobjects")
                .build();

        String browserVersion = StartDriverServiceEdge.detectEdgeVersion();
        String driverPath = StartDriverServiceEdge.resolveDriver(browserVersion);
        System.setProperty("webdriver.edge.driver", driverPath);

        EdgeOptions options = new EdgeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        WebDriver driver = new EdgeDriver(options);

        try (RecorderSession session = new RecorderSession(driver, config)) {

            // ===== Locator Strategies Page =====
            System.out.println("===== Locator Strategies Page =====");
            session.getDriver().get(BASE_URL + "/locator-strategies");
            List<ScannedElement> elements = session.scan();

            System.out.println("\n--- All scanned elements with locator candidates ---");
            for (ScannedElement element : elements) {
                String type = element.getDetectedComponent() != null
                        ? element.getDetectedComponent().getTypeName()
                        : element.getTagName();
                System.out.printf(Locale.ROOT, "%n  [%2d] %-14s text=\"%s\" attrs=%s%n",
                        element.getIndex(), type, element.getText(), element.getAttributes());
                for (LocatorCandidate candidate : element.getLocatorCandidates()) {
                    String listMark = candidate.isList() ? " [LIST]" : "";
                    System.out.printf(Locale.ROOT, "       priority=%-3d %-10s %s%s%n",
                            candidate.getPriority(), candidate.getType(), candidate.getValue(), listMark);
                }
            }

            // ===== Section 4: Ancestor + Indexed Sibling =====
            // Buttons inside #user-profile-section: "Edit Profile", "View History"
            // These have no id/name/data-testid, but ancestor has id
            // Note: MUI buttons use CSS text-transform: uppercase, so innerText is uppercase
            System.out.println("\n\n--- Section 4: Ancestor + Indexed Sibling ---");
            selectAndPrint(session, elements, "EDIT PROFILE", "editProfileBtn");
            selectAndPrint(session, elements, "VIEW HISTORY", "viewHistoryBtn");

            // Buttons inside [data-testid="order-section"]: "Place Order", "View Cart"
            selectAndPrint(session, elements, "PLACE ORDER", "placeOrderBtn");
            selectAndPrint(session, elements, "VIEW CART", "viewCartBtn");

            // Buttons inside #settings-section: "Apply", "Reset"
            selectAndPrint(session, elements, "APPLY", "applyBtn");
            selectAndPrint(session, elements, "RESET", "resetBtn");

            // ===== Section 5: Sibling List + Indexed Sibling =====
            // Buttons inside #button-group-test: "Action A" ~ "Action D"
            System.out.println("\n--- Section 5: Sibling List + Indexed Sibling ---");
            selectAndPrint(session, elements, "ACTION A", "actionABtn");
            selectAndPrint(session, elements, "ACTION B", "actionBBtn");
            selectAndPrint(session, elements, "ACTION C", "actionCBtn");
            selectAndPrint(session, elements, "ACTION D", "actionDBtn");

            // ===== Section 6: Text-based =====
            // Buttons with unique text: "Confirm Changes", "Discard Draft", "Learn More"
            System.out.println("\n--- Section 6: Text-based ---");
            selectAndPrint(session, elements, "CONFIRM CHANGES", "confirmChangesBtn");
            selectAndPrint(session, elements, "DISCARD DRAFT", "discardDraftBtn");
            selectAndPrint(session, elements, "LEARN MORE", "learnMoreBtn");

            // ===== Section 7: Mixed Strategy =====
            System.out.println("\n--- Section 7: Mixed Strategy (id > name > text > custom-attr) ---");
            selectById(session, elements, "mixed-1", "primaryActionBtn");
            selectById(session, elements, "mixed-2", "searchQueryField");

            // ===== Section 8: Same Text Degradation =====
            // Multiple siblings with the same text "OK" and "Submit"
            // Text locator should be non-unique and degrade to ancestor/indexed-sibling
            // Uses plain HTML buttons (not MUI) as direct children of ancestor sections
            System.out.println("\n--- Section 8: Same Text Degradation ---");
            System.out.println("  (3 plain buttons with same text 'OK' under #same-text-section)");
            System.out.println("  (3 plain buttons with same text 'Submit' under #same-text-no-ancestor)");
            // Find all "OK" buttons and select them
            List<ScannedElement> okButtons = elements.stream()
                    .filter(e -> "OK".equals(e.getText())).toList();
            for (int i = 0; i < okButtons.size(); i++) {
                ScannedElement okBtn = okButtons.get(i);
                session.select(okBtn.getIndex(), "okBtn" + (i + 1));
                System.out.printf(Locale.ROOT, "  Selected [%2d] \"OK\" #%d as okBtn%d → best locator: %s%n",
                        okBtn.getIndex(), i + 1, i + 1,
                        okBtn.getBestLocator() != null ? okBtn.getBestLocator().getDescription() : "-");
            }
            List<ScannedElement> submitButtons = elements.stream()
                    .filter(e -> "Submit".equals(e.getText())).toList();
            for (int i = 0; i < submitButtons.size(); i++) {
                ScannedElement submitBtn = submitButtons.get(i);
                session.select(submitBtn.getIndex(), "submitBtn" + (i + 1));
                System.out.printf(Locale.ROOT, "  Selected [%2d] \"Submit\" #%d as submitBtn%d → best locator: %s%n",
                        submitBtn.getIndex(), i + 1, i + 1,
                        submitBtn.getBestLocator() != null ? submitBtn.getBestLocator().getDescription() : "-");
            }

            // ===== Generate page objects =====
            System.out.println("\n\n===== Generating Page Objects =====");
            List<Path> files = session.generate();
            RecorderExampleSupport.printGeneratedFiles(files);
        }
    }

    private static void selectAndPrint(RecorderSession session, List<ScannedElement> elements, String text,
            String fieldName) {
        elements.stream()
                .filter(e -> text.equals(e.getText()))
                .findFirst()
                .ifPresentOrElse(
                        e -> {
                            session.select(e.getIndex(), fieldName);
                            System.out.printf(Locale.ROOT, "  Selected [%2d] \"%s\" as %s → best locator: %s%n",
                                    e.getIndex(), text, fieldName,
                                    e.getBestLocator() != null ? e.getBestLocator().getDescription() : "-");
                        },
                        () -> System.out.println("  [SKIP] Element with text '" + text + "' not found"));
    }

    private static void selectById(RecorderSession session, List<ScannedElement> elements, String id,
            String fieldName) {
        elements.stream()
                .filter(e -> id.equals(e.getAttributes().get("id")))
                .findFirst()
                .ifPresentOrElse(
                        e -> {
                            session.select(e.getIndex(), fieldName);
                            System.out.printf(Locale.ROOT, "  Selected [%2d] id=\"%s\" as %s → best locator: %s%n",
                                    e.getIndex(), id, fieldName,
                                    e.getBestLocator() != null ? e.getBestLocator().getDescription() : "-");
                        },
                        () -> System.out.println("  [SKIP] Element with id '" + id + "' not found"));
    }
}
