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

import com.github.grossopa.hamster.selenium.component.mat.action.AutocompleteCloseOptionsAction;
import com.github.grossopa.hamster.selenium.component.mat.action.AutocompleteOpenOptionsAction;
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
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.function.Function;

import static com.google.common.collect.Lists.newArrayList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.openqa.selenium.Keys.BACK_SPACE;

/**
 * Tests for {@link MatAutocomplete}
 *
 * @author Jack Yin
 * @since 1.6
 */
class MatAutocompleteTest {

    MatAutocomplete testSubject;
    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    MatConfig config = mock(MatConfig.class);

    MatOverlayFinder overlayFinder = mock(MatOverlayFinder.class);
    WebDriverWait wait = mock(WebDriverWait.class);

    MatOverlayContainer overlayContainer = mock(MatOverlayContainer.class);
    By optionLocator = mock(By.class);
    WebComponent autocompletePanel = mock(WebComponent.class);
    AutocompleteOpenOptionsAction openOptionsAction = mock(AutocompleteOpenOptionsAction.class);
    AutocompleteCloseOptionsAction closeOptionsAction = mock(AutocompleteCloseOptionsAction.class);

    List<WebComponent> options = newArrayList();
    WebElement inputElement = mock(WebElement.class);

    private void mockAutocompletePanelPresent() {
        when(driver.findComponents(By.className("mat-mdc-autocomplete-panel"))).thenReturn(
                newArrayList(autocompletePanel));
        when(autocompletePanel.isDisplayed()).thenReturn(true);
        when(overlayFinder.findTopVisibleContainer()).thenReturn(overlayContainer);
    }

    private void mockAutocompletePanelPresentWithDelays() {
        this.mockAutocompletePanelNotFound1();
        doAnswer(answer -> {
            this.mockAutocompletePanelPresent();
            return null;
        }).when(openOptionsAction).open(any(), any());
    }

    private void mockAutocompletePanelNotFound1() {
        when(driver.findComponents(By.className("mat-mdc-autocomplete-panel"))).thenReturn(newArrayList());
        when(overlayContainer.findComponents(By.className("mat-mdc-autocomplete-panel"))).thenReturn(newArrayList());
        when(overlayFinder.findTopVisibleContainer()).thenReturn(overlayContainer);
    }

    private void mockAutocompletePanelNotFound2() {
        when(driver.findComponents(By.className("mat-mdc-autocomplete-panel"))).thenReturn(newArrayList());
        when(overlayFinder.findTopVisibleContainer()).thenReturn(null);
    }

    private void mockAutocompletePanelNotFound3() {
        when(driver.findComponents(By.className("mat-mdc-autocomplete-panel"))).thenReturn(
                newArrayList(autocompletePanel));
        when(autocompletePanel.isDisplayed()).thenReturn(false);
        when(overlayFinder.findTopVisibleContainer()).thenReturn(overlayContainer);
    }

    private MatOption createOption(String text, boolean isSelected) {
        WebElement ele = mock(WebElement.class);
        MatOption option = mock(MatOption.class);
        when(option.isSelected()).thenReturn(isSelected);
        when(option.getText()).thenReturn(text);
        when(option.getWrappedElement()).thenReturn(ele);
        when(ele.isSelected()).thenReturn(isSelected);
        when(ele.getText()).thenReturn(text);
        return option;
    }

    private void mockAutocompletePanelCloseSuccessful1() {
        this.mockAutocompletePanelPresent();
        doAnswer(answer -> {
            this.mockAutocompletePanelNotFound1();
            return null;
        }).when(closeOptionsAction).close(any(), any(), any());
    }

    private void mockAutocompletePanelCloseSuccessful2() {
        this.mockAutocompletePanelPresent();
        doAnswer(answer -> {
            this.mockAutocompletePanelNotFound2();
            return null;
        }).when(closeOptionsAction).close(any(), any(), any());
    }

    private void mockAutocompletePanelCloseSuccessful3() {
        this.mockAutocompletePanelPresent();
        doAnswer(answer -> {
            this.mockAutocompletePanelNotFound3();
            return null;
        }).when(closeOptionsAction).close(any(), any(), any());
    }

    private void mockAutocompletePanelCloseUnsuccessful1() {
        this.mockAutocompletePanelPresent();
        doAnswer(answer -> {
            this.mockAutocompletePanelPresent();
            return null;
        }).when(closeOptionsAction).close(any(), any(), any());
    }

    private void mockOptionsList() {
        options.add(createOption("Option 1", false));
        options.add(createOption("Option 2", false));
        options.add(createOption("Option 3", true));
        options.add(createOption("Option 4", false));

        when(autocompletePanel.findComponentsAs(eq(optionLocator), any())).thenReturn(options);
    }

    @BeforeEach
    @SuppressWarnings("all")
    void setUp() {
        when(config.getComponentCssPrefix()).thenReturn("mat-mdc-");
        when(driver.createWait(anyLong())).thenReturn(wait);
        when(wait.until(any())).then(answer -> {
            Function func = answer.getArgument(0);
            return func.apply(driver);
        });

        when(element.findElement(By.xpath(".//input[contains(@class,\"mat-mdc-autocomplete-trigger\")]"))).thenReturn(
                inputElement);

        testSubject = new MatAutocomplete(element, driver, config, overlayFinder, optionLocator, openOptionsAction,
                closeOptionsAction);
    }

    @Test
    void constructor1() {
        assertDoesNotThrow(() -> new MatAutocomplete(element, driver, config));
    }

    @Test
    void constructor2() {
        assertDoesNotThrow(() -> new MatAutocomplete(element, driver, config, overlayFinder));
    }

    @Test
    void constructor3() {
        assertDoesNotThrow(() -> new MatAutocomplete(element, driver, config, overlayFinder, optionLocator));
    }

    @Test
    void getComponentName() {
        assertEquals("Autocomplete", testSubject.getComponentName());
    }

    @Test
    void getInput() {
        WebComponent component = testSubject.getInput();
        assertEquals(inputElement, component.getWrappedElement());
    }

    @Test
    void getOptions2() {
        this.mockAutocompletePanelPresent();
        this.mockOptionsList();
        List<WebComponent> opt = testSubject.getOptions2();
        assertEquals(4, opt.size());
    }

    @Test
    void getOptions2WithDelays() {
        this.mockAutocompletePanelPresentWithDelays();
        this.mockOptionsList();
        List<WebComponent> opt = testSubject.getOptions2(1000L);
        assertEquals(4, opt.size());
    }

    @Test
    void getAllSelectedOptions2() {
        this.mockAutocompletePanelPresent();
        this.mockOptionsList();
        List<WebComponent> selectedOption = testSubject.getAllSelectedOptions2();
        assertEquals(1, selectedOption.size());
        assertEquals("Option 3", selectedOption.get(0).getText());
    }

    @Test
    void getAllSelectedOptions2WithDelays() {
        this.mockAutocompletePanelPresentWithDelays();
        this.mockOptionsList();
        List<WebComponent> selectedOption = testSubject.getAllSelectedOptions2(1000L);
        assertEquals(1, selectedOption.size());
        assertEquals("Option 3", selectedOption.get(0).getText());
    }

    @Test
    void openOptions1Successful() {
        this.mockAutocompletePanelPresent();
        WebComponent result = testSubject.openOptions();
        assertEquals(autocompletePanel, result);
        verify(openOptionsAction, never()).open(any(), any());
    }

    @Test
    void openOptions2Successful() {
        this.mockAutocompletePanelNotFound1();
        doAnswer(answer -> {
            this.mockAutocompletePanelPresent();
            return null;
        }).when(openOptionsAction).open(any(), any());
        WebComponent result = testSubject.openOptions();
        assertEquals(autocompletePanel, result);
    }

    @Test
    void openOptions3Successful() {
        this.mockAutocompletePanelNotFound2();
        doAnswer(answer -> {
            this.mockAutocompletePanelPresent();
            return null;
        }).when(openOptionsAction).open(any(), any());
        WebComponent result = testSubject.openOptions();
        assertEquals(autocompletePanel, result);
    }

    @Test
    void openOptions4Failed() {
        this.mockAutocompletePanelNotFound2();
        assertThrows(NoSuchElementException.class, () -> testSubject.openOptions());
    }

    @Test
    void openOptionsWithDelays1Successful() {
        this.mockAutocompletePanelNotFound2();
        doAnswer(answer -> {
            this.mockAutocompletePanelPresent();
            return null;
        }).when(openOptionsAction).open(any(), any());

        WebComponent result = testSubject.openOptions(1000L);
        assertEquals(autocompletePanel, result);
    }

    @Test
    void openOptions2Failed() {
        this.mockAutocompletePanelNotFound2();
        reset(wait);
        when(wait.until(any())).then(answer -> {
            throw new TimeoutException("");
        });
        assertThrows(TimeoutException.class, () -> testSubject.openOptions(1000L));
    }

    @Test
    void closeOptions1AlreadyClosed() {
        this.mockAutocompletePanelNotFound1();
        testSubject.closeOptions();
        assertTrue(overlayContainer.findComponents(By.className("mat-mdc-autocomplete-panel")).isEmpty());
        verify(closeOptionsAction, never()).close(any(), any(), any());
    }

    @Test
    void closeOptionsSuccessful1() {
        this.mockAutocompletePanelCloseSuccessful1();
        testSubject.closeOptions();
        assertTrue(overlayContainer.findComponents(By.className("mat-mdc-autocomplete-panel")).isEmpty());
        verify(closeOptionsAction, times(1)).close(any(), any(), any());
    }

    @Test
    void closeOptionsSuccessful2() {
        this.mockAutocompletePanelCloseSuccessful2();
        testSubject.closeOptions();
        assertNull(overlayFinder.findTopVisibleContainer());
        verify(closeOptionsAction, times(1)).close(any(), any(), any());
    }

    @Test
    void closeOptionsSuccessful3() {
        this.mockAutocompletePanelCloseSuccessful3();
        testSubject.closeOptions();
        assertFalse(autocompletePanel.isDisplayed());
        verify(closeOptionsAction, times(1)).close(any(), any(), any());
    }


    @Test
    void closeOptionsSuccessful2WithDelays() {
        this.mockAutocompletePanelCloseSuccessful2();
        testSubject.closeOptions(1000L);
        assertNull(overlayFinder.findTopVisibleContainer());
        verify(closeOptionsAction, times(1)).close(any(), any(), any());
    }

    @Test
    void closeOptionsSuccessful3WithDelays() {
        this.mockAutocompletePanelCloseSuccessful3();
        testSubject.closeOptions(1000L);
        assertFalse(autocompletePanel.isDisplayed());
        verify(closeOptionsAction, times(1)).close(any(), any(), any());
    }

    @Test
    void closeOptionsUnsuccessful1WithDelays() {
        this.mockAutocompletePanelCloseUnsuccessful1();
        testSubject.closeOptions(1000L);
        assertTrue(autocompletePanel.isDisplayed());
        verify(closeOptionsAction, times(1)).close(any(), any(), any());
    }


    @Test
    void closeOptionsUnsuccessful1() {
        this.mockAutocompletePanelPresent();
        assertThrows(OptionNotClosedException.class, () -> testSubject.closeOptions());
    }

    @Test
    void getFirstSelectedOption() {
        this.mockAutocompletePanelPresent();
        this.mockOptionsList();
        WebElement ele = testSubject.getFirstSelectedOption();
        assertEquals("Option 3", ele.getText());
    }

    @Test
    void getFirstSelectedOptionWithDelays() {
        this.mockAutocompletePanelPresentWithDelays();
        this.mockOptionsList();
        WebElement ele = testSubject.getFirstSelectedOption(1000L);
        assertEquals("Option 3", ele.getText());
    }

    @Test
    void getFirstSelectedOptionNull() {
        this.mockAutocompletePanelPresent();
        WebElement ele = testSubject.getFirstSelectedOption();
        assertNull(ele);
    }

    @Test
    void selectByVisibleText() {
        this.mockAutocompletePanelPresent();
        this.mockOptionsList();
        testSubject.selectByVisibleText("Option 2");
        verify(options.get(1), times(1)).click();
    }

    @Test
    void selectByVisibleTextNoSuchOption() {
        this.mockAutocompletePanelPresent();
        this.mockOptionsList();
        testSubject.selectByVisibleText("Option 55");
        verify(options.get(1), never()).click();
    }

    @Test
    void selectByVisibleTextWithDelays() {
        this.mockAutocompletePanelPresentWithDelays();
        this.mockOptionsList();
        testSubject.selectByVisibleText("Option 2", 1000L);
        verify(options.get(1), times(1)).click();
    }

    @Test
    void selectByIndex() {
        this.mockAutocompletePanelPresent();
        this.mockOptionsList();
        testSubject.selectByIndex(1);
        verify(options.get(1), times(1)).click();
    }

    @Test
    void selectByIndexNoSuchOption() {
        this.mockAutocompletePanelPresent();
        this.mockOptionsList();
        assertThrows(IndexOutOfBoundsException.class, () -> testSubject.selectByIndex(6));
    }

    @Test
    void selectByIndexWithDelays() {
        this.mockAutocompletePanelPresentWithDelays();
        this.mockOptionsList();
        testSubject.selectByIndex(1, 1000L);
        verify(options.get(1), times(1)).click();
    }

    @Test
    void selectByValue() {
        this.mockAutocompletePanelPresent();
        this.mockOptionsList();
        testSubject.selectByValue("Option 2");
        verify(options.get(1), times(1)).click();
    }

    @Test
    void selectByValueNoSuchOption() {
        this.mockAutocompletePanelPresent();
        this.mockOptionsList();
        testSubject.selectByValue("33333");
        verify(options.get(1), never()).click();
    }

    @Test
    void selectByValueWithDelays() {
        this.mockAutocompletePanelPresentWithDelays();
        this.mockOptionsList();
        testSubject.selectByValue("Option 2", 1000L);
        verify(options.get(1), times(1)).click();
    }

    @Test
    void deselectAll() {
        when(inputElement.getDomAttribute("value")).thenReturn("Option 2");
        testSubject.deselectAll();
        verify(inputElement, times(8)).sendKeys(BACK_SPACE);
    }

    @Test
    void deselectAllWithDelays() {
        when(inputElement.getDomAttribute("value")).thenReturn("Option 2");
        testSubject.deselectAll(1000L);
        verify(inputElement, times(8)).sendKeys(BACK_SPACE);
    }

    @Test
    void deselectByValue() {
        when(inputElement.getDomAttribute("value")).thenReturn("Option 2");
        testSubject.deselectByValue(null);
        verify(inputElement, times(8)).sendKeys(BACK_SPACE);
    }

    @Test
    void deselectByValueWithDelays() {
        when(inputElement.getDomAttribute("value")).thenReturn("Option 2");
        testSubject.deselectByValue(null, 1000L);
        verify(inputElement, times(8)).sendKeys(BACK_SPACE);
    }

    @Test
    void deselectByIndex() {
        when(inputElement.getDomAttribute("value")).thenReturn("Option 2");
        testSubject.deselectByIndex(1);
        verify(inputElement, times(8)).sendKeys(BACK_SPACE);
    }

    @Test
    void deselectByIndexWithDelays() {
        when(inputElement.getDomAttribute("value")).thenReturn("Option 2");
        testSubject.deselectByIndex(1, 1000L);
        verify(inputElement, times(8)).sendKeys(BACK_SPACE);
    }

    @Test
    void deselectByVisibleText() {
        when(inputElement.getDomAttribute("value")).thenReturn("Option 2");
        testSubject.deselectByVisibleText(null);
        verify(inputElement, times(8)).sendKeys(BACK_SPACE);
    }

    @Test
    void deselectByVisibleTextWithDelays() {
        when(inputElement.getDomAttribute("value")).thenReturn("Option 2");
        testSubject.deselectByVisibleText(null, 1000L);
        verify(inputElement, times(8)).sendKeys(BACK_SPACE);
    }

    @Test
    void selectByContainsVisibleText() {
        this.mockAutocompletePanelPresent();
        this.mockOptionsList();
        testSubject.selectByContainsVisibleText("Option 2");
        verify(options.get(1), times(1)).click();
    }

    @Test
    void selectByContainsVisibleTextNoMatch() {
        this.mockAutocompletePanelPresent();
        this.mockOptionsList();
        testSubject.selectByContainsVisibleText("ZZZZZ");
        verify(options.get(0), never()).click();
        verify(options.get(1), never()).click();
    }

    @Test
    void deSelectByContainsVisibleText() {
        when(inputElement.getDomAttribute("value")).thenReturn("Option 2");
        testSubject.deSelectByContainsVisibleText("Option");
        verify(inputElement, times(8)).sendKeys(BACK_SPACE);
    }

    @Test
    void isMultiple() {
        assertFalse(testSubject.isMultiple());
    }

    @Test
    void testEquals() {
        SimpleEqualsTester tester = new SimpleEqualsTester();
        tester.addEqualityGroup(
                new MatAutocomplete(element, driver, config, overlayFinder, optionLocator, openOptionsAction,
                        closeOptionsAction),
                new MatAutocomplete(element, driver, config, overlayFinder, optionLocator, openOptionsAction,
                        closeOptionsAction));
        tester.addEqualityGroup(
                new MatAutocomplete(mock(WebElement.class), driver, config, overlayFinder, optionLocator,
                        openOptionsAction, closeOptionsAction));
        tester.addEqualityGroup(
                new MatAutocomplete(element, mock(ComponentWebDriver.class), config, overlayFinder, optionLocator,
                        openOptionsAction, closeOptionsAction));
        tester.addEqualityGroup(
                new MatAutocomplete(element, driver, mock(MatConfig.class), overlayFinder, optionLocator,
                        openOptionsAction, closeOptionsAction));
        tester.addEqualityGroup(new MatAutocomplete(element, driver, config, null, optionLocator, openOptionsAction,
                closeOptionsAction));
        tester.addEqualityGroup(new MatAutocomplete(element, driver, config, overlayFinder, null, openOptionsAction,
                closeOptionsAction));
        tester.testEquals();
    }

    @Test
    void testToString() {
        when(overlayFinder.toString()).thenReturn("overlayFinder");
        when(optionLocator.toString()).thenReturn("optionLocator");
        when(openOptionsAction.toString()).thenReturn("openOptionsAction");
        when(closeOptionsAction.toString()).thenReturn("closeOptionsAction");
        when(element.toString()).thenReturn("element");

        assertEquals("MatAutocomplete{overlayFinder=overlayFinder, optionLocator=optionLocator, "
                        + "openOptionsAction=openOptionsAction, closeOptionsAction=closeOptionsAction, element=element}",
                testSubject.toString());
    }

    @Test
    void validate() {
        when(config.getComponentCssPrefix()).thenReturn("mat-mdc-");
        when(element.getDomAttribute("class")).thenReturn("mat-mdc-autocomplete-trigger");
        assertTrue(testSubject.validate());
    }

    @Test
    void validateFalse() {
        when(config.getComponentCssPrefix()).thenReturn("mat-mdc-");
        when(element.getDomAttribute("class")).thenReturn("mat-mdc-autocomplete-trigger-some-other");
        assertFalse(testSubject.validate());
    }
}
