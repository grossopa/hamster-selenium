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
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * End-to-end test against a real public HTTPS site (Bing, China edition). It verifies that a
 * controlled browser records interactions on pages that enforce their own network security
 * policies, i.e. the Chrome Private Network Access preflight and the page Content Security Policy
 * must not block the loopback collector.
 *
 * <p>The test only runs when {@code HAMSTER_RECORDER_REAL_PAGE_TESTS} is set to {@code true}
 * because it needs internet access and locally installed browsers. The capture logs are written
 * to the module {@code target} directory for inspection.
 *
 * @author Jack Yin
 * @since 1.19
 */
@EnabledIfEnvironmentVariable(named = "HAMSTER_RECORDER_REAL_PAGE_TESTS", matches = "true")
class CaptureSessionRealPageTest {

    private static final String START_URL = "https://cn.bing.com/";
    private static final String SEARCH_INPUT_ID = "sb_form_q";
    private static final String SEARCH_TERM = "hamster selenium";

    @ParameterizedTest
    @EnumSource(BrowserType.class)
    void capturesRealPageInteractions(BrowserType browser) throws Exception {
        Path output = Path.of("target", "real-page-" + browser.name().toLowerCase(Locale.ROOT) + ".jsonl");
        CaptureConfig config = CaptureConfig.builder()
                .browser(browser)
                .headless(true)
                .startUrl(START_URL)
                .outputFile(output)
                .build();

        try (CaptureSession session = CaptureSession.start(config)) {
            WebDriver driver = session.getDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            WebElement search = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id(SEARCH_INPUT_ID)));
            search.click();
            session.setPaused(true);
            Thread.sleep(700);
            List<JsonObject> inventory = session.captureInventory();
            assertFalse(inventory.isEmpty(), "page inventory expected on the real page");
            assertTrue(inventory.stream().anyMatch(event -> "inventory".equals(typeOf(event))
                            && hasElementId(event, SEARCH_INPUT_ID)),
                    "the untouched search field must appear in the page inventory");
            JsonObject snapshot = session.captureSnapshot();
            session.setPaused(false);
            assertEquals("snapshot", typeOf(snapshot));
            assertTrue(snapshot.get("url").getAsString().startsWith(START_URL));
            assertFalse(snapshot.get("title").getAsString().isBlank());
            search.sendKeys(SEARCH_TERM);
            Thread.sleep(1200);
            search.sendKeys(Keys.ENTER);
            wait.until(ExpectedConditions.urlContains("search?q="));
            Thread.sleep(1500);
        }

        List<JsonObject> events = readEvents(output);
        String summary = summarize(events);
        System.out.println("Captured events for " + browser + ": " + summary);

        assertFalse(events.isEmpty(), "events expected");
        assertEquals("session", typeOf(events.get(0)), "the first log line must be the session header");
        assertTrue(events.stream().anyMatch(event -> "navigate".equals(typeOf(event))
                        && valueOf(event) != null && valueOf(event).startsWith(START_URL)),
                "navigate to the start URL expected, captured: " + summary);
        assertTrue(navigateUrls(events).size() >= 2,
                "navigate events for at least two Bing pages expected, captured: " + summary);
        assertTrue(events.stream().anyMatch(event -> "input".equals(typeOf(event))
                        && SEARCH_TERM.equals(valueOf(event))),
                "input with the typed value expected, captured: " + summary);
        assertTrue(events.stream().anyMatch(this::isClickWithLocators),
                "click with locator candidates expected, captured: " + summary);
        assertTrue(events.stream().anyMatch(event -> "snapshot".equals(typeOf(event))),
                "manual snapshot expected, captured: " + summary);
        events.stream().skip(1).forEach(event -> {
            assertTrue(event.has("seq"), "every event must carry a sequence number");
            assertTrue(event.has("receivedAt"), "every event must carry a receive timestamp");
            assertTrue(event.has("frameUrl"), "every event must carry its frame URL");
        });
    }

    private static boolean hasElementId(JsonObject event, String id) {
        return event.has("element") && !event.get("element").isJsonNull()
                && event.getAsJsonObject("element").has("id")
                && id.equals(event.getAsJsonObject("element").get("id").getAsString());
    }

    private boolean isClickWithLocators(JsonObject event) {
        if (!"click".equals(typeOf(event)) || !event.has("element") || event.get("element").isJsonNull()) {
            return false;
        }
        JsonObject element = event.getAsJsonObject("element");
        return element.has("locators") && !element.getAsJsonArray("locators").isEmpty();
    }

    private static List<String> navigateUrls(List<JsonObject> events) {
        return events.stream()
                .filter(event -> "navigate".equals(typeOf(event)))
                .map(CaptureSessionRealPageTest::valueOf)
                .filter(url -> url != null && url.contains("bing.com"))
                .distinct()
                .toList();
    }

    private static List<JsonObject> readEvents(Path output) throws IOException {
        List<JsonObject> events = new ArrayList<>();
        for (String line : Files.readAllLines(output)) {
            events.add(JsonParser.parseString(line).getAsJsonObject());
        }
        return events;
    }

    private static String summarize(List<JsonObject> events) {
        StringBuilder builder = new StringBuilder();
        for (JsonObject event : events) {
            builder.append(typeOf(event));
            if (event.has("element") && !event.get("element").isJsonNull()) {
                JsonObject element = event.getAsJsonObject("element");
                builder.append('[').append(element.has("tag") ? element.get("tag").getAsString() : "").append(']');
            }
            builder.append('=').append(valueOf(event)).append("; ");
        }
        return builder.toString();
    }

    private static String typeOf(JsonObject event) {
        return event.has("type") && !event.get("type").isJsonNull()
                ? event.get("type").getAsString() : "";
    }

    private static String valueOf(JsonObject event) {
        JsonElement value = event.get("value");
        return value != null && !value.isJsonNull() ? value.getAsString() : null;
    }
}