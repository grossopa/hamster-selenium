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
package com.github.grossopa.selenium.recorder.session;

import com.github.grossopa.selenium.recorder.codegen.PageObjectGenerator;
import com.github.grossopa.selenium.recorder.component.ComponentDetector;
import com.github.grossopa.selenium.recorder.config.ComponentFramework;
import com.github.grossopa.selenium.recorder.config.RecorderConfig;
import com.github.grossopa.selenium.recorder.model.DetectedComponent;
import com.github.grossopa.selenium.recorder.model.LocatorCandidate;
import com.github.grossopa.selenium.recorder.model.LocatorType;
import com.github.grossopa.selenium.recorder.model.PageElementModel;
import com.github.grossopa.selenium.recorder.model.PageModel;
import com.github.grossopa.selenium.recorder.model.ScannedElement;
import com.github.grossopa.selenium.recorder.monitor.RecorderEvent;
import com.github.grossopa.selenium.recorder.monitor.RecorderEventType;
import com.github.grossopa.selenium.recorder.page.PageIdentificationStrategy;
import com.github.grossopa.selenium.recorder.scan.ElementScanner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.withSettings;

/**
 * Tests for {@link RecorderSession}
 *
 * @author Jack Yin
 * @since 1.15
 */
class RecorderSessionTest {

    WebDriver rawDriver = mock(WebDriver.class, withSettings().extraInterfaces(JavascriptExecutor.class));
    ElementScanner scanner = mock(ElementScanner.class);
    ComponentDetector detector = mock(ComponentDetector.class);
    PageObjectGenerator generator = mock(PageObjectGenerator.class);
    WebElement webElement = mock(WebElement.class);
    AtomicReference<String> currentUrl = new AtomicReference<>("http://localhost/user/login");
    RecorderConfig config = RecorderConfig.builder().build();

    DetectedComponent detected = new DetectedComponent(ComponentFramework.MUI, "TextField", "MuiTextField",
            "com.github.grossopa.selenium.component.mui.v4.inputs.MuiTextField", "toTextField", false);

    LocatorCandidate candidate = new LocatorCandidate(LocatorType.ID, "username", LocatorCandidate.PRIORITY_ID,
            "by id \"username\"");

    RecorderSession testSubject;

    @BeforeEach
    void setUp() {
        when(rawDriver.getCurrentUrl()).thenAnswer(invocation -> currentUrl.get());
        when(((JavascriptExecutor) rawDriver).executeScript(anyString())).thenReturn(1);
        testSubject = new RecorderSession(rawDriver, config, scanner, List.of(detector), generator);
    }

    @Test
    void testConstructorClassifiesCurrentUrl() {
        assertNotNull(testSubject.getDriver());
        assertEquals(config, testSubject.getConfig());
        assertEquals(1, testSubject.getPages().size());
        assertEquals("UserLogin", testSubject.getCurrentPage().getName());
        assertEquals("/user/login", testSubject.getCurrentPage().getPageKey());
    }

    @Test
    void testScanDetectsComponents() {
        ScannedElement scanned = new ScannedElement(0, "input", Map.of("id", "username"), "", List.of(candidate));
        when(scanner.scan(any())).thenReturn(List.of(scanned));
        when(rawDriver.findElement(any(By.class))).thenReturn(webElement);
        when(detector.detect(any(), any())).thenReturn(Optional.of(detected));

        List<ScannedElement> result = testSubject.scan();
        assertEquals(1, result.size());
        assertEquals(detected, result.get(0).getDetectedComponent());
        assertEquals(result, testSubject.getScannedElements());
    }

    @Test
    void testSelect() {
        stubScan();
        testSubject.scan();
        PageElementModel selected = testSubject.select(0, "username");
        assertEquals("username", selected.getFieldName());
        assertEquals(candidate, selected.getLocator());
        assertTrue(testSubject.getCurrentPage().hasField("username"));
    }

    @Test
    void testSelectWithNonUniqueLocatorFallsBackToNextUniqueNonListLocator() {
        LocatorCandidate textCandidate = new LocatorCandidate(LocatorType.XPATH,
                "//button[normalize-space()='Click']", LocatorCandidate.PRIORITY_TEXT, "by text \"Click\"");
        LocatorCandidate indexedCandidate = new LocatorCandidate(LocatorType.CSS_SELECTOR,
                "#form > button:nth-of-type(1)", LocatorCandidate.PRIORITY_INDEXED_SIBLING,
                "by indexed sibling #1");
        LocatorCandidate listCandidate = new LocatorCandidate(LocatorType.CSS_SELECTOR, ".MuiButton-root",
                LocatorCandidate.PRIORITY_SIBLING_LIST, "by sibling list", true);
        // candidate (id) is non-unique, text is also non-unique, indexed is unique
        ScannedElement scanned = new ScannedElement(0, "button", Map.of(), "Click",
                List.of(candidate, textCandidate, indexedCandidate, listCandidate));
        when(scanner.scan(any())).thenReturn(List.of(scanned));
        when(rawDriver.findElement(any(By.class))).thenReturn(webElement);
        when(detector.detect(any(), any())).thenReturn(Optional.empty());
        // first call (candidate id) returns 3, second call (text) returns 3, third call (indexed) returns 1
        when(((JavascriptExecutor) rawDriver).executeScript(anyString()))
                .thenReturn(3).thenReturn(3).thenReturn(1);

        testSubject.scan();
        PageElementModel selected = testSubject.select(0, "btn");
        // should fall back to the indexed sibling locator (first unique non-list)
        assertSame(indexedCandidate, selected.getLocator());
    }

    @Test
    void testSelectWithNonUniqueLocatorFallsBackToListLocator() {
        LocatorCandidate listCandidate = new LocatorCandidate(LocatorType.CSS_SELECTOR, ".MuiButton-root",
                LocatorCandidate.PRIORITY_SIBLING_LIST, "by sibling list", true);
        ScannedElement scanned = new ScannedElement(0, "button", Map.of(), "Click",
                List.of(candidate, listCandidate));
        when(scanner.scan(any())).thenReturn(List.of(scanned));
        when(rawDriver.findElement(any(By.class))).thenReturn(webElement);
        when(detector.detect(any(), any())).thenReturn(Optional.empty());
        // verifyLocatorCount returns 2 (non-unique)
        when(((JavascriptExecutor) rawDriver).executeScript(anyString())).thenReturn(2);

        testSubject.scan();
        PageElementModel selected = testSubject.select(0, "buttons");
        assertSame(listCandidate, selected.getLocator());
    }

    @Test
    void testSelectWithDuplicateFieldName() {
        stubScan();
        testSubject.scan();
        testSubject.select(0, "username");
        assertThrows(IllegalArgumentException.class, () -> testSubject.select(0, "username"));
    }

    @Test
    void testSelectWithInvalidIndex() {
        assertThrows(IllegalArgumentException.class, () -> testSubject.select(9, "username"));
    }

    @Test
    void testSelectWithInvalidFieldName() {
        stubScan();
        testSubject.scan();
        assertThrows(IllegalArgumentException.class, () -> testSubject.select(0, "9bad"));
        assertThrows(IllegalArgumentException.class, () -> testSubject.select(0, "bad-name"));
    }

    @Test
    void testNewPageAndUsePage() {
        PageModel custom = testSubject.newPage("Custom");
        assertEquals("Custom", custom.getName());
        // the page key is derived from the current url via the strategy
        assertEquals("/user/login", custom.getPageKey());
        assertEquals(custom, testSubject.getCurrentPage());
        assertEquals(2, testSubject.getPages().size());

        PageModel original = testSubject.usePage("UserLogin");
        assertEquals(original, testSubject.getCurrentPage());
        assertThrows(IllegalArgumentException.class, () -> testSubject.usePage("unknown"));
    }

    @Test
    void testSetPageStrategy() {
        PageIdentificationStrategy strategy = mock(PageIdentificationStrategy.class);
        testSubject.setPageStrategy(strategy);
        assertEquals(strategy, config.getPageStrategy());
    }

    @Test
    void testGenerateDelegates() {
        List<Path> files = List.of(Path.of("a.java"));
        when(generator.generate(any(), any())).thenReturn(files);
        assertEquals(files, testSubject.generate());
        verify(generator).generate(testSubject.getPages(), config);
    }

    @Test
    void testPageChangedOnNavigation() {
        List<RecorderEvent> events = new ArrayList<>();
        testSubject.addEventListener(events::add);

        currentUrl.set("http://localhost/order/list");
        testSubject.getDriver().get("http://localhost/order/list");

        assertEquals(2, testSubject.getPages().size());
        assertEquals("OrderList", testSubject.getCurrentPage().getName());
        assertTrue(events.stream().anyMatch(event -> event.getType() == RecorderEventType.NAVIGATION));
        assertTrue(events.stream().anyMatch(event -> event.getType() == RecorderEventType.PAGE_CHANGED));
    }

    @Test
    void testClose() {
        testSubject.close();
        verify(rawDriver).quit();
    }

    @Test
    void testTwoArgConstructor() {
        RecorderSession session = new RecorderSession(rawDriver, config);
        assertNotNull(session.getDriver());
        assertNotNull(session.getConfig());
        session.close();
    }

    @Test
    void testSelectWithNoLocatorCandidates() {
        ScannedElement scanned = new ScannedElement(0, "div", Map.of(), "", List.of());
        when(scanner.scan(any())).thenReturn(List.of(scanned));
        testSubject.scan();
        assertThrows(IllegalArgumentException.class, () -> testSubject.select(0, "field"));
    }

    @Test
    void testSelectWithNonUniqueNonListLocatorNoFallback() {
        ScannedElement scanned = new ScannedElement(0, "button", Map.of(), "Click", List.of(candidate));
        when(scanner.scan(any())).thenReturn(List.of(scanned));
        when(rawDriver.findElement(any(By.class))).thenReturn(webElement);
        when(detector.detect(any(), any())).thenReturn(Optional.empty());
        // verifyLocatorCount returns 3 (non-unique), no list locator available
        when(((JavascriptExecutor) rawDriver).executeScript(anyString())).thenReturn(3);

        testSubject.scan();
        PageElementModel selected = testSubject.select(0, "btn");
        // should still use the original best locator
        assertSame(candidate, selected.getLocator());
    }

    @Test
    void testSelectWithInvalidIndexAfterScan() {
        stubScan();
        testSubject.scan();
        // index 99 does not exist in scan result
        assertThrows(IllegalArgumentException.class, () -> testSubject.select(99, "field"));
    }

    @Test
    void testDetectComponentWithEmptyDetectors() {
        RecorderSession session = new RecorderSession(rawDriver, config, scanner, List.of(), generator);
        ScannedElement scanned = new ScannedElement(0, "input", Map.of("id", "test"), "", List.of(candidate));
        when(scanner.scan(any())).thenReturn(List.of(scanned));
        session.scan();
        // no detection should happen, no exception
        assertEquals(null, scanned.getDetectedComponent());
        session.close();
    }

    @Test
    void testDetectComponentWithDetectionFailure() {
        ScannedElement scanned = new ScannedElement(0, "input", Map.of("id", "test"), "", List.of(candidate));
        when(scanner.scan(any())).thenReturn(List.of(scanned));
        when(rawDriver.findElement(any(By.class))).thenThrow(new RuntimeException("stale element"));
        testSubject.scan();
        // detection failure should be silently ignored
        assertEquals(null, scanned.getDetectedComponent());
    }

    @Test
    void testVerifyLocatorCountWithNonNumberResult() {
        ScannedElement scanned = new ScannedElement(0, "button", Map.of(), "Click", List.of(candidate));
        when(scanner.scan(any())).thenReturn(List.of(scanned));
        when(rawDriver.findElement(any(By.class))).thenReturn(webElement);
        when(detector.detect(any(), any())).thenReturn(Optional.empty());
        // verifyLocatorCount returns non-Number → treated as 0
        when(((JavascriptExecutor) rawDriver).executeScript(anyString())).thenReturn("not a number");

        testSubject.scan();
        PageElementModel selected = testSubject.select(0, "btn");
        assertSame(candidate, selected.getLocator());
    }

    @Test
    void testVerifyLocatorCountWithException() {
        ScannedElement scanned = new ScannedElement(0, "button", Map.of(), "Click", List.of(candidate));
        when(scanner.scan(any())).thenReturn(List.of(scanned));
        when(rawDriver.findElement(any(By.class))).thenReturn(webElement);
        when(detector.detect(any(), any())).thenReturn(Optional.empty());
        // verifyLocatorCount throws → treated as 0
        when(((JavascriptExecutor) rawDriver).executeScript(anyString())).thenThrow(new RuntimeException("js error"));

        testSubject.scan();
        PageElementModel selected = testSubject.select(0, "btn");
        assertSame(candidate, selected.getLocator());
    }

    private void stubScan() {
        ScannedElement scanned = new ScannedElement(0, "input", Map.of("id", "username"), "", List.of(candidate));
        when(scanner.scan(any())).thenReturn(List.of(scanned));
        when(rawDriver.findElement(any(By.class))).thenReturn(webElement);
        when(detector.detect(any(), any())).thenReturn(Optional.of(detected));
    }
}
