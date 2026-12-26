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
package com.github.grossopa.playwright.examples.mui;

import com.github.grossopa.playwright.component.mui.MuiComponents;
import com.github.grossopa.playwright.component.mui.v4.inputs.MuiButton;
import com.github.grossopa.playwright.core.WebComponent;
import com.github.grossopa.playwright.examples.helper.AbstractBrowserSupport;

import java.util.List;

/**
 * Performance tests for MUI components with Playwright
 * Measures component interaction speed and reliability
 *
 * @author Jack Yin
 * @since 1.12
 */
@SuppressWarnings("all")
public class MuiPerformanceTest extends AbstractBrowserSupport {

    private static final MuiComponents mui = MuiComponents.mui();

    /**
     * Measure button click performance
     */
    public void testButtonClickPerformance() {
        System.out.println("=== Button Click Performance Test ===");
        driver.navigate("https://mui.com/material-ui/react-button/", 600_000);
        
        List<WebComponent> buttons = driver.findComponents(".MuiButton-root");
        if (buttons.isEmpty()) {
            System.out.println("No buttons found - skipping test");
            return;
        }
        
        int iterations = 10;
        long totalTime = 0;
        
        System.out.println("Running " + iterations + " iterations...");
        
        for (int i = 0; i < iterations; i++) {
            long startTime = System.currentTimeMillis();
            
            // Find and interact with button
            List<WebComponent> currentButtons = driver.findComponents(".MuiButton-root");
            if (!currentButtons.isEmpty()) {
                mui.setContext(currentButtons.get(0), driver);
                MuiButton button = mui.toButton();
                String text = button.innerText();
                boolean enabled = button.isEnabled();
            }
            
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            totalTime += duration;
            
            System.out.println("  Iteration " + (i + 1) + ": " + duration + "ms");
        }
        
        double avgTime = (double) totalTime / iterations;
        System.out.println("\nResults:");
        System.out.println("  Total time: " + totalTime + "ms");
        System.out.println("  Average time: " + String.format("%.2f", avgTime) + "ms");
        System.out.println("  Performance: " + (avgTime < 100 ? "Excellent" : avgTime < 500 ? "Good" : "Needs optimization"));
    }

    /**
     * Measure form filling performance
     */
    public void testFormFillingPerformance() {
        System.out.println("\n=== Form Filling Performance Test ===");
        driver.navigate("https://mui.com/material-ui/react-text-field/", 600_000);
        
        List<WebComponent> fields = driver.findComponents(".MuiTextField-root");
        if (fields.isEmpty()) {
            System.out.println("No text fields found - skipping test");
            return;
        }
        
        int iterations = 3;
        long totalTime = 0;
        int fieldsFilled = 0;
        
        System.out.println("Filling up to 3 fields, " + iterations + " iterations...");
        
        for (int i = 0; i < iterations; i++) {
            long startTime = System.currentTimeMillis();
            
            // Fill multiple fields - target inner input/textarea elements
            List<WebComponent> currentFields = driver.findComponents(".MuiTextField-root");
            int filled = 0;
            for (int j = 0; j < Math.min(currentFields.size(), 3); j++) {
                try {
                    // Try input first, then textarea for multiline fields
                    WebComponent inputEl = currentFields.get(j).findComponent("input, textarea");
                    inputEl.fill("Test " + j);
                    filled++;
                } catch (Exception e) {
                    System.out.println("  Skipped field " + j + ": " + e.getMessage().split("\n")[0]);
                }
            }
            fieldsFilled = filled;
            
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            totalTime += duration;
            
            System.out.println("  Iteration " + (i + 1) + ": " + duration + "ms (" + filled + " fields filled)");
        }
        
        double avgTime = (double) totalTime / iterations;
        System.out.println("\nResults:");
        System.out.println("  Total time: " + totalTime + "ms");
        System.out.println("  Average time: " + String.format("%.2f", avgTime) + "ms");
        if (avgTime > 0 && fieldsFilled > 0) {
            System.out.println("  Fields per second: " + String.format("%.2f", ((double) fieldsFilled / avgTime) * 1000));
        }
    }

    /**
     * Measure component finding performance
     */
    public void testComponentFindingPerformance() {
        System.out.println("\n=== Component Finding Performance Test ===");
        driver.navigate("https://mui.com/material-ui/react-button/", 600_000);
        
        String[] selectors = {
            ".MuiButton-root",
            "button",
            "[class*='MuiButton']"
        };
        
        for (String selector : selectors) {
            int iterations = 10;
            long totalTime = 0;
            
            System.out.println("\nTesting selector: " + selector);
            
            for (int i = 0; i < iterations; i++) {
                long startTime = System.currentTimeMillis();
                
                List<WebComponent> components = driver.findComponents(selector);
                int count = components.size();
                
                long endTime = System.currentTimeMillis();
                long duration = endTime - startTime;
                totalTime += duration;
            }
            
            double avgTime = (double) totalTime / iterations;
            System.out.println("  Average: " + String.format("%.2f", avgTime) + "ms");
        }
    }

    /**
     * Measure page load and component readiness
     */
    public void testPageLoadPerformance() {
        System.out.println("\n=== Page Load Performance Test ===");
        
        String[] urls = {
            "https://mui.com/material-ui/react-button/",
            "https://mui.com/material-ui/react-text-field/",
            "https://mui.com/material-ui/react-select/"
        };
        
        for (String url : urls) {
            long startTime = System.currentTimeMillis();
            
            driver.navigate(url, 600_000);
            
            // Wait for components to be ready
            List<WebComponent> components = driver.findComponents(".MuiButton-root, .MuiTextField-root, .MuiSelect-root");
            
            long endTime = System.currentTimeMillis();
            long loadTime = endTime - startTime;
            
            System.out.println("  " + url);
            System.out.println("    Load time: " + loadTime + "ms");
            System.out.println("    Components found: " + components.size());
        }
    }

    /**
     * Stress test - rapid component interactions
     */
    public void testStressTest() {
        System.out.println("\n=== Stress Test - Rapid Interactions ===");
        driver.navigate("https://mui.com/material-ui/react-button/", 600_000);
        
        int totalInteractions = 50;
        long startTime = System.currentTimeMillis();
        
        System.out.println("Performing " + totalInteractions + " rapid interactions...");
        
        for (int i = 0; i < totalInteractions; i++) {
            List<WebComponent> buttons = driver.findComponents(".MuiButton-root");
            if (!buttons.isEmpty()) {
                mui.setContext(buttons.get(i % buttons.size()), driver);
                MuiButton button = mui.toButton();
                button.isEnabled(); // Quick check without clicking
            }
            
            if ((i + 1) % 10 == 0) {
                System.out.println("  Completed " + (i + 1) + " interactions");
            }
        }
        
        long endTime = System.currentTimeMillis();
        long totalTime = endTime - startTime;
        
        System.out.println("\nResults:");
        System.out.println("  Total interactions: " + totalInteractions);
        System.out.println("  Total time: " + totalTime + "ms");
        System.out.println("  Interactions per second: " + String.format("%.2f", (totalInteractions / (double) totalTime) * 1000));
    }

    /**
     * Compare different locator strategies
     */
    public void testLocatorStrategyComparison() {
        System.out.println("\n=== Locator Strategy Comparison ===");
        driver.navigate("https://mui.com/material-ui/react-button/", 600_000);
        
        // Strategy 1: CSS Class selector
        long start1 = System.currentTimeMillis();
        for (int i = 0; i < 20; i++) {
            driver.findComponents(".MuiButton-root");
        }
        long time1 = System.currentTimeMillis() - start1;
        
        // Strategy 2: Tag name selector
        long start2 = System.currentTimeMillis();
        for (int i = 0; i < 20; i++) {
            driver.findComponents("button");
        }
        long time2 = System.currentTimeMillis() - start2;
        
        // Strategy 3: Attribute selector
        long start3 = System.currentTimeMillis();
        for (int i = 0; i < 20; i++) {
            driver.findComponents("[class*='MuiButton']");
        }
        long time3 = System.currentTimeMillis() - start3;
        
        System.out.println("Results (20 iterations each):");
        System.out.println("  CSS Class (.MuiButton-root): " + time1 + "ms");
        System.out.println("  Tag Name (button): " + time2 + "ms");
        System.out.println("  Attribute ([class*='MuiButton']): " + time3 + "ms");
        System.out.println("\nFastest strategy: " + 
            (time1 <= time2 && time1 <= time3 ? "CSS Class" : 
             time2 <= time1 && time2 <= time3 ? "Tag Name" : "Attribute"));
    }

    /**
     * Main entry point. Starts the Playwright driver, runs all MUI performance tests and
     * prints a summary report.
     *
     * <p>Optional first argument or {@code MUI_PERFORMANCE_FILTER} environment variable to run
     * a single test by name.</p>
     *
     * @param args optional: first argument is the test name filter
     */
    public static void main(String[] args) {
        MuiPerformanceTest test = new MuiPerformanceTest();
        test.setUpDriver();

        String filter = args.length > 0 ? args[0] : System.getenv("MUI_PERFORMANCE_FILTER");

        try {
            test.runTestClass("MuiPerformanceTest", () -> {
                test.runIf(filter, "testButtonClickPerformance", test::testButtonClickPerformance);
                test.runIf(filter, "testFormFillingPerformance", test::testFormFillingPerformance);
                test.runIf(filter, "testComponentFindingPerformance", test::testComponentFindingPerformance);
                test.runIf(filter, "testPageLoadPerformance", test::testPageLoadPerformance);
                test.runIf(filter, "testStressTest", test::testStressTest);
                test.runIf(filter, "testLocatorStrategyComparison", test::testLocatorStrategyComparison);
            });
        } finally {
            test.tearDownAndReport();
        }

        if (test.hasFailures()) {
            System.exit(1);
        }
    }
}
