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

package com.github.grossopa.selenium.component.mui.v4.navigation;

import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.WebComponent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.Collections;
import java.util.List;

import static com.github.grossopa.selenium.component.mui.MuiVersion.*;
import static java.util.Arrays.asList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link MuiStepper}
 *
 * @author Jack Yin
 * @since 1.0
 */
class MuiStepperTest {

    MuiStepper testSubject;
    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    MuiConfig config = mock(MuiConfig.class);

    @BeforeEach
    void setUp() {
        testSubject = spy(new MuiStepper(element, driver, config));
        when(config.getCssPrefix()).thenReturn("Mui");
    }

    @Test
    void getComponentName() {
        assertEquals("Stepper", testSubject.getComponentName());
    }

    @Test
    void versions() {
        assertTrue(testSubject.versions().contains(V4));
        assertTrue(testSubject.versions().contains(V5));
        assertTrue(testSubject.versions().contains(V6));
    }

    @Test
    void getActiveStep() {
        WebComponent step1 = mock(WebComponent.class);
        WebComponent step2 = mock(WebComponent.class);
        WebComponent step3 = mock(WebComponent.class);
        List<WebComponent> steps = asList(step1, step2, step3);

        when(config.isSelected(step1)).thenReturn(false);
        when(config.isChecked(step1)).thenReturn(false);
        when(step1.getDomAttribute("class")).thenReturn("");

        when(config.isSelected(step2)).thenReturn(false);
        when(config.isChecked(step2)).thenReturn(false);
        when(step2.getDomAttribute("class")).thenReturn("");

        when(config.isSelected(step3)).thenReturn(true);
        when(config.isChecked(step3)).thenReturn(true);
        when(step3.getDomAttribute("class")).thenReturn("Mui-selected");

        doReturn(steps).when(testSubject).getSteps();

        assertEquals(2, testSubject.getActiveStep());
    }

    @Test
    void getActiveStepByCssClass() {
        WebComponent step1 = mock(WebComponent.class);
        WebComponent step2 = mock(WebComponent.class);
        WebComponent step3 = mock(WebComponent.class);
        List<WebComponent> steps = asList(step1, step2, step3);

        when(config.isSelected(step1)).thenReturn(false);
        when(config.isChecked(step1)).thenReturn(false);
        when(step1.getDomAttribute("class")).thenReturn("");
        when(step1.findComponents(any(By.class))).thenReturn(Collections.emptyList());

        when(config.isSelected(step2)).thenReturn(false);
        when(config.isChecked(step2)).thenReturn(false);
        when(step2.getDomAttribute("class")).thenReturn("");
        when(step2.findComponents(any(By.class))).thenReturn(Collections.emptyList());

        when(config.isSelected(step3)).thenReturn(false);
        when(config.isChecked(step3)).thenReturn(false);
        when(step3.getDomAttribute("class")).thenReturn("MuiStep-active");

        doReturn(steps).when(testSubject).getSteps();

        assertEquals(2, testSubject.getActiveStep());
    }

    @Test
    void getActiveStep_none() {
        WebComponent step1 = mock(WebComponent.class);
        WebComponent step2 = mock(WebComponent.class);
        List<WebComponent> steps = asList(step1, step2);

        when(config.isSelected(step1)).thenReturn(false);
        when(config.isChecked(step1)).thenReturn(false);
        when(step1.getDomAttribute("class")).thenReturn("");
        when(step1.findComponents(any(By.class))).thenReturn(Collections.emptyList());

        when(config.isSelected(step2)).thenReturn(false);
        when(config.isChecked(step2)).thenReturn(false);
        when(step2.getDomAttribute("class")).thenReturn("");
        when(step2.findComponents(any(By.class))).thenReturn(Collections.emptyList());

        doReturn(steps).when(testSubject).getSteps();

        assertEquals(-1, testSubject.getActiveStep());
    }

    @Test
    void getSteps() {
        WebElement stepElement1 = mock(WebElement.class);
        WebElement stepElement2 = mock(WebElement.class);
        List<WebElement> stepElements = asList(stepElement1, stepElement2);

        WebComponent stepComponent1 = mock(WebComponent.class);
        WebComponent stepComponent2 = mock(WebComponent.class);

        when(element.findElements(By.className("MuiStep-root"))).thenReturn(stepElements);
        when(driver.mapElement(stepElement1)).thenReturn(stepComponent1);
        when(driver.mapElement(stepElement2)).thenReturn(stepComponent2);

        List<WebComponent> steps = testSubject.getSteps();
        assertEquals(2, steps.size());
        assertEquals(stepComponent1, steps.get(0));
        assertEquals(stepComponent2, steps.get(1));
    }

    @Test
    void getStepCount() {
        WebComponent step1 = mock(WebComponent.class);
        WebComponent step2 = mock(WebComponent.class);
        WebComponent step3 = mock(WebComponent.class);
        List<WebComponent> steps = asList(step1, step2, step3);

        doReturn(steps).when(testSubject).getSteps();

        assertEquals(3, testSubject.getStepCount());
    }

    @Test
    void isVertical() {
        when(element.getDomAttribute("class")).thenReturn("MuiStepper-vertical");
        assertTrue(testSubject.isVertical());

        when(element.getDomAttribute("class")).thenReturn("MuiStepper-horizontal");
        assertFalse(testSubject.isVertical());
    }

    @Test
    void getStepLabels() {
        WebComponent step1 = mock(WebComponent.class);
        WebComponent step2 = mock(WebComponent.class);
        WebComponent step3 = mock(WebComponent.class);
        List<WebComponent> steps = asList(step1, step2, step3);

        WebComponent label1 = mock(WebComponent.class);
        WebComponent label2 = mock(WebComponent.class);

        when(label1.getText()).thenReturn("Step 1");
        when(label2.getText()).thenReturn("Step 2");

        when(step1.findComponent(By.className("MuiStepLabel-label"))).thenReturn(label1);
        when(step2.findComponent(By.className("MuiStepLabel-label"))).thenReturn(label2);
        when(step3.findComponent(By.className("MuiStepLabel-label"))).thenThrow(
                new RuntimeException("Element not found"));

        doReturn(steps).when(testSubject).getSteps();

        List<String> labels = testSubject.getStepLabels();
        assertEquals(3, labels.size());
        assertEquals("Step 1", labels.get(0));
        assertEquals("Step 2", labels.get(1));
        assertEquals("", labels.get(2));
    }
}
