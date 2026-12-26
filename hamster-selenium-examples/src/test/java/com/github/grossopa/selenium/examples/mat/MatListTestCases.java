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
package com.github.grossopa.selenium.examples.mat;

import com.github.grossopa.hamster.selenium.component.mat.main.MatList;
import com.github.grossopa.hamster.selenium.component.mat.main.MatSelectionList;
import com.github.grossopa.hamster.selenium.component.mat.main.sub.MatListOption;
import com.github.grossopa.selenium.core.component.WebComponent;
import org.openqa.selenium.By;

import java.util.List;

import static com.github.grossopa.selenium.core.driver.WebDriverType.EDGE;
import static java.util.Objects.requireNonNull;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the actual features of {@link MatList} and {@link MatSelectionList}.
 *
 * @author Jack Yin
 * @since 1.6
 */
public class MatListTestCases extends MatTestSupport {

    public void testList() {
        navigateToExamples(baseUrl() + "list/examples", "list-overview-example");
        WebComponent container = driver.findComponent(By.tagName("list-overview-example"));
        MatList list = container.findComponent(By.className(cssClass("list", "list"))).as(matComponents()).toList();
        assertTrue(list.validate());

        List<WebComponent> listItems = list.getListItems();
        assertEquals(3, listItems.size());
        assertEquals("Item 1", listItems.get(0).getText());
        assertEquals("Item 2", listItems.get(1).getText());
        assertEquals("Item 3", listItems.get(2).getText());
    }

    public void testListWithSelection() {
        navigateToExamples(baseUrl() + "list/examples", "list-selection-example");
        WebComponent container = driver.findComponent(By.tagName("list-selection-example"));
        MatSelectionList selectionList = container.findComponent(By.className(cssClass("selection-list", "selection-list"))).as(matComponents())
                .toSelectionList();
        assertTrue(selectionList.validate());

        List<MatListOption> options = selectionList.getListOptions();
        assertEquals(5, options.size());

        assertArrayEquals(new String[]{"Boots", "Clogs", "Loafers", "Moccasins", "Sneakers"},
                options.stream().map(WebComponent::getText).toArray());

        options.forEach(option -> assertFalse(option.isSelected()));

        options.get(3).click();
        driver.threadSleep(1000L);
        // store results to avoid double-evaluation during Angular rendering
        boolean opt3Selected = options.get(3).isSelected();
        assertTrue(opt3Selected, "opt3 should be selected after click");

        options.get(2).click();
        driver.threadSleep(1000L);
        boolean opt2Selected = options.get(2).isSelected();
        boolean opt3StillSelected = options.get(3).isSelected();
        assertTrue(opt2Selected, "opt2 should be selected after click");
        assertTrue(opt3StillSelected, "opt3 should still be selected");
    }

    public void testListWithSingleSelection() {
        navigateToExamples(baseUrl() + "list/examples", "list-single-selection-example");
        WebComponent container = driver.findComponent(By.tagName("list-single-selection-example"));
        MatSelectionList selectionList = container.findComponent(By.className(cssClass("selection-list", "selection-list"))).as(matComponents())
                .toSelectionList();
        assertTrue(selectionList.validate());

        List<MatListOption> options = selectionList.getListOptions();
        assertEquals(5, options.size());

        assertArrayEquals(new String[]{"Boots", "Clogs", "Loafers", "Moccasins", "Sneakers"},
                options.stream().map(WebComponent::getText).toArray());

        options.forEach(option -> assertFalse(option.isSelected()));

        options.get(3).click();
        assertTrue(options.get(3).isSelected());

        options.get(2).click();
        assertTrue(options.get(2).isSelected());
        assertFalse(options.get(3).isSelected());
        assertNull(options.get(2).getCheckbox());
        assertNull(options.get(3).getCheckbox());
    }

    public static void main(String[] args) {
        MatListTestCases test = new MatListTestCases();
        try {
            test.setUpDriver(EDGE);
            test.navigateToExamples(test.baseUrl() + "list/examples");
            test.testList();
            test.testListWithSelection();
            test.testListWithSingleSelection();
        } catch (RuntimeException ex) {
            ex.printStackTrace();
            throw ex;
        }
    }
}
