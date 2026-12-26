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
package com.github.grossopa.selenium.component.html;

import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.util.SimpleEqualsTester;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Quotes;

import java.util.List;

import static java.util.Arrays.asList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link HtmlSelect}
 *
 * @author Jack Yin
 * @since 1.0
 */
class HtmlSelectTest {

    HtmlSelect testSubject;
    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    List<WebElement> options;

    private WebElement createOption(String value, String label, Integer index, boolean selected) {
        WebElement ele = mock(WebElement.class);
        when(ele.getDomAttribute("value")).thenReturn(value);
        when(ele.getAttribute("value")).thenReturn(value);
        when(ele.getText()).thenReturn(label);
        when(ele.getDomAttribute("index")).thenReturn(String.valueOf(index));
        when(ele.getAttribute("index")).thenReturn(String.valueOf(index));
        when(ele.isSelected()).thenReturn(selected);
        when(ele.isEnabled()).thenReturn(true);
        // Selenium 4.52.0+ checks CSS properties for visibility
        when(ele.getCssValue("display")).thenReturn("block");
        when(ele.getCssValue("visibility")).thenReturn("visible");
        when(ele.getCssValue("opacity")).thenReturn("1");
        doAnswer(a -> {
            when(ele.isSelected()).thenReturn(!selected);
            return null;
        }).when(ele).click();
        return ele;
    }

    @BeforeEach
    void setUp() {
        options = asList(createOption("val1", "Label 1", 0, false), createOption("val2", "Label 2", 1, true),
                createOption("val3", "Label 3", 2, false));
        when(element.getTagName()).thenReturn("select");
        when(element.findElements(By.tagName("option"))).thenReturn(options);
        when(element.getDomAttribute("multiple")).thenReturn("true");
        when(element.isEnabled()).thenReturn(true);
        // Selenium 4.52.0+ checks CSS properties for visibility
        when(element.getCssValue("display")).thenReturn("block");
        when(element.getCssValue("visibility")).thenReturn("visible");
        when(element.getCssValue("opacity")).thenReturn("1");
        testSubject = new HtmlSelect(element, driver);
    }

    @Test
    void isMultiple() {
        assertTrue(testSubject.isMultiple());
    }

    @Test
    void getOptions() {
        assertEquals(3, testSubject.getOptions().size());
    }

    @Test
    void getAllSelectedOptions() {
        assertEquals(1, testSubject.getAllSelectedOptions().size());
    }

    @Test
    void getFirstSelectedOption() {
        assertEquals("Label 2", testSubject.getFirstSelectedOption().getText());
    }

    @Test
    void selectByVisibleText() {
        when(element.findElements(By.xpath(".//option[normalize-space(.) = " + Quotes.escape("Label 1") + "]")))
                .thenReturn(options);
        testSubject.selectByVisibleText("Label 1");
        assertEquals("Label 1", testSubject.getFirstSelectedOption().getText());
    }

    @Test
    void selectByIndex() {
        testSubject.selectByIndex(0);
        assertEquals("Label 1", testSubject.getFirstSelectedOption().getText());
    }

    @Test
    void selectByValue() {
        when(element.findElements(By.xpath(".//option[@value = " + Quotes.escape("val1") + "]"))).thenReturn(options);
        testSubject.selectByValue("val1");
        assertEquals("Label 1", testSubject.getFirstSelectedOption().getText());
    }

    @Test
    void deselectAll() {
        testSubject.deselectAll();
        assertEquals(0, testSubject.getAllSelectedOptions().size());
    }

    @Test
    void deselectByValue() {
        when(element.findElements(By.xpath(".//option[@value = " + Quotes.escape("val1") + "]"))).thenReturn(options);
        testSubject.deselectByValue("val1");
        assertEquals(0, testSubject.getAllSelectedOptions().size());
    }

    @Test
    void deselectByIndex() {
        testSubject.deselectByIndex(1);
        assertEquals(0, testSubject.getAllSelectedOptions().size());
    }

    @Test
    void deselectByVisibleText() {
        when(element.findElements(By.xpath(".//option[normalize-space(.) = " + Quotes.escape("Label 1") + "]")))
                .thenReturn(options);
        testSubject.deselectByVisibleText("Label 1");
        assertEquals(0, testSubject.getAllSelectedOptions().size());
    }

    @Test
    void selectByContainsVisibleText() {
        // Selenium first tries exact match (normalize-space), then falls back to contains
        // For "Label 1", getLongestSubstringWithoutSpace returns "Label"
        when(element.findElements(argThat(by -> by != null && by.toString().contains("normalize-space")
                && by.toString().contains("Label 1")))).thenReturn(List.of());
        when(element.findElements(argThat(by -> by != null && by.toString().contains("contains")
                && by.toString().contains("Label")))).thenReturn(options);
        testSubject.selectByContainsVisibleText("Label 1");
        // Verify the option was selected (option1 was not selected, now should be clicked)
        verify(options.get(0)).click();
    }

    @Test
    void deSelectByContainsVisibleText() {
        // Selenium first tries exact match (normalize-space), then falls back to contains
        // For "Label 2", getLongestSubstringWithoutSpace returns "Label"
        when(element.findElements(argThat(by -> by != null && by.toString().contains("normalize-space")
                && by.toString().contains("Label 2")))).thenReturn(List.of());
        when(element.findElements(argThat(by -> by != null && by.toString().contains("contains")
                && by.toString().contains("Label")))).thenReturn(options);
        testSubject.deSelectByContainsVisibleText("Label 2");
        // Verify the option was deselected (option2 was selected, now should be clicked to deselect)
        verify(options.get(1)).click();
    }

    @Test
    void testEquals() {
        WebElement element1 = mock(WebElement.class);
        WebElement element2 = mock(WebElement.class);

        when(element1.getTagName()).thenReturn("select");
        when(element2.getTagName()).thenReturn("select");

        SimpleEqualsTester tester = new SimpleEqualsTester();
        tester.addEqualityGroup(new HtmlSelect(element1, driver), new HtmlSelect(element1, driver));
        tester.addEqualityGroup(new HtmlSelect(element2, driver));
        tester.testEquals();
    }

    @Test
    void testToString() {
        when(element.toString()).thenReturn("element-toString");
        assertEquals("HtmlSelect{element=element-toString}", testSubject.toString());
    }
}
