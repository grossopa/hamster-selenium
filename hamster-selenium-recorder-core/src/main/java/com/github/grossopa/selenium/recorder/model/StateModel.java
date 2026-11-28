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
package com.github.grossopa.selenium.recorder.model;

import java.util.ArrayList;
import java.util.List;

import static java.util.Objects.requireNonNull;

/**
 * A temporary UI state of a {@link PageModel}, e.g. an open dialog or menu, identified by an anchor locator on its
 * root element. The elements captured within this state are grouped into this model and generated as a nested page
 * object class exposing an anchor visibility check.
 *
 * <p>States are derived from the capture log; the manual recorder does not create them.</p>
 *
 * @author Jack Yin
 * @since 1.19
 * @see PageModel
 */
public class StateModel {

    private final String name;
    private final String stateKey;
    private final LocatorCandidate anchor;
    private final List<PageElementModel> elements = new ArrayList<>();

    /**
     * Constructs an instance with the state name, its key and the anchor locator.
     *
     * @param name the display name of the state, also the base of the generated nested class and method name, must
     * not be null
     * @param stateKey the key identifying this state within the page, e.g. the anchor locator identity, must not be
     * null
     * @param anchor the locator of the state root element, must not be null
     */
    public StateModel(String name, String stateKey, LocatorCandidate anchor) {
        this.name = requireNonNull(name);
        this.stateKey = requireNonNull(stateKey);
        this.anchor = requireNonNull(anchor);
    }

    /**
     * Gets the display name of the state.
     *
     * @return the display name of the state
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the key identifying this state within the page.
     *
     * @return the state key
     */
    public String getStateKey() {
        return stateKey;
    }

    /**
     * Gets the locator of the state root element.
     *
     * @return the anchor locator
     */
    public LocatorCandidate getAnchor() {
        return anchor;
    }

    /**
     * Gets the elements captured within this state.
     *
     * @return the captured elements
     */
    public List<PageElementModel> getElements() {
        return elements;
    }

    /**
     * Adds an element to this state, the element is ignored if a field with the same name already exists.
     *
     * @param element the element to add
     * @return true if the element is added, false if a field with the same name already exists
     */
    public boolean addElement(PageElementModel element) {
        requireNonNull(element);
        if (hasField(element.getFieldName())) {
            return false;
        }
        return elements.add(element);
    }

    /**
     * Checks whether a field with the given name already exists in this state.
     *
     * @param fieldName the field name to check
     * @return true if the field exists
     */
    public boolean hasField(String fieldName) {
        return elements.stream().anyMatch(e -> e.getFieldName().equals(fieldName));
    }

    @Override
    public String toString() {
        return "StateModel{" + "name='" + name + '\'' + ", stateKey='" + stateKey + '\'' + ", anchor=" + anchor
                + ", elements=" + elements.size() + '}';
    }
}
