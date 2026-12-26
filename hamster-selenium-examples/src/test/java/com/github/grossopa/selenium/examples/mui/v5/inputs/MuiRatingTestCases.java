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

package com.github.grossopa.selenium.examples.mui.v5.inputs;

import com.github.grossopa.selenium.component.mui.v4.inputs.MuiRating;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.core.locator.By2;
import com.github.grossopa.selenium.examples.helper.AbstractBrowserSupport;
import org.openqa.selenium.By;

import java.util.List;

import static com.github.grossopa.selenium.component.mui.MuiComponents.muiV5;
import static com.github.grossopa.selenium.core.driver.WebDriverType.EDGE;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test cases for {@link MuiRating}
 *
 * @author Jack Yin
 * @since 1.0
 */
public class MuiRatingTestCases extends AbstractBrowserSupport {

    /**
     * Tests the basic rating.
     *
     * @see <a href="https://mui.com/material-ui/react-rating/#basic-rating">
     * https://mui.com/material-ui/react-rating/#basic-rating</a>
     */
    public void testBasicRating() {
        driver.navigate().to("https://mui.com/material-ui/react-rating/");

        // Test controlled rating
        MuiRating controlledRating = driver.findComponent(By.id("BasicRating.js"))
                .findComponent(By2.parent())
                .findComponent(By.xpath(".//*[contains(text(), 'Controlled')]/following::*[1]"))
                .as(muiV5()).toRating();
        assertTrue(controlledRating.validate());

        // Check initial value
        assertEquals(2.0, controlledRating.getValue(), 0.1);

        // Test setting value
        controlledRating.setValue(4);
        assertEquals(4.0, controlledRating.getValue(), 0.1);

        // Test uncontrolled rating
        MuiRating uncontrolledRating = driver.findComponent(By.id("BasicRating.js"))
                .findComponent(By2.parent())
                .findComponent(By.xpath(".//*[contains(text(), 'Uncontrolled')]/following::*[1]"))
                .as(muiV5()).toRating();
        assertTrue(uncontrolledRating.validate());

        // Test read only rating
        MuiRating readOnlyRating = driver.findComponent(By.id("BasicRating.js"))
                .findComponent(By2.parent())
                .findComponent(By.xpath(".//*[contains(text(), 'Read only')]/following::*[1]"))
                .as(muiV5()).toRating();
        assertTrue(readOnlyRating.validate());
        assertTrue(readOnlyRating.isReadOnly());

        // Test disabled rating
        MuiRating disabledRating = driver.findComponent(By.id("BasicRating.js"))
                .findComponent(By2.parent())
                .findComponent(By.xpath(".//*[contains(text(), 'Disabled')]/following::*[1]"))
                .as(muiV5()).toRating();
        assertTrue(disabledRating.validate());
    }

    /**
     * Tests the rating precision.
     *
     * @see <a href="https://mui.com/material-ui/react-rating/#rating-precision">
     * https://mui.com/material-ui/react-rating/#rating-precision</a>
     */
    public void testRatingPrecision() {
        driver.navigate().to("https://mui.com/material-ui/react-rating/");

        // Test rating with precision of 0.5 (half stars)
        MuiRating halfRating = driver.findComponent(
                        By.xpath("//input[@name='half-rating']/ancestor::span[contains(@class, 'MuiRating-root')]"))
                .as(muiV5()).toRating();
        assertTrue(halfRating.validate());
        assertEquals(0.5, halfRating.getPrecision(), 0.01);
        assertEquals(2.5, halfRating.getValue(), 0.1);

        // Test setting a fractional value
        halfRating.setValue(4.5);
        assertEquals(4.5, halfRating.getValue(), 0.1);

        // Test read only rating with precision (rendered without radio inputs)
        MuiRating readOnlyHalfRating = driver.findComponent(By.xpath("//span[@role='img' and @aria-label='2.5 Stars']"))
                .as(muiV5()).toRating();
        assertTrue(readOnlyHalfRating.validate());
        assertTrue(readOnlyHalfRating.isReadOnly());
        assertEquals(2.5, readOnlyHalfRating.getValue(), 0.1);
    }

    /**
     * Tests the customized rating.
     *
     * @see <a href="https://mui.com/material-ui/react-rating/#customization">
     * https://mui.com/material-ui/react-rating/#customization</a>
     */
    public void testCustomizedRating() {
        driver.navigate().to("https://mui.com/material-ui/react-rating/");

        // Test 10 stars rating
        MuiRating tenStarsRating = driver.findComponent(By.id("CustomizedRating.js"))
                .findComponent(By2.parent())
                .findComponent(By.xpath(".//*[contains(text(), '10 stars')]/following::*[1]"))
                .as(muiV5()).toRating();
        assertTrue(tenStarsRating.validate());

        List<WebComponent> stars = tenStarsRating.getStars();
        assertEquals(10, stars.size());

        tenStarsRating.setValue(8);
        assertEquals(8.0, tenStarsRating.getValue(), 0.1);
    }

    public static void main(String[] args) {
        MuiRatingTestCases test = new MuiRatingTestCases();
        test.setUpDriver(EDGE);
        driver.navigate().to("https://mui.com/material-ui/react-rating/");

        test.testBasicRating();
        test.testRatingPrecision();
        test.testCustomizedRating();
    }
}