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
package com.github.grossopa.selenium.recorder.codegen.capture;

import jakarta.annotation.Nullable;

import java.util.List;

import static java.util.Objects.requireNonNull;

/**
 * A parsed capture log: the session header attributes and every captured interaction event in original order.
 *
 * <p>The format is the versioned JSONL written by the {@code hamster-selenium-recorder-capture} module, where the
 * first line is the session header and every following line is one event.</p>
 *
 * @author Jack Yin
 * @since 1.19
 * @see CaptureLogReader
 */
public class CaptureLog {

    private final String browser;
    private final String startUrl;
    private final List<CaptureEvent> events;

    /**
     * Constructs an instance with the session header attributes and the captured events.
     *
     * @param browser the browser of the session, e.g. {@code chrome}, may be null
     * @param startUrl the start url of the session, may be null
     * @param events the captured events in original order, must not be null
     */
    public CaptureLog(@Nullable String browser, @Nullable String startUrl, List<CaptureEvent> events) {
        this.browser = browser;
        this.startUrl = startUrl;
        this.events = requireNonNull(events);
    }

    /**
     * Gets the browser of the session.
     *
     * @return the browser name, null if the log has no session header
     */
    @Nullable
    public String getBrowser() {
        return browser;
    }

    /**
     * Gets the start url of the session.
     *
     * @return the start url, null if the log has no session header
     */
    @Nullable
    public String getStartUrl() {
        return startUrl;
    }

    /**
     * Gets the captured events in original order.
     *
     * @return the captured events
     */
    public List<CaptureEvent> getEvents() {
        return events;
    }
}
