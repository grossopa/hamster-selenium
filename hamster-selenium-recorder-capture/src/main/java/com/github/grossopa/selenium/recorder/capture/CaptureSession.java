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
package com.github.grossopa.selenium.recorder.capture;

import com.github.grossopa.selenium.recorder.capture.collector.EventCollector;
import com.github.grossopa.selenium.recorder.capture.event.SessionHeader;
import com.github.grossopa.selenium.recorder.capture.inject.AgentInjector;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.Locale;
import java.util.stream.Stream;

import static java.util.Objects.requireNonNull;

/**
 * One dynamic capture session. It launches a controlled Chrome or Edge instance with a temporary
 * profile, installs the capture agent through the Chrome DevTools Protocol, optionally opens the
 * start URL and writes every captured event to a JSONL file.
 *
 * <p>Example usage:
 * <pre>{@code
 * CaptureConfig config = CaptureConfig.builder()
 *         .startUrl("https://example.com")
 *         .outputFile(Path.of("target/recording.jsonl"))
 *         .build();
 * try (CaptureSession session = CaptureSession.start(config)) {
 *     session.getDriver().findElement(By.id("save")).click();
 * }
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.19
 */
public final class CaptureSession implements AutoCloseable {

    private static final int FLUSH_GRACE_MILLIS = 700;
    private static final int TOKEN_BYTES = 16;

    private final WebDriver driver;
    private final EventCollector collector;
    private final Path profileDirectory;

    private CaptureSession(WebDriver driver, EventCollector collector, Path profileDirectory) {
        this.driver = driver;
        this.collector = collector;
        this.profileDirectory = profileDirectory;
    }

    /**
     * Starts the capture session.
     *
     * @param config the capture configuration
     * @return the running session
     * @throws IOException when the output file or the loopback collector cannot be created
     */
    public static CaptureSession start(CaptureConfig config) throws IOException {
        requireNonNull(config, "config is required");
        String token = newToken();
        EventCollector collector = EventCollector.start(config.getOutputFile(), token);
        Path profileDirectory = Files.createTempDirectory("hamster-recorder-profile-");
        WebDriver driver = null;
        try {
            driver = createDriver(config, profileDirectory);
            String userAgent = String.valueOf(
                    ((JavascriptExecutor) driver).executeScript("return navigator.userAgent;"));
            collector.writeHeader(new SessionHeader(
                    config.getBrowser().name().toLowerCase(Locale.ROOT), config.isHeadless(), userAgent,
                    config.getStartUrl()));
            AgentInjector.bypassContentSecurityPolicy(driver);
            AgentInjector.inject(driver, AgentInjector.loadScript(collector.getEndpoint(), token));
            if (config.getStartUrl() != null) {
                driver.get(config.getStartUrl());
            }
            return new CaptureSession(driver, collector, profileDirectory);
        } catch (IOException | RuntimeException e) {
            if (driver != null) {
                try {
                    driver.quit();
                } catch (RuntimeException ignored) {
                    // the original failure is more relevant
                }
            }
            collector.close();
            deleteQuietly(profileDirectory);
            throw e;
        }
    }

    /**
     * Returns the controlled browser driver.
     *
     * @return the web driver
     */
    public WebDriver getDriver() {
        return driver;
    }

    /**
     * Returns the JSONL capture log file.
     *
     * @return the output file
     */
    public Path getOutputFile() {
        return collector.getOutputFile();
    }

    /**
     * Opens the given URL in the controlled browser.
     *
     * @param url the URL to open
     */
    public void navigate(String url) {
        driver.get(requireNonNull(url, "url is required"));
    }

    @Override
    public void close() {
        try {
            Thread.sleep(FLUSH_GRACE_MILLIS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        try {
            driver.quit();
        } catch (RuntimeException ignored) {
            // shutting down best effort
        }
        collector.close();
        deleteQuietly(profileDirectory);
    }

    private static WebDriver createDriver(CaptureConfig config, Path profileDirectory) {
        if (config.getBrowser() == BrowserType.EDGE) {
            EdgeOptions options = new EdgeOptions();
            applyCommonOptions(options, config, profileDirectory);
            return new EdgeDriver(options);
        }
        ChromeOptions options = new ChromeOptions();
        applyCommonOptions(options, config, profileDirectory);
        return new ChromeDriver(options);
    }

    private static void applyCommonOptions(ChromiumOptions<?> options, CaptureConfig config,
            Path profileDirectory) {
        options.addArguments("--user-data-dir=" + profileDirectory);
        // Chrome 142+ denies public HTTPS pages access to the loopback collector (Local Network Access).
        options.addArguments("--no-first-run", "--no-default-browser-check",
                "--disable-search-engine-choice-screen", "--window-size=1280,900",
                "--disable-features=LocalNetworkAccessChecks");
        if (config.isHeadless()) {
            options.addArguments("--headless=new");
        }
    }

    private static String newToken() {
        byte[] bytes = new byte[TOKEN_BYTES];
        new SecureRandom().nextBytes(bytes);
        return HexFormat.of().formatHex(bytes);
    }

    private static void deleteQuietly(Path directory) {
        if (directory == null) {
            return;
        }
        try (Stream<Path> paths = Files.walk(directory)) {
            paths.sorted(Comparator.reverseOrder()).forEach(path -> {
                try {
                    Files.deleteIfExists(path);
                } catch (IOException ignored) {
                    // leftover temp files are harmless
                }
            });
        } catch (IOException ignored) {
            // leftover temp files are harmless
        }
    }
}
