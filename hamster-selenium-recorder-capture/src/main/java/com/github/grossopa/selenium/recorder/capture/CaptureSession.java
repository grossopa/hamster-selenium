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
