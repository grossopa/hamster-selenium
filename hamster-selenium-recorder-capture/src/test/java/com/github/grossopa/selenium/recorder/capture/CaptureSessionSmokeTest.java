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
            driver.findElement(By.id("open-dialog")).click();
            Thread.sleep(300);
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
        assertEquals("session", typeOf(events.get(0)), "the first log line must be the session header");
    }

    private boolean isDialogStateOpened(JsonObject event) {
        return "state".equals(typeOf(event)) && event.has("state") && !event.get("state").isJsonNull()
                && locatorsContain(event.getAsJsonObject("state"), "#smoke-dialog");
    }

    private boolean isDialogStateClosed(JsonObject event) {
        return "state".equals(typeOf(event)) && event.has("state") && event.get("state").isJsonNull();
    }

    private static boolean hasStateHint(JsonObject event) {
        return event.has("stateHint") && !event.get("stateHint").isJsonNull();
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