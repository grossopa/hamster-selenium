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
import com.github.grossopa.hamster.selenium.component.mat.exception.OptionNotClosedException;
import com.github.grossopa.hamster.selenium.component.mat.finder.MatOverlayFinder;
import com.github.grossopa.hamster.selenium.component.mat.main.sub.MatOption;
import com.github.grossopa.hamster.selenium.core.util.SimpleEqualsTester;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.WebComponent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.function.Function;

import static com.google.common.collect.Lists.newArrayList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MatSelectTest {

    MatSelect testSubject;
    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    MatConfig config = mock(MatConfig.class);
    MatOverlayFinder overlayFinder = mock(MatOverlayFinder.class);
    WebDriverWait wait = mock(WebDriverWait.class);
    MatOverlayContainer overlayContainer = mock(MatOverlayContainer.class);

    private void mockPagePanelPresent() {
        WebComponent panel = mock(WebComponent.class);
        when(panel.isDisplayed()).thenReturn(true);
        when(driver.findComponents(By.className("mat-mdc-select-panel"))).thenReturn(newArrayList(panel));
    }

    private void mockPagePanelNotPresent() {
        when(driver.findComponents(By.className("mat-mdc-select-panel"))).thenReturn(newArrayList());
    }

    private void mockOverlayPanelPresent() {
        WebComponent panel = mock(WebComponent.class);
        when(panel.isDisplayed()).thenReturn(true);
        when(overlayContainer.findComponents(By.className("mat-mdc-select-panel"))).thenReturn(newArrayList(panel));
        when(overlayFinder.findTopVisibleContainer()).thenReturn(overlayContainer);
    }

    private void mockNoPanelAnywhere() {
        mockPagePanelNotPresent();
        when(overlayFinder.findTopVisibleContainer()).thenReturn(null);
    }

    private MatOption createOption(String text) {
        MatOption option = mock(MatOption.class);
        when(option.getText()).thenReturn(text);
        return option;
    }

    @SuppressWarnings("unchecked")
    private void mockPanelWithOptions(List<MatOption> options) {
        mockPagePanelPresent();
        WebComponent panel = driver.findComponents(By.className("mat-mdc-select-panel")).get(0);
        doReturn(options).when(panel).findComponentsAs(eq(By.tagName("mat-option")), any());
    }

    @BeforeEach
    @SuppressWarnings("all")
    void setUp() {
        when(config.getComponentCssPrefix()).thenReturn("mat-mdc-");
        when(config.getTagPrefix()).thenReturn("mat-");
        when(driver.createWait(anyLong())).thenReturn(wait);
        when(wait.until(any())).then(answer -> {
            Function func = answer.getArgument(0);
            return func.apply(driver);
        });
        testSubject = new MatSelect(element, driver, config, overlayFinder);
    }

    @Test
    void constructor1() {
        assertDoesNotThrow(() -> new MatSelect(element, driver, config));
    }

    @Test
    void getComponentName() {
        assertEquals("Select", testSubject.getComponentName());
    }

    @Test
    void validate() {
        when(element.getDomAttribute("class")).thenReturn("mat-mdc-select");
        assertTrue(testSubject.validate());
    }

    @Test
    void validateFalse() {
        when(element.getDomAttribute("class")).thenReturn("mat-other");
        assertFalse(testSubject.validate());
    }

    @Test
    void getSelectedValue() {
        WebElement valueElement = mock(WebElement.class);
        when(valueElement.getText()).thenReturn("Selected Option");
        when(element.findElement(By.className("mat-mdc-select-value"))).thenReturn(valueElement);

        assertEquals("Selected Option", testSubject.getSelectedValue());
    }

    @Test
    void getTrigger() {
        WebElement triggerElement = mock(WebElement.class);
        when(element.findElement(By.className("mat-mdc-select-trigger"))).thenReturn(triggerElement);

        WebComponent result = testSubject.getTrigger();
        assertNotNull(result);
        assertEquals(triggerElement, result.getWrappedElement());
    }

    @Test
    void openOptionsPanelAlreadyPresent() {
        mockPagePanelPresent();
        testSubject.openOptions();
        verify(element, never()).click();
    }

    @Test
    void openOptionsPanelNotPresent() {
        mockNoPanelAnywhere();
        WebElement triggerElement = mock(WebElement.class);
        when(element.findElement(By.className("mat-mdc-select-trigger"))).thenReturn(triggerElement);

        testSubject.openOptions();
        verify(triggerElement, times(1)).click();
    }

    @Test
    void closeOptionsPanelNotPresent() {
        mockNoPanelAnywhere();
        testSubject.closeOptions();
        verify(element, never()).sendKeys(any(Keys.class));
    }

    @Test
    void closeOptionsPanelPresentAndClosed() {
        mockPagePanelPresent();
        doAnswer(invocation -> {
            mockPagePanelNotPresent();
            return null;
        }).when(element).sendKeys(Keys.ESCAPE);

        testSubject.closeOptions();
        verify(element, times(1)).sendKeys(Keys.ESCAPE);
    }

    @Test
    void closeOptionsPanelPresentButNotClosed() {
        // Use a single panel mock that stays displayed across all calls
        WebComponent panel = mock(WebComponent.class);
        when(panel.isDisplayed()).thenReturn(true);
        when(driver.findComponents(By.className("mat-mdc-select-panel"))).thenReturn(newArrayList(panel));
        // Simulate real WebDriverWait behavior: throws TimeoutException when condition not met
        doThrow(new TimeoutException("timed out")).when(wait).until(any());

        assertThrows(OptionNotClosedException.class, () -> testSubject.closeOptions());
    }

    @Test
    void getOptions() {
        MatOption option1 = createOption("Option 1");
        MatOption option2 = createOption("Option 2");
        mockPanelWithOptions(newArrayList(option1, option2));

        List<MatOption> result = testSubject.getOptions();
        assertEquals(2, result.size());
        assertEquals("Option 1", result.get(0).getText());
    }

    @Test
    void getOptionsPanelNotOpen() {
        mockNoPanelAnywhere();
        assertThrows(IllegalStateException.class, () -> testSubject.getOptions());
    }

    @Test
    void selectByVisibleText() {
        MatOption option1 = createOption("Option 1");
        MatOption option2 = createOption("Option 2");
        mockPanelWithOptions(newArrayList(option1, option2));

        testSubject.selectByVisibleText("Option 2");
        verify(option2, times(1)).click();
        verify(option1, never()).click();
    }

    @Test
    void selectByVisibleTextNotFound() {
        MatOption option1 = createOption("Option 1");
        mockPanelWithOptions(newArrayList(option1));

        testSubject.selectByVisibleText("Non-existent");
        verify(option1, never()).click();
    }

    @Test
    void selectByIndex() {
        MatOption option1 = createOption("Option 1");
        MatOption option2 = createOption("Option 2");
        mockPanelWithOptions(newArrayList(option1, option2));

        testSubject.selectByIndex(1);
        verify(option2, times(1)).click();
    }

    @Test
    void isMultipleTrue() {
        when(element.getDomAttribute("class")).thenReturn("mat-mdc-select mat-mdc-select-multiple");
        assertTrue(testSubject.isMultiple());
    }

    @Test
    void isMultipleFalse() {
        when(element.getDomAttribute("class")).thenReturn("mat-mdc-select");
        assertFalse(testSubject.isMultiple());
    }

    @Test
    void tryToFindSelectPanelFromPageLevel() {
        mockPagePanelPresent();
        assertTrue(testSubject.tryToFindSelectPanel().isPresent());
    }

    @Test
    void tryToFindSelectPanelFromOverlay() {
        mockPagePanelNotPresent();
        mockOverlayPanelPresent();
        assertTrue(testSubject.tryToFindSelectPanel().isPresent());
    }

    @Test
    void tryToFindSelectPanelNotFound() {
        mockNoPanelAnywhere();
        assertTrue(testSubject.tryToFindSelectPanel().isEmpty());
    }

    @Test
    void tryToFindSelectPanelOverlayNull() {
        mockPagePanelNotPresent();
        when(overlayFinder.findTopVisibleContainer()).thenReturn(null);
        assertTrue(testSubject.tryToFindSelectPanel().isEmpty());
    }

    @Test
    void testEquals() {
        SimpleEqualsTester tester = new SimpleEqualsTester();
        tester.addEqualityGroup(
                new MatSelect(element, driver, config, overlayFinder),
                new MatSelect(element, driver, config, overlayFinder));
        tester.addEqualityGroup(
                new MatSelect(mock(WebElement.class), driver, config, overlayFinder));
        tester.addEqualityGroup(
                new MatSelect(element, mock(ComponentWebDriver.class), config, overlayFinder));
        tester.addEqualityGroup(
                new MatSelect(element, driver, mock(MatConfig.class), overlayFinder));
        tester.addEqualityGroup(
                new MatSelect(element, driver, config, mock(MatOverlayFinder.class)));
        tester.testEquals();
    }

    @Test
    void testHashCode() {
        MatSelect select1 = new MatSelect(element, driver, config, overlayFinder);
        MatSelect select2 = new MatSelect(element, driver, config, overlayFinder);
        assertEquals(select1.hashCode(), select2.hashCode());
    }

    @Test
    void testToString() {
        when(overlayFinder.toString()).thenReturn("overlayFinder");
        when(element.toString()).thenReturn("inner-element");
        assertEquals("MatSelect{overlayFinder=overlayFinder, element=inner-element}", testSubject.toString());
    }
}
