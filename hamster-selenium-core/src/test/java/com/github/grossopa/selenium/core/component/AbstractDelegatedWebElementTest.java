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
package com.github.grossopa.selenium.core.component;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.remote.RemoteWebElement;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link AbstractDelegatedWebElement}
 *
 * @author Jack Yin
 * @since 1.0
 */
class AbstractDelegatedWebElementTest {

    AbstractDelegatedWebElement testSubject;

    RemoteWebElement element;

    @BeforeEach
    void setUp() {
        element = mock(RemoteWebElement.class);
        testSubject = new AbstractDelegatedWebElement(element) {

        };
    }

    @Test
    void constructor() {
        WebComponent mockComponent = mock(WebComponent.class);
        when(mockComponent.getWrappedElement()).thenReturn(element);
        testSubject = new AbstractDelegatedWebElement(mockComponent) {
        };

        assertSame(testSubject.element, element);
    }

    @Test
    void click() {
        testSubject.click();
        verify(element, only()).click();
    }

    @Test
    void submit() {
        testSubject.submit();
        verify(element, only()).submit();
    }

    @Test
    void sendKeys() {
        testSubject.sendKeys(Keys.END);
        verify(element, only()).sendKeys(Keys.END);
    }

    @Test
    void clear() {
        testSubject.clear();
        verify(element, only()).clear();
    }

    @Test
    void getTagName() {
        when(element.getTagName()).thenReturn("tag-name");
        assertEquals("tag-name", testSubject.getTagName());
    }

    @Test
    void getDomAttribute() {
        when(element.getDomAttribute("attribute-1")).thenReturn("some-value");
        assertEquals("some-value", testSubject.getDomAttribute("attribute-1"));
    }

    @Test
    void isSelected() {
        when(element.isSelected()).thenReturn(true);
        assertTrue(testSubject.isSelected());
    }

    @Test
    void isEnabled() {
        when(element.isEnabled()).thenReturn(true);
        assertTrue(testSubject.isEnabled());
    }

    @Test
    void getText() {
        when(element.getText()).thenReturn("some-text");
        assertEquals("some-text", testSubject.getText());
    }

    @Test
    void findElements() {
        testSubject.findElements(mock(By.class));
        verify(element, only()).findElements(any());
    }

    @Test
    void findElement() {
        testSubject.findElement(mock(By.class));
        verify(element, only()).findElement(any());
    }

    @Test
    void isDisplayed() {
        testSubject.isDisplayed();
        verify(element, only()).isDisplayed();
    }

    @Test
    void getLocation() {
        testSubject.getLocation();
        verify(element, only()).getLocation();
    }

    @Test
    void getSize() {
        testSubject.getSize();
        verify(element, only()).getSize();
    }

    @Test
    void getRect() {
        testSubject.getRect();
        verify(element, only()).getRect();
    }

    @Test
    void getCssValue() {
        testSubject.getCssValue("some-property");
        verify(element, only()).getCssValue("some-property");
    }

    @Test
    void getScreenshotAs() {
        testSubject.getScreenshotAs(OutputType.BASE64);
        verify(element, only()).getScreenshotAs(OutputType.BASE64);
    }

    @Test
    void getCoordinates() {
        testSubject.getCoordinates();
        verify(element, only()).getCoordinates();
    }

    @Test
    void getWrappedDriver() {
        testSubject.getWrappedDriver();
        verify(element, only()).getWrappedDriver();
    }

    @Test
    void testToString() {
        assertEquals("AbstractDelegatedWebElement{element=" + element.toString() + "}", testSubject.toString());
    }

    @Test
    @SuppressWarnings("all")
    void testEqualsSame() {
        assertTrue(testSubject.equals(testSubject));
    }

    @Test
    @SuppressWarnings("all")
    void testEqualsNull() {
        assertFalse(testSubject.equals(null));
    }

    @Test
    @SuppressWarnings("all")
    void testEqualsOther() {
        assertFalse(testSubject.equals(new Exception()));
    }

    @Test
    void getDomProperty() {
        when(element.getDomProperty("property-1")).thenReturn("some-value");
        assertEquals("some-value", testSubject.getDomProperty("property-1"));
    }

    @Test
    void getAriaRole() {
        when(element.getAriaRole()).thenReturn("some-value");
        assertEquals("some-value", testSubject.getAriaRole());
    }

    @Test
    void getAccessibleName() {
        when(element.getAccessibleName()).thenReturn("some-value");
        assertEquals("some-value", testSubject.getAccessibleName());
    }

    @Test
    void getShadowRoot() {
        SearchContext searchContext = mock(SearchContext.class);
        when(element.getShadowRoot()).thenReturn(searchContext);
        assertEquals(searchContext, testSubject.getShadowRoot());
    }

    @Test
    void getAttribute() {
        when(element.getAttribute("some-attr")).thenReturn("some-value");
        assertEquals("some-value", testSubject.getAttribute("some-attr"));
    }
}
