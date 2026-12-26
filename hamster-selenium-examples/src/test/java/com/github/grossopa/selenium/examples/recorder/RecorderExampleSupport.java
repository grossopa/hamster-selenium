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

import com.github.grossopa.selenium.core.driver.CreateOptionsAction;
import com.github.grossopa.selenium.core.driver.CreateWebDriverFromRunningServiceAction;
import com.github.grossopa.selenium.core.driver.DriverConfig;
import com.github.grossopa.selenium.core.driver.RunningServiceParams;
import com.github.grossopa.selenium.recorder.model.ScannedElement;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import static com.github.grossopa.selenium.core.driver.WebDriverType.EDGE;

/**
 * The shared support of the recorder examples providing the driver creation, the embedded sample pages and the
 * console output helpers.
 *
 * @author Jack Yin
 * @since 1.15
 */
public final class RecorderExampleSupport {

    private static final String LOGIN_PAGE = """
            <!DOCTYPE html>
            <html lang="en">
            <head><meta charset="UTF-8"><title>User Login</title></head>
            <body>
            <h1>System Login</h1>
            <form id="login-form" action="dashboard.html">
              <input id="username" name="username" type="text"/>
              <input name="password" type="password"/>
              <select id="country" name="country">
                <option value="cn">China</option>
                <option value="de">Germany</option>
              </select>
              <button id="login-button" type="submit">Login</button>
              <button data-testid="reset-button" type="reset">Reset</button>
            </form>
            <a id="help-link" href="dashboard.html">Go to dashboard</a>
            </body>
            </html>
            """;

    private static final String DASHBOARD_PAGE = """
            <!DOCTYPE html>
            <html lang="en">
            <head><meta charset="UTF-8"><title>Dashboard</title></head>
            <body>
            <h1>Dashboard</h1>
            <input id="search-box" name="search" type="text" placeholder="Search"/>
            <button id="refresh-button">Refresh</button>
            <table id="user-table">
              <thead><tr><th>Name</th><th>Age</th></tr></thead>
              <tbody>
              <tr><td>Jack</td><td>30</td></tr>
              <tr><td>Lisa</td><td>25</td></tr>
              </tbody>
            </table>
            <a href="login.html">Back to login</a>
            </body>
            </html>
            """;

    /**
     * private constructor
     */
    private RecorderExampleSupport() {
        throw new AssertionError();
    }

    /**
     * Creates a driver connected to the running Edge Driver Service on {@code http://localhost:38383}. The service
     * must be started externally via {@code StartDriverServiceEdge} before invoking this method.
     *
     * @return the created web driver
     */
    public static WebDriver createDriver() {
        DriverConfig config = new DriverConfig();
        config.setType(EDGE);
        Capabilities options = config.getType().apply(new CreateOptionsAction(), null);
        return config.getType().apply(new CreateWebDriverFromRunningServiceAction(),
                new RunningServiceParams(options, "http://localhost:38383"));
    }

    /**
     * Writes the embedded login and dashboard sample pages to {@code target/recorder-examples} and returns the file
     * url of the login page.
     *
     * @return the file url of the written login page
     */
    public static String writeSamplePages() {
        try {
            Path dir = Path.of("target", "recorder-examples");
            Files.createDirectories(dir);
            Files.writeString(dir.resolve("login.html"), LOGIN_PAGE);
            Files.writeString(dir.resolve("dashboard.html"), DASHBOARD_PAGE);
            return dir.resolve("login.html").toAbsolutePath().toUri().toString();
        } catch (IOException exception) {
            throw new UncheckedIOException("failed to write the sample pages", exception);
        }
    }

    /**
     * Prints the scanned elements with their indexes to the console.
     *
     * @param elements the scanned elements to print
     */
    public static void printScannedElements(List<ScannedElement> elements) {
        System.out.println("Scanned " + elements.size() + " elements:");
        for (ScannedElement element : elements) {
            String type = element.getDetectedComponent() != null ? element.getDetectedComponent().getTypeName()
                    : element.getTagName();
            String attributes = element.getAttributes().entrySet().stream()
                    .map(entry -> entry.getKey() + "=" + entry.getValue()).collect(Collectors.joining(", "));
            String locator = element.getBestLocator() != null ? element.getBestLocator().getDescription() : "-";
            System.out.printf(Locale.ROOT, "  [%2d] %-14s %-32s %s%n", element.getIndex(), type, attributes,
                    locator);
        }
    }

    /**
     * Prints the paths of the generated page objects to the console.
     *
     * @param files the generated page object files
     */
    public static void printGeneratedFiles(List<Path> files) {
        System.out.println("Generated " + files.size() + " page object(s):");
        files.forEach(file -> System.out.println("  " + file.toAbsolutePath()));
    }
}
