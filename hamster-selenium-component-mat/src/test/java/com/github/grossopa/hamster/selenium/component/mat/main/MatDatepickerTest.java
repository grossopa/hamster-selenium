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
package com.github.grossopa.hamster.selenium.component.mat.main;

import com.github.grossopa.hamster.selenium.component.mat.config.MatConfig;
import com.github.grossopa.hamster.selenium.component.mat.finder.MatOverlayFinder;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.DefaultWebComponent;
import com.github.grossopa.selenium.core.component.WebComponent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import static com.google.common.collect.Lists.newArrayList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MatDatepickerTest {

    MatDatepicker testSubject;
    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    MatConfig config = mock(MatConfig.class);
    MatOverlayFinder overlayFinder = mock(MatOverlayFinder.class);

    @BeforeEach
    void setUp() {
        when(config.getComponentCssPrefix()).thenReturn("mat-mdc-");
        testSubject = new MatDatepicker(element, driver, config, overlayFinder);
    }

    @Test
    void getComponentName() {
        assertEquals("Datepicker", testSubject.getComponentName());
    }

    @Test
    void validate() {
        when(element.getDomAttribute("class")).thenReturn("mat-mdc-datepicker");
        assertTrue(testSubject.validate());
    }

    @Test
    void validateFalse() {
        when(element.getDomAttribute("class")).thenReturn("mat-other");
        assertFalse(testSubject.validate());
    }

    @Test
    void testToString() {
        when(overlayFinder.toString()).thenReturn("overlayFinder");
        when(element.toString()).thenReturn("inner-element");
        assertEquals("MatDatepicker{overlayFinder=overlayFinder, element=inner-element}", testSubject.toString());
    }

    @Test
    void equalsSameInstance() {
        assertEquals(testSubject, testSubject);
    }

    @Test
    void equalsDifferentInstance() {
        // Two instances with same element and overlayFinder are equal
        MatDatepicker other = new MatDatepicker(element, driver, config, overlayFinder);
        assertEquals(testSubject, other);
    }

    @Test
    void equalsDifferentOverlayFinder() {
        MatOverlayFinder differentOverlayFinder = mock(MatOverlayFinder.class);
        MatDatepicker other = new MatDatepicker(element, driver, config, differentOverlayFinder);
        assertNotEquals(testSubject, other);
    }

    @Test
    void equalsNull() {
        assertNotEquals(null, testSubject);
    }

    @Test
    void equalsDifferentType() {
        assertNotEquals("string", testSubject);
    }

    @Test
    void hashCodeSameValues() {
        MatDatepicker other = new MatDatepicker(element, driver, config, overlayFinder);
        assertEquals(testSubject.hashCode(), other.hashCode());
    }

    @Test
    void constructor1() {
        assertDoesNotThrow(() -> new MatDatepicker(element, driver, config));
    }

    @Test
    void getInput() {
        WebElement inputEl = mock(WebElement.class);
        when(element.findElement(By.tagName("input"))).thenReturn(inputEl);
        assertNotNull(testSubject.getInput());
    }

    @Test
    void openCalendarNotOpen() {
        when(overlayFinder.findTopVisibleContainer()).thenReturn(null);
        WebElement toggleEl = mock(WebElement.class);
        when(element.findElement(By.className("mat-mdc-datepicker-toggle"))).thenReturn(toggleEl);
        testSubject.openCalendar();
        verify(toggleEl).click();
    }

    @Test
    void openCalendarAlreadyOpen() {
        MatOverlayContainer container = mock(MatOverlayContainer.class);
        WebComponent panel = mock(WebComponent.class);
        when(container.findComponents(By.className("mat-mdc-datepicker-content"))).thenReturn(newArrayList(panel));
        when(overlayFinder.findTopVisibleContainer()).thenReturn(container);
        testSubject.openCalendar();
        verify(element, never()).findElement(any(By.class));
    }

    @Test
    void closeCalendar() {
        testSubject.closeCalendar();
        verify(element).sendKeys(Keys.ESCAPE);
    }

    @Test
    void getCalendarOpen() {
        MatOverlayContainer container = mock(MatOverlayContainer.class);
        WebComponent panel = mock(WebComponent.class);
        WebElement calendarEl = mock(WebElement.class);
        when(container.findComponents(By.className("mat-mdc-datepicker-content"))).thenReturn(newArrayList(panel));
        when(overlayFinder.findTopVisibleContainer()).thenReturn(container);
        when(panel.findElement(By.className("mat-mdc-calendar"))).thenReturn(calendarEl);
        WebComponent calendarComponent = new DefaultWebComponent(calendarEl, driver);
        when(panel.findComponent(By.className("mat-mdc-calendar"))).thenReturn(calendarComponent);

        MatCalendar result = testSubject.getCalendar();
        assertNotNull(result);
    }

    @Test
    void getCalendarNotOpen() {
        when(overlayFinder.findTopVisibleContainer()).thenReturn(null);
        assertThrows(IllegalStateException.class, () -> testSubject.getCalendar());
    }

    @Test
    void openCalendarContainerFoundButPanelsEmpty() {
        MatOverlayContainer container = mock(MatOverlayContainer.class);
        when(container.findComponents(By.className("mat-mdc-datepicker-content"))).thenReturn(newArrayList());
        when(overlayFinder.findTopVisibleContainer()).thenReturn(container);
        WebElement toggleEl = mock(WebElement.class);
        when(element.findElement(By.className("mat-mdc-datepicker-toggle"))).thenReturn(toggleEl);
        testSubject.openCalendar();
        verify(toggleEl).click();
    }

    @Test
    void equalsDifferentElement() {
        WebElement otherElement = mock(WebElement.class);
        MatDatepicker other = new MatDatepicker(otherElement, driver, config, overlayFinder);
        assertNotEquals(testSubject, other);
    }
}
