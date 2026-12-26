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
import com.github.grossopa.playwright.core.WebComponent;
import com.microsoft.playwright.Locator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MatCalendarTest {

    MatCalendar testSubject;
    Locator locator = mock(Locator.class);
    ComponentDriver driver = mock(ComponentDriver.class);
    MatConfig config = mock(MatConfig.class);

    @BeforeEach
    void setUp() {
        when(config.getComponentCssPrefix()).thenReturn("mat-mdc-");
        testSubject = new MatCalendar(locator, driver, config);
    }

    @Test
    void getComponentName() {
        assertEquals("Calendar", testSubject.getComponentName());
    }

    @Test
    void validate() {
        when(locator.getAttribute("class")).thenReturn("mat-mdc-calendar");
        assertTrue(testSubject.validate());
    }

    @Test
    void validateFalse() {
        when(locator.getAttribute("class")).thenReturn("mat-other");
        assertFalse(testSubject.validate());
    }

    @Test
    void testToString() {
        when(locator.toString()).thenReturn("inner-locator");
        assertEquals("MatCalendar{locator=inner-locator}", testSubject.toString());
    }

    @Test
    void componentConstructor() {
        WebComponent component = mock(WebComponent.class);
        when(component.locator()).thenReturn(locator);
        assertInstanceOf(MatCalendar.class, new MatCalendar(component, driver, config));
    }

    @Test
    void getPeriodLabel() {
        Locator periodLocator = mock(Locator.class);
        Locator firstLocator = mock(Locator.class);
        when(locator.locator(".mat-mdc-calendar-period-label")).thenReturn(periodLocator);
        when(periodLocator.first()).thenReturn(firstLocator);
        when(firstLocator.innerText()).thenReturn("SEP 2023");
        assertEquals("SEP 2023", testSubject.getPeriodLabel());
    }

    @Test
    void previousMonth() {
        Locator prevLocator = mock(Locator.class);
        Locator firstLocator = mock(Locator.class);
        when(locator.locator(".mat-mdc-calendar-previous-button")).thenReturn(prevLocator);
        when(prevLocator.first()).thenReturn(firstLocator);
        testSubject.previousMonth();
        verify(firstLocator).click();
    }

    @Test
    void nextMonth() {
        Locator nextLocator = mock(Locator.class);
        Locator firstLocator = mock(Locator.class);
        when(locator.locator(".mat-mdc-calendar-next-button")).thenReturn(nextLocator);
        when(nextLocator.first()).thenReturn(firstLocator);
        testSubject.nextMonth();
        verify(firstLocator).click();
    }

    @Test
    void getDateCells() {
        Locator cellsLocator = mock(Locator.class);
        Locator cell1 = mock(Locator.class);
        Locator cell2 = mock(Locator.class);
        when(locator.locator(".mat-mdc-calendar-body-cell")).thenReturn(cellsLocator);
        when(cellsLocator.all()).thenReturn(List.of(cell1, cell2));
        assertEquals(2, testSubject.getDateCells().size());
    }

    @Test
    void selectDate() {
        Locator cellsLocator = mock(Locator.class);
        Locator cell1 = mock(Locator.class);
        Locator cell2 = mock(Locator.class);
        when(locator.locator(".mat-mdc-calendar-body-cell")).thenReturn(cellsLocator);
        when(cellsLocator.all()).thenReturn(List.of(cell1, cell2));
        when(cell1.innerText()).thenReturn("14");
        when(cell2.innerText()).thenReturn("15");
        testSubject.selectDate("15");
        verify(cell2).click();
    }

    @Test
    void selectDateNoMatch() {
        Locator cellsLocator = mock(Locator.class);
        Locator cell1 = mock(Locator.class);
        when(locator.locator(".mat-mdc-calendar-body-cell")).thenReturn(cellsLocator);
        when(cellsLocator.all()).thenReturn(List.of(cell1));
        when(cell1.innerText()).thenReturn("14");
        testSubject.selectDate("20");
        verify(cell1, never()).click();
    }

    @Test
    void isDateSelectedTrue() {
        Locator cellsLocator = mock(Locator.class);
        Locator cell1 = mock(Locator.class);
        when(locator.locator(".mat-mdc-calendar-body-cell")).thenReturn(cellsLocator);
        when(cellsLocator.all()).thenReturn(List.of(cell1));
        when(cell1.innerText()).thenReturn("15");
        when(cell1.getAttribute("class")).thenReturn("mat-mdc-calendar-body-cell mat-mdc-calendar-body-selected");
        assertTrue(testSubject.isDateSelected("15"));
    }

    @Test
    void isDateSelectedFalse() {
        Locator cellsLocator = mock(Locator.class);
        Locator cell1 = mock(Locator.class);
        when(locator.locator(".mat-mdc-calendar-body-cell")).thenReturn(cellsLocator);
        when(cellsLocator.all()).thenReturn(List.of(cell1));
        when(cell1.innerText()).thenReturn("15");
        when(cell1.getAttribute("class")).thenReturn("mat-mdc-calendar-body-cell");
        assertFalse(testSubject.isDateSelected("15"));
    }

    @Test
    void isDateSelectedNotFound() {
        Locator cellsLocator = mock(Locator.class);
        Locator cell1 = mock(Locator.class);
        when(locator.locator(".mat-mdc-calendar-body-cell")).thenReturn(cellsLocator);
        when(cellsLocator.all()).thenReturn(List.of(cell1));
        when(cell1.innerText()).thenReturn("14");
        assertFalse(testSubject.isDateSelected("20"));
    }
}
