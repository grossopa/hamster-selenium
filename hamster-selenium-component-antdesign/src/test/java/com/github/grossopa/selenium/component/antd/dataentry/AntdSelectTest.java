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
package com.github.grossopa.selenium.component.antd.dataentry;

import com.github.grossopa.selenium.component.antd.config.AntdConfig;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.WebComponent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link AntdSelect}
 *
 * @author Jack Yin
 * @since 1.15
 */
class AntdSelectTest {

    AntdSelect testSubject;
    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    AntdConfig config = mock(AntdConfig.class);

    By popupLocator = By.xpath("/html/body/div");
    WebComponent popupContainer = mock(WebComponent.class);

    @BeforeEach
    void setUp() {
        when(config.getPrefixCls()).thenReturn("sss");
        when(config.getPopupContainerLocator()).thenReturn(popupLocator);
        when(driver.findComponent(popupLocator)).thenReturn(popupContainer);
        testSubject = new AntdSelect(element, driver, config);
    }

    @Test
    void getComponentName() {
        assertEquals("select", testSubject.getComponentName());
    }

    @Test
    void validate() {
        when(element.getDomAttribute("class")).thenReturn("sss-select sss-select-single");
        assertTrue(testSubject.validate());
    }

    @Test
    void validateNegative() {
        when(element.getDomAttribute("class")).thenReturn("sss-ddd");
        assertFalse(testSubject.validate());
    }

    @Test
    void isOptionsOpenTrue() {
        when(element.getDomAttribute("class")).thenReturn("sss-select sss-select-open");
        assertTrue(testSubject.isOptionsOpen());
    }

    @Test
    void isOptionsOpenFalse() {
        when(element.getDomAttribute("class")).thenReturn("sss-select");
        assertFalse(testSubject.isOptionsOpen());
    }

    @Test
    void isEnabledFalseWhenDisabled() {
        when(element.getDomAttribute("class")).thenReturn("sss-select sss-select-disabled");
        assertFalse(testSubject.isEnabled());
    }

    @Test
    void getSelectText() {
        WebElement selectionItem = mock(WebElement.class);
        when(element.findElement(By.className("sss-select-selection-item"))).thenReturn(selectionItem);
        when(selectionItem.getText()).thenReturn("some text");
        assertEquals("some text", testSubject.getSelectText());
    }

    @Test
    void openOptionsAlreadyOpen() {
        WebComponent dropdown = mock(WebComponent.class);
        when(element.getDomAttribute("class")).thenReturn("sss-select sss-select-open");
        when(popupContainer.findComponents(By.className("sss-select-dropdown"))).thenReturn(List.of(dropdown));
        assertSame(dropdown, testSubject.openOptions());
        verify(element, never()).click();
    }

    @Test
    void openOptionsClicksWhenClosed() {
        WebComponent dropdown = mock(WebComponent.class);
        when(element.getDomAttribute("class")).thenReturn("sss-select");
        when(popupContainer.findComponents(By.className("sss-select-dropdown"))).thenReturn(List.of(dropdown));
        assertSame(dropdown, testSubject.openOptions());
        verify(element).click();
    }

    @Test
    void openOptionsSkipsHiddenDropdown() {
        WebComponent hiddenDropdown = mock(WebComponent.class);
        WebComponent visibleDropdown = mock(WebComponent.class);
        when(element.getDomAttribute("class")).thenReturn("sss-select sss-select-open");
        when(hiddenDropdown.attributeContains("class", "sss-select-dropdown-hidden")).thenReturn(true);
        when(popupContainer.findComponents(By.className("sss-select-dropdown"))).thenReturn(
                List.of(hiddenDropdown, visibleDropdown));
        assertSame(visibleDropdown, testSubject.openOptions());
    }

    @Test
    void openOptionsThrowsWhenNoDropdown() {
        when(element.getDomAttribute("class")).thenReturn("sss-select sss-select-open");
        when(popupContainer.findComponents(By.className("sss-select-dropdown"))).thenReturn(List.of());
        assertThrows(NoSuchElementException.class, () -> testSubject.openOptions());
    }

    @Test
    void closeOptionsWhenOpen() {
        when(element.getDomAttribute("class")).thenReturn("sss-select sss-select-open");
        testSubject.closeOptions();
        verify(element).sendKeys(Keys.ESCAPE);
    }

    @Test
    void closeOptionsWhenClosed() {
        when(element.getDomAttribute("class")).thenReturn("sss-select");
        testSubject.closeOptions();
        verify(element, never()).sendKeys(Keys.ESCAPE);
    }

    @SuppressWarnings("unchecked")
    @Test
    void getOptions() {
        WebComponent dropdown = mock(WebComponent.class);
        AntdSelectOption option = mock(AntdSelectOption.class);
        when(element.getDomAttribute("class")).thenReturn("sss-select sss-select-open");
        when(popupContainer.findComponents(By.className("sss-select-dropdown"))).thenReturn(List.of(dropdown));
        when(dropdown.findComponentsAs(eq(By.className("sss-select-item-option")), any(Function.class))).thenReturn(
                List.of(option));
        List<AntdSelectOption> options = testSubject.getOptions();
        assertEquals(1, options.size());
        assertSame(option, options.get(0));
    }

    @SuppressWarnings("unchecked")
    @Test
    void selectOption() {
        WebComponent dropdown = mock(WebComponent.class);
        AntdSelectOption option = mock(AntdSelectOption.class);
        when(element.getDomAttribute("class")).thenReturn("sss-select sss-select-open");
        when(popupContainer.findComponents(By.className("sss-select-dropdown"))).thenReturn(List.of(dropdown));
        when(dropdown.findComponentsAs(eq(By.className("sss-select-item-option")), any(Function.class))).thenReturn(
                List.of(option));
        when(option.getText()).thenReturn("target");
        testSubject.selectOption("target");
        verify(option).click();
    }

    @SuppressWarnings("unchecked")
    @Test
    void selectOptionNotFound() {
        WebComponent dropdown = mock(WebComponent.class);
        AntdSelectOption option = mock(AntdSelectOption.class);
        when(element.getDomAttribute("class")).thenReturn("sss-select sss-select-open");
        when(popupContainer.findComponents(By.className("sss-select-dropdown"))).thenReturn(List.of(dropdown));
        when(dropdown.findComponentsAs(eq(By.className("sss-select-item-option")), any(Function.class))).thenReturn(
                List.of(option));
        when(option.getText()).thenReturn("other");
        assertThrows(NoSuchElementException.class, () -> testSubject.selectOption("target"));
    }
}
