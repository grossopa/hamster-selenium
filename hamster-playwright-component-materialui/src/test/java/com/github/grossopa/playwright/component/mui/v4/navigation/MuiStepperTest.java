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
package com.github.grossopa.playwright.component.mui.v4.navigation;

import com.github.grossopa.playwright.component.mui.MuiVersion;
import com.github.grossopa.playwright.component.mui.config.MuiConfig;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.microsoft.playwright.Locator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MuiStepperTest {
    MuiStepper testSubject;
    Locator locator = mock(Locator.class);
    ComponentDriver driver = mock(ComponentDriver.class);
    MuiConfig config = new MuiConfig();

    @BeforeEach
    void setUp() { testSubject = new MuiStepper(locator, driver, config); }

    @Test void getComponentName() { assertEquals("Stepper", testSubject.getComponentName()); }
    @Test void versions() { assertEquals(EnumSet.of(MuiVersion.V4, MuiVersion.V5, MuiVersion.V6), testSubject.versions()); }

    private void mockFindSteps(Locator... stepLocators) {
        Locator childLocator = mock(Locator.class);
        when(locator.locator(anyString())).thenReturn(childLocator);
        when(childLocator.all()).thenReturn(List.of(stepLocators));
    }

    // getSteps
    @Test void getStepsEmpty() {
        mockFindSteps();
        assertTrue(testSubject.getSteps().isEmpty());
    }

    @Test void getStepsTwo() {
        mockFindSteps(mock(Locator.class), mock(Locator.class));
        assertEquals(2, testSubject.getSteps().size());
    }

    // getStepCount
    @Test void getStepCount() {
        mockFindSteps(mock(Locator.class), mock(Locator.class));
        assertEquals(2, testSubject.getStepCount());
    }

    @Test void getStepCountZero() {
        mockFindSteps();
        assertEquals(0, testSubject.getStepCount());
    }

    // isVertical
    @Test void isVerticalTrue() {
        when(locator.getAttribute("class")).thenReturn("MuiStepper-vertical");
        assertTrue(testSubject.isVertical());
    }

    @Test void isVerticalFalse() {
        when(locator.getAttribute("class")).thenReturn("MuiStepper-horizontal");
        assertFalse(testSubject.isVertical());
    }

    @Test void isVerticalNull() {
        when(locator.getAttribute("class")).thenReturn(null);
        assertFalse(testSubject.isVertical());
    }

    // getActiveStep
    @Test void getActiveStepReturnsNegativeOneWhenNoActiveStep() {
        Locator step1 = mock(Locator.class);
        when(step1.getAttribute("class")).thenReturn("MuiStep-root");
        Locator iconLocator = mock(Locator.class);
        when(step1.locator(anyString())).thenReturn(iconLocator);
        when(iconLocator.all()).thenReturn(List.of());
        mockFindSteps(step1);
        assertEquals(-1, testSubject.getActiveStep());
    }

    @Test void getActiveStepFindsActiveByClassName() {
        Locator step1 = mock(Locator.class);
        Locator step2 = mock(Locator.class);
        when(step1.getAttribute("class")).thenReturn("MuiStep-root");
        when(step2.getAttribute("class")).thenReturn("MuiStep-root MuiStep-active");
        Locator iconLocator = mock(Locator.class);
        when(step1.locator(anyString())).thenReturn(iconLocator);
        when(step2.locator(anyString())).thenReturn(iconLocator);
        when(iconLocator.all()).thenReturn(List.of());
        mockFindSteps(step1, step2);
        assertEquals(1, testSubject.getActiveStep());
    }

    // getStepLabels
    @Test void getStepLabels() {
        Locator step1 = mock(Locator.class);
        Locator step2 = mock(Locator.class);

        // step1.findComponent(".MuiStepLabel-label") → step1.locator(any).first()
        Locator labelChild1 = mock(Locator.class);
        Locator labelFirst1 = mock(Locator.class);
        when(step1.locator(anyString())).thenReturn(labelChild1);
        when(labelChild1.first()).thenReturn(labelFirst1);
        when(labelFirst1.innerText()).thenReturn("Step 1");

        // step2.findComponent(".MuiStepLabel-label") → step2.locator(any).first()
        Locator labelChild2 = mock(Locator.class);
        Locator labelFirst2 = mock(Locator.class);
        when(step2.locator(anyString())).thenReturn(labelChild2);
        when(labelChild2.first()).thenReturn(labelFirst2);
        when(labelFirst2.innerText()).thenReturn("Step 2");

        mockFindSteps(step1, step2);
        assertEquals(List.of("Step 1", "Step 2"), testSubject.getStepLabels());
    }

    @Test void getStepLabelsEmpty() {
        mockFindSteps();
        assertTrue(testSubject.getStepLabels().isEmpty());
    }

    @Test void getStepLabelsException() {
        Locator step1 = mock(Locator.class);
        when(step1.locator(anyString())).thenThrow(new RuntimeException("mock error"));
        mockFindSteps(step1);
        assertEquals(List.of(""), testSubject.getStepLabels());
    }
}
