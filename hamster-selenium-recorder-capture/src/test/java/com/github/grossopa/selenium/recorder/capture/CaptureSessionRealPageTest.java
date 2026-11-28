/*
 * Copyright © 2021 the original author or authors.
 *
 * Licensed under the The MIT License (MIT) (the "License");
 *  You may obtain a copy of the License at
 *
 *         https://mit-license.org/
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software
 * and associated documentation files (the "Software"), to deal in the Software without
 * restriction, including without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the
 * Software is furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or
 * substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING
 * BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
 * FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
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
        events.stream().skip(1).forEach(event -> {
            assertTrue(event.has("seq"), "every event must carry a sequence number");
            assertTrue(event.has("receivedAt"), "every event must carry a receive timestamp");
            assertTrue(event.has("frameUrl"), "every event must carry its frame URL");
        });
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