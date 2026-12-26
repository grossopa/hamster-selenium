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
package com.github.grossopa.hamster.selenium.component.mat.main;

import com.github.grossopa.hamster.selenium.component.mat.config.MatConfig;
import com.github.grossopa.hamster.selenium.component.mat.exception.MenuItemNotFoundException;
import com.github.grossopa.hamster.selenium.component.mat.main.sub.MatMenuItem;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.WebComponent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.function.Function;

import static com.google.common.collect.Lists.newArrayList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.openqa.selenium.By.className;

/**
 * Tests for {@link MatMenu}
 *
 * @author Jack Yin
 * @since 1.6
 */
class MatMenuTest {

    MatMenu testSubject;

    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    MatConfig config = mock(MatConfig.class);

    List<WebElement> menuItems = newArrayList();
    WebElement menuItem1 = mock(WebElement.class);
    WebElement menuItem2 = mock(WebElement.class);
    WebElement menuItem3 = mock(WebElement.class);

    WebComponent menuPanel = mock(WebComponent.class);
    WebElement menuPanelElement = mock(WebElement.class);

    @BeforeEach
    @SuppressWarnings({"unchecked", "rawtypes"})
    void setUp() {
        menuItems.add(menuItem1);
        menuItems.add(menuItem2);
        menuItems.add(menuItem3);

        when(menuItem1.getDomAttribute("class")).thenReturn("mat-mdc-menu-item-submenu-trigger");
        when(menuItem2.getDomAttribute("class")).thenReturn("mat-mdc-menu-item-submenu-trigger");
        when(menuItem3.getDomAttribute("class")).thenReturn("mat-mdc-menu-item-submenu-trigger");

        when(menuItem1.getText()).thenReturn("Item 1");
        when(menuItem2.getText()).thenReturn("Item 2");
        when(menuItem3.getText()).thenReturn("Item 3");

        when(element.findElements(By.className("mat-mdc-menu-item"))).thenReturn(menuItems);

        WebDriverWait wait = mock(WebDriverWait.class);
        MatOverlayContainer overlayContainer = mock(MatOverlayContainer.class);

        WebComponent box = mock(WebComponent.class);

        when(driver.createWait(anyLong())).thenReturn(wait);
        when(wait.until(any())).then(a -> {
            Function func = a.getArgument(0);
            return func.apply(driver);
        });


        when(driver.findComponentsAs(eq(By.xpath("/html/body/div[contains(@class,'cdk-overlay-container')]")),
                any())).thenReturn(newArrayList(overlayContainer));
        when(overlayContainer.isDisplayed()).thenReturn(true);
        when(menuPanel.getWrappedElement()).thenReturn(menuPanelElement);

        when(box.findComponent(By.className("mat-mdc-menu-panel"))).thenReturn(menuPanel);
        List<WebComponent> boxes = newArrayList(box);
        when(overlayContainer.findComponents(className("cdk-overlay-connected-position-bounding-box"))).thenReturn(
                boxes);

        when(config.getOverlayAbsolutePath()).thenReturn("/html/body");
        when(config.getComponentCssPrefix()).thenReturn("mat-mdc-");
        when(config.getCdkPrefix()).thenReturn("cdk-");
        when(config.getTagPrefix()).thenReturn("mat-");
        testSubject = new MatMenu(element, driver, config);
    }

    @Test
    void getComponentName() {
        assertEquals("Menu", testSubject.getComponentName());
    }

    @Test
    void validate() {
        when(element.getDomAttribute("class")).thenReturn("mat-mdc-menu-panel");
        assertTrue(testSubject.validate());
    }

    @Test
    void validateNegative() {
        when(element.getDomAttribute("class")).thenReturn("mat-mdc-menu-panel-23");
        assertFalse(testSubject.validate());
    }

    @Test
    void testToString() {
        when(element.toString()).thenReturn("element");
        assertEquals("MatMenu{element=element}", testSubject.toString());
    }

    @Test
    void getMenuItems() {
        assertEquals(3, testSubject.getMenuItems().size());
    }

    @Test
    void expandItemByIndex() {
        MatMenu menu = testSubject.expandItemByIndex(1, 100L, 100L);
        assertEquals(menuPanelElement, menu.getWrappedElement());
        verify(driver, times(1)).moveTo(argThat(arg -> {
            MatMenuItem interactedMenuItem = (MatMenuItem) arg;
            assertEquals(menuItem2, interactedMenuItem.getWrappedElement());
            return true;
        }));
    }

    @Test
    void selectItemByIndex() {
        testSubject.selectItemByIndex(1);
        verify(menuItem2, times(1)).click();
    }

    @Test
    void expandItemByText() {
        MatMenu menu = testSubject.expandItemByText("Item 2", 100L, 100L);
        assertEquals(menuPanelElement, menu.getWrappedElement());
        verify(driver, times(1)).moveTo(argThat(arg -> {
            MatMenuItem interactedMenuItem = (MatMenuItem) arg;
            assertEquals(menuItem2, interactedMenuItem.getWrappedElement());
            return true;
        }));
    }

    @Test
    void selectItemByText() {
        testSubject.selectItemByText("Item 3");
        verify(menuItem3, times(1)).click();
    }

    @Test
    void selectItemByTextNotMatch() {
        assertThrows(MenuItemNotFoundException.class, () -> testSubject.selectItemByText("Item 4"));
    }

    @Test
    void close() {
        testSubject.close();
        verify(element, times(1)).sendKeys(Keys.ESCAPE);
    }

}
