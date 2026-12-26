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

import com.github.grossopa.selenium.recorder.capture.collector.CaptureEventListener;
import com.github.grossopa.selenium.recorder.capture.collector.EventCollector;
import com.github.grossopa.selenium.recorder.capture.event.SessionHeader;
import com.github.grossopa.selenium.recorder.capture.inject.AgentInjector;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import jakarta.annotation.Nullable;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.List;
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
    private static final String RECORDER_HOME = ".hamster-recorder";
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final Gson SNAPSHOT_GSON = new GsonBuilder().serializeNulls().create();
    // The agent is injected into an isolated CDP world; this main-world script talks to it through
    // a shared DOM event and reads the payload back from a temporary shared DOM attribute.
    private static final String SNAPSHOT_ATTRIBUTE = "data-hamster-recorder-snapshot";
    private static final String SNAPSHOT_SCRIPT = "var root = document.documentElement;"
            + "root.removeAttribute('" + SNAPSHOT_ATTRIBUTE + "');"
            + "document.dispatchEvent(new Event('hamster-recorder-snapshot'));"
            + "var value = root.getAttribute('" + SNAPSHOT_ATTRIBUTE + "');"
            + "root.removeAttribute('" + SNAPSHOT_ATTRIBUTE + "');"
            + "return value ? JSON.parse(value) : null;";
    private static final String INVENTORY_ATTRIBUTE = "data-hamster-recorder-inventory";
    private static final String INVENTORY_SCOPE_ATTRIBUTE = "data-hamster-recorder-inventory-scope";
    private static final String INVENTORY_SCRIPT = "var root = document.documentElement;"
            + "root.removeAttribute('" + INVENTORY_ATTRIBUTE + "');"
            + "document.dispatchEvent(new Event('hamster-recorder-inventory'));"
            + "var value = root.getAttribute('" + INVENTORY_ATTRIBUTE + "');"
            + "root.removeAttribute('" + INVENTORY_ATTRIBUTE + "');"
            + "return value ? JSON.parse(value) : null;";
    private static final String INVENTORY_SCOPE_SCRIPT = "var scope = arguments[0];"
            + "var root = document.documentElement;"
            + "try {"
            + "scope.setAttribute('" + INVENTORY_SCOPE_ATTRIBUTE + "', 'true');"
            + "root.removeAttribute('" + INVENTORY_ATTRIBUTE + "');"
            + "document.dispatchEvent(new Event('hamster-recorder-inventory'));"
            + "var value = root.getAttribute('" + INVENTORY_ATTRIBUTE + "');"
            + "return value ? JSON.parse(value) : null;"
            + "} finally {"
            + "scope.removeAttribute('" + INVENTORY_SCOPE_ATTRIBUTE + "');"
            + "root.removeAttribute('" + INVENTORY_ATTRIBUTE + "');"
            + "}";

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
        Path profileDirectory = createProfileDirectory();
        EventCollector collector = null;
        WebDriver driver = null;
        try {
            collector = EventCollector.start(config.getOutputFile(), token);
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
            if (collector != null) {
                collector.close();
            }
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

    /**
     * Registers a listener for accepted capture events. The listener is called on the collector
     * worker thread after an event batch has been written to the JSONL file.
     *
     * @param listener the listener
     */
    public void addEventListener(CaptureEventListener listener) {
        collector.addListener(listener);
    }

    /**
     * Returns whether automatic event capture is paused.
     *
     * @return {@code true} when automatic events are dropped
     */
    public boolean isPaused() {
        return collector.isPaused();
    }

    /**
     * Pauses or resumes automatic event capture. Manual snapshots created by
     * {@link #captureSnapshot()} are still recorded while paused.
     *
     * @param paused {@code true} to pause automatic capture
     */
    public void setPaused(boolean paused) {
        collector.setPaused(paused);
    }

    /**
     * Captures the current page title, URL and semantic overlay state as a {@code snapshot} event.
     * The event bypasses the pause flag and is written to the JSONL log immediately, making it the
     * manual capture action of the observer mode.
     *
     * @return the recorded snapshot event
     * @throws IOException when the event cannot be written
     */
    public JsonObject captureSnapshot() throws IOException {
        JsonObject page = evaluateSnapshot();
        JsonObject event = new JsonObject();
        event.addProperty("type", "snapshot");
        event.addProperty("timestamp", System.currentTimeMillis());
        String url = page != null && page.has("url") && !page.get("url").isJsonNull()
                ? page.get("url").getAsString() : safeCurrentUrl();
        event.addProperty("url", url);
        // The snapshot is taken from the top frame, so its URL is also the frame URL.
        event.addProperty("frameUrl", url);
        if (page != null && page.has("title")) {
            event.add("title", page.get("title"));
        } else {
            event.addProperty("title", safeTitle());
        }
        event.add("state", page != null && page.has("state") ? page.get("state") : JsonNull.INSTANCE);
        collector.appendManualEvent(event);
        return event;
    }

    /**
     * Captures the current page inventory as one {@code inventory} event per key interactive control. Visible
     * overlays such as open dialogs produce a state shell event even when no control inside them was used, followed
     * by the inventory events of their controls carrying the state hint. The events bypass the pause flag and are
     * written to the JSONL log immediately, so the generated page object covers controls that were never clicked.
     *
     * <p>This method always scans the whole page. No page-wide baseline is captured implicitly by any other method;
     * callers may choose this page inventory or the scoped {@link #captureInventory(CaptureLocator)} explicitly.
     *
     * @return the recorded inventory events, empty when the page is navigating or has no visible controls
     * @throws IOException when the events cannot be written
     */
    public List<JsonObject> captureInventory() throws IOException {
        return recordInventory(evaluateInventory());
    }

    /**
     * Captures the inventory inside the element matched by the given locator. The locator must match exactly one
     * element in the top frame. Only visible controls in that element's subtree are recorded, plus visible overlays
     * inside the subtree. A visible overlay containing the scope element is emitted as a state shell so controls
     * inside a dialog still carry their state hint.
     *
     * <p>The events bypass the pause flag and are written to the JSONL log immediately, like the whole-page
     * inventory. This method does not capture a page-wide baseline first.
     *
     * @param scope the element locator, must match exactly one element
     * @return the recorded inventory events, empty when the scope matches zero or multiple elements or when the
     * element is no longer available
     * @throws IOException when the events cannot be written
     */
    public List<JsonObject> captureInventory(CaptureLocator scope) throws IOException {
        requireNonNull(scope, "scope is required");
        return recordInventory(evaluateScopedInventory(scope));
    }

    private List<JsonObject> recordInventory(@Nullable JsonObject page) throws IOException {
        if (page == null) {
            return List.of();
        }
        String url = page.has("url") && !page.get("url").isJsonNull()
                ? page.get("url").getAsString() : safeCurrentUrl();
        if (url == null) {
            return List.of();
        }
        long timestamp = System.currentTimeMillis();
        List<JsonObject> events = new ArrayList<>();
        addInventoryElements(events, arrayOf(page, "elements"), null, url, timestamp);
        for (JsonElement entry : arrayOf(page, "states")) {
            if (!entry.isJsonObject()) {
                continue;
            }
            JsonObject stateEntry = entry.getAsJsonObject();
            if (!stateEntry.has("state") || !stateEntry.get("state").isJsonObject()) {
                continue;
            }
            JsonObject state = stateEntry.getAsJsonObject("state");
            events.add(inventoryStateEvent(url, timestamp, state));
            addInventoryElements(events, arrayOf(stateEntry, "elements"), state, url, timestamp);
        }
        if (page.has("truncated") && page.get("truncated").isJsonPrimitive()
                && page.get("truncated").getAsBoolean() && !events.isEmpty()) {
            events.get(0).addProperty("truncated", true);
        }
        for (JsonObject event : events) {
            collector.appendManualEvent(event);
        }
        return events;
    }

    private static void addInventoryElements(List<JsonObject> events, JsonArray elements, @Nullable JsonObject state,
            String url, long timestamp) {
        for (JsonElement element : elements) {
            if (!element.isJsonObject()) {
                continue;
            }
            JsonObject event = inventoryEvent(url, timestamp);
            event.add("element", element);
            if (state != null) {
                event.add("stateHint", state);
            }
            events.add(event);
        }
    }

    private static JsonObject inventoryStateEvent(String url, long timestamp, JsonObject state) {
        JsonObject event = inventoryEvent(url, timestamp);
        event.add("element", JsonNull.INSTANCE);
        event.add("state", state);
        return event;
    }

    private static JsonObject inventoryEvent(String url, long timestamp) {
        JsonObject event = new JsonObject();
        event.addProperty("type", "inventory");
        event.addProperty("timestamp", timestamp);
        event.addProperty("url", url);
        // The inventory is taken from the top frame, so its URL is also the frame URL.
        event.addProperty("frameUrl", url);
        return event;
    }

    private static JsonArray arrayOf(JsonObject object, String member) {
        JsonElement value = object.get(member);
        return value != null && value.isJsonArray() ? value.getAsJsonArray() : new JsonArray();
    }

    private JsonObject evaluateInventory() {
        try {
            Object result = ((JavascriptExecutor) driver).executeScript(INVENTORY_SCRIPT);
            return toJsonObject(result);
        } catch (RuntimeException ignored) {
            // the page may be navigating; there is no inventory to capture then
            return null;
        }
    }

    private JsonObject evaluateScopedInventory(CaptureLocator scope) {
        try {
            List<WebElement> matches = driver.findElements(scope.toBy());
            if (matches.size() != 1) {
                return null;
            }
            Object result = ((JavascriptExecutor) driver).executeScript(INVENTORY_SCOPE_SCRIPT, matches.get(0));
            return toJsonObject(result);
        } catch (RuntimeException ignored) {
            // the scope may be stale or the page may be navigating; there is no inventory to capture then
            return null;
        }
    }

    private static JsonObject toJsonObject(Object result) {
        if (result == null) {
            return null;
        }
        JsonElement tree = SNAPSHOT_GSON.toJsonTree(result);
        return tree.isJsonObject() ? tree.getAsJsonObject() : null;
    }

    private JsonObject evaluateSnapshot() {
        try {
            Object result = ((JavascriptExecutor) driver).executeScript(SNAPSHOT_SCRIPT);
            if (result == null) {
                return null;
            }
            JsonElement tree = SNAPSHOT_GSON.toJsonTree(result);
            return tree.isJsonObject() ? tree.getAsJsonObject() : null;
        } catch (RuntimeException ignored) {
            // the page may be navigating; the driver URL is still worth capturing
            return null;
        }
    }

    private String safeCurrentUrl() {
        try {
            return driver.getCurrentUrl();
        } catch (RuntimeException ignored) {
            return null;
        }
    }

    private String safeTitle() {
        try {
            return driver.getTitle();
        } catch (RuntimeException ignored) {
            return null;
        }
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

    private static Path createProfileDirectory() throws IOException {
        // Browser profiles live in the user's private home directory, never in a shared temp directory.
        Path base = Path.of(System.getProperty("user.home"), RECORDER_HOME, "profiles");
        Files.createDirectories(base);
        return Files.createTempDirectory(base, "hamster-recorder-profile-");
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
        SECURE_RANDOM.nextBytes(bytes);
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
        } catch (IOException | UncheckedIOException ignored) {
            // leftover temp files are harmless; the browser may delete the profile concurrently
        }
    }
}
