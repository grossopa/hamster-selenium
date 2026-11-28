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

import static java.util.Objects.requireNonNull;

/**
 * A locator candidate emitted by the in-page capture agent, e.g. {@code css} {@code #save} or {@code cssPath}
 * {@code form > input}.
 *
 * @author Jack Yin
 * @since 1.19
 * @see CaptureElement
 */
public class CaptureLocator {

    private final String type;
    private final String value;

    /**
     * Constructs an instance with the locator type and value.
     *
     * @param type the locator type of the agent, e.g. {@code css}, {@code cssPath} or {@code text}, must not be null
     * @param value the locator value, must not be null
     */
    public CaptureLocator(String type, String value) {
        this.type = requireNonNull(type);
        this.value = requireNonNull(value);
    }

    /**
     * Gets the locator type of the agent.
     *
     * @return the locator type
     */
    public String getType() {
        return type;
    }

    /**
     * Gets the locator value.
     *
     * @return the locator value
     */
    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "CaptureLocator{" + "type='" + type + '\'' + ", value='" + value + '\'' + '}';
    }
}
