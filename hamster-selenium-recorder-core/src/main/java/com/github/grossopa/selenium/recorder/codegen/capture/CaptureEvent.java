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

/**
 * One captured user interaction event of the in-page capture agent, e.g. a click, input, change or submit.
 *
 * <p>The recorded input values are intentionally not part of this model because page object methods only carry
 * locators; replaying values belongs to the test data of the replay engine.</p>
 *
 * <p>Since capture log schema version 2 an event may carry the {@code stateHint}: the overlay state (e.g. an open
 * dialog) the event target belongs to. A {@code state} event marks a change of the topmost overlay state and holds
 * the new state anchor in {@link #getState()}, or {@code null} when all overlays are closed.</p>
 *
 * @author Jack Yin
 * @since 1.19
 * @see CaptureLog
 */
public class CaptureEvent {

    private final String type;
    private final long timestamp;
    private final String url;
    private final String frameUrl;
    private final CaptureElement element;
    private final CaptureState state;
    private final CaptureState stateHint;

    /**
     * Constructs an instance with the captured event attributes without state anchors.
     *
     * @param type the event type, e.g. {@code click}, {@code input}, {@code change} or {@code submit}, must not be
     * null
     * @param timestamp the epoch milliseconds when the event happened in the browser
     * @param url the url of the document when the event happened, may be null
     * @param frameUrl the frame url assigned by the collector, may be null
     * @param element the target element of the event, null for events without an element such as navigation
     */
    public CaptureEvent(String type, long timestamp, @Nullable String url, @Nullable String frameUrl,
            @Nullable CaptureElement element) {
        this(type, timestamp, url, frameUrl, element, null, null);
    }

    /**
     * Constructs an instance with the captured event attributes and state anchors.
     *
     * @param type the event type, e.g. {@code click}, {@code input}, {@code change}, {@code submit} or {@code state},
     * must not be null
     * @param timestamp the epoch milliseconds when the event happened in the browser
     * @param url the url of the document when the event happened, may be null
     * @param frameUrl the frame url assigned by the collector, may be null
     * @param element the target element of the event, null for events without an element such as navigation
     * @param state the anchor carried by a {@code state} event, null when the event is not a state change or all
     * overlays are closed
     * @param stateHint the overlay state the event target belongs to, null if the event happened outside any state
     * @since 1.19
     */
    public CaptureEvent(String type, long timestamp, @Nullable String url, @Nullable String frameUrl,
            @Nullable CaptureElement element, @Nullable CaptureState state, @Nullable CaptureState stateHint) {
        this.type = type;
        this.timestamp = timestamp;
        this.url = url;
        this.frameUrl = frameUrl;
        this.element = element;
        this.state = state;
        this.stateHint = stateHint;
    }

    /**
     * Gets the event type.
     *
     * @return the event type
     */
    public String getType() {
        return type;
    }

    /**
     * Gets the epoch milliseconds of the event.
     *
     * @return the event timestamp
     */
    public long getTimestamp() {
        return timestamp;
    }

    /**
     * Gets the document url of the event.
     *
     * @return the document url, null if absent
     */
    @Nullable
    public String getUrl() {
        return url;
    }

    /**
     * Gets the frame url assigned by the collector.
     *
     * @return the frame url, null if absent
     */
    @Nullable
    public String getFrameUrl() {
        return frameUrl;
    }

    /**
     * Gets the target element of the event.
     *
     * @return the target element, null for events without an element
     */
    @Nullable
    public CaptureElement getElement() {
        return element;
    }

    /**
     * Gets the state anchor carried by a {@code state} event.
     *
     * @return the new top state anchor, null when the event is not a state change or all overlays are closed
     */
    @Nullable
    public CaptureState getState() {
        return state;
    }

    /**
     * Gets the overlay state the event target belongs to.
     *
     * @return the state anchor of the containing overlay, null if the event happened outside any state
     */
    @Nullable
    public CaptureState getStateHint() {
        return stateHint;
    }
}
