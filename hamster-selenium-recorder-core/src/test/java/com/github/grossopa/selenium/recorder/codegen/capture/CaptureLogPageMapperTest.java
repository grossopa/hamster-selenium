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

import com.github.grossopa.selenium.recorder.model.LocatorType;
import com.github.grossopa.selenium.recorder.model.PageElementModel;
import com.github.grossopa.selenium.recorder.model.PageModel;
import com.github.grossopa.selenium.recorder.model.StateModel;
import com.github.grossopa.selenium.recorder.page.ContextPathPageStrategy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for {@link CaptureLogPageMapper}.
 *
 * @author Jack Yin
 * @since 1.19
 */
class CaptureLogPageMapperTest {

    private final CaptureLogPageMapper testSubject = new CaptureLogPageMapper();

    @Test
    void mapsPageAndDeduplicatesRepeatedEvents() {
        CaptureLog log = new CaptureLog("chrome", "https://example.com/", List.of(
                event("click", "https://example.com/", element("input", "q", "q", null, css("#q"))),
                event("input", "https://example.com/", element("input", "q", "q", null, css("#q"))),
                event("click", "https://example.com/", element("button", "search-button", null, "Search",
                        css("#search-button"), css("button[name=\"go\"]")))));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        assertEquals(1, pages.size());
        PageModel home = pages.get(0);
        assertEquals("Home", home.getName());
        assertEquals("/", home.getPageKey());
        assertEquals(2, home.getElements().size());

        PageElementModel q = home.getElements().get(0);
        assertEquals("q", q.getFieldName());
        assertEquals(LocatorType.ID, q.getLocator().getType());
        assertEquals("q", q.getLocator().getValue());

        PageElementModel searchButton = home.getElements().get(1);
        assertEquals("searchButton", searchButton.getFieldName());
        assertEquals(LocatorType.ID, searchButton.getLocator().getType());
        assertEquals("search-button", searchButton.getLocator().getValue());
    }

    @Test
    void foldsNumericPathSegmentsIntoOnePage() {
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/user/123", element("button", "save", null, null, css("#save"))),
                event("click", "https://example.com/user/456", element("button", "cancel", null, null,
                        css("#cancel")))));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        assertEquals(1, pages.size());
        assertEquals("/user/{id}", pages.get(0).getPageKey());
        assertEquals("User", pages.get(0).getName());
        assertEquals(List.of("save", "cancel"),
                pages.get(0).getElements().stream().map(PageElementModel::getFieldName).toList());
    }

    @Test
    void generatesUniqueFieldNamesForAnonymousElements() {
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/list", element("div", null, null, null,
                        cssPath("div:nth-of-type(1)"))),
                event("click", "https://example.com/list", element("div", null, null, null,
                        cssPath("div:nth-of-type(2)")))));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        assertEquals(List.of("element", "element2"),
                pages.get(0).getElements().stream().map(PageElementModel::getFieldName).toList());
        assertEquals(LocatorType.CSS_SELECTOR, pages.get(0).getElements().get(0).getLocator().getType());
        assertEquals("div:nth-of-type(1)", pages.get(0).getElements().get(0).getLocator().getValue());
    }

    @Test
    void groupsStateHintEventsIntoStateModel() {
        CaptureState hint = state("div", "smoke-dialog", "dialog", "Smoke Dialog", css("#smoke-dialog"));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/", element("button", "open-dialog", null, null,
                        css("#open-dialog"))),
                eventWithHint("input", "https://example.com/", element("input", "dialog-note", null, null,
                        css("#dialog-note")), hint),
                eventWithHint("click", "https://example.com/", element("button", "dialog-ok", null, "OK",
                        css("#dialog-ok")), hint)));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        assertEquals(1, pages.size());
        PageModel page = pages.get(0);
        assertEquals(List.of("openDialog"),
                page.getElements().stream().map(PageElementModel::getFieldName).toList());
        assertEquals(1, page.getStates().size());

        StateModel state = page.getStates().get(0);
        assertEquals("smokeDialog", state.getName());
        assertEquals("ID:smoke-dialog", state.getStateKey());
        assertEquals(LocatorType.ID, state.getAnchor().getType());
        assertEquals("smoke-dialog", state.getAnchor().getValue());
        assertEquals(List.of("dialogNote", "dialogOk"),
                state.getElements().stream().map(PageElementModel::getFieldName).toList());
    }

    @Test
    void derivesStateNamesFromAriaLabelAndRole() {
        CaptureState labeled = state("div", null, null, "Confirm Dialog", css("[data-testid=\"confirm\"]"));
        CaptureState unlabeled = state("div", null, "alertdialog", null, css(".alert-dialog"));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                eventWithHint("click", "https://example.com/", element("button", "yes", null, null, css("#yes")),
                        labeled),
                eventWithHint("click", "https://example.com/", element("button", "no", null, null, css("#no")),
                        unlabeled)));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        assertEquals(List.of("confirmDialog", "alertdialog"),
                pages.get(0).getStates().stream().map(StateModel::getName).toList());
    }

    @Test
    void avoidsStateNameCollisionWithPageElements() {
        CaptureState hint = state("div", null, "dialog", null, css(".dialog"));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/", element("button", "dialog", null, null, css("#dialog"))),
                eventWithHint("click", "https://example.com/", element("button", "ok", null, null, css("#ok")),
                        hint)));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        assertEquals(List.of("dialog"), pages.get(0).getElements().stream()
                .map(PageElementModel::getFieldName).toList());
        assertEquals(List.of("dialog2"),
                pages.get(0).getStates().stream().map(StateModel::getName).toList());
    }

    @Test
    void skipsEventsWithoutElementLocatorOrCapturableUrl() {
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                new CaptureEvent("navigate", 1, "https://example.com/", "https://example.com/", null),
                event("click", "about:blank", element("button", "go", null, null, css("#go"))),
                event("click", "https://example.com/", element("button", null, null, null,
                        new CaptureLocator("text", "Search")))));

        assertTrue(testSubject.map(log, new ContextPathPageStrategy()).isEmpty());
    }

    private static CaptureEvent event(String type, String url, CaptureElement element) {
        return new CaptureEvent(type, 0, url, url, element);
    }

    private static CaptureEvent eventWithHint(String type, String url, CaptureElement element, CaptureState hint) {
        return new CaptureEvent(type, 0, url, url, element, null, hint);
    }

    private static CaptureState state(String tag, String id, String role, String ariaLabel,
            CaptureLocator... locators) {
        return new CaptureState(tag, id, role, ariaLabel, List.of(locators));
    }

    private static CaptureElement element(String tag, String id, String name, String text,
            CaptureLocator... locators) {
        return new CaptureElement(tag, id, name, text, List.of(locators));
    }

    private static CaptureLocator css(String selector) {
        return new CaptureLocator("css", selector);
    }

    private static CaptureLocator cssPath(String selector) {
        return new CaptureLocator("cssPath", selector);
    }
}
