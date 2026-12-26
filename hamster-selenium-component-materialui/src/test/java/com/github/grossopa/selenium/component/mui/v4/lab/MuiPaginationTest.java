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
package com.github.grossopa.selenium.component.mui.v4.lab;

import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.component.mui.exception.PaginationNotFoundException;
import com.github.grossopa.selenium.component.mui.v4.inputs.MuiButton;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.locator.By2;
import com.github.grossopa.selenium.core.util.SimpleEqualsTester;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.function.Function;

import static com.github.grossopa.selenium.component.mui.MuiVersion.*;
import static com.google.common.collect.Lists.newArrayList;
import static java.util.Collections.emptyList;
import static java.util.Collections.singletonList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link MuiPagination}
 *
 * @author Jack Yin
 * @since 1.3
 */
@SuppressWarnings("unchecked")
class MuiPaginationTest {

    MuiPagination testSubject;
    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    MuiConfig config = mock(MuiConfig.class);
    MuiPaginationLocators locators = mock(MuiPaginationLocators.class);
    Function<MuiPagination, MuiButton> previousButtonFinder = mock(Function.class);
    Function<MuiPagination, MuiButton> nextButtonFinder = mock(Function.class);
    Function<MuiPagination, MuiButton> firstButtonFinder = mock(Function.class);
    Function<MuiPagination, MuiButton> lastButtonFinder = mock(Function.class);
    Function<MuiPagination, List<MuiButton>> pageButtonsFinder = mock(Function.class);
    Function<MuiButton, Integer> pageIndexFinder = button -> Integer.valueOf(button.getText());

    List<MuiButton> pageButtons = newArrayList();
    List<MuiButton> all = newArrayList();
    List<WebElement> allElements = newArrayList();

    MuiButton previousButton = mock(MuiButton.class);
    MuiButton nextButton = mock(MuiButton.class);
    MuiButton firstButton = mock(MuiButton.class);
    MuiButton lastButton = mock(MuiButton.class);

    private MuiButton createPageButton(int index) {
        MuiButton button = mock(MuiButton.class);
        when(button.getText()).thenReturn(String.valueOf(index));
        WebElement ele = mock(WebElement.class);
        when(ele.getText()).thenReturn(String.valueOf(index));
        when(button.getWrappedElement()).thenReturn(ele);
        return button;
    }

    private void enrichPageButton(MuiButton button, MuiButton... buttonsWhenClick) {
        doAnswer(answer -> {
            pageButtons.clear();
            pageButtons.addAll(newArrayList(buttonsWhenClick));
            when(element.findElements(By2.attrExact("aria-current", "true"))).thenReturn(singletonList(button));
            return null;
        }).when(button).click();
    }

    @BeforeEach
    void setUp() {
        for (int i = 0; i < 10; i++) {
            all.add(createPageButton(i + 1));
            allElements.add(all.get(i).getWrappedElement());
        }

        when(element.findElements(By2.attrExact("aria-current", "true"))).thenReturn(singletonList(all.get(0)));
        pageButtons.add(all.get(0));
        pageButtons.add(all.get(1));
        pageButtons.add(all.get(2));
        pageButtons.add(all.get(3));
        pageButtons.add(all.get(4));
        pageButtons.add(all.get(9));

        enrichPageButton(all.get(0), all.get(0), all.get(1), all.get(2), all.get(3), all.get(4), all.get(9));
        enrichPageButton(all.get(1), all.get(0), all.get(1), all.get(2), all.get(3), all.get(4), all.get(9));
        enrichPageButton(all.get(2), all.get(0), all.get(1), all.get(2), all.get(3), all.get(4), all.get(9));
        enrichPageButton(all.get(3), all.get(0), all.get(1), all.get(2), all.get(3), all.get(4), all.get(9));
        enrichPageButton(all.get(4), all.get(0), all.get(3), all.get(4), all.get(5), all.get(9));
        enrichPageButton(all.get(5), all.get(0), all.get(4), all.get(5), all.get(6), all.get(9));
        enrichPageButton(all.get(6), all.get(0), all.get(5), all.get(6), all.get(7), all.get(8), all.get(9));
        enrichPageButton(all.get(7), all.get(0), all.get(5), all.get(6), all.get(7), all.get(8), all.get(9));
        enrichPageButton(all.get(8), all.get(0), all.get(5), all.get(6), all.get(7), all.get(8), all.get(9));
        enrichPageButton(all.get(9), all.get(0), all.get(5), all.get(6), all.get(7), all.get(8), all.get(9));

        when(locators.getPreviousButtonFinder()).thenReturn(previousButtonFinder);
        when(locators.getNextButtonFinder()).thenReturn(nextButtonFinder);
        when(locators.getFirstButtonFinder()).thenReturn(firstButtonFinder);
        when(locators.getLastButtonFinder()).thenReturn(lastButtonFinder);
        when(locators.getPageButtonsFinder()).thenReturn(pageButtonsFinder);
        when(locators.getPageIndexFinder()).thenReturn(pageIndexFinder);

        testSubject = new MuiPagination(element, driver, config, locators);

        when(pageButtonsFinder.apply(testSubject)).thenReturn(pageButtons);
        when(previousButtonFinder.apply(testSubject)).thenReturn(previousButton);
        when(nextButtonFinder.apply(testSubject)).thenReturn(nextButton);
        when(firstButtonFinder.apply(testSubject)).thenReturn(firstButton);
        when(lastButtonFinder.apply(testSubject)).thenReturn(lastButton);
    }

    @Test
    void getComponentName() {
        assertEquals("Pagination", testSubject.getComponentName());
    }

    @Test
    void versions() {
        assertArrayEquals(new MuiVersion[]{V4, V5, V6}, testSubject.versions().toArray());
    }

    @Test
    void isEnabledTrue() {
        WebElement buttonElement = mock(WebElement.class);
        when(config.isDisabled(argThat(c -> c.getWrappedElement() == buttonElement))).thenReturn(false);
        when(element.findElement(By2.attrExact("aria-current", "true"))).thenReturn(buttonElement);
        assertTrue(testSubject.isEnabled());
    }

    @Test
    void isEnabledFalse() {
        WebElement buttonElement = mock(WebElement.class);
        when(config.isDisabled(argThat(c -> c.getWrappedElement() == buttonElement))).thenReturn(true);
        when(element.findElement(By2.attrExact("aria-current", "true"))).thenReturn(buttonElement);
        assertFalse(testSubject.isEnabled());
    }

    @Test
    void pageButtons() {
        assertEquals(pageButtons, testSubject.pageButtons());
    }

    @Test
    void previousButton() {
        assertEquals(previousButton, testSubject.previousButton());
    }

    @Test
    void nextButton() {
        assertEquals(nextButton, testSubject.nextButton());
    }

    @Test
    void firstButton() {
        assertEquals(firstButton, testSubject.firstButton());
    }

    @Test
    void lastButton() {
        assertEquals(lastButton, testSubject.lastButton());
    }

    @Test
    void setPageIndex1() {
        testSubject.setPageIndex(1);
        assertEquals(1, testSubject.getCurrentPageIndex());
    }

    @Test
    void setPageIndex2() {
        testSubject.setPageIndex(9);
        assertEquals(9, testSubject.getCurrentPageIndex());
        verify(all.get(9), never()).click();
        verify(all.get(8), times(1)).click();
        verify(all.get(7), never()).click();
        verify(all.get(6), times(1)).click();
        verify(all.get(5), times(1)).click();
        verify(all.get(4), times(1)).click();
        verify(all.get(3), never()).click();
        verify(all.get(2), never()).click();
        verify(all.get(1), never()).click();
        verify(all.get(0), never()).click();
    }

    @Test
    void setPageIndex3() {
        boolean isThrown = false;

        try {
            testSubject.setPageIndex(11);
        } catch (PaginationNotFoundException e) {
            assertEquals("Tried to find index 11 but not found, scanned indices are 1,2,4,5,6,7,9,10", e.getMessage());
            assertEquals(11, e.getTargetIndex());
            assertArrayEquals(new Integer[]{1, 2, 4, 5, 6, 7, 9, 10}, e.getScannedIndices().toArray(new Integer[]{}));
            isThrown = true;
        }
        assertTrue(isThrown);
    }

    @Test
    void setPageIndex4() {
        testSubject.setPageIndex(10);
        assertEquals(10, testSubject.getCurrentPageIndex());

        verify(all.get(9), times(1)).click();
        verify(all.get(8), never()).click();
        verify(all.get(7), never()).click();
        verify(all.get(6), never()).click();
        verify(all.get(5), never()).click();
        verify(all.get(4), never()).click();
        verify(all.get(3), never()).click();
        verify(all.get(2), never()).click();
        verify(all.get(1), never()).click();
        verify(all.get(0), never()).click();

        testSubject.setPageIndex(2);
        assertEquals(2, testSubject.getCurrentPageIndex());
    }

    @Test
    void setPageIndex5() {
        testSubject.setPageIndex(3);
        assertEquals(3, testSubject.getCurrentPageIndex());

        testSubject.setPageIndex(1);
        assertEquals(1, testSubject.getCurrentPageIndex());
    }

    @Test
    void getCurrentPageIndexNotExists() {
        when(element.findElements(By2.attrExact("aria-current", "true"))).thenReturn(emptyList());
        assertEquals(-1, testSubject.getCurrentPageIndex());
    }

    @Test
    void getLocators() {
        assertEquals(locators, testSubject.getLocators());
    }

    @Test
    void testEquals() {
        WebElement element1 = mock(WebElement.class);
        MuiPaginationLocators locators1 = mock(MuiPaginationLocators.class);

        WebElement element2 = mock(WebElement.class);
        MuiPaginationLocators locators2 = mock(MuiPaginationLocators.class);

        SimpleEqualsTester tester = new SimpleEqualsTester();

        tester.addEqualityGroup(new MuiPagination(element1, driver, config, locators1),
                new MuiPagination(element1, driver, config, locators1));
        tester.addEqualityGroup(new MuiPagination(element1, driver, config, locators2));
        tester.addEqualityGroup(new MuiPagination(element2, driver, config, locators1));
        tester.addEqualityGroup(new MuiPagination(element2, driver, config, locators2));
        tester.testEquals();
    }

    @Test
    void testToString() {
        WebElement ele = mock(WebElement.class);
        when(ele.toString()).thenReturn("element-toString");
        MuiPaginationLocators l = mock(MuiPaginationLocators.class);
        when(l.toString()).thenReturn("locators-toString");
        testSubject = new MuiPagination(ele, driver, config, l);
        assertEquals("MuiPagination{locators=locators-toString, element=element-toString}", testSubject.toString());
    }
}
