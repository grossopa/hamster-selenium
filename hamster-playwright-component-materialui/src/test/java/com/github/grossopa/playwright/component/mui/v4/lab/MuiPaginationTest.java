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
package com.github.grossopa.playwright.component.mui.v4.lab;

import com.github.grossopa.playwright.component.mui.MuiVersion;
import com.github.grossopa.playwright.component.mui.config.MuiConfig;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.microsoft.playwright.Locator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MuiPaginationTest {
    MuiPagination testSubject;
    Locator locator = mock(Locator.class);
    ComponentDriver driver = mock(ComponentDriver.class);
    MuiConfig config = new MuiConfig();

    @BeforeEach
    void setUp() { testSubject = new MuiPagination(locator, driver, config); }

    @Test void getComponentName() { assertEquals("Pagination", testSubject.getComponentName()); }
    @Test void versions() { assertEquals(EnumSet.of(MuiVersion.V4, MuiVersion.V5, MuiVersion.V6), testSubject.versions()); }

    private void mockFindPages(Locator... pageLocators) {
        Locator childLocator = mock(Locator.class);
        when(locator.locator(anyString())).thenReturn(childLocator);
        when(childLocator.all()).thenReturn(List.of(pageLocators));
    }

    /**
     * Mocks findComponent chain: locator.locator(any).first() → firstLocator
     */
    private Locator mockFindComponent() {
        Locator childLocator = mock(Locator.class);
        Locator firstLocator = mock(Locator.class);
        when(locator.locator(anyString())).thenReturn(childLocator);
        when(childLocator.first()).thenReturn(firstLocator);
        return firstLocator;
    }

    @Test void getPageCount() {
        mockFindPages(mock(Locator.class), mock(Locator.class));
        assertEquals(2, testSubject.getPageCount());
    }

    @Test void getCurrentPage() {
        Locator page1 = mock(Locator.class);
        Locator page2 = mock(Locator.class);
        when(page1.getAttribute("aria-current")).thenReturn(null);
        when(page2.getAttribute("aria-current")).thenReturn("true");
        mockFindPages(page1, page2);
        assertEquals(2, testSubject.getCurrentPage());
    }

    @Test void getCurrentPageDefault() {
        Locator page1 = mock(Locator.class);
        when(page1.getAttribute("aria-current")).thenReturn(null);
        mockFindPages(page1);
        assertEquals(1, testSubject.getCurrentPage());
    }

    @Test void goToPage() {
        Locator page1 = mock(Locator.class);
        mockFindPages(page1);
        testSubject.goToPage(1);
        verify(page1).click();
    }

    @Test void goToPageOutOfBounds() {
        mockFindPages();
        assertThrows(IndexOutOfBoundsException.class, () -> testSubject.goToPage(1));
    }

    @Test void goToPageZero() {
        mockFindPages(mock(Locator.class));
        assertThrows(IndexOutOfBoundsException.class, () -> testSubject.goToPage(0));
    }

    @Test void isCircularTrue() {
        when(locator.getAttribute("class")).thenReturn("MuiPagination-circular");
        assertTrue(testSubject.isCircular());
    }

    @Test void isCircularFalse() {
        when(locator.getAttribute("class")).thenReturn("MuiPagination-root");
        assertFalse(testSubject.isCircular());
    }

    @Test void isCircularNull() {
        when(locator.getAttribute("class")).thenReturn(null);
        assertFalse(testSubject.isCircular());
    }

    @Test void getVariantOutlined() {
        when(locator.getAttribute("class")).thenReturn("MuiPagination-outlined");
        assertEquals("outlined", testSubject.getVariant());
    }

    @Test void getVariantText() {
        when(locator.getAttribute("class")).thenReturn("MuiPagination-text");
        assertEquals("text", testSubject.getVariant());
    }

    @Test void getVariantDefault() {
        when(locator.getAttribute("class")).thenReturn(null);
        assertEquals("default", testSubject.getVariant());
    }

    @Test void getSizeSmall() {
        when(locator.getAttribute("class")).thenReturn("MuiPagination-sizeSmall");
        assertEquals("small", testSubject.getSize());
    }

    @Test void getSizeLarge() {
        when(locator.getAttribute("class")).thenReturn("MuiPagination-sizeLarge");
        assertEquals("large", testSubject.getSize());
    }

    @Test void getSizeDefault() {
        when(locator.getAttribute("class")).thenReturn(null);
        assertEquals("medium", testSubject.getSize());
    }

    // nextPage - findComponent returns non-null wrapper
    @Test void nextPage() {
        Locator firstLocator = mockFindComponent();
        testSubject.nextPage();
        verify(firstLocator).click();
    }

    // previousPage
    @Test void previousPage() {
        Locator firstLocator = mockFindComponent();
        testSubject.previousPage();
        verify(firstLocator).click();
    }

    // firstPage
    @Test void firstPage() {
        Locator firstLocator = mockFindComponent();
        testSubject.firstPage();
        verify(firstLocator).click();
    }

    // lastPage
    @Test void lastPage() {
        Locator firstLocator = mockFindComponent();
        testSubject.lastPage();
        verify(firstLocator).click();
    }

    // hasNextPage - findComponent returns non-null, check disabled attribute
    @Test void hasNextPageTrue() {
        Locator firstLocator = mockFindComponent();
        when(firstLocator.getAttribute("disabled")).thenReturn(null);
        assertTrue(testSubject.hasNextPage());
    }

    @Test void hasNextPageFalseDisabled() {
        Locator firstLocator = mockFindComponent();
        when(firstLocator.getAttribute("disabled")).thenReturn("true");
        assertFalse(testSubject.hasNextPage());
    }

    // hasPreviousPage
    @Test void hasPreviousPageTrue() {
        Locator firstLocator = mockFindComponent();
        when(firstLocator.getAttribute("disabled")).thenReturn(null);
        assertTrue(testSubject.hasPreviousPage());
    }

    @Test void hasPreviousPageFalseDisabled() {
        Locator firstLocator = mockFindComponent();
        when(firstLocator.getAttribute("disabled")).thenReturn("true");
        assertFalse(testSubject.hasPreviousPage());
    }
}
