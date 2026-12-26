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
package com.github.grossopa.playwright.component.mui.v4.inputs;

import com.github.grossopa.playwright.component.mui.MuiVersion;
import com.github.grossopa.playwright.component.mui.config.MuiConfig;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.microsoft.playwright.Locator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.List;
import java.util.function.DoubleUnaryOperator;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MuiSliderTest {
    MuiSlider testSubject;
    Locator locator = mock(Locator.class);
    ComponentDriver driver = mock(ComponentDriver.class);
    MuiConfig config = new MuiConfig();

    @BeforeEach
    void setUp() {
        testSubject = new MuiSlider(locator, driver, config);
    }

    @Test void getComponentName() { assertEquals("Slider", testSubject.getComponentName()); }
    @Test void versions() { assertEquals(EnumSet.of(MuiVersion.V4, MuiVersion.V5, MuiVersion.V6), testSubject.versions()); }

    @Test void defaultInverseScaleFunction() {
        assertEquals(5.0, MuiSlider.DEFAULT_INVERSE_SCALE_FUNCTION.applyAsDouble(5.0));
    }

    @Test void getInverseScaleFunction() {
        assertNotNull(testSubject.getInverseScaleFunction());
    }

    @Test void constructorWithCustomScaleFunction() {
        DoubleUnaryOperator customFn = x -> x * 2;
        MuiSlider custom = new MuiSlider(locator, driver, config, customFn);
        assertEquals(customFn, custom.getInverseScaleFunction());
    }

    @Test void constructorWithNullScaleFunction() {
        MuiSlider custom = new MuiSlider(locator, driver, config, null);
        assertEquals(MuiSlider.DEFAULT_INVERSE_SCALE_FUNCTION, custom.getInverseScaleFunction());
    }

    @Test void isVerticalTrue() {
        when(locator.getAttribute("class")).thenReturn("MuiSlider-root MuiSlider-vertical");
        assertTrue(testSubject.isVertical());
    }

    @Test void isVerticalFalse() {
        when(locator.getAttribute("class")).thenReturn("MuiSlider-root");
        assertFalse(testSubject.isVertical());
    }

    @Test void isVerticalNull() {
        when(locator.getAttribute("class")).thenReturn(null);
        assertFalse(testSubject.isVertical());
    }

    @Test void isInvertedTrue() {
        when(locator.getAttribute("class")).thenReturn("MuiSlider-root MuiSlider-trackInverted");
        assertTrue(testSubject.isInverted());
    }

    @Test void isInvertedFalse() {
        when(locator.getAttribute("class")).thenReturn("MuiSlider-root");
        assertFalse(testSubject.isInverted());
    }

    @Test void moveThumbInvalidPercentageLow() {
        assertThrows(IllegalArgumentException.class, () -> testSubject.moveThumb(-0.1));
    }

    @Test void moveThumbInvalidPercentageHigh() {
        assertThrows(IllegalArgumentException.class, () -> testSubject.moveThumb(1.1));
    }

    @Test void moveThumbValidPercentage() {
        testSubject.moveThumb(0.5);
        verify(locator).evaluate(contains("mousedown"), eq(0.5));
    }

    /**
     * Mocks the findComponent chain for getFirstThumb():
     * locator.locator(anyString()) → childLocator
     * childLocator.first() → firstLocator
     * firstLocator.getAttribute("aria-valuenow") → value
     * firstLocator.getAttribute("aria-valuemin") → min
     * firstLocator.getAttribute("aria-valuemax") → max
     */
    private void mockGetFirstThumb(String value, String min, String max) {
        Locator childLocator = mock(Locator.class);
        Locator firstLocator = mock(Locator.class);
        when(locator.locator(anyString())).thenReturn(childLocator);
        when(childLocator.first()).thenReturn(firstLocator);
        when(firstLocator.getAttribute("aria-valuenow")).thenReturn(value);
        when(firstLocator.getAttribute("data-value")).thenReturn(null);
        when(firstLocator.getAttribute("aria-valuemin")).thenReturn(min);
        when(firstLocator.getAttribute("aria-valuemax")).thenReturn(max);
    }

    // getValue → getFirstThumb().getValue()
    @Test void getValue() {
        mockGetFirstThumb("50", "0", "100");
        assertEquals("50", testSubject.getValue());
    }

    @Test void getValueDefault() {
        mockGetFirstThumb(null, "0", "100");
        assertEquals("0", testSubject.getValue());
    }

    // getValueInteger
    @Test void getValueInteger() {
        mockGetFirstThumb("42.7", "0", "100");
        assertEquals(42, testSubject.getValueInteger());
    }

    // getValueLong
    @Test void getValueLong() {
        mockGetFirstThumb("42.7", "0", "100");
        assertEquals(42L, testSubject.getValueLong());
    }

    // getValueDouble
    @Test void getValueDouble() {
        mockGetFirstThumb("42.7", "0", "100");
        assertEquals(42.7, testSubject.getValueDouble());
    }

    // getMinValue → getFirstThumb().getMinValue()
    @Test void getMinValue() {
        mockGetFirstThumb("50", "10", "100");
        assertEquals("10", testSubject.getMinValue());
    }

    @Test void getMinValueDefault() {
        Locator childLocator = mock(Locator.class);
        Locator firstLocator = mock(Locator.class);
        when(locator.locator(anyString())).thenReturn(childLocator);
        when(childLocator.first()).thenReturn(firstLocator);
        when(firstLocator.getAttribute("aria-valuemin")).thenReturn(null);
        assertEquals("0", testSubject.getMinValue());
    }

    // getMinValueInteger
    @Test void getMinValueInteger() {
        mockGetFirstThumb("50", "10", "100");
        assertEquals(10, testSubject.getMinValueInteger());
    }

    // getMinValueLong
    @Test void getMinValueLong() {
        mockGetFirstThumb("50", "10", "100");
        assertEquals(10L, testSubject.getMinValueLong());
    }

    // getMinValueDouble
    @Test void getMinValueDouble() {
        mockGetFirstThumb("50", "10.5", "100");
        assertEquals(10.5, testSubject.getMinValueDouble());
    }

    // getMaxValue → getFirstThumb().getMaxValue()
    @Test void getMaxValue() {
        mockGetFirstThumb("50", "0", "200");
        assertEquals("200", testSubject.getMaxValue());
    }

    @Test void getMaxValueDefault() {
        Locator childLocator = mock(Locator.class);
        Locator firstLocator = mock(Locator.class);
        when(locator.locator(anyString())).thenReturn(childLocator);
        when(childLocator.first()).thenReturn(firstLocator);
        when(firstLocator.getAttribute("aria-valuemax")).thenReturn(null);
        assertEquals("100", testSubject.getMaxValue());
    }

    // getMaxValueInteger
    @Test void getMaxValueInteger() {
        mockGetFirstThumb("50", "0", "200");
        assertEquals(200, testSubject.getMaxValueInteger());
    }

    // getMaxValueLong
    @Test void getMaxValueLong() {
        mockGetFirstThumb("50", "0", "200");
        assertEquals(200L, testSubject.getMaxValueLong());
    }

    // getMaxValueDouble
    @Test void getMaxValueDouble() {
        mockGetFirstThumb("50", "0", "200.5");
        assertEquals(200.5, testSubject.getMaxValueDouble());
    }

    // getFirstThumb
    @Test void getFirstThumb() {
        mockGetFirstThumb("50", "0", "100");
        MuiSliderThumb thumb = testSubject.getFirstThumb();
        assertNotNull(thumb);
        assertEquals("50", thumb.getValue());
    }

    // getAllThumbs
    @Test void getAllThumbs() {
        Locator thumbLocator1 = mock(Locator.class);
        Locator thumbLocator2 = mock(Locator.class);
        Locator childLocator = mock(Locator.class);
        when(locator.locator(anyString())).thenReturn(childLocator);
        when(childLocator.all()).thenReturn(List.of(thumbLocator1, thumbLocator2));

        when(thumbLocator1.getAttribute("aria-valuenow")).thenReturn("10");
        when(thumbLocator2.getAttribute("aria-valuenow")).thenReturn("20");

        List<MuiSliderThumb> thumbs = testSubject.getAllThumbs();
        assertEquals(2, thumbs.size());
        assertEquals("10", thumbs.get(0).getValue());
        assertEquals("20", thumbs.get(1).getValue());
    }

    @Test void getAllThumbsEmpty() {
        Locator childLocator = mock(Locator.class);
        when(locator.locator(anyString())).thenReturn(childLocator);
        when(childLocator.all()).thenReturn(List.of());

        List<MuiSliderThumb> thumbs = testSubject.getAllThumbs();
        assertTrue(thumbs.isEmpty());
    }

    // setValue(Double)
    @Test void setValueDouble() {
        mockGetFirstThumb("50", "0", "100");
        testSubject.setValue(75.0);
        verify(locator).evaluate(contains("mousedown"), eq(0.75));
    }

    @Test void setValueDoubleOutOfRange() {
        mockGetFirstThumb("50", "0", "100");
        assertThrows(IllegalArgumentException.class, () -> testSubject.setValue(150.0));
    }

    @Test void setValueDoubleBelowRange() {
        mockGetFirstThumb("50", "0", "100");
        assertThrows(IllegalArgumentException.class, () -> testSubject.setValue(-10.0));
    }

    // setValue(Integer)
    @Test void setValueInteger() {
        mockGetFirstThumb("50", "0", "100");
        testSubject.setValue(60);
        verify(locator).evaluate(contains("mousedown"), eq(0.6));
    }

    // setValue(Long)
    @Test void setValueLong() {
        mockGetFirstThumb("50", "0", "100");
        testSubject.setValue(80L);
        verify(locator).evaluate(contains("mousedown"), eq(0.8));
    }

    // createSliderThumb
    @Test void createSliderThumb() {
        Locator thumbLocator = mock(Locator.class);
        MuiSliderThumb thumb = testSubject.createSliderThumb(thumbLocator);
        assertNotNull(thumb);
    }

    // equals - always false for different instances since super.equals uses identity
    @Test void equalsNull() {
        assertNotNull(testSubject);
    }

    @Test void equalsDifferentType() {
        assertNotEquals("string", testSubject);
    }

    @Test void equalsDifferentInstance() {
        MuiSlider other = new MuiSlider(locator, driver, config);
        assertNotEquals(testSubject, other);
    }

    @Test void equalsSameInstance() {
        assertEquals(testSubject, testSubject);
    }

    // hashCode
    @Test void hashCodeConsistent() {
        assertEquals(testSubject.hashCode(), testSubject.hashCode());
    }

    @Test void hashCodeDiffersForCustomScaleFunction() {
        MuiSlider custom = new MuiSlider(locator, driver, config, x -> x * 2);
        // different inverseScaleFunction should produce different hashCode
        assertNotEquals(testSubject.hashCode(), custom.hashCode());
    }
}
