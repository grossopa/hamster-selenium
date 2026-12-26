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
package com.github.grossopa.playwright.component.mat.main;

import com.github.grossopa.playwright.component.mat.config.MatConfig;
import com.github.grossopa.playwright.component.mat.finder.MatOverlayFinder;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.WebComponent;
import com.microsoft.playwright.Keyboard;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MatSelectTest {

    MatSelect testSubject;
    Locator locator = mock(Locator.class);
    ComponentDriver driver = mock(ComponentDriver.class);
    MatConfig config = mock(MatConfig.class);
    MatOverlayFinder overlayFinder = mock(MatOverlayFinder.class);

    @BeforeEach
    void setUp() {
        when(config.getComponentCssPrefix()).thenReturn("mat-mdc-");
        testSubject = new MatSelect(locator, driver, config, overlayFinder);
    }

    @Test
    void getComponentName() {
        assertEquals("Select", testSubject.getComponentName());
    }

    @Test
    void validate() {
        when(locator.getAttribute("class")).thenReturn("mat-mdc-select");
        assertTrue(testSubject.validate());
    }

    @Test
    void validateFalse() {
        when(locator.getAttribute("class")).thenReturn("mat-other");
        assertFalse(testSubject.validate());
    }

    @Test
    void testToString() {
        when(overlayFinder.toString()).thenReturn("overlayFinder");
        when(locator.toString()).thenReturn("inner-locator");
        assertEquals("MatSelect{overlayFinder=overlayFinder, locator=inner-locator}", testSubject.toString());
    }

    @Test
    void componentConstructor() {
        WebComponent component = mock(WebComponent.class);
        when(component.locator()).thenReturn(locator);
        assertInstanceOf(MatSelect.class, new MatSelect(component, driver, config, overlayFinder));
    }

    @Test
    void getSelectedValue() {
        Locator valueLocator = mock(Locator.class);
        Locator firstLocator = mock(Locator.class);
        when(locator.locator(".mat-mdc-select-value")).thenReturn(valueLocator);
        when(valueLocator.first()).thenReturn(firstLocator);
        when(firstLocator.innerText()).thenReturn("Option A");
        assertEquals("Option A", testSubject.getSelectedValue());
    }

    @Test
    void getTrigger() {
        Locator triggerLocator = mock(Locator.class);
        Locator firstLocator = mock(Locator.class);
        when(locator.locator(".mat-mdc-select-trigger")).thenReturn(triggerLocator);
        when(triggerLocator.first()).thenReturn(firstLocator);
        assertNotNull(testSubject.getTrigger());
    }

    @Test
    void openOptionsNotOpen() {
        when(driver.findComponents(".mat-mdc-select-panel")).thenReturn(List.of());
        when(overlayFinder.findTopVisibleContainer()).thenThrow(new NoSuchElementException("no overlay"));
        Locator triggerLocator = mock(Locator.class);
        Locator firstLocator = mock(Locator.class);
        when(locator.locator(".mat-mdc-select-trigger")).thenReturn(triggerLocator);
        when(triggerLocator.first()).thenReturn(firstLocator);
        testSubject.openOptions();
        verify(firstLocator).click();
    }

    @Test
    void openOptionsAlreadyOpen() {
        WebComponent panel = mock(WebComponent.class);
        when(panel.isVisible()).thenReturn(true);
        when(driver.findComponents(".mat-mdc-select-panel")).thenReturn(List.of(panel));
        testSubject.openOptions();
        verify(locator, never()).locator(".mat-mdc-select-trigger");
    }

    @Test
    void closeOptionsPanelOpen() {
        WebComponent panel = mock(WebComponent.class);
        when(panel.isVisible()).thenReturn(true);
        when(driver.findComponents(".mat-mdc-select-panel")).thenReturn(List.of(panel));
        Page page = mock(Page.class);
        Keyboard keyboard = mock(Keyboard.class);
        when(driver.page()).thenReturn(page);
        when(page.keyboard()).thenReturn(keyboard);
        testSubject.closeOptions();
        verify(keyboard).press("Escape");
    }

    @Test
    void closeOptionsPanelNotOpen() {
        when(driver.findComponents(".mat-mdc-select-panel")).thenReturn(List.of());
        when(overlayFinder.findTopVisibleContainer()).thenThrow(new NoSuchElementException("no overlay"));
        testSubject.closeOptions();
        verify(driver, never()).page();
    }

    @Test
    void getOptions() {
        WebComponent panel = mock(WebComponent.class);
        when(panel.isVisible()).thenReturn(true);
        when(driver.findComponents(".mat-mdc-select-panel")).thenReturn(List.of(panel));
        when(config.getTagPrefix()).thenReturn("mat-");
        Locator option1 = mock(Locator.class);
        Locator option2 = mock(Locator.class);
        WebComponent optComp1 = new com.github.grossopa.playwright.core.DefaultWebComponent(option1, driver);
        WebComponent optComp2 = new com.github.grossopa.playwright.core.DefaultWebComponent(option2, driver);
        when(panel.findComponents("mat-option")).thenReturn(List.of(optComp1, optComp2));
        assertEquals(2, testSubject.getOptions().size());
    }

    @Test
    void getOptionsNotOpen() {
        when(driver.findComponents(".mat-mdc-select-panel")).thenReturn(List.of());
        when(overlayFinder.findTopVisibleContainer()).thenThrow(new NoSuchElementException("no overlay"));
        assertThrows(IllegalStateException.class, () -> testSubject.getOptions());
    }

    @Test
    void selectByVisibleText() {
        WebComponent panel = mock(WebComponent.class);
        when(panel.isVisible()).thenReturn(true);
        when(driver.findComponents(".mat-mdc-select-panel")).thenReturn(List.of(panel));
        when(config.getTagPrefix()).thenReturn("mat-");
        Locator option1Loc = mock(Locator.class);
        Locator option2Loc = mock(Locator.class);
        WebComponent optComp1 = new com.github.grossopa.playwright.core.DefaultWebComponent(option1Loc, driver);
        WebComponent optComp2 = new com.github.grossopa.playwright.core.DefaultWebComponent(option2Loc, driver);
        when(panel.findComponents("mat-option")).thenReturn(List.of(optComp1, optComp2));
        when(option1Loc.innerText()).thenReturn("Option A");
        when(option2Loc.innerText()).thenReturn("Option B");
        testSubject.selectByVisibleText("Option B");
        verify(option2Loc).click();
    }

    @Test
    void selectByIndex() {
        WebComponent panel = mock(WebComponent.class);
        when(panel.isVisible()).thenReturn(true);
        when(driver.findComponents(".mat-mdc-select-panel")).thenReturn(List.of(panel));
        when(config.getTagPrefix()).thenReturn("mat-");
        Locator option1Loc = mock(Locator.class);
        WebComponent optComp1 = new com.github.grossopa.playwright.core.DefaultWebComponent(option1Loc, driver);
        when(panel.findComponents("mat-option")).thenReturn(List.of(optComp1));
        testSubject.selectByIndex(0);
        verify(option1Loc).click();
    }

    @Test
    void isMultipleTrue() {
        when(locator.getAttribute("class")).thenReturn("mat-mdc-select mat-mdc-select-multiple");
        assertTrue(testSubject.isMultiple());
    }

    @Test
    void isMultipleFalse() {
        when(locator.getAttribute("class")).thenReturn("mat-mdc-select");
        assertFalse(testSubject.isMultiple());
    }

    @Test
    void equalsSameInstance() {
        assertEquals(testSubject, testSubject);
    }

    @Test
    void equalsDifferentInstance() {
        MatSelect other = new MatSelect(locator, driver, config, overlayFinder);
        assertNotEquals(testSubject, other);
    }

    @Test
    void hashCodeConsistent() {
        assertEquals(testSubject.hashCode(), testSubject.hashCode());
    }

    @Test
    void tryToFindSelectPanelOverlayFallback() {
        when(driver.findComponents(".mat-mdc-select-panel")).thenReturn(List.of());
        MatOverlayContainer container = mock(MatOverlayContainer.class);
        Locator panelLocator = mock(Locator.class);
        when(container.findComponents(".mat-mdc-select-panel"))
                .thenReturn(List.of(new com.github.grossopa.playwright.core.DefaultWebComponent(panelLocator, driver)));
        when(panelLocator.isVisible()).thenReturn(true);
        when(overlayFinder.findTopVisibleContainer()).thenReturn(container);
        // openOptions should not click trigger because panel is found via overlay
        testSubject.openOptions();
        verify(locator, never()).locator(".mat-mdc-select-trigger");
    }

    @Test
    void tryToFindSelectPanelOverlayEmpty() {
        when(driver.findComponents(".mat-mdc-select-panel")).thenReturn(List.of());
        MatOverlayContainer container = mock(MatOverlayContainer.class);
        when(container.findComponents(".mat-mdc-select-panel")).thenReturn(List.of());
        when(overlayFinder.findTopVisibleContainer()).thenReturn(container);
        // panel not found anywhere → openOptions should click trigger
        Locator triggerLocator = mock(Locator.class);
        Locator firstLocator = mock(Locator.class);
        when(locator.locator(".mat-mdc-select-trigger")).thenReturn(triggerLocator);
        when(triggerLocator.first()).thenReturn(firstLocator);
        testSubject.openOptions();
        verify(firstLocator).click();
    }

    @Test
    void tryToFindSelectPanelOverlayException() {
        when(driver.findComponents(".mat-mdc-select-panel")).thenReturn(List.of());
        when(overlayFinder.findTopVisibleContainer()).thenThrow(new RuntimeException("overlay error"));
        // overlay finder throws → should fallback and click trigger
        Locator triggerLocator = mock(Locator.class);
        Locator firstLocator = mock(Locator.class);
        when(locator.locator(".mat-mdc-select-trigger")).thenReturn(triggerLocator);
        when(triggerLocator.first()).thenReturn(firstLocator);
        testSubject.openOptions();
        verify(firstLocator).click();
    }
}
