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
package com.github.grossopa.playwright.examples.helper;

import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.DefaultComponentDriver;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * The parent class of managing the driver.
 *
 * <p>Automatically configures China mirror (npmmirror.com) for Playwright browser downloads
 * when {@code PLAYWRIGHT_DOWNLOAD_HOST} environment variable is not set. If running from IDE
 * without mirror configuration, the process will be re-launched with mirror environment variables.</p>
 *
 * <p><b>Manual browser installation from China mirror:</b></p>
 * <pre>
 * mvn generate-resources -pl hamster-playwright-examples -Pinstall-browsers-cn
 * </pre>
 *
 * @author Jack Yin
 * @since 1.12
 */
@SuppressWarnings("all")
public abstract class AbstractBrowserSupport {

    /**
     * China mirror URL for Playwright browser downloads (npmmirror.com).
     * Used by the {@code install-browsers-cn} Maven profile.
     */
    public static final String PLAYWRIGHT_MIRROR_CN = "https://npmmirror.com/mirrors/playwright/";

    /**
     * Local browser cache directory relative to project root.
     * Set via {@code PLAYWRIGHT_BROWSERS_PATH} environment variable.
     */
    public static final String BROWSERS_PATH = ".cache/playwright";

    protected static ComponentDriver driver;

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

    public void setUpDriver() {
        if (driver == null) {
            ensureMirrorConfigured();
            Playwright playwright = Playwright.create();
            BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(false);
            // Configure proxy from environment variables if available
            String proxyServer = firstNonBlank(
                    System.getenv("HTTPS_PROXY"), System.getenv("HTTP_PROXY"),
                    System.getenv("https_proxy"), System.getenv("http_proxy"));
            if (proxyServer != null) {
                System.out.println("[INFO] Using proxy: " + proxyServer);
                options.setProxy(new com.microsoft.playwright.options.Proxy(proxyServer));
            }
            Browser browser = playwright.chromium().launch(options);
            driver = new DefaultComponentDriver(playwright, browser);
        }
    }

    private static String firstNonBlank(String... values) {
        for (String v : values) {
            if (v != null && !v.isBlank()) {
                return v;
            }
        }
        return null;
    }

    /**
     * Ensures the Playwright China mirror is configured. If {@code PLAYWRIGHT_DOWNLOAD_HOST}
     * is not set in the current environment, re-launches this JVM as a child process with
     * the mirror environment variables injected.
     */
    static void ensureMirrorConfigured() {
        Map<String, String> env = System.getenv();
        if (env.containsKey("PLAYWRIGHT_DOWNLOAD_HOST")) {
            return;
        }

        System.out.println("[INFO] PLAYWRIGHT_DOWNLOAD_HOST not set, re-launching with China mirror: "
                + PLAYWRIGHT_MIRROR_CN);

        try {
            String javaHome = System.getProperty("java.home");
            String javaBin = javaHome + File.separator + "bin" + File.separator + "java";
            String classpath = System.getProperty("java.class.path");

            // Find the main class from the call stack
            String mainClass = null;
            for (StackTraceElement ele : Thread.currentThread().getStackTrace()) {
                if ("main".equals(ele.getMethodName())) {
                    mainClass = ele.getClassName();
                    break;
                }
            }
            if (mainClass == null) {
                System.err.println("[WARN] Cannot determine main class, skipping mirror configuration.");
                return;
            }

            // Resolve absolute browsers path based on user.dir
            String userDir = System.getProperty("user.dir");
            String browsersPath = new File(userDir, BROWSERS_PATH).getAbsolutePath();

            ProcessBuilder builder = new ProcessBuilder(javaBin,
                    "-Dplaywright.mirror.configured=true",
                    "-cp", classpath,
                    mainClass);
            builder.environment().put("PLAYWRIGHT_DOWNLOAD_HOST", PLAYWRIGHT_MIRROR_CN);
            builder.environment().put("PLAYWRIGHT_BROWSERS_PATH", browsersPath);
            builder.inheritIO();

            Process process = builder.start();
            int exitCode = process.waitFor();
            System.exit(exitCode);
        } catch (Exception e) {
            System.err.println("[WARN] Failed to re-launch with mirror, continuing with default: " + e.getMessage());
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
     * Prints the overall test result summary and closes the driver.
     *
     * <p>This method replaces the former {@code tearDownDriver} to reflect its expanded
     * responsibility: reporting aggregated test results before shutting down the browser.</p>
     */
    public void tearDownAndReport() {
        printSummary();
        if (driver != null) {
            driver.playwright().close();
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
            throw e;
        }
    }

    /**
     * Prints a summary table of all recorded test results.
     *
     * <p>Uses {@link System#out} directly to preserve table formatting and alignment,
     * since {@link java.util.logging.Logger} would prepend a timestamp/class prefix to every line.</p>
     */
    private void printSummary() {
        if (testResults.isEmpty()) {
            System.out.println("[INFO] No test results to report.");
            return;
        }

        long totalElapsed = 0;
        int passed = 0;
        int failed = 0;

        // Find the longest test name for dynamic alignment
        int maxNameLen = testResults.stream()
                .mapToInt(r -> r.name.length())
                .max()
                .orElse(20);
        int nameWidth = Math.max(maxNameLen, 20);

        // Build format templates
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

    public static void main(String[] args) {

    }
}
