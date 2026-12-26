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
package com.github.grossopa.selenium.recorder.codegen.capture;

import com.github.grossopa.selenium.recorder.capture.BrowserType;
import com.github.grossopa.selenium.recorder.capture.CaptureConfig;
import com.github.grossopa.selenium.recorder.capture.CaptureLocator;
import com.github.grossopa.selenium.recorder.capture.CaptureSession;
import com.github.grossopa.selenium.recorder.config.ComponentFramework;
import com.github.grossopa.selenium.recorder.config.RecorderConfig;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.api.io.TempDir;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * End-to-end test of the capture driven page object generation: a real headless Chrome records a dialog interaction
 * from a local page, the JSONL log is mapped and the generated page object with its nested state class is written
 * and compiled. It only runs when the environment variable {@code HAMSTER_RECORDER_BROWSER_TESTS} is set to
 * {@code true} because it requires a locally installed Chrome and driver.
 *
 * @author Jack Yin
 * @since 1.19
 */
@EnabledIfEnvironmentVariable(named = "HAMSTER_RECORDER_BROWSER_TESTS", matches = "true")
class CaptureToPageObjectE2ETest {

    private static final String PAGE = """
            <!doctype html>
            <html lang="en">
            <head><meta charset="utf-8"><title>State E2E</title></head>
            <body>
            <button id="open-dialog">Open</button>
            <div id="smoke-dialog" role="dialog" style="display: none" aria-label="Smoke Dialog">
              <input id="dialog-note" name="note" type="text">
              <button id="dialog-ok">OK</button>
            </div>
            <script>
              document.getElementById('open-dialog').addEventListener('click', function () {
                document.getElementById('smoke-dialog').style.display = 'block';
              });
              document.getElementById('dialog-ok').addEventListener('click', function () {
                document.getElementById('smoke-dialog').style.display = 'none';
              });
            </script>
            </body>
            </html>
            """;

    @TempDir
    Path tempDir;

    @Test
    void generatesStatePageObjectFromBrowserCapture() throws Exception {
        HttpServer pageServer = startPageServer();
        pageServer.start();
        try {
            String pageUrl = pageUrl(pageServer);
            Path captureLog = tempDir.resolve("capture.jsonl");
            CaptureConfig captureConfig = CaptureConfig.builder().browser(BrowserType.CHROME).headless(true)
                    .startUrl(pageUrl).outputFile(captureLog).build();
            try (CaptureSession session = CaptureSession.start(captureConfig)) {
                WebDriver driver = session.getDriver();
                driver.findElement(By.id("open-dialog")).click();
                Thread.sleep(300);
                driver.findElement(By.id("dialog-note")).sendKeys("dialog note");
                driver.findElement(By.id("dialog-ok")).click();
                Thread.sleep(1200);
            }

            Path outputDir = tempDir.resolve("po");
            List<Path> files = new CaptureLogCodeGenerator().generate(captureLog,
                    RecorderConfig.builder().framework(ComponentFramework.HTML).outputDir(outputDir)
                            .basePackage("com.example.e2e").build());

            assertEquals(1, files.size());
            Path pageObject = files.get(0);
            assertEquals(outputDir.resolve("com/example/e2e/HomePage.java"), pageObject);
            String code = Files.readString(pageObject);
            assertTrue(code.contains("public WebComponent openDialog()"), code);
            assertTrue(code.contains("public SmokeDialog smokeDialog()"), code);
            assertTrue(code.contains("public class SmokeDialog"), code);
            assertTrue(code.contains("return driver.findComponents(By.id(\"smoke-dialog\")).stream()"
                    + ".anyMatch(WebComponent::isDisplayed);"), code);
            assertTrue(code.contains("public WebComponent dialogNote()"), code);
            assertTrue(code.contains("driver.findComponent(By.id(\"dialog-note\"))"), code);
            assertCompiles(pageObject);
        } finally {
            pageServer.stop(0);
        }
    }

    @Test
    void generatesPageObjectFromInventoryWithoutInteractions() throws Exception {
        HttpServer pageServer = startPageServer();
        pageServer.start();
        try {
            String pageUrl = pageUrl(pageServer);
            Path captureLog = tempDir.resolve("inventory.jsonl");
            CaptureConfig captureConfig = CaptureConfig.builder().browser(BrowserType.CHROME).headless(true)
                    .startUrl(pageUrl).outputFile(captureLog).build();
            try (CaptureSession session = CaptureSession.start(captureConfig)) {
                ((JavascriptExecutor) session.getDriver()).executeScript(
                        "document.getElementById('smoke-dialog').style.display = 'block'");
                Thread.sleep(300);
                assertTrue(session.captureInventory().size() >= 4,
                        "the page and the open dialog must contribute inventory events");
                Thread.sleep(300);
            }

            CaptureLog log = CaptureLogReader.read(captureLog);
            assertTrue(log.getEvents().stream().noneMatch(event -> "click".equals(event.getType())),
                    "the inventory test must not record a click");
            assertTrue(log.getEvents().stream().anyMatch(event -> "inventory".equals(event.getType())),
                    "inventory events expected");

            Path outputDir = tempDir.resolve("inventory-po");
            List<Path> files = new CaptureLogCodeGenerator().generate(captureLog,
                    RecorderConfig.builder().framework(ComponentFramework.HTML).outputDir(outputDir)
                            .basePackage("com.example.inventory").build());

            assertEquals(1, files.size());
            Path pageObject = files.get(0);
            String code = Files.readString(pageObject);
            assertTrue(code.contains("public WebComponent openDialog()"), code);
            assertTrue(code.contains("public SmokeDialog smokeDialog()"), code);
            assertTrue(code.contains("public WebComponent dialogNote()"), code);
            assertTrue(code.contains("public WebComponent dialogOk()"), code);
            assertCompiles(pageObject);
        } finally {
            pageServer.stop(0);
        }
    }

    @Test
    void generatesPageObjectFromScopedInventoryOnly() throws Exception {
        HttpServer pageServer = startPageServer();
        pageServer.start();
        try {
            String pageUrl = pageUrl(pageServer);
            Path captureLog = tempDir.resolve("scoped-inventory.jsonl");
            CaptureConfig captureConfig = CaptureConfig.builder().browser(BrowserType.CHROME).headless(true)
                    .startUrl(pageUrl).outputFile(captureLog).build();
            try (CaptureSession session = CaptureSession.start(captureConfig)) {
                ((JavascriptExecutor) session.getDriver()).executeScript(
                        "document.getElementById('smoke-dialog').style.display = 'block'");
                Thread.sleep(300);
                assertTrue(session.captureInventory(CaptureLocator.css("#smoke-dialog")).size() >= 3,
                        "the scoped inventory must contain the dialog shell and its controls");
                Thread.sleep(300);
            }

            Path outputDir = tempDir.resolve("scoped-inventory-po");
            List<Path> files = new CaptureLogCodeGenerator().generate(captureLog,
                    RecorderConfig.builder().framework(ComponentFramework.HTML).outputDir(outputDir)
                            .basePackage("com.example.scoped").build());

            assertEquals(1, files.size());
            Path pageObject = files.get(0);
            String code = Files.readString(pageObject);
            assertTrue(code.contains("public SmokeDialog smokeDialog()"), code);
            assertTrue(code.contains("public WebComponent dialogNote()"), code);
            assertTrue(code.contains("public WebComponent dialogOk()"), code);
            assertFalse(code.contains("openDialog"), "controls outside the scope must not be generated: " + code);
            assertCompiles(pageObject);
        } finally {
            pageServer.stop(0);
        }
    }

    private static HttpServer startPageServer() throws IOException {
        HttpServer pageServer = HttpServer.create(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), 0), 0);
        pageServer.createContext("/", exchange -> {
            byte[] body = PAGE.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        return pageServer;
    }

    private static String pageUrl(HttpServer pageServer) {
        return "http://127.0.0.1:" + pageServer.getAddress().getPort() + "/";
    }

    private static void assertCompiles(Path sourceFile) throws IOException {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        assertTrue(compiler != null, "the JDK compiler is required to verify the generated source");
        String classPath = System.getProperty("surefire.test.class.path", System.getProperty("java.class.path"));
        int result = compiler.run(null, null, null, "-classpath", classPath, "-d",
                sourceFile.getParent().toString(), sourceFile.toString());
        assertEquals(0, result, "the generated page object must compile");
    }
}
