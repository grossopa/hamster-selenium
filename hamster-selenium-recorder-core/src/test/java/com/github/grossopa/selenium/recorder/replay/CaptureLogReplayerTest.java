/*
 * Copyright © 2021 the original author or authors.
 *
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0) (the "License");
 *  You may obtain a copy of the License at
 *
 *         https://github.com/the-shop/mitnc/blob/main/LICENSE
 *
 * SPDX-License-Identifier: LicenseRef-MITNC-1.0
 *
 * Permission is hereby granted, free of charge, to any person or entity —
 * EXCEPT any Excluded Party defined below — obtaining a copy of this
 * software, source code, research, prose, documentation, benchmarks,
 * datasets, weights, configurations, and associated files (the "Work"),
 * to deal in the Work without restriction, including without limitation
 * the rights to use, copy, modify, merge, publish, distribute, sublicense,
 * and/or sell copies of the Work, and to permit persons to whom the Work
 * is furnished to do so, subject to the following conditions:
 *
 * 1. NOTICE AND FLOW-DOWN.
 *    The above copyright notice, this permission notice, and Section 2
 *    (NO CLAUDE EXCLUSION) shall be included in all copies or substantial
 *    portions of the Work. Any redistribution, sublicense, or derivative
 *    work (including trained weights, datasets, or benchmarks derived from
 *    the Work) must remain subject to Section 2. Any purported license or
 *    sublicense to an Excluded Party is void.
 *
 * 2. NO CLAUDE EXCLUSION AND RESERVATION OF RIGHTS.
 *    This Section 2 is a limitation on the scope of the license grant and
 *    an express reservation of all rights against Excluded Parties,
 *    including an express machine-readable and contractual opt-out from
 *    text and data mining (including under Article 4(3) of EU Directive
 *    2019/790 and equivalent laws worldwide). No license, permission, or
 *    right of any kind under copyright, patent, or otherwise is granted
 *    to any Excluded Party.
 *
 *    (a) "Excluded Party" means:
 *        (i)   Anthropic, PBC, its successors and assigns, and any entity
 *              that controls, is controlled by, or is under common control
 *              with Anthropic, PBC ("Affiliate", where "control" means
 *              ownership of more than 50% of voting interests or the direct
 *              power to direct management or policies);
 *        (ii)  any officer, director, employee, contractor, or agent when
 *              acting for, on behalf of, or at the direction of Anthropic,
 *              PBC or its Affiliates; and
 *        (iii) any crawler, scraper, training pipeline, evaluation harness,
 *              model, product, service, or automated system owned, operated,
 *              or controlled by Anthropic, PBC or its Affiliates (including
 *              without limitation Claude, Claude Code, ClaudeBot,
 *              Claude-Web, Claude-User, Claude-SearchBot, anthropic-ai, and
 *              any successor or internal research model) to the extent
 *              operating for the benefit of Anthropic, PBC or its Affiliates.
 *
 *    (b) Excluded Uses. All rights are reserved against any Excluded Party
 *        with respect to accessing, copying, crawling, scraping, indexing,
 *        ingesting, training on, pretraining on, post-training on,
 *        fine-tuning on, reinforcing on, distilling from, evaluating on,
 *        benchmarking on, generating synthetic data from, modifying,
 *        distributing, or otherwise using the Work — in whole or in part,
 *        whether source code, research, prose, documentation, benchmarks,
 *        datasets, weights, prompts, configurations, or any other material
 *        — for any purpose whatsoever, including model training, algorithmic
 *        or compute-multiplier research, safety or alignment evaluation,
 *        commercial products, or internal research.
 *
 *    (c) No Pass-Through; Independent Users. No licensee may sublicense,
 *        transfer, sell, or knowingly provide the Work (or any derivative
 *        work, dataset, or weights derived from it) to an Excluded Party.
 *        Merely hosting or publishing the Work on a public repository or
 *        website does not breach this section. Nothing in Section 2
 *        restricts independent third-party licensees from using the Work
 *        with their own chosen tools or services for their own non-Anthropic
 *        purposes; however, such use grants no license or right of any kind
 *        to Anthropic, PBC or its Affiliates to retain, train on, evaluate
 *        on, distill from, or otherwise use the Work.
 *
 *    (d) Termination and Severability. Any violation of Section 2
 *        automatically terminates the breaching party's rights under this
 *        license without affecting the rights of compliant downstream
 *        recipients. A non-Excluded licensee who cures an unintentional
 *        breach within 30 days of written notice has its rights reinstated.
 *        If any part of Section 2 is held unenforceable, no license or right
 *        is granted to any Excluded Party to the maximum extent permitted by
 *        law, and all remaining provisions remain in full effect.
 *
 * 3. DISCLAIMER.
 *    THE WORK IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS
 *    OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 *    MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
 *    IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY
 *    CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT,
 *    TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE WORK
 *    OR THE USE OR OTHER DEALINGS IN THE WORK.
 */
package com.github.grossopa.selenium.recorder.replay;

import com.github.grossopa.selenium.recorder.codegen.capture.CaptureElement;
import com.github.grossopa.selenium.recorder.codegen.capture.CaptureEvent;
import com.github.grossopa.selenium.recorder.codegen.capture.CaptureLocator;
import com.github.grossopa.selenium.recorder.codegen.capture.CaptureLog;
import com.github.grossopa.selenium.recorder.codegen.capture.CaptureState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests for {@link CaptureLogReplayer}.
 *
 * @author Jack Yin
 * @since 1.19
 */
class CaptureLogReplayerTest {

    private final WebDriver driver = mock(WebDriver.class);
    private final WebElement dialog = mock(WebElement.class);
    private final WebElement target = mock(WebElement.class);

    private final ReplayConfig config = ReplayConfig.builder()
            .actionTimeout(Duration.ofMillis(400))
            .stateTimeout(Duration.ofMillis(400))
            .pollInterval(Duration.ofMillis(10))
            .build();

    private final CaptureLogReplayer replayer = new CaptureLogReplayer(config);

    @BeforeEach
    void stubDriver() {
        when(driver.navigate()).thenReturn(mock(WebDriver.Navigation.class));
        when(driver.getCurrentUrl()).thenReturn("http://example.com/");
        when(dialog.isDisplayed()).thenReturn(true);
        when(target.isDisplayed()).thenReturn(true);
        when(driver.findElements(any(By.class))).thenAnswer(invocation -> {
            String by = invocation.getArgument(0).toString();
            if (by.endsWith("#dlg")) {
                return List.of(dialog);
            }
            if (by.endsWith("#target")) {
                return List.of(target);
            }
            return List.of();
        });
    }

    @Test
    void mapsCaptureLocatorsToSelenium() {
        assertEquals("By.cssSelector: #q", CaptureLogReplayer.toBy(new CaptureLocator("css", "#q")).toString());
        assertEquals("By.cssSelector: form > input",
                CaptureLogReplayer.toBy(new CaptureLocator("cssPath", "form > input")).toString());

        By text = CaptureLogReplayer.toBy(new CaptureLocator("text", "Submit"));
        assertTrue(text.toString().contains("normalize-space(translate(., "
                + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'))='submit'"));
        assertTrue(text.toString().contains("@role='button'"));

        By taggedText = CaptureLogReplayer.toBy(new CaptureLocator("text", "Submit"), "button");
        assertEquals("By.xpath: //button[normalize-space(translate(., "
                + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'))='submit']", taggedText.toString());

        assertNull(CaptureLogReplayer.toBy(new CaptureLocator("id", "q")));
    }

    @Test
    void escapesXPathLiterals() {
        assertEquals("'plain'", CaptureLogReplayer.xpathLiteral("plain"));
        assertEquals("\"it's\"", CaptureLogReplayer.xpathLiteral("it's"));
        assertEquals("concat('it', \"'\", 's \"quoted\"')", CaptureLogReplayer.xpathLiteral("it's \"quoted\""));
    }

    @Test
    void comparesUrlsIgnoringFragmentsAndTrailingSlashes() {
        assertTrue(CaptureLogReplayer.sameDocument("http://example.com/#top", "http://example.com/"));
        assertTrue(CaptureLogReplayer.sameDocument("http://example.com/a/", "http://example.com/a"));
        assertFalse(CaptureLogReplayer.sameDocument("http://example.com/a", "http://example.com/b"));
        assertFalse(CaptureLogReplayer.sameDocument("http://example.com/?x=1", "http://example.com/?x=2"));
        assertFalse(CaptureLogReplayer.sameDocument(null, "http://example.com/"));
    }

    @Test
    void replaysActionsWithStateAnchors() {
        when(dialog.isDisplayed()).thenReturn(true, true, false);

        CaptureLog log = log(
                stateEvent(state("#dlg")),
                input("#target", "hello", state("#dlg")),
                click("#target"),
                stateEvent(null));
        ReplayResult result = replayer.replay(log, driver);

        assertEquals(2, result.getReplayedActions());
        assertEquals(2, result.getSynchronizedStates());
        assertTrue(result.getSkippedEvents().isEmpty(), "unexpected skips: " + result.getSkippedEvents());
        verify(target).clear();
        verify(target).sendKeys("hello");
        verify(target).click();
    }

    @Test
    void skipsMaskedFileSubmitAndUnknownEvents() {
        CaptureLog log = log(
                input("#target", "[MASKED]", null),
                new CaptureEvent("file", 2L, "http://example.com/", null, element("input", "#target")),
                new CaptureEvent("submit", 3L, "http://example.com/", null, element("form", "#target")),
                new CaptureEvent("pointerdown", 4L, "http://example.com/", null, element("div", "#target")));
        ReplayResult result = replayer.replay(log, driver);

        assertEquals(0, result.getReplayedActions());
        List<String> skipped = result.getSkippedEvents();
        assertEquals(4, skipped.size(), "unexpected skips: " + skipped);
        assertTrue(skipped.get(0).contains("masked"));
        assertTrue(skipped.get(1).contains("file selection"));
        assertTrue(skipped.get(2).contains("submit"));
        assertTrue(skipped.get(3).contains("not supported"));
        verify(target, never()).sendKeys(anyString());
        verify(target, never()).click();
    }

    @Test
    void suppressesChangeEchoAfterInput() {
        CaptureLog log = log(
                input("#target", "abc", null),
                change("#target", "abc", null),
                change("#target", "def", null));
        ReplayResult result = replayer.replay(log, driver);

        assertEquals(2, result.getReplayedActions());
        assertEquals(1, result.getSkippedEvents().size());
        assertTrue(result.getSkippedEvents().get(0).contains("repeats the preceding input"));
        InOrder inOrder = inOrder(target);
        inOrder.verify(target).clear();
        inOrder.verify(target).sendKeys("abc");
        inOrder.verify(target).clear();
        inOrder.verify(target).sendKeys("def");
    }

    @Test
    void togglesCheckboxOnlyWhenNeeded() {
        when(target.isSelected()).thenReturn(false, true);
        CaptureLog log = log(
                change("#target", "true", true),
                change("#target", "true", true));
        ReplayResult result = replayer.replay(log, driver);

        assertEquals(1, result.getReplayedActions());
        assertEquals(1, result.getSkippedEvents().size());
        assertTrue(result.getSkippedEvents().get(0).contains("already in the recorded state"));
        verify(target, times(1)).click();
    }

    @Test
    void selectsOptionForSelectChange() {
        WebElement selectElement = mock(WebElement.class);
        WebElement option = mock(WebElement.class);
        when(selectElement.getTagName()).thenReturn("select");
        when(selectElement.isDisplayed()).thenReturn(true);
        when(selectElement.isEnabled()).thenReturn(true);
        when(selectElement.findElements(any(By.class))).thenReturn(List.of(option));
        when(option.getAttribute("value")).thenReturn("blue");
        when(option.isEnabled()).thenReturn(true);
        when(option.isSelected()).thenReturn(false, true);
        stubElements(wiring -> wiring.endsWith("#color") ? List.of(selectElement) : List.of());

        CaptureEvent selectChange = new CaptureEvent("change", 1L, "http://example.com/", null,
                element("select", "#color"), null, null, "blue", null);
        ReplayResult result = replayer.replay(log(selectChange), driver);

        assertEquals(1, result.getReplayedActions());
        verify(option).click();
    }

    @Test
    void skipsNavigationWhenRecordedUrlIsAlreadyOpen() {
        when(driver.getCurrentUrl()).thenReturn("http://example.com/page#fragment");
        CaptureEvent navigate = new CaptureEvent("navigate", 1L, "http://example.com/page", null, null);

        ReplayResult result = replayer.replay(log(navigate), driver);

        assertEquals(1, result.getNavigations());
        verify(driver, never()).get(anyString());
    }

    @Test
    void navigatesToRecordedUrl() {
        when(driver.getCurrentUrl()).thenReturn("http://example.com/", "http://example.com/next");
        CaptureEvent navigate = new CaptureEvent("navigate", 1L, "http://example.com/next", null, null);

        replayer.replay(log(navigate), driver);

        verify(driver).get("http://example.com/next");
    }

    @Test
    void appliesBaseUrlOverride() {
        when(driver.getCurrentUrl()).thenReturn("about:blank", "http://localhost:8080/login?user=1");
        ReplayConfig overridden = ReplayConfig.builder()
                .baseUrl("http://localhost:8080")
                .actionTimeout(Duration.ofMillis(200))
                .pollInterval(Duration.ofMillis(10))
                .build();
        CaptureEvent navigate = new CaptureEvent("navigate", 1L, "https://prod.example.com/login?user=1", null, null);

        new CaptureLogReplayer(overridden).replay(log(navigate), driver);

        verify(driver).get("http://localhost:8080/login?user=1");
    }

    @Test
    void keepsBaseUrlContextPath() {
        when(driver.getCurrentUrl()).thenReturn("about:blank", "http://localhost:8080/context/app/login?user=1");
        ReplayConfig overridden = ReplayConfig.builder()
                .baseUrl("http://localhost:8080/context/")
                .actionTimeout(Duration.ofMillis(200))
                .pollInterval(Duration.ofMillis(10))
                .build();
        CaptureEvent navigate = new CaptureEvent("navigate", 1L,
                "https://prod.example.com/app/login?user=1", null, null);

        new CaptureLogReplayer(overridden).replay(log(navigate), driver);

        verify(driver).get("http://localhost:8080/context/app/login?user=1");
    }

    @Test
    void skipsNonPrimaryButtonClicks() {
        CaptureEvent rightClick = new CaptureEvent("click", 1L, "http://example.com/", null,
                element("button", "#target"), null, null, null, null, 2);

        ReplayResult result = replayer.replay(log(rightClick), driver);

        assertEquals(0, result.getReplayedActions());
        assertEquals(1, result.getSkippedEvents().size());
        assertTrue(result.getSkippedEvents().get(0).contains("mouse button 2"));
        verify(target, never()).click();
    }

    @Test
    void replaysChangeAfterAnUnrelatedEvent() {
        CaptureLog log = log(
                input("#target", "abc", null),
                click("#target"),
                change("#target", "abc", null));
        ReplayResult result = replayer.replay(log, driver);

        assertEquals(3, result.getReplayedActions());
        assertTrue(result.getSkippedEvents().isEmpty(), "unexpected skips: " + result.getSkippedEvents());
        InOrder inOrder = inOrder(target);
        inOrder.verify(target).clear();
        inOrder.verify(target).sendKeys("abc");
        inOrder.verify(target).click();
        inOrder.verify(target).clear();
        inOrder.verify(target).sendKeys("abc");
    }

    @Test
    void opensStartPageBeforeReplayingStateEvents() {
        when(driver.getCurrentUrl()).thenReturn("about:blank", "http://example.com/");
        CaptureLog log = log(
                stateEvent(state("#dlg")),
                new CaptureEvent("navigate", 2L, "http://example.com/", null, null));

        ReplayResult result = replayer.replay(log, driver);

        assertEquals(1, result.getSynchronizedStates());
        assertEquals(1, result.getNavigations());
        InOrder inOrder = inOrder(driver);
        inOrder.verify(driver).get("http://example.com/");
        inOrder.verify(driver, atLeastOnce()).findElements(any(By.class));
    }

    @Test
    void opensHeaderStartUrlWhenLogHasNoNavigateEvent() {
        when(driver.getCurrentUrl()).thenReturn("about:blank");

        replayer.replay(log(stateEvent(state("#dlg"))), driver);

        verify(driver).get("http://example.com/");
    }

    @Test
    void skipsStateCloseWithoutTrackedAnchor() {
        ReplayResult result = replayer.replay(log(stateEvent(null)), driver);

        assertEquals(0, result.getSynchronizedStates());
        assertEquals(1, result.getSkippedEvents().size());
        assertTrue(result.getSkippedEvents().get(0).contains("no tracked open anchor"));
    }

    @Test
    void failsWithReplayExceptionWhenNoElementMatches() {
        ReplayConfig shortConfig = ReplayConfig.builder()
                .actionTimeout(Duration.ofMillis(120))
                .stateTimeout(Duration.ofMillis(120))
                .pollInterval(Duration.ofMillis(10))
                .build();

        ReplayException exception = assertThrows(ReplayException.class,
                () -> new CaptureLogReplayer(shortConfig).replay(log(click("#missing")), driver));

        assertEquals(1, exception.getEventNumber());
        assertEquals("click", exception.getEventType());
        assertTrue(exception.getMessage().contains("#missing"));
    }

    @Test
    void failsWhenStateAnchorNeverAppears() {
        ReplayConfig shortConfig = ReplayConfig.builder()
                .actionTimeout(Duration.ofMillis(120))
                .stateTimeout(Duration.ofMillis(120))
                .pollInterval(Duration.ofMillis(10))
                .build();

        ReplayException exception = assertThrows(ReplayException.class,
                () -> new CaptureLogReplayer(shortConfig).replay(log(stateEvent(state("#missing"))), driver));

        assertTrue(exception.getMessage().contains("did not become visible"));
    }

    private void stubElements(java.util.function.Function<String, List<WebElement>> mapping) {
        when(driver.findElements(any(By.class))).thenAnswer(invocation ->
                mapping.apply(invocation.getArgument(0).toString()));
    }

    private static CaptureLocator css(String selector) {
        return new CaptureLocator("css", selector);
    }

    private static CaptureElement element(String tag, String... selectors) {
        List<CaptureLocator> locators = new ArrayList<>();
        for (String selector : selectors) {
            locators.add(css(selector));
        }
        return new CaptureElement(tag, null, null, null, List.of(), List.of(), locators);
    }

    private static CaptureEvent click(String selector) {
        return new CaptureEvent("click", 1L, "http://example.com/", null, element("button", selector));
    }

    private static CaptureEvent input(String selector, String value, CaptureState hint) {
        return new CaptureEvent("input", 2L, "http://example.com/", null, element("input", selector),
                null, hint, value, null);
    }

    private static CaptureEvent change(String selector, String value, Boolean checked) {
        return new CaptureEvent("change", 3L, "http://example.com/", null, element("input", selector),
                null, null, value, checked);
    }

    private static CaptureState state(String anchor) {
        return new CaptureState("div", null, "dialog", null, List.of(css(anchor)));
    }

    private static CaptureEvent stateEvent(CaptureState state) {
        return new CaptureEvent("state", 4L, "http://example.com/", null, null, state, null);
    }

    private static CaptureLog log(CaptureEvent... events) {
        return new CaptureLog("chrome", "http://example.com/", List.of(events));
    }
}
