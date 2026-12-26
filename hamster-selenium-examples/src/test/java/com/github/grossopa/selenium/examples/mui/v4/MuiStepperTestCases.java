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

package com.github.grossopa.selenium.examples.mui.v4;

import com.github.grossopa.selenium.component.mui.v4.navigation.MuiStepper;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.core.locator.By2;
import com.github.grossopa.selenium.examples.helper.AbstractBrowserSupport;
import org.openqa.selenium.By;

import java.util.List;

import static com.github.grossopa.selenium.component.mui.MuiComponents.mui;
import static com.github.grossopa.selenium.core.driver.WebDriverType.EDGE;
import static com.github.grossopa.selenium.core.locator.By2.xpathBuilder;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test cases for MuiStepper component.
 *
 * @author Jack Yin
 * @since 1.0
 * @see MuiStepper
 */
public class MuiStepperTestCases extends AbstractBrowserSupport {

    /**
     * Tests the horizontal linear stepper.
     *
     * <p>Validates:
     * <ul>
     *   <li>Stepper component can be found and validated</li>
     *   <li>Step count is correct</li>
     *   <li>Active step is initially 0</li>
     *   <li>Step labels are correctly retrieved</li>
     *   <li>Stepper is not vertical (horizontal mode)</li>
     *   <li>Navigate through steps using Next/Back buttons</li>
     * </ul>
     * </p>
     */
    @SuppressWarnings("squid:S2925")
    public void testHorizontalLinearStepper() {
        driver.navigate().to("https://v4.mui.com/components/steppers/");

        MuiStepper stepper = driver.findComponent(By.id("HorizontalLinearStepper.js"))
                .findComponent(By2.parent())
                .findComponent(By.className("MuiStepper-root"))
                .as(mui()).toStepper();

        assertTrue(stepper.validate());
        assertFalse(stepper.isVertical());
        assertEquals(3, stepper.getStepCount());
        assertEquals(0, stepper.getActiveStep());

        List<String> labels = stepper.getStepLabels();
        assertEquals(3, labels.size());
        assertEquals("Select campaign settings", labels.get(0));
        assertEquals("Create an ad group", labels.get(1));
        assertEquals("Create an ad", labels.get(2));

        List<WebComponent> steps = stepper.getSteps();
        assertEquals(3, steps.size());

        // click Next to advance to step 1
        driver.findComponent(By.id("HorizontalLinearStepper.js"))
                .findComponent(By2.parent())
                .findComponent(xpathBuilder().anywhereRelative("span").text().contains("Next").parent().build())
                .click();
        driver.threadSleep(500L);
        assertEquals(1, stepper.getActiveStep());

        // click Back to go back to step 0
        driver.findComponent(By.id("HorizontalLinearStepper.js"))
                .findComponent(By2.parent())
                .findComponent(xpathBuilder().anywhereRelative("span").text().contains("Back").parent().build())
                .click();
        driver.threadSleep(500L);
        assertEquals(0, stepper.getActiveStep());
    }

    /**
     * Tests the vertical linear stepper.
     *
     * <p>Validates:
     * <ul>
     *   <li>Stepper is in vertical orientation</li>
     *   <li>Step count and labels are correct</li>
     *   <li>Active step tracking works</li>
     * </ul>
     * </p>
     */
    @SuppressWarnings("squid:S2925")
    public void testVerticalLinearStepper() {
        driver.navigate().to("https://v4.mui.com/components/steppers/");

        MuiStepper stepper = driver.findComponent(By.id("VerticalLinearStepper.js"))
                .findComponent(By2.parent())
                .findComponent(By.className("MuiStepper-root"))
                .as(mui()).toStepper();

        assertTrue(stepper.validate());
        assertTrue(stepper.isVertical());
        assertEquals(3, stepper.getStepCount());
        assertEquals(0, stepper.getActiveStep());

        List<String> labels = stepper.getStepLabels();
        assertEquals(3, labels.size());

        // click Next to advance
        driver.findComponent(By.id("VerticalLinearStepper.js"))
                .findComponent(By2.parent())
                .findComponent(xpathBuilder().anywhereRelative("span").text().contains("Next").parent().build())
                .click();
        driver.threadSleep(500L);
        assertEquals(1, stepper.getActiveStep());
    }

    /**
     * Tests multiple steppers on the same page to verify they are independent.
     */
    public void testMultipleSteppers() {
        driver.navigate().to("https://v4.mui.com/components/steppers/");

        List<MuiStepper> steppers = driver.findComponents(By.className("MuiStepper-root")).stream()
                .map(component -> component.as(mui()).toStepper())
                .toList();

        assertFalse(steppers.isEmpty());

        // verify each stepper can be validated
        for (MuiStepper s : steppers) {
            assertTrue(s.validate());
            assertTrue(s.getStepCount() > 0);
        }
    }

    public static void main(String[] args) {
        MuiStepperTestCases test = new MuiStepperTestCases();
        test.setUpDriver(EDGE);
        test.testHorizontalLinearStepper();
        test.testVerticalLinearStepper();
        test.testMultipleSteppers();
    }
}
