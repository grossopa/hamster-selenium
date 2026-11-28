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
 * An overlay state anchor captured by the in-page agent, e.g. an open dialog, drawer or menu that temporarily
 * changes the UI state of the same page. The anchor locators identify the state root element.
 *
 * @author Jack Yin
 * @since 1.19
 * @see CaptureEvent
 */
public class CaptureState {

    private final String tag;
    private final String id;
    private final String role;
    private final String ariaLabel;
    private final List<CaptureLocator> locators;

    /**
     * Constructs an instance with the state root attributes and locator candidates.
     *
     * @param tag the tag name of the state root, may be null
     * @param id the id attribute of the state root, may be null
     * @param role the role attribute of the state root, may be null
     * @param ariaLabel the aria-label attribute of the state root, may be null
     * @param locators the locator candidates of the state root in priority order, must not be null
     */
    public CaptureState(@Nullable String tag, @Nullable String id, @Nullable String role, @Nullable String ariaLabel,
            List<CaptureLocator> locators) {
        this.tag = tag;
        this.id = id;
        this.role = role;
        this.ariaLabel = ariaLabel;
        this.locators = requireNonNull(locators);
    }

    /**
     * Gets the tag name of the state root.
     *
     * @return the tag name, null if unknown
     */
    @Nullable
    public String getTag() {
        return tag;
    }

    /**
     * Gets the id attribute of the state root.
     *
     * @return the id, null if absent
     */
    @Nullable
    public String getId() {
        return id;
    }

    /**
     * Gets the role attribute of the state root.
     *
     * @return the role, null if absent
     */
    @Nullable
    public String getRole() {
        return role;
    }

    /**
     * Gets the aria-label attribute of the state root.
     *
     * @return the aria label, null if absent
     */
    @Nullable
    public String getAriaLabel() {
        return ariaLabel;
    }

    /**
     * Gets the locator candidates of the state root in priority order.
     *
     * @return the locator candidates
     */
    public List<CaptureLocator> getLocators() {
        return locators;
    }
}
