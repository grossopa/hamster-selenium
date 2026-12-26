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
package com.github.grossopa.playwright.component.mat.main;

import com.github.grossopa.playwright.component.mat.config.MatConfig;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Mouse;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.BoundingBox;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link MatSlider}
 *
 * @author Jack Yin
 * @since 1.15
 */
class MatSliderTest {

    Locator locator = mock(Locator.class);
    ComponentDriver driver = mock(ComponentDriver.class);
    MatConfig config = new MatConfig();

    Locator thumbLocator = mock(Locator.class);
    Locator thumbFirst = mock(Locator.class);
    Locator mdcThumbLocator = mock(Locator.class);
    Locator combinedThumbLocator = mock(Locator.class);
    Locator inputLocator = mock(Locator.class);
    Locator inputFirst = mock(Locator.class);

    MatSlider testSubject;

    @BeforeEach
    void setUp() {
        when(locator.locator(".mat-mdc-slider-thumb")).thenReturn(thumbLocator);
        when(thumbLocator.first()).thenReturn(thumbFirst);
        when(locator.locator(".mdc-slider__thumb")).thenReturn(mdcThumbLocator);
        when(mdcThumbLocator.or(thumbLocator)).thenReturn(combinedThumbLocator);
        Locator combinedFirst = mock(Locator.class);
        when(combinedThumbLocator.first()).thenReturn(combinedFirst);
        when(locator.locator("input")).thenReturn(inputLocator);
        when(inputLocator.first()).thenReturn(inputFirst);
        testSubject = new MatSlider(locator, driver, config);
    }

    @Test
    void getComponentName() {
        assertEquals("Slider", testSubject.getComponentName());
    }

    @Test
    void componentName() {
        assertEquals("Slider", MatSlider.COMPONENT_NAME);
    }

    @Test
    void validate() {
        when(locator.getAttribute("class")).thenReturn("mat-mdc-slider");
        assertTrue(testSubject.validate());
    }

    @Test
    void validateFalse() {
        when(locator.getAttribute("class")).thenReturn("mat-slide-toggle");
        assertFalse(testSubject.validate());
    }

    @Test
    void getValue() {
        when(locator.getAttribute("aria-valuenow")).thenReturn("30");
        assertEquals("30", testSubject.getValue());
    }

    @Test
    void getValueInteger() {
        when(locator.getAttribute("aria-valuenow")).thenReturn("30");
        assertEquals(30, testSubject.getValueInteger());
    }

    @Test
    void getValueLong() {
        when(locator.getAttribute("aria-valuenow")).thenReturn("30");
        assertEquals(30L, testSubject.getValueLong());
    }

    @Test
    void getValueDouble() {
        when(locator.getAttribute("aria-valuenow")).thenReturn("30.5");
        assertEquals(30.5, testSubject.getValueDouble());
    }

    @Test
    void getMinValue() {
        when(locator.getAttribute("aria-valuemin")).thenReturn("0");
        assertEquals("0", testSubject.getMinValue());
    }

    @Test
    void getMinValueInteger() {
        when(locator.getAttribute("aria-valuemin")).thenReturn("0");
        assertEquals(0, testSubject.getMinValueInteger());
    }

    @Test
    void getMinValueLong() {
        when(locator.getAttribute("aria-valuemin")).thenReturn("0");
        assertEquals(0L, testSubject.getMinValueLong());
    }

    @Test
    void getMinValueDouble() {
        when(locator.getAttribute("aria-valuemin")).thenReturn("0.5");
        assertEquals(0.5, testSubject.getMinValueDouble());
    }

    @Test
    void getMaxValue() {
        when(locator.getAttribute("aria-valuemax")).thenReturn("100");
        assertEquals("100", testSubject.getMaxValue());
    }

    @Test
    void getMaxValueInteger() {
        when(locator.getAttribute("aria-valuemax")).thenReturn("100");
        assertEquals(100, testSubject.getMaxValueInteger());
    }

    @Test
    void getMaxValueLong() {
        when(locator.getAttribute("aria-valuemax")).thenReturn("100");
        assertEquals(100L, testSubject.getMaxValueLong());
    }

    @Test
    void getMaxValueDouble() {
        when(locator.getAttribute("aria-valuemax")).thenReturn("100.5");
        assertEquals(100.5, testSubject.getMaxValueDouble());
    }

    @Test
    void getFirstThumb() {
        assertNotNull(testSubject.getFirstThumb());
    }

    @Test
    void getAllThumbs() {
        assertEquals(1, testSubject.getAllThumbs().size());
    }

    @Test
    void isVertical() {
        when(locator.getAttribute("class")).thenReturn("mat-mdc-slider mat-mdc-slider-vertical");
        assertTrue(testSubject.isVertical());
    }

    @Test
    void isVerticalFalse() {
        when(locator.getAttribute("class")).thenReturn("mat-mdc-slider");
        assertFalse(testSubject.isVertical());
    }

    @Test
    void isInverted() {
        when(locator.getAttribute("class")).thenReturn("mat-mdc-slider mat-mdc-slider-axis-inverted");
        assertTrue(testSubject.isInverted());
    }

    @Test
    void isInvertedFalse() {
        when(locator.getAttribute("class")).thenReturn("mat-mdc-slider");
        assertFalse(testSubject.isInverted());
    }

    @Test
    void setValueHorizontal() {
        when(locator.getAttribute("aria-valuemin")).thenReturn("0");
        when(locator.getAttribute("aria-valuemax")).thenReturn("100");
        when(locator.getAttribute("class")).thenReturn("mat-mdc-slider");
        when(locator.boundingBox()).thenReturn(boundingBox(0, 0, 200, 20));
        Page page = mock(Page.class);
        Mouse mouse = mock(Mouse.class);
        when(driver.page()).thenReturn(page);
        when(page.mouse()).thenReturn(mouse);

        testSubject.setValue(50);

        verify(mouse).click(100, 10);
    }

    @Test
    void setValueVertical() {
        when(locator.getAttribute("aria-valuemin")).thenReturn("0");
        when(locator.getAttribute("aria-valuemax")).thenReturn("100");
        when(locator.getAttribute("class")).thenReturn("mat-mdc-slider mat-mdc-slider-vertical");
        when(locator.boundingBox()).thenReturn(boundingBox(0, 0, 20, 200));
        Page page = mock(Page.class);
        Mouse mouse = mock(Mouse.class);
        when(driver.page()).thenReturn(page);
        when(page.mouse()).thenReturn(mouse);

        testSubject.setValue(75);

        verify(mouse).click(10, 50);
    }

    @Test
    void setValueInteger() {
        when(locator.getAttribute("aria-valuemin")).thenReturn("0");
        when(locator.getAttribute("aria-valuemax")).thenReturn("100");
        when(locator.getAttribute("class")).thenReturn("mat-mdc-slider");
        when(locator.boundingBox()).thenReturn(boundingBox(0, 0, 100, 10));
        Page page = mock(Page.class);
        Mouse mouse = mock(Mouse.class);
        when(driver.page()).thenReturn(page);
        when(page.mouse()).thenReturn(mouse);

        testSubject.setValue(Integer.valueOf(100));

        verify(mouse).click(100, 5);
    }

    @Test
    void setValueLong() {
        when(locator.getAttribute("aria-valuemin")).thenReturn("0");
        when(locator.getAttribute("aria-valuemax")).thenReturn("100");
        when(locator.getAttribute("class")).thenReturn("mat-mdc-slider");
        when(locator.boundingBox()).thenReturn(boundingBox(0, 0, 100, 10));
        Page page = mock(Page.class);
        Mouse mouse = mock(Mouse.class);
        when(driver.page()).thenReturn(page);
        when(page.mouse()).thenReturn(mouse);

        testSubject.setValue(Long.valueOf(0));

        verify(mouse).click(0, 5);
    }

    private BoundingBox boundingBox(double x, double y, double width, double height) {
        BoundingBox box = new BoundingBox();
        box.x = x;
        box.y = y;
        box.width = width;
        box.height = height;
        return box;
    }

    @Test
    void testToString() {
        assertTrue(testSubject.toString().contains("MatSlider"));
    }

    @Test
    void getValueFallbackToInput() {
        when(locator.getAttribute("aria-valuenow")).thenReturn(null);
        when(inputFirst.getAttribute("aria-valuetext")).thenReturn("42");
        assertEquals("42", testSubject.getValue());
    }

    @Test
    void getMinValueFallbackToInput() {
        when(locator.getAttribute("aria-valuemin")).thenReturn(null);
        when(inputFirst.getAttribute("min")).thenReturn("10");
        assertEquals("10", testSubject.getMinValue());
    }

    @Test
    void getMaxValueFallbackToInput() {
        when(locator.getAttribute("aria-valuemax")).thenReturn(null);
        when(inputFirst.getAttribute("max")).thenReturn("200");
        assertEquals("200", testSubject.getMaxValue());
    }
}
