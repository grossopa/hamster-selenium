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
package com.github.grossopa.selenium.examples.helper;

import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.DefaultComponentWebDriver;
import com.github.grossopa.selenium.core.driver.*;
import com.github.grossopa.selenium.core.intercepting.InterceptingWebDriver;
import com.github.grossopa.utils.intercepting.LoggingHandler;
import org.openqa.selenium.By;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;


/**
 * The parent class of managing the driver
 *
 * @author Jack Yin
 * @since 1.0
 */
public abstract class AbstractBrowserSupport {

    public static final String EXECUTABLE_PATH = "D://software/drivers/chromedriver-84.exe";

    protected static ComponentWebDriver driver;

    /** Whether any test method has failed so far. */
    protected boolean anyFailure = false;

    private final List<TestResult> testResults = new ArrayList<>();

    /**
     * Internal record for tracking individual test results.
     */
    private static class TestResult {
        final String name;
        final boolean passed;
        final long elapsedMs;
        final String errorMessage;

        TestResult(String name, boolean passed, long elapsedMs, String errorMessage) {
            this.name = name;
            this.passed = passed;
            this.elapsedMs = elapsedMs;
            this.errorMessage = errorMessage;
        }
    }

    public void setUpDriver(WebDriverType type) {
        if (driver == null) {
            DriverConfig config = new DriverConfig();
            config.setDriverExecutablePath(EXECUTABLE_PATH);
            config.setDriverVersion("85");
            config.setType(type);

            Capabilities options = config.getType().apply(new CreateOptionsAction(), null);
            WebDriver temp = config.getType().apply(new CreateWebDriverFromRunningServiceAction(),
                    new RunningServiceParams(options, "http://localhost:38383"));
            driver = new DefaultComponentWebDriver(new InterceptingWebDriver(temp, new LoggingHandler(0L)));
        }
    }

    /**
     * Navigates to an examples page of the Angular Material documentation site and
     * waits until the page is rendered.
     *
     * @param url the examples page url
     */
    protected void navigateToExamples(String url) {
        driver.navigate().to(url);
        waitForExamplesPageRendered();
    }

    /**
     * Navigates to an examples page and waits until the given example element tag is present.
     *
     * @param url              the examples page url
     * @param exampleTagName   the custom element tag name to wait for (e.g. {@code "button-overview-example"})
     */
    protected void navigateToExamples(String url, String exampleTagName) {
        driver.navigate().to(url);
        waitForExamplesPageRendered();
        // the doc site renders the navbar first; poll until the specific example element appears
        for (int i = 0; i < 80 && driver.findElements(By.tagName(exampleTagName)).isEmpty(); i++) {
            driver.threadSleep(250L);
        }
    }

    /**
     * Waits until any Material component is rendered on the current page. The doc site
     * occasionally fails to bootstrap; in that case the page is refreshed once and polled again.
     */
    protected void waitForExamplesPageRendered() {
        for (int attempt = 0; attempt < 2; attempt++) {
            for (int i = 0; i < 60; i++) {
                if (!driver.findElements(By.cssSelector("[class*=mat-]")).isEmpty()) {
                    return;
                }
                driver.threadSleep(250L);
            }
            driver.navigate().refresh();
        }
    }

    /**
     * Runs a single test method with start/end logging and elapsed time measurement.
     * Results are recorded for the final summary report.
     *
     * @param testName    the display name of the test
     * @param testMethod  the test logic to execute
     */
    protected void runTest(String testName, Runnable testMethod) {
        System.out.println(">>> START: " + testName);
        long startTime = System.currentTimeMillis();
        try {
            testMethod.run();
            long elapsed = System.currentTimeMillis() - startTime;
            System.out.println("<<< END:   " + testName + " [PASSED] (" + elapsed + "ms)");
            testResults.add(new TestResult(testName, true, elapsed, null));
        } catch (Throwable e) {
            long elapsed = System.currentTimeMillis() - startTime;
            System.err.println("<<< END:   " + testName + " [FAILED] (" + elapsed + "ms) - " + e.getMessage());
            testResults.add(new TestResult(testName, false, elapsed, e.getMessage()));
            throw e;
        }
    }

    /**
     * Runs an entire test class block with start/end logging.
     *
     * @param className  the display name of the test class
     * @param testBlock  the block containing all test invocations
     */
    protected void runTestClass(String className, Runnable testBlock) {
        System.out.println("========================================");
        System.out.println("  Test Class: " + className);
        System.out.println("========================================");
        long startTime = System.currentTimeMillis();
        try {
            testBlock.run();
            long elapsed = System.currentTimeMillis() - startTime;
            System.out.println("========================================");
            System.out.println("  " + className + " COMPLETED (" + elapsed + "ms)");
            System.out.println("========================================");
        } catch (Exception e) {
            long elapsed = System.currentTimeMillis() - startTime;
            System.err.println("========================================");
            System.err.println("  " + className + " FAILED (" + elapsed + "ms)");
            System.err.println("========================================");
        }
    }

    /**
     * Runs a single test, catching any throwable so that subsequent tests still execute.
     * Sets {@link #anyFailure} to {@code true} on failure.
     *
     * @param name       the display name of the test
     * @param test       the test logic to execute
     */
    protected void run(String name, Runnable test) {
        try {
            runTest(name, test);
        } catch (Throwable ex) {
            anyFailure = true;
            ex.printStackTrace(System.err);
        }
    }

    /**
     * Conditionally runs a single test when the given filter matches (or is {@code null}).
     *
     * @param filter     the active filter, or {@code null} to run everything
     * @param name       the display name of the test
     * @param test       the test logic to execute
     */
    protected void runIf(String filter, String name, Runnable test) {
        if (filter == null || filter.equals(name)) {
            run(name, test);
        }
    }

    /**
     * Returns whether any test method has failed so far.
     *
     * @return {@code true} if at least one test has failed
     */
    protected boolean hasFailures() {
        return anyFailure;
    }

    /**
     * Prints the overall test result summary and quits the driver.
     */
    public void tearDownAndReport() {
        printSummary();
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    /**
     * Prints a summary table of all recorded test results.
     */
    private void printSummary() {
        if (testResults.isEmpty()) {
            System.out.println("[INFO] No test results to report.");
            return;
        }

        long totalElapsed = 0;
        int passed = 0;
        int failed = 0;

        int maxNameLen = testResults.stream().mapToInt(r -> r.name.length()).max().orElse(20);
        int nameWidth = Math.max(maxNameLen, 20);

        String rowFmt   = "  %-" + nameWidth + "s  [%-6s]  (%dms)";
        String totalFmt = "  Total: %d  |  Passed: %d  |  Failed: %d  |  Time: %dms";

        int innerWidth = nameWidth + 30;
        String border   = "  " + "=".repeat(innerWidth);

        System.out.println();
        System.out.println(border);
        System.out.println("  TEST SUMMARY REPORT");
        System.out.println(border);

        for (TestResult result : testResults) {
            totalElapsed += result.elapsedMs;
            String status = result.passed ? "PASSED" : "FAILED";
            if (result.passed) {
                passed++;
            } else {
                failed++;
            }

            String line = String.format(rowFmt, result.name, status, result.elapsedMs);
            if (result.passed) {
                System.out.println(line);
            } else {
                System.out.println(line + "  !! " + result.errorMessage);
            }
        }

        System.out.println(border);
        System.out.println(String.format(totalFmt, testResults.size(), passed, failed, totalElapsed));
        System.out.println(border);

        // Print failed tests section
        List<TestResult> failedResults = testResults.stream().filter(r -> !r.passed).toList();
        if (!failedResults.isEmpty()) {
            System.out.println();
            System.out.println(border);
            System.out.println("  FAILED TESTS (" + failedResults.size() + ")");
            System.out.println(border);
            for (TestResult result : failedResults) {
                System.out.println("  - " + result.name + " (" + result.elapsedMs + "ms)");
                System.out.println("    " + result.errorMessage);
            }
            System.out.println(border);
        }
    }
}
