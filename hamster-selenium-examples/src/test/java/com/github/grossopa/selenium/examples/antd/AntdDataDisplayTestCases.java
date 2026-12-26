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
package com.github.grossopa.selenium.examples.antd;

import com.github.grossopa.selenium.component.antd.datadisplay.*;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.examples.helper.AbstractBrowserSupport;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.github.grossopa.selenium.component.antd.AntdComponents.antd;
import static com.github.grossopa.selenium.core.driver.WebDriverType.EDGE;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test cases for data display components based on the official Ant Design documentation page.
 *
 * @author Jack Yin
 * @since 1.15
 */
public class AntdDataDisplayTestCases extends AbstractBrowserSupport {

    /**
     * Waits for the lazy-loaded demo container to be rendered and returns it.
     *
     * @param id the demo container element id
     * @return the demo container component
     */
    private WebComponent demo(String id) {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.presenceOfElementLocated(By.id(id)));
        return driver.findComponent(By.id(id));
    }

    public void testAvatar() {
        driver.navigate().to("https://ant.design/components/avatar/");

        AntdAvatar avatar = demo("avatar-demo-basic")
                .findComponent(By.className("ant-avatar")).as(antd()).toAvatar();

        assertTrue(avatar.validate());
        assertFalse(avatar.hasImage());
    }

    public void testBadge() {
        driver.navigate().to("https://ant.design/components/badge/");

        AntdBadge badge = demo("badge-demo-basic")
                .findComponent(By.className("ant-badge")).as(antd()).toBadge();

        assertTrue(badge.validate());
        assertFalse(badge.isDot());
        assertEquals("5", badge.getBadgeContent().getText());
    }

    public void testCard() {
        driver.navigate().to("https://ant.design/components/card/");

        AntdCard card = demo("card-demo-basic")
                .findComponent(By.className("ant-card")).as(antd()).toCard();

        assertTrue(card.validate());
        assertTrue(card.hasHead());
        assertEquals("Default size card", card.getHead().findComponent(By.className("ant-card-head-title")).getText());
        assertFalse(card.getBody().getText().isEmpty());
    }

    public void testCollapse() {
        driver.navigate().to("https://ant.design/components/collapse/");

        AntdCollapse collapse = demo("collapse-demo-basic")
                .findComponent(By.className("ant-collapse")).as(antd()).toCollapse();

        assertTrue(collapse.validate());
        assertEquals(3, collapse.getPanels().size());
        assertEquals(1, collapse.getExpandedPanels().size());

        AntdCollapsePanel collapsedPanel = collapse.getPanels().get(1);
        assertFalse(collapsedPanel.isExpanded());
        // scroll into view to avoid the click being intercepted by the floating site toolbar
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", collapsedPanel);
        collapsedPanel.toggle();
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(d -> collapsedPanel.isExpanded());
        assertTrue(collapsedPanel.isExpanded());
    }

    public void testList() {
        driver.navigate().to("https://ant.design/components/list/");

        AntdList list = demo("list-demo-basic")
                .findComponent(By.className("ant-list")).as(antd()).toList();

        assertTrue(list.validate());
        assertEquals(4, list.getItems().size());
        assertFalse(list.isLoading());
    }

    public void testTabs() {
        driver.navigate().to("https://ant.design/components/tabs/");

        AntdTabs tabs = demo("tabs-demo-basic")
                .findComponent(By.className("ant-tabs")).as(antd()).toTabs();

        assertTrue(tabs.validate());
        assertEquals(3, tabs.getTabs().size());
        assertEquals("Tab 1", tabs.getSelectedTab().getLabel());
    }

    public void testTag() {
        driver.navigate().to("https://ant.design/components/tag/");

        AntdTag tag = demo("tag-demo-basic")
                .findComponent(By.className("ant-tag")).as(antd()).toTag();

        assertTrue(tag.validate());
        assertEquals("Tag 1", tag.getText());
        assertFalse(tag.isClosable());
    }

    public void testEmpty() {
        driver.navigate().to("https://ant.design/components/empty/");

        AntdEmpty empty = demo("empty-demo-basic")
                .findComponent(By.className("ant-empty")).as(antd()).toEmpty();

        assertTrue(empty.validate());
        assertEquals("No data", empty.getDescription().getText());
    }

    public static void main(String[] args) {
        AntdDataDisplayTestCases test = new AntdDataDisplayTestCases();
        try {
            test.setUpDriver(EDGE);
            test.testAvatar();
            test.testBadge();
            test.testCard();
            test.testCollapse();
            test.testList();
            test.testTabs();
            test.testTag();
            test.testEmpty();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
