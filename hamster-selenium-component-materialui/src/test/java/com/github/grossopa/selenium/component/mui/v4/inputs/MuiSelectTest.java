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
package com.github.grossopa.selenium.component.mui.v4.inputs;

import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.component.mui.action.CloseOptionsAction;
import com.github.grossopa.selenium.component.mui.action.OpenOptionsAction;
import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.component.mui.config.MuiSelectConfig;
import com.github.grossopa.selenium.component.mui.v4.core.MuiPopover;
import com.github.grossopa.selenium.component.mui.exception.OptionContainerNotFoundException;
import com.github.grossopa.selenium.component.mui.exception.OptionNotClosedException;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.core.util.SimpleEqualsTester;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.function.Function;

import static com.github.grossopa.selenium.component.mui.MuiVersion.*;
import static java.util.Arrays.asList;
import static java.util.Collections.emptyList;
import static java.util.Collections.singletonList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link MuiSelect}
 *
 * @author Jack Yin
 * @since 1.0
 */
@SuppressWarnings("java:S6068")
class MuiSelectTest {

    MuiSelect testSubject;
    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    MuiConfig config = mock(MuiConfig.class);
    OpenOptionsAction openOptionsAction = mock(OpenOptionsAction.class);
    CloseOptionsAction closeOptionsAction = mock(CloseOptionsAction.class);

    WebDriverWait webDriverWait = mock(WebDriverWait.class);

    WebComponent optionContainer = mock(WebComponent.class);
    WebComponent menuPagerContainer = mock(WebComponent.class);
    List<WebComponent> options;
    MuiSelectConfig selectConfig;

    private WebComponent createOptions(String value, String label, boolean selected) {
        WebComponent option = mock(WebComponent.class);
        when(option.getDomAttribute("attr-val")).thenReturn(value);
        when(option.getText()).thenReturn(label);
        when(config.isSelected(option)).thenReturn(selected);
        doAnswer(a -> {
            when(config.isSelected(option)).thenReturn(!selected);
            return null;
        }).when(option).click();
        return option;
    }

    private boolean optionOpen = false;

    @SuppressWarnings("deprecation")
    private void mockOptionOpen() {
        when(driver.findComponent(By.xpath("/html/body/div"))).thenReturn(optionContainer);
        when(driver.findComponents(By.xpath("/html/body/div"))).thenReturn(singletonList(optionContainer));
        when(driver.findElement(eq(By.xpath("/html/body/div")))).thenReturn(optionContainer);
        when(driver.mapElement(optionContainer)).thenReturn(optionContainer);
        when(optionContainer.findComponents(By.className("option"))).thenReturn(options);
        when(optionContainer.isDisplayed()).thenReturn(true);
        optionOpen = true;
    }

    @SuppressWarnings("deprecation")
    private void mockOptionsClose() {
        when(driver.findComponent(By.xpath("/html/body/div"))).thenReturn(null);
        when(driver.findComponents(By.xpath("/html/body/div"))).thenReturn(emptyList());
        when(driver.findElement(eq(By.xpath("/html/body/div")))).thenThrow(new NoSuchElementException("some"));
        when(driver.mapElement(optionContainer)).thenReturn(null);
        when(optionContainer.findComponents(By.className("option"))).thenReturn(emptyList());
        when(optionContainer.isDisplayed()).thenReturn(false);
        optionOpen = false;
    }

    /**
     * embed the menu pager to the presentation layer search, the select is expected to ignore such Popover.
     */
    private void mockMenuPager() {
        WebComponent menuPagerComponent = mock(WebComponent.class);
        when(menuPagerComponent.isDisplayed()).thenReturn(true);
        when(menuPagerContainer.findComponents(config.menuPagerLocator())).thenReturn(
                singletonList(menuPagerComponent));
        when(driver.findComponents(By.xpath("/html/body/div"))).thenReturn(asList(menuPagerContainer, optionContainer));
    }

    @BeforeEach
    void setUp() {
        element = mock(WebElement.class);
        driver = mock(ComponentWebDriver.class);
        config = mock(MuiConfig.class);
        openOptionsAction = mock(OpenOptionsAction.class);
        closeOptionsAction = mock(CloseOptionsAction.class);

        webDriverWait = mock(WebDriverWait.class);

        optionContainer = mock(WebComponent.class);
        menuPagerContainer = mock(WebComponent.class);

        selectConfig = MuiSelectConfig.builder(By.className("option")).optionValueAttribute("attr-val")
                .openOptionsAction(openOptionsAction).closeOptionsAction(closeOptionsAction).multiple(false).build();

        when(driver.findComponents(By.xpath("/html/body/div"))).thenReturn(singletonList(optionContainer));
        when(driver.createWait(anyLong())).thenReturn(webDriverWait);

        when(webDriverWait.until(any())).then(answer -> {
            Function<ComponentWebDriver, ?> isTrueFunction = answer.getArgument(0);
            return isTrueFunction.apply(driver);
        });

        when(optionContainer.getDomAttribute("class")).thenReturn("MuiPopover-root");
        when(optionContainer.isDisplayed()).thenReturn(true);

        when(config.getOverlayAbsolutePath()).thenReturn("/html/body");
        when(config.menuPagerLocator()).thenReturn(By.className("MuiMenu-pager"));
        when(config.getRootCss(MuiPopover.COMPONENT_NAME)).thenReturn("MuiPopover-root");

        options = asList(createOptions("val-0", "Label 0", false),
                createOptions("val-1", "Label 1 some label 123", true),
                createOptions("val-2", "Label 2 some label 123", false),
                createOptions("val-3", "Label 3 some label 123", false),
                createOptions("val-4", "Label 4 some label 123", true),
                createOptions("val-5", "Label 5 some label 123", true));


        testSubject = new MuiSelect(element, driver, config, selectConfig);

        mockOptionsClose();

        doAnswer(a -> {
            this.mockOptionOpen();
            return null;
        }).when(openOptionsAction).open(testSubject, driver);

        doAnswer(a -> {
            this.mockOptionsClose();
            return null;
        }).when(closeOptionsAction).close(testSubject, options, driver);
    }

    @Test
    void getComponentName() {
        assertEquals("Select", testSubject.getComponentName());
    }

    @Test
    void versions() {
        assertArrayEquals(new MuiVersion[]{V4, V5, V6}, testSubject.versions().toArray());
    }

    @Test
    void isMultiple() {
        assertFalse(testSubject.isMultiple());
    }

    @Test
    void getOptions2() {
        assertEquals(6, testSubject.getOptions2().size());
    }

    @Test
    void getOptions2WithDelay() {
        assertEquals(6, testSubject.getOptions2(500L).size());
    }

    @Test
    void getOptions2WithDelayWhenContainerNotFound() {
        doAnswer(a -> {
            // do nothing, container stays null
            return null;
        }).when(openOptionsAction).open(eq(testSubject), any());
        assertThrows(OptionContainerNotFoundException.class, () -> testSubject.getOptions2(500L));
    }

    @Test
    void getAllSelectedOptions2() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void getAllSelectedOptions2WithDelay() {
        assertEquals(3, testSubject.getAllSelectedOptions2(500L).size());
    }

    @Test
    @SuppressWarnings("deprecation")
    void getOptions() {
        assertEquals(6, testSubject.getOptions().size());
    }

    @Test
    @SuppressWarnings("deprecation")
    void getAllSelectedOptions() {
        assertEquals(3, testSubject.getAllSelectedOptions().size());
    }

    @Test
    void openOptions() {
        WebComponent container = testSubject.openOptions();
        assertEquals(this.optionContainer, container);
        verify(openOptionsAction, only()).open(any(), any());
        verify(driver, never()).mapElement(any());
        assertTrue(optionOpen);
    }

    @Test
    void openOptionsWithDelay() {
        WebComponent container = testSubject.openOptions(500L);
        assertEquals(this.optionContainer, container);
        verify(openOptionsAction, only()).open(any(), any());
        verify(driver, times(1)).mapElement(any());
        assertTrue(optionOpen);
    }

    @Test
    void openOptionsAlreadyOpened() {
        this.mockOptionOpen();
        WebComponent container = testSubject.openOptions();
        assertEquals(this.optionContainer, container);
        verify(openOptionsAction, never()).open(any(), any());
        verify(driver, only()).findComponents(By.xpath("/html/body/div"));
        assertTrue(optionOpen);
    }

    @Test
    void closeOptions() {
        this.mockOptionOpen();
        testSubject.closeOptions();
        verify(closeOptionsAction, only()).close(any(), any(), any());
        assertFalse(optionOpen);
    }

    @Test
    void closeOptionsWithDelay() {
        this.mockOptionOpen();
        testSubject.closeOptions(500L);
        verify(closeOptionsAction, only()).close(any(), any(), any());
        assertFalse(optionOpen);
    }

    @Test
    void closeOptionsAlreadyClosedNull() {
        this.mockOptionsClose();
        testSubject.closeOptions();
        verify(closeOptionsAction, never()).close(any(), any(), any());
        assertFalse(optionOpen);
    }

    @Test
    void closeOptionsFailed() {
        this.mockOptionOpen();
        doAnswer(a -> {
            // do nothing
            return null;
        }).when(closeOptionsAction).close(eq(testSubject), eq(options), eq(driver));
        assertThrows(OptionNotClosedException.class, () -> testSubject.closeOptions());
    }

    @Test
    void getFirstSelectedOption() {
        assertEquals(options.get(1), testSubject.getFirstSelectedOption());
    }

    @Test
    void getFirstSelectedOptionWithDelay() {
        assertEquals(options.get(1), testSubject.getFirstSelectedOption(500L));
    }

    @Test
    void selectByVisibleText() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.selectByVisibleText("Label 3 some label 123");
        assertEquals(4, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void selectByVisibleTextAlreadySelected() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.selectByVisibleText("Label 3 some label 123");
        assertEquals(4, testSubject.getAllSelectedOptions2().size());
        testSubject.selectByVisibleText("Label 3 some label 123");
        assertEquals(4, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void selectByVisibleTextWithDelay() {
        testSubject.selectByVisibleText("Label 3 some label 123");
        assertEquals(4, testSubject.getAllSelectedOptions2(500L).size());
    }

    @Test
    void selectByContainsVisibleText() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.selectByContainsVisibleText("Label 3 some label 123");
        assertEquals(4, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void selectByContainsVisibleTextWithDelay() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.selectByContainsVisibleText("Label 3 some label 123", 500L);
        assertEquals(4, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void selectByContainsVisibleTextAlreadySelected() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.selectByContainsVisibleText("Label 1 some label 123");
        // already selected, no change
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void selectByIndex() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.selectByIndex(3);
        assertEquals(4, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void selectByIndexAlreadySelected() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.selectByIndex(3);
        assertEquals(4, testSubject.getAllSelectedOptions2().size());
        testSubject.selectByIndex(3);
        assertEquals(4, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void selectByIndexWithDelay() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.selectByIndex(3, 500L);
        assertEquals(4, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void selectByValue() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.selectByValue("val-3");
        assertEquals(4, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void selectByValueAlreadySelected() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.selectByValue("val-3");
        assertEquals(4, testSubject.getAllSelectedOptions2().size());
        testSubject.selectByValue("val-3");
        assertEquals(4, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void selectByValueWithDelay() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.selectByValue("val-3", 500L);
        assertEquals(4, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deselectAll() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectAll();
        assertEquals(0, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deselectAllAlreadyDeselected() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectAll();
        assertEquals(0, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectAll();
        assertEquals(0, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deselectAllWithDelay() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectAll(500L);
        assertEquals(0, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deselectByValue() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectByValue("val-5");
        assertEquals(2, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deselectByValueAlreadyDeselected() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectByValue("val-5");
        assertEquals(2, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectByValue("val-5");
        assertEquals(2, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deselectByValueWithDelay() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectByValue("val-5", 500L);
        assertEquals(2, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deselectByIndex() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectByIndex(5);
        assertEquals(2, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deselectByIndexAlreadyDeselected() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectByIndex(5);
        assertEquals(2, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectByIndex(5);
        assertEquals(2, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deselectByIndexWithDelay() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectByIndex(5, 500L);
        assertEquals(2, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deselectByVisibleText() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectByVisibleText("Label 5 some label 123");
        assertEquals(2, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deselectByVisibleTextAlreadyDeselected() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectByVisibleText("Label 5 some label 123");
        assertEquals(2, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectByVisibleText("Label 5 some label 123");
        assertEquals(2, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deselectByVisibleTextWithDelay() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deselectByVisibleText("Label 5 some label 123", 500L);
        assertEquals(2, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deSelectByContainsVisibleText() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deSelectByContainsVisibleText("Label 5 some label 123");
        assertEquals(2, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deSelectByContainsVisibleTextWithDelay() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deSelectByContainsVisibleText("Label 5 some label 123", 500L);
        assertEquals(2, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void deSelectByContainsVisibleTextAlreadyDeselected() {
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
        testSubject.deSelectByContainsVisibleText("Label 0");
        // not selected, no change
        assertEquals(3, testSubject.getAllSelectedOptions2().size());
    }

    @Test
    void getOptionsWhenMenuPagerPresent() {
        mockMenuPager();
        // it will not be impacted by the additional menuPagerContainer
        assertEquals(6, testSubject.getOptions2().size());
    }

    @Test
    void openOptionsWhenMenuPagerPresent() {
        mockMenuPager();
        // it will not be impacted by the additional menuPagerContainer
        WebComponent container = testSubject.openOptions();
        assertEquals(this.optionContainer, container);
        verify(openOptionsAction, only()).open(any(), any());
        verify(driver, never()).mapElement(any());
        assertTrue(optionOpen);
    }

    @Test
    void closeOptionsWhenMenuPagerPresent() {
        mockMenuPager();
        // it will not be impacted by the additional menuPagerContainer
        this.mockOptionOpen();
        testSubject.closeOptions();
        verify(closeOptionsAction, only()).close(any(), any(), any());
        assertFalse(optionOpen);
    }

    @Test
    void closeOptionsWithDelayWhenMenuPagerPresent() {
        mockMenuPager();
        // it will not be impacted by the additional menuPagerContainer
        this.mockOptionOpen();
        testSubject.closeOptions(500L);
        verify(closeOptionsAction, only()).close(any(), any(), any());
        assertFalse(optionOpen);
    }

    @Test
    void closeOptionsAlreadyClosedNullWhenMenuPagerPresent() {
        mockMenuPager();
        // it will not be impacted by the additional menuPagerContainer
        this.mockOptionsClose();
        testSubject.closeOptions();
        verify(closeOptionsAction, never()).close(any(), any(), any());
        assertFalse(optionOpen);
    }

    @Test
    void closeOptionsFailedWhenMenuPagerPresent() {
        mockMenuPager();
        // it will not be impacted by the additional menuPagerContainer
        this.mockOptionOpen();
        doAnswer(a -> {
            // do nothing
            return null;
        }).when(closeOptionsAction).close(eq(testSubject), eq(options), eq(driver));
        assertThrows(OptionNotClosedException.class, () -> testSubject.closeOptions());
    }

    @Test
    void selectConfig() {
        assertEquals(selectConfig, testSubject.selectConfig());
    }

    @Test
    void testEquals() {
        WebElement element1 = mock(WebElement.class);
        WebElement element2 = mock(WebElement.class);
        ComponentWebDriver driver1 = mock(ComponentWebDriver.class);
        ComponentWebDriver driver2 = mock(ComponentWebDriver.class);
        MuiConfig config1 = mock(MuiConfig.class);
        MuiConfig config2 = mock(MuiConfig.class);

        MuiSelectConfig selectConfig1 = MuiSelectConfig.builder(By.className("option")).optionValueAttribute("attr-val")
                .openOptionsAction(openOptionsAction).closeOptionsAction(closeOptionsAction).multiple(false).build();
        MuiSelectConfig selectConfig2 = MuiSelectConfig.builder(By.className("option2"))
                .optionValueAttribute("attr-val").openOptionsAction(openOptionsAction)
                .closeOptionsAction(closeOptionsAction).multiple(false).build();

        SimpleEqualsTester tester = new SimpleEqualsTester();

        tester.addEqualityGroup(new MuiSelect(element1, driver1, config1, selectConfig1),
                new MuiSelect(element1, driver1, config1, selectConfig1));
        tester.addEqualityGroup(new MuiSelect(element2, driver1, config1, selectConfig1));
        tester.addEqualityGroup(new MuiSelect(element1, driver2, config1, selectConfig1));
        tester.addEqualityGroup(new MuiSelect(element1, driver1, config2, selectConfig1));
        tester.addEqualityGroup(new MuiSelect(element1, driver1, config1, selectConfig2));

        tester.testEquals();
    }

    @Test
    void testToString() {
        when(openOptionsAction.toString()).thenReturn("openOptionsAction-toString");
        when(closeOptionsAction.toString()).thenReturn("closeOptionsAction-toString");
        when(driver.toString()).thenReturn("driver-toString");
        when(element.toString()).thenReturn("element-toString");
        when(config.toString()).thenReturn("config-toString");
        assertEquals("MuiSelect{modalFinder=MuiModalFinder{driver=driver-toString, config=config-toString}, "
                + "selectConfig=MuiSelectConfig{optionValueAttribute='attr-val', optionsLocator=By.className:"
                + " option, openOptionsAction=openOptionsAction-toString, closeOptionsAction=closeOptionsAction"
                + "-toString, isMultiple=false}, element=element-toString}", testSubject.toString());
    }
}
