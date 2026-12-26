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

import com.github.grossopa.hamster.selenium.component.mat.config.MatConfig;
import com.github.grossopa.hamster.selenium.component.mat.finder.MatMenuItemFinder;
import com.github.grossopa.hamster.selenium.component.mat.main.MatButton;
import com.github.grossopa.hamster.selenium.component.mat.main.MatMenu;
import com.github.grossopa.hamster.selenium.component.mat.main.sub.MatMenuItem;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.core.locator.By2;
import org.openqa.selenium.By;

import java.util.List;

import static com.github.grossopa.selenium.core.driver.WebDriverType.EDGE;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the actual features of {@link MatMenuItem}
 *
 * @author Jack Yin
 * @since 1.6
 */
public class MatMenuItemTestCases extends MatTestSupport {

    public void testMenuWithIcons() {
        navigateToExamples(baseUrl() + "menu/examples", "menu-icons-example");
        MatButton iconButton = driver.findComponent(By.tagName("menu-icons-example"))
                .findComponent(By2.xpathBuilder().relative("button").build()).as(matComponents()).toButton();
        iconButton.click();

        MatMenuItemFinder finder = new MatMenuItemFinder(driver, matConfig());
        MatMenu menu = finder.findTopMenu(300L);

        List<MatMenuItem> menuItems = menu.getMenuItems();

        assertEquals(3, menuItems.size());
        assertTrue(menuItems.get(0).isEnabled());
        assertFalse(menuItems.get(1).isEnabled());
        assertTrue(menuItems.get(2).isEnabled());

        // the doc site is slow; poll until the menu item texts are rendered
        assertEquals("Redial", awaitText(menuItems.get(0).findComponent(By.tagName("span"))));
        assertEquals("Check voice mail", awaitText(menuItems.get(1).findComponent(By.tagName("span"))));
        assertEquals("Disable alerts", awaitText(menuItems.get(2).findComponent(By.tagName("span"))));

        menu.close();
        driver.threadSleep(1500L);
    }

    public void testNestedMenu() {
        navigateToExamples(baseUrl() + "menu/examples", "menu-nested-example");
        MatButton animalIndexButton = driver.findComponent(By.tagName("menu-nested-example"))
                .findComponent(By2.xpathBuilder().relative("button").build()).as(matComponents()).toButton();

        animalIndexButton.click();

        MatMenuItemFinder finder = new MatMenuItemFinder(driver, matConfig());
        MatMenu menu = finder.findTopMenu(300L);
        expandAfterTextRendered(menu, "Vertebrates").expandItemByText("Amphibians", 300L, 300L);

        List<MatMenu> menus = finder.findMenus(0L);

        assertEquals(3, menus.size());
        menus.forEach(container -> assertTrue(container.validate()));

        assertEquals("Vertebrates", awaitText(menus.get(0).findComponentsAs(By.className(cssClass("menu-item", "menu-item")),
                c -> c.as(matComponents()).toMenuItem()).stream().peek(item -> assertTrue(item::validate))
                .filter(MatMenuItem::isExpanded).findFirst().orElseThrow()));

        assertEquals("Amphibians", awaitText(menus.get(1).findComponentsAs(By.className(cssClass("menu-item", "menu-item")),
                c -> c.as(matComponents()).toMenuItem()).stream().peek(item -> assertTrue(item::validate))
                .filter(MatMenuItem::isExpanded).findFirst().orElseThrow()));

        MatMenu menuToClose;
        while ((menuToClose = finder.findTopMenu()) != null) {
            menuToClose.close();
            driver.threadSleep(1500L);
        }
    }

    public void testNestedMenuComplexActions() {
        navigateToExamples(baseUrl() + "menu/examples", "menu-nested-example");
        MatButton animalIndexButton = driver.findComponent(By.tagName("menu-nested-example"))
                .findComponent(By2.xpathBuilder().relative("button").build()).as(matComponents()).toButton();
        animalIndexButton.click();

        MatMenuItemFinder finder = new MatMenuItemFinder(driver, matConfig());
        MatMenu menu1 = finder.findTopMenu(300L);
        menu1.expandItemByIndex(1, 300L, 300L);
        menu1.expandItemByIndex(0, 300L, 300L);
        assertTrue(menu1.getMenuItems().get(0).isExpanded());

        MatMenu menuToClose;
        while ((menuToClose = finder.findTopMenu()) != null) {
            menuToClose.close();
            driver.threadSleep(1500L);
        }
    }

    public void testSelection() {
        navigateToExamples(baseUrl() + "menu/examples", "menu-nested-example");
        MatButton animalIndexButton = driver.findComponent(By.tagName("menu-nested-example"))
                .findComponent(By2.xpathBuilder().relative("button").build()).as(matComponents()).toButton();

        animalIndexButton.click();

        MatMenuItemFinder finder = new MatMenuItemFinder(driver, matConfig());
        MatMenu menu = finder.findTopMenu(300L);
        MatMenu menu3 = expandAfterTextRendered(menu, "Vertebrates").expandItemByText("Amphibians", 300L, 300L);

        menu3.selectItemByIndex(0);
        driver.threadSleep(1500L);
        assertNull(finder.findTopMenu());

        animalIndexButton.click();

        MatMenu menu11 = finder.findTopMenu(300L);
        MatMenu menu31 = menu11.expandItemByText("Vertebrates", 300L, 300L).expandItemByText("Amphibians", 300L, 300L);

        menu31.selectItemByText("Arroyo toad");
        driver.threadSleep(1500L);
        assertNull(finder.findTopMenu());
    }

    /**
     * Waits until the menu item texts are rendered on the slow doc site, then expands the item by text.
     */
    private MatMenu expandAfterTextRendered(MatMenu menu, String text) {
        // the doc site is slow; poll until any menu item text is rendered before matching by text
        for (int i = 0; i < 40; i++) {
            MatMenuItem rendered = menu.getMenuItems().stream()
                    .filter(item -> item.getText() != null && !item.getText().isBlank()).findFirst().orElse(null);
            if (rendered != null) {
                break;
            }
            driver.threadSleep(250L);
        }
        return menu.expandItemByText(text, 300L, 300L);
    }

    private String awaitText(WebComponent component) {
        for (int i = 0; i < 40; i++) {
            String text = component.getText();
            if (text != null && !text.isBlank()) {
                return text;
            }
            driver.threadSleep(250L);
        }
        return component.getText();
    }

    public static void main(String[] args) {
        MatMenuItemTestCases test = new MatMenuItemTestCases();
        try {
            test.setUpDriver(EDGE);
            test.navigateToExamples(test.baseUrl() + "menu/examples", "menu-icons-example");
            test.testMenuWithIcons();
            test.testNestedMenu();
            test.testNestedMenuComplexActions();
            test.testSelection();
        } catch (RuntimeException ex) {
            ex.printStackTrace();
            throw ex;
        }
    }
}
