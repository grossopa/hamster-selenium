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
 * The target element of a captured event, including the identifying attributes and the locator candidates calculated
 * by the in-page capture agent.
 *
 * @author Jack Yin
 * @since 1.19
 * @see CaptureEvent
 */
public class CaptureElement {

    private final String tag;
    private final String id;
    private final String name;
    private final String text;
    private final List<CaptureLocator> locators;

    /**
     * Constructs an instance with the element attributes and locator candidates.
     *
     * @param tag the tag name of the element, may be null
     * @param id the id attribute of the element, may be null
     * @param name the name attribute of the element, may be null
     * @param text the visible text of the element, may be null
     * @param locators the locator candidates in priority order, must not be null
     */
    public CaptureElement(@Nullable String tag, @Nullable String id, @Nullable String name, @Nullable String text,
            List<CaptureLocator> locators) {
        this.tag = tag;
        this.id = id;
        this.name = name;
        this.text = text;
        this.locators = requireNonNull(locators);
    }

    /**
     * Gets the tag name of the element.
     *
     * @return the tag name, null if unknown
     */
    @Nullable
    public String getTag() {
        return tag;
    }

    /**
     * Gets the id attribute of the element.
     *
     * @return the id attribute, null if absent
     */
    @Nullable
    public String getId() {
        return id;
    }

    /**
     * Gets the name attribute of the element.
     *
     * @return the name attribute, null if absent
     */
    @Nullable
    public String getName() {
        return name;
    }

    /**
     * Gets the visible text of the element.
     *
     * @return the visible text, null if absent
     */
    @Nullable
    public String getText() {
        return text;
    }

    /**
     * Gets the locator candidates in priority order.
     *
     * @return the locator candidates
     */
    public List<CaptureLocator> getLocators() {
        return locators;
    }
}
