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
package com.github.grossopa.selenium.examples.mui.v5.navigation;

import com.github.grossopa.selenium.component.mui.exception.PaginationNotFoundException;
import com.github.grossopa.selenium.component.mui.v4.inputs.MuiButton;
import com.github.grossopa.selenium.component.mui.v4.lab.MuiPagination;
import com.github.grossopa.selenium.core.locator.By2;
import com.github.grossopa.selenium.examples.helper.AbstractBrowserSupport;
import org.openqa.selenium.By;

import java.util.List;

import static com.github.grossopa.selenium.component.mui.MuiComponents.muiV5;
import static com.github.grossopa.selenium.core.driver.WebDriverType.EDGE;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for {@link MuiPagination}.
 *
 * @author Jack Yin
 * @since 1.7
 */
public class MuiPaginationTestCases extends AbstractBrowserSupport {

    /**
     * Tests the basic pagination.
     * <a href="https://mui.com/material-ui/react-pagination/#basic-pagination">
     * https://mui.com/material-ui/react-pagination/#basic-pagination</a>
     */
    public void testBasicPagination() {
        List<MuiPagination> paginationList = driver.findComponent(By.id("BasicPagination.js"))
                .findComponent(By2.parent())
                .findComponentsAs(By.className("MuiPagination-root"), c -> c.as(muiV5()).toPagination());
        assertEquals(4, paginationList.size());
        paginationList.forEach(pagination -> {
            assertTrue(pagination.validate());
            assertEquals(1, pagination.getCurrentPageIndex());
            List<MuiButton> buttons = pagination.pageButtons();
            assertEquals("1", buttons.get(0).getText());
            assertEquals("10", buttons.get(buttons.size() - 1).getText());
        });

        assertTrue(paginationList.get(0).isEnabled());
        assertTrue(paginationList.get(1).isEnabled());
        assertTrue(paginationList.get(2).isEnabled());
        assertFalse(paginationList.get(3).isEnabled());

        MuiPagination pagination = paginationList.get(0);
        pagination.setPageIndex(2);
        assertEquals(2, pagination.getCurrentPageIndex());

        pagination.setPageIndex(7);
        assertEquals(7, pagination.getCurrentPageIndex());

        pagination.setPageIndex(1);
        pagination.nextButton().click();
        assertEquals(2, pagination.getCurrentPageIndex());

        pagination.nextButton().click();
        assertEquals(3, pagination.getCurrentPageIndex());

        pagination.previousButton().click();
        assertEquals(2, pagination.getCurrentPageIndex());

        pagination.previousButton().click();
        assertEquals(1, pagination.getCurrentPageIndex());

        assertThrows(PaginationNotFoundException.class, () -> pagination.setPageIndex(15));
    }

    /**
     * Tests the buttons of the pagination.
     * <a href="https://mui.com/material-ui/react-pagination/#buttons">
     * https://mui.com/material-ui/react-pagination/#buttons</a>
     */
    public void testButtons() {
        List<MuiPagination> paginationList = driver.findComponent(By.id("PaginationButtons.js"))
                .findComponent(By2.parent())
                .findComponentsAs(By.className("MuiPagination-root"), c -> c.as(muiV5()).toPagination());
        assertEquals(2, paginationList.size());
        paginationList.forEach(pagination -> {
            assertTrue(pagination.validate());
            assertEquals(1, pagination.getCurrentPageIndex());
            assertEquals(6, pagination.pageButtons().size());
            List<MuiButton> buttons = pagination.pageButtons();
            assertEquals("1", buttons.get(0).getText());
            assertEquals("10", buttons.get(buttons.size() - 1).getText());
        });

        MuiPagination pagination1 = paginationList.get(0);

        assertFalse(pagination1.firstButton().isEnabled());
        assertFalse(pagination1.previousButton().isEnabled());
        assertTrue(pagination1.nextButton().isEnabled());
        assertTrue(pagination1.lastButton().isEnabled());

        pagination1.nextButton().click();
        assertTrue(pagination1.firstButton().isEnabled());
        assertTrue(pagination1.previousButton().isEnabled());
        assertTrue(pagination1.nextButton().isEnabled());
        assertTrue(pagination1.lastButton().isEnabled());

        pagination1.lastButton().click();
        assertTrue(pagination1.firstButton().isEnabled());
        assertTrue(pagination1.previousButton().isEnabled());
        assertFalse(pagination1.nextButton().isEnabled());
        assertFalse(pagination1.lastButton().isEnabled());

    }

    public static void main(String[] args) {
        MuiPaginationTestCases test = new MuiPaginationTestCases();
        test.setUpDriver(EDGE);
        test.driver.navigate().to("https://mui.com/material-ui/react-pagination/");

        test.testBasicPagination();
        test.testButtons();
    }
}
