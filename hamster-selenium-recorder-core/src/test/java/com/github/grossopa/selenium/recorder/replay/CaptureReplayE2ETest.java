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
package com.github.grossopa.selenium.recorder.replay;

import com.github.grossopa.selenium.recorder.capture.BrowserType;
import com.github.grossopa.selenium.recorder.capture.CaptureConfig;
import com.github.grossopa.selenium.recorder.capture.CaptureSession;
import com.github.grossopa.selenium.recorder.codegen.capture.CaptureEvent;
import com.github.grossopa.selenium.recorder.codegen.capture.CaptureLog;
import com.github.grossopa.selenium.recorder.codegen.capture.CaptureLogReader;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.api.io.TempDir;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Browser E2E test that records a dialog flow with the capture module and replays it in a fresh Chrome session. It
 * only runs when the environment variable {@code HAMSTER_RECORDER_BROWSER_TESTS} is set to {@code true} because it
 * requires a locally installed Chrome.
 *
 * @author Jack Yin
 * @since 1.19
 */
@EnabledIfEnvironmentVariable(named = "HAMSTER_RECORDER_BROWSER_TESTS", matches = "true")
class CaptureReplayE2ETest {

    private static final String FORM_PAGE = """
            <!doctype html>
            <html lang="en">
            <head><meta charset="utf-8"><title>Replay E2E</title></head>
            <body>
            <form action="/done" method="get">
              <label for="username">Username</label>
              <input id="username" name="username" type="text">
              <button id="open-dialog" type="button">Open</button>
              <div id="e2e-dialog" role="dialog" style="display: none" aria-label="E2E Dialog">
                <input id="note" type="text">
                <button id="dialog-ok" type="button">OK</button>
              </div>
              <button id="go" type="submit">Go</button>
            </form>
            <script>
              document.getElementById('open-dialog').addEventListener('click', function () {
                document.getElementById('e2e-dialog').style.display = 'block';
              });
              document.getElementById('dialog-ok').addEventListener('click', function () {
                document.getElementById('e2e-dialog').style.display = 'none';
              });
            </script>
            </body>
            </html>
            """;

    private static final String DONE_PAGE = """
            <!doctype html>
            <html lang="en">
            <head><meta charset="utf-8"><title>Done</title></head>
            <body>
            <div id="done"></div>
            <script>
              document.getElementById('done').textContent =
                  new URLSearchParams(window.location.search).get('username');
            </script>
            </body>
            </html>
            """;

    @TempDir
    Path tempDir;

    private HttpServer pageServer;
    private String startUrl;

    @BeforeEach
    void startPageServer() throws IOException {
        pageServer = HttpServer.create(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), 0), 0);
        pageServer.createContext("/", exchange -> {
            String body = "/done".equals(exchange.getRequestURI().getPath()) ? DONE_PAGE : FORM_PAGE;
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(200, bytes.length);
            exchange.getResponseBody().write(bytes);
            exchange.close();
        });
        pageServer.start();
        startUrl = "http://127.0.0.1:" + pageServer.getAddress().getPort() + "/";
    }

    @AfterEach
    void stopPageServer() {
        pageServer.stop(0);
    }

    @Test
    void recordsDialogFlowAndReplaysIt() throws Exception {
        Path output = tempDir.resolve("replay-e2e.jsonl");
        CaptureConfig capture = CaptureConfig.builder()
                .browser(BrowserType.CHROME)
                .headless(true)
                .startUrl(startUrl)
                .outputFile(output)
                .build();

        try (CaptureSession session = CaptureSession.start(capture)) {
            WebDriver driver = session.getDriver();
            driver.findElement(By.id("username")).sendKeys("Jack");
            Thread.sleep(400);
            driver.findElement(By.id("open-dialog")).click();
            Thread.sleep(300);
            driver.findElement(By.id("note")).sendKeys("hello dialog");
            Thread.sleep(400);
            driver.findElement(By.id("dialog-ok")).click();
            Thread.sleep(300);
            driver.findElement(By.id("go")).click();
            Thread.sleep(1500);
        }

        CaptureLog log = CaptureLogReader.read(output);
        assertTrue(log.getEvents().stream().anyMatch(this::isStateOpened),
                "a dialog state open event must be captured");
        assertTrue(log.getEvents().stream().anyMatch(event -> "navigate".equals(event.getType())
                        && event.getUrl() != null && event.getUrl().contains("/done?username=Jack")),
                "the navigation after the form submit must be captured");

        WebDriver replayDriver = new ChromeDriver(headlessOptions());
        try {
            ReplayResult result = new CaptureLogReplayer().replay(log, replayDriver);

            assertTrue(result.getReplayedActions() >= 5, "all recorded actions must be replayed: " + result);
            assertTrue(result.getSynchronizedStates() >= 2, "dialog open and close must be synchronized: " + result);
            String currentUrl = replayDriver.getCurrentUrl();
            assertTrue(currentUrl.contains("/done"), "unexpected replay url: " + currentUrl);
            assertTrue(currentUrl.contains("username=Jack"), "unexpected replay url: " + currentUrl);
            assertEquals("Jack", replayDriver.findElement(By.id("done")).getText());
        } finally {
            replayDriver.quit();
        }
    }

    private boolean isStateOpened(CaptureEvent event) {
        return "state".equals(event.getType()) && event.getState() != null;
    }

    private static ChromeOptions headlessOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-first-run", "--disable-search-engine-choice-screen");
        return options;
    }
}
