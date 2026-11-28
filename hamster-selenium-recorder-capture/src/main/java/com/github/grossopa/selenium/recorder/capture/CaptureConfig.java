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

import jakarta.annotation.Nullable;

import java.nio.file.Path;

import static java.util.Objects.requireNonNull;

/**
 * The configuration of one {@link CaptureSession}. The output file is mandatory, all other options
 * have sensible defaults for a local single-user recording.
 *
 * <p>Example usage:
 * <pre>{@code
 * CaptureConfig config = CaptureConfig.builder()
 *         .browser(BrowserType.CHROME)
 *         .headless(false)
 *         .startUrl("https://example.com")
 *         .outputFile(Path.of("target/recording.jsonl"))
 *         .build();
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.19
 */
public final class CaptureConfig {

    private final BrowserType browser;
    private final boolean headless;
    private final String startUrl;
    private final Path outputFile;

    private CaptureConfig(Builder builder) {
        this.browser = builder.browser;
        this.headless = builder.headless;
        this.startUrl = builder.startUrl;
        this.outputFile = builder.outputFile;
    }

    /**
     * Creates a new builder instance.
     *
     * @return the builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns the browser to launch.
     *
     * @return the browser type
     */
    public BrowserType getBrowser() {
        return browser;
    }

    /**
     * Returns whether the browser runs in headless mode.
     *
     * @return {@code true} for headless mode
     */
    public boolean isHeadless() {
        return headless;
    }

    /**
     * Returns the optional URL opened right after the agent injection.
     *
     * @return the start URL or {@code null} when the caller opens the page later
     */
    @Nullable
    public String getStartUrl() {
        return startUrl;
    }

    /**
     * Returns the JSONL file the session header and captured events are written to.
     *
     * @return the output file
     */
    public Path getOutputFile() {
        return outputFile;
    }

    /**
     * The builder of {@link CaptureConfig}.
     *
     * @author Jack Yin
     * @since 1.19
     */
    public static final class Builder {

        private BrowserType browser = BrowserType.CHROME;
        private boolean headless;
        private String startUrl;
        private Path outputFile;

        private Builder() {
        }

        /**
         * Sets the browser to launch.
         *
         * @param browser the browser type
         * @return this builder
         */
        public Builder browser(BrowserType browser) {
            this.browser = requireNonNull(browser, "browser is required");
            return this;
        }

        /**
         * Sets whether the browser runs in headless mode.
         *
         * @param headless {@code true} for headless mode
         * @return this builder
         */
        public Builder headless(boolean headless) {
            this.headless = headless;
            return this;
        }

        /**
         * Sets the optional URL opened right after the agent injection.
         *
         * @param startUrl the start URL
         * @return this builder
         */
        public Builder startUrl(@Nullable String startUrl) {
            this.startUrl = startUrl;
            return this;
        }

        /**
         * Sets the JSONL output file.
         *
         * @param outputFile the output file
         * @return this builder
         */
        public Builder outputFile(Path outputFile) {
            this.outputFile = outputFile;
            return this;
        }

        /**
         * Builds the immutable configuration.
         *
         * @return the configuration
         */
        public CaptureConfig build() {
            requireNonNull(outputFile, "outputFile is required");
            return new CaptureConfig(this);
        }
    }
}
