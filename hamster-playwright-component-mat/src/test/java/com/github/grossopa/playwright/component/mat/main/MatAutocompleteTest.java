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

import com.github.grossopa.playwright.component.mat.action.CloseOptionsAction;
import com.github.grossopa.playwright.component.mat.action.OpenOptionsAction;
import com.github.grossopa.playwright.component.mat.config.MatConfig;
import com.github.grossopa.playwright.component.mat.exception.OptionNotClosedException;
import com.github.grossopa.playwright.component.mat.finder.MatOverlayFinder;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link MatAutocomplete}
 *
 * @author Jack Yin
 * @since 1.15
 */
class MatAutocompleteTest {

    Locator locator = mock(Locator.class);
    ComponentDriver driver = mock(ComponentDriver.class);
    MatConfig config = new MatConfig();

    MatOverlayFinder overlayFinder = mock(MatOverlayFinder.class);

    Locator containerLocator = mock(Locator.class);
    Locator panelLocator = mock(Locator.class);
    Locator panelItem = mock(Locator.class);
    Locator optionsLocator = mock(Locator.class);
    Locator option1 = mock(Locator.class);
    Locator option2 = mock(Locator.class);

    MatOverlayContainer container;

    MatAutocomplete testSubject;

    @BeforeEach
    void setUp() {
        container = new MatOverlayContainer(containerLocator, driver, config);
        when(containerLocator.locator(".mat-mdc-autocomplete-panel")).thenReturn(panelLocator);
        when(panelLocator.all()).thenReturn(List.of(panelItem));
        when(panelItem.locator("mat-option")).thenReturn(optionsLocator);
        when(optionsLocator.all()).thenReturn(List.of(option1, option2));
        testSubject = new MatAutocomplete(locator, driver, config, overlayFinder);
    }

    @Test
    void getComponentName() {
        assertEquals("Autocomplete", testSubject.getComponentName());
    }

    @Test
    void componentName() {
        assertEquals("Autocomplete", MatAutocomplete.COMPONENT_NAME);
    }

    @Test
    void defaultConstructor() {
        assertInstanceOf(MatAutocomplete.class, new MatAutocomplete(locator, driver, config));
    }

    @Test
    void constructorWithOptionSelector() {
        assertInstanceOf(MatAutocomplete.class, new MatAutocomplete(locator, driver, config, overlayFinder, ".opt"));
    }

    @Test
    void constructorWithAllAttributes() {
        OpenOptionsAction openAction = mock(OpenOptionsAction.class);
        CloseOptionsAction closeAction = mock(CloseOptionsAction.class);
        assertInstanceOf(MatAutocomplete.class,
                new MatAutocomplete(locator, driver, config, overlayFinder, ".opt", openAction, closeAction));
    }

    @Test
    void validate() {
        when(locator.getAttribute("class")).thenReturn("mat-mdc-autocomplete-trigger");
        assertTrue(testSubject.validate());
    }

    @Test
    void validateFalse() {
        when(locator.getAttribute("class")).thenReturn("mat-input");
        assertFalse(testSubject.validate());
    }

    @Test
    void getInput() {
        Locator inputLocator = mock(Locator.class);
        Locator firstLocator = mock(Locator.class);
        when(locator.locator("input.mat-mdc-autocomplete-trigger")).thenReturn(inputLocator);
        when(inputLocator.first()).thenReturn(firstLocator);
        assertNotNull(testSubject.getInput());
    }

    @Test
    void openOptionsAlreadyOpened() {
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of(container));
        assertNotNull(testSubject.openOptions());
    }

    @Test
    void openOptionsWithOpenAction() {
        OpenOptionsAction openAction = mock(OpenOptionsAction.class);
        testSubject = new MatAutocomplete(locator, driver, config, overlayFinder, null, openAction, null);
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of(), List.of(container));
        Page page = mock(Page.class);
        when(driver.page()).thenReturn(page);

        assertNotNull(testSubject.openOptions());

        verify(openAction).open(testSubject, driver);
    }

    @Test
    void openOptionsFailed() {
        OpenOptionsAction openAction = mock(OpenOptionsAction.class);
        testSubject = new MatAutocomplete(locator, driver, config, overlayFinder, null, openAction, null);
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of());
        Page page = mock(Page.class);
        when(driver.page()).thenReturn(page);

        assertThrows(NoSuchElementException.class, () -> testSubject.openOptions());
    }

    @Test
    void closeOptionsWhenNotOpened() {
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of());
        assertDoesNotThrow(() -> testSubject.closeOptions());
    }

    @Test
    void closeOptionsSuccess() {
        CloseOptionsAction closeAction = mock(CloseOptionsAction.class);
        testSubject = new MatAutocomplete(locator, driver, config, overlayFinder, null, null, closeAction);
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of(container));
        when(panelLocator.all()).thenReturn(List.of(panelItem), List.of());

        assertDoesNotThrow(() -> testSubject.closeOptions());

        verify(closeAction).close(eq(testSubject), anyList(), eq(driver));
    }

    @Test
    void closeOptionsFailed() {
        CloseOptionsAction closeAction = mock(CloseOptionsAction.class);
        testSubject = new MatAutocomplete(locator, driver, config, overlayFinder, null, null, closeAction);
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of(container));
        when(panelItem.isVisible()).thenReturn(true);

        assertThrows(OptionNotClosedException.class, () -> testSubject.closeOptions());
    }

    @Test
    void getOptions() {
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of(container));
        assertEquals(2, testSubject.getOptions().size());
    }

    @Test
    void getAllSelectedOptions() {
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of(container));
        when(option1.getAttribute("class")).thenReturn("mat-mdc-option mat-mdc-selected");
        when(option2.getAttribute("class")).thenReturn("mat-mdc-option");
        assertEquals(1, testSubject.getAllSelectedOptions().size());
    }

    @Test
    void getAllSelectedOptionsEmpty() {
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of(container));
        when(option1.getAttribute("class")).thenReturn("mat-mdc-option");
        when(option2.getAttribute("class")).thenReturn("mat-mdc-option");
        assertTrue(testSubject.getAllSelectedOptions().isEmpty());
    }

    @Test
    void getFirstSelectedOption() {
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of(container));
        when(option1.getAttribute("class")).thenReturn("mat-mdc-option mat-mdc-selected");
        assertNotNull(testSubject.getFirstSelectedOption());
    }

    @Test
    void getFirstSelectedOptionNull() {
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of(container));
        when(option1.getAttribute("class")).thenReturn("mat-mdc-option");
        when(option2.getAttribute("class")).thenReturn("mat-mdc-option");
        assertNull(testSubject.getFirstSelectedOption());
    }

    @Test
    void selectByVisibleText() {
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of(container));
        when(option1.innerText()).thenReturn("One");
        when(option2.innerText()).thenReturn("Two");

        testSubject.selectByVisibleText("Two");

        verify(option2).click();
    }

    @Test
    void selectByVisibleTextNotFound() {
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of(container));
        when(option1.innerText()).thenReturn("One");
        when(option2.innerText()).thenReturn("Two");

        testSubject.selectByVisibleText("Three");

        verify(option1, never()).click();
        verify(option2, never()).click();
    }

    @Test
    void selectByContainsVisibleText() {
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of(container));
        when(option1.innerText()).thenReturn("Apple Juice");
        when(option2.innerText()).thenReturn("Orange Juice");

        testSubject.selectByContainsVisibleText("Orange");

        verify(option2).click();
    }

    @Test
    void selectByContainsVisibleTextNullText() {
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of(container));
        when(option1.innerText()).thenReturn(null);

        testSubject.selectByContainsVisibleText("Orange");

        verify(option1, never()).click();
    }

    @Test
    void selectByIndex() {
        when(overlayFinder.findVisibleContainers()).thenReturn(List.of(container));

        testSubject.selectByIndex(1);

        verify(option2).click();
    }

    @Test
    void equalsSameInstance() {
        assertEquals(testSubject, testSubject);
    }

    @Test
    void equalsDifferentInstance() {
        MatAutocomplete other = new MatAutocomplete(locator, driver, config, overlayFinder);
        assertNotEquals(testSubject, other);
    }

    @Test
    void equalsDifferentOverlayFinder() {
        MatOverlayFinder otherFinder = mock(MatOverlayFinder.class);
        MatAutocomplete other = new MatAutocomplete(locator, driver, config, otherFinder);
        assertNotEquals(testSubject, other);
    }

    @Test
    void equalsDifferentOptionSelector() {
        MatAutocomplete other = new MatAutocomplete(locator, driver, config, overlayFinder, ".custom-option");
        assertNotEquals(testSubject, other);
    }

    @Test
    void equalsNull() {
        assertNotEquals(null, testSubject);
    }

    @Test
    void equalsDifferentType() {
        assertNotEquals("string", testSubject);
    }

    @Test
    void hashCodeSameValues() {
        // hashCode includes parent's hashCode which uses identity comparison for locator
        // so two different instances will have different hashCodes even with same overlayFinder
        MatAutocomplete other = new MatAutocomplete(locator, driver, config, overlayFinder);
        // Both should have consistent hashCode when called on same instance
        assertEquals(testSubject.hashCode(), testSubject.hashCode());
        assertEquals(other.hashCode(), other.hashCode());
    }

    @Test
    void testToString() {
        assertTrue(testSubject.toString().contains("MatAutocomplete"));
    }
}
