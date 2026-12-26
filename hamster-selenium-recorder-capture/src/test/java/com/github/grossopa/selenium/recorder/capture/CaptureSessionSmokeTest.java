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

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Browser smoke test that records real interactions in Chrome and Edge. It only runs when the
 * environment variable {@code HAMSTER_RECORDER_BROWSER_TESTS} is set to {@code true} because it
 * requires locally installed browsers and downloaded drivers.
 *
 * @author Jack Yin
 * @since 1.19
 */
@EnabledIfEnvironmentVariable(named = "HAMSTER_RECORDER_BROWSER_TESTS", matches = "true")
class CaptureSessionSmokeTest {

    private static final String PAGE = """
            <!doctype html>
            <html lang="en">
            <head><meta charset="utf-8"><title>Capture Smoke</title></head>
            <body>
            <label for="name">Name</label>
            <input id="name" name="name" type="text">
            <input id="password" name="password" type="password">
            <select id="color" name="color">
              <option value="red">Red</option>
              <option value="blue">Blue</option>
            </select>
            <button id="save">Save</button>
            <button id="nested"><span id="nested-label">Nested</span></button>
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

    private HttpServer pageServer;
    private String pageUrl;

    @BeforeEach
    void startPageServer() throws IOException {
        pageServer = HttpServer.create(
                new InetSocketAddress(InetAddress.getByName("127.0.0.1"), 0), 0);
        pageServer.createContext("/", exchange -> {
            byte[] body = PAGE.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        pageServer.start();
        pageUrl = "http://127.0.0.1:" + pageServer.getAddress().getPort() + "/";
    }

    @AfterEach
    void stopPageServer() {
        pageServer.stop(0);
    }

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    void capturesUserInteractions(BrowserType browser) throws Exception {
        Path output = tempDir.resolve("capture-" + browser.name().toLowerCase(Locale.ROOT) + ".jsonl");
        CaptureConfig config = CaptureConfig.builder()
                .browser(browser)
                .headless(true)
                .startUrl(pageUrl)
                .outputFile(output)
                .build();

        try (CaptureSession session = CaptureSession.start(config)) {
            WebDriver driver = session.getDriver();
            driver.findElement(By.id("name")).sendKeys("Jack");
            driver.findElement(By.id("password")).sendKeys("s3cret");
            new Select(driver.findElement(By.id("color"))).selectByValue("blue");
            driver.findElement(By.id("save")).click();
            driver.findElement(By.id("nested-label")).click();
            driver.findElement(By.id("open-dialog")).click();
            Thread.sleep(800);
            session.setPaused(true);
            driver.findElement(By.id("save")).click();
            // Let the automatic click flush while the collector is paused; it must be dropped.
            Thread.sleep(700);
            session.captureSnapshot();
            List<JsonObject> inventory = session.captureInventory();
            assertTrue(inventory.stream().anyMatch(event -> "inventory".equals(typeOf(event))
                            && hasLocator(event, "#name")),
                    "page inventory must contain the untouched name field, captured: " + inventory);
            assertTrue(inventory.stream().anyMatch(event -> "inventory".equals(typeOf(event))
                            && event.has("state") && hasStateWithLocator(event, "#smoke-dialog")),
                    "page inventory must contain the open dialog state shell, captured: " + inventory);
            assertTrue(inventory.stream().anyMatch(event -> "inventory".equals(typeOf(event))
                            && hasLocator(event, "#dialog-note")
                            && stateHintHasLocator(event, "#smoke-dialog")),
                    "page inventory must contain the dialog controls with the state hint, captured: " + inventory);

            List<JsonObject> scoped = session.captureInventory(CaptureLocator.css("#smoke-dialog"));
            assertTrue(scoped.stream().anyMatch(event -> "inventory".equals(typeOf(event))
                            && event.has("state") && hasStateWithLocator(event, "#smoke-dialog")),
                    "scoped inventory must contain the dialog state shell, captured: " + scoped);
            assertTrue(scoped.stream().anyMatch(event -> "inventory".equals(typeOf(event))
                            && hasLocator(event, "#dialog-note")
                            && stateHintHasLocator(event, "#smoke-dialog")),
                    "scoped inventory must contain dialog controls, captured: " + scoped);
            assertTrue(scoped.stream().anyMatch(event -> "inventory".equals(typeOf(event))
                            && hasLocator(event, "#dialog-ok")),
                    "scoped inventory must contain the dialog button, captured: " + scoped);
            assertTrue(scoped.stream().noneMatch(event -> "inventory".equals(typeOf(event))
                            && hasLocator(event, "#name")),
                    "scoped inventory must exclude controls outside the dialog, captured: " + scoped);
            assertTrue(session.captureInventory(CaptureLocator.css("#missing-scope")).isEmpty(),
                    "a missing scope must produce no inventory events");
            assertTrue(session.captureInventory(CaptureLocator.tagName("button")).isEmpty(),
                    "a scope matching multiple elements must produce no inventory events");

            session.setPaused(false);
            driver.findElement(By.id("dialog-note")).sendKeys("dialog note");
            driver.findElement(By.id("dialog-ok")).click();
            Thread.sleep(1500);
        }

        String raw = Files.readString(output);
        List<JsonObject> events = readEvents(output);

        assertFalse(raw.contains("s3cret"), "password values must be masked");
        assertTrue(raw.contains("[MASKED]"), "a masked value is expected");
        assertTrue(events.stream().anyMatch(this::isNavigateToPage),
                "navigate event for the start URL expected");
        assertTrue(events.stream().anyMatch(event -> "click".equals(typeOf(event))
                        && hasLocator(event, "#save")),
                "click on #save expected");
        assertTrue(events.stream().anyMatch(this::isNestedLabelClick),
                "click on the label inside the button must carry the button ancestor locator, captured: "
                        + summarize(events));
        assertTrue(events.stream().anyMatch(event -> "input".equals(typeOf(event))
                        && "Jack".equals(valueOf(event))),
                "input with the typed value expected");
        assertTrue(events.stream().anyMatch(event -> "change".equals(typeOf(event))
                        && "blue".equals(valueOf(event))),
                "select change with the chosen value expected, captured: " + summarize(events));
        assertTrue(events.stream().anyMatch(this::isDialogStateOpened),
                "state event for the opened dialog expected, captured: " + summarize(events));
        assertTrue(events.stream().anyMatch(this::isDialogStateClosed),
                "state close event expected, captured: " + summarize(events));
        assertTrue(events.stream().anyMatch(event -> "input".equals(typeOf(event))
                        && "dialog note".equals(valueOf(event)) && stateHintHasLocator(event, "#smoke-dialog")),
                "dialog input with the dialog state hint expected, captured: " + summarize(events));
        assertTrue(events.stream().anyMatch(event -> "click".equals(typeOf(event))
                        && hasLocator(event, "#dialog-ok") && stateHintHasLocator(event, "#smoke-dialog")),
                "dialog click with the dialog state hint expected, captured: " + summarize(events));
        assertTrue(events.stream().anyMatch(event -> "click".equals(typeOf(event))
                        && hasLocator(event, "#open-dialog") && !hasStateHint(event)),
                "the click opening the dialog must stay page level, captured: " + summarize(events));
        assertTrue(events.stream().anyMatch(event -> "snapshot".equals(typeOf(event))
                        && hasStateWithLocator(event, "#smoke-dialog")),
                "manual snapshot of the open dialog expected, captured: " + summarize(events));
        assertEquals(1, events.stream().filter(event -> "click".equals(typeOf(event))
                        && hasLocator(event, "#save")).count(),
                "the click made while paused must not be recorded, captured: " + summarize(events));
        assertEquals("session", typeOf(events.get(0)), "the first log line must be the session header");
    }

    private boolean isDialogStateOpened(JsonObject event) {
        return "state".equals(typeOf(event)) && event.has("state") && !event.get("state").isJsonNull()
                && locatorsContain(event.getAsJsonObject("state"), "#smoke-dialog");
    }

    private boolean isNestedLabelClick(JsonObject event) {
        if (!"click".equals(typeOf(event)) || !event.has("element") || event.get("element").isJsonNull()) {
            return false;
        }
        JsonObject element = event.getAsJsonObject("element");
        if (!"span".equals(getString(element, "tag")) || !element.has("ancestors")
                || !element.get("ancestors").isJsonArray()) {
            return false;
        }
        for (JsonElement ancestor : element.getAsJsonArray("ancestors")) {
            if (!ancestor.isJsonObject()) {
                continue;
            }
            JsonObject candidate = ancestor.getAsJsonObject();
            if ("button".equals(getString(candidate, "tag")) && locatorsContain(candidate, "Nested")) {
                return true;
            }
        }
        return false;
    }

    private boolean isDialogStateClosed(JsonObject event) {
        return "state".equals(typeOf(event)) && event.has("state") && event.get("state").isJsonNull();
    }

    private static boolean hasStateHint(JsonObject event) {
        return event.has("stateHint") && !event.get("stateHint").isJsonNull();
    }

    private static boolean hasStateWithLocator(JsonObject event, String expected) {
        return event.has("state") && !event.get("state").isJsonNull()
                && locatorsContain(event.getAsJsonObject("state"), expected);
    }

    private static boolean stateHintHasLocator(JsonObject event, String expected) {
        return hasStateHint(event) && locatorsContain(event.getAsJsonObject("stateHint"), expected);
    }

    private boolean isNavigateToPage(JsonObject event) {
        return "navigate".equals(typeOf(event)) && pageUrl.equals(valueOf(event));
    }

    private static String summarize(List<JsonObject> events) {
        StringBuilder builder = new StringBuilder();
        for (JsonObject event : events) {
            builder.append(typeOf(event)).append('=').append(valueOf(event)).append("; ");
        }
        return builder.toString();
    }

    private static List<JsonObject> readEvents(Path output) throws IOException {
        List<JsonObject> events = new ArrayList<>();
        for (String line : Files.readAllLines(output)) {
            events.add(JsonParser.parseString(line).getAsJsonObject());
        }
        return events;
    }

    private static String typeOf(JsonObject event) {
        return event.has("type") && !event.get("type").isJsonNull()
                ? event.get("type").getAsString() : "";
    }

    private static String valueOf(JsonObject event) {
        return event.has("value") && !event.get("value").isJsonNull()
                ? event.get("value").getAsString() : null;
    }

    private static String getString(JsonObject owner, String member) {
        return owner.has(member) && owner.get(member).isJsonPrimitive() ? owner.get(member).getAsString() : null;
    }

    private static boolean hasLocator(JsonObject event, String expected) {
        return event.has("element") && !event.get("element").isJsonNull()
                && locatorsContain(event.getAsJsonObject("element"), expected);
    }

    private static boolean locatorsContain(JsonObject owner, String expected) {
        if (!owner.has("locators") || !owner.get("locators").isJsonArray()) {
            return false;
        }
        for (JsonElement locator : owner.getAsJsonArray("locators")) {
            if (expected.equals(locator.getAsJsonObject().get("value").getAsString())) {
                return true;
            }
        }
        return false;
    }
}