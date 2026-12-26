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

import com.github.grossopa.selenium.component.antd.feedback.*;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.core.locator.By2;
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
 * Test cases for feedback components based on the official Ant Design documentation page.
 *
 * @author Jack Yin
 * @since 1.15
 */
public class AntdFeedbackTestCases extends AbstractBrowserSupport {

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

    public void testAlert() {
        driver.navigate().to("https://ant.design/components/alert/");

        AntdAlert alert = demo("alert-demo-basic")
                .findComponent(By.className("ant-alert")).as(antd()).toAlert();

        assertTrue(alert.validate());
        assertEquals("success", alert.getType());
        assertFalse(alert.isClosable());

        AntdAlert closableAlert = demo("alert-demo-closable")
                .findComponent(By.className("ant-alert")).as(antd()).toAlert();
        assertTrue(closableAlert.isClosable());
    }

    public void testModal() {
        driver.navigate().to("https://ant.design/components/modal/");

        WebComponent openButton = demo("modal-demo-basic").findComponent(By2.textExact("Open Modal"))
                .findComponent(By2.parent());
        scrollIntoView(openButton);
        openButton.click();
        sleep();

        // the page also renders a hidden semantic modal, so filter by the visible title text
        AntdModal modal = driver.findComponents(By.className("ant-modal")).stream()
                .filter(component -> component.getText().contains("Basic Modal")).findFirst().orElseThrow()
                .as(antd()).toModal();
        assertTrue(modal.validate());
        assertEquals("Basic Modal", modal.getTitle().getText());
        assertFalse(modal.getBody().getText().isEmpty());

        modal.close();
    }

    public void testProgress() {
        driver.navigate().to("https://ant.design/components/progress/");

        AntdProgress progress = demo("progress-demo-line")
                .findComponent(By.className("ant-progress")).as(antd()).toProgress();

        assertTrue(progress.validate());
        assertEquals(30, progress.getPercent());
    }

    public void testSkeleton() {
        driver.navigate().to("https://ant.design/components/skeleton/");

        AntdSkeleton skeleton = demo("skeleton-demo-active")
                .findComponent(By.className("ant-skeleton")).as(antd()).toSkeleton();

        assertTrue(skeleton.validate());
        assertTrue(skeleton.isActive());
    }

    public void testSpin() {
        driver.navigate().to("https://ant.design/components/spin/");

        AntdSpin spin = demo("spin-demo-basic")
                .findComponent(By.className("ant-spin")).as(antd()).toSpin();

        assertTrue(spin.validate());
        assertTrue(spin.isSpinning());
    }

    public void testDrawer() {
        driver.navigate().to("https://ant.design/components/drawer/");

        WebComponent openButton = demo("components-drawer-demo-basic-right").findComponent(By2.textExact("Open"))
                .findComponent(By2.parent());
        scrollIntoView(openButton);
        openButton.click();
        sleep();

        // the page also renders a hidden semantic drawer, so filter by the visible title text
        AntdDrawer drawer = driver.findComponents(By.className("ant-drawer")).stream()
                .filter(component -> component.getText().contains("Basic Drawer")).findFirst().orElseThrow()
                .as(antd()).toDrawer();
        assertTrue(drawer.validate());
        assertTrue(drawer.isOpen());
        assertEquals("Basic Drawer", drawer.getTitle().getText());
        assertFalse(drawer.getBody().getText().isEmpty());

        drawer.close();
    }

    /**
     * Waits for a short period for the opening animation to complete.
     */
    private static void sleep() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Scrolls the element into the viewport center to avoid the click being intercepted by the floating site
     * toolbar.
     *
     * @param element the element to scroll into view
     */
    private void scrollIntoView(WebComponent element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    public static void main(String[] args) {
        AntdFeedbackTestCases test = new AntdFeedbackTestCases();
        try {
            test.setUpDriver(EDGE);
            test.testAlert();
            test.testModal();
            test.testProgress();
            test.testSkeleton();
            test.testSpin();
            test.testDrawer();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
