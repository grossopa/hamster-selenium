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
package com.github.grossopa.selenium.recorder.capture.event;

import jakarta.annotation.Nullable;

/**
 * The first line of a capture log. It describes the recorded browser session.
 *
 * <p>Schema version 2 adds the {@code stateHint} member on interaction events and the {@code state}
 * event type for overlay states such as dialogs and menus.</p>
 *
 * @author Jack Yin
 * @since 1.19
 */
public class SessionHeader {

    private final String type = "session";
    private final int schemaVersion = 2;
    private final String browser;
    private final boolean headless;
    private final long startedAt;
    private final String userAgent;
    private final String startUrl;

    /**
     * Creates the session header.
     *
     * @param browser   the browser name
     * @param headless  whether the browser runs in headless mode
     * @param userAgent the browser user agent
     * @param startUrl  the optional start URL
     */
    public SessionHeader(String browser, boolean headless, String userAgent, @Nullable String startUrl) {
        this.browser = browser;
        this.headless = headless;
        this.userAgent = userAgent;
        this.startUrl = startUrl;
        this.startedAt = System.currentTimeMillis();
    }

    /**
     * Returns the record type marker.
     *
     * @return the record type
     */
    public String getType() {
        return type;
    }

    /**
     * Returns the log schema version.
     *
     * @return the schema version
     */
    public int getSchemaVersion() {
        return schemaVersion;
    }

    /**
     * Returns the browser name.
     *
     * @return the browser name
     */
    public String getBrowser() {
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
     * Returns the session start timestamp.
     *
     * @return the epoch milliseconds of the session start
     */
    public long getStartedAt() {
        return startedAt;
    }

    /**
     * Returns the browser user agent.
     *
     * @return the user agent
     */
    public String getUserAgent() {
        return userAgent;
    }

    /**
     * Returns the optional start URL.
     *
     * @return the start URL or {@code null}
     */
    @Nullable
    public String getStartUrl() {
        return startUrl;
    }
}
