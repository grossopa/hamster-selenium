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
package com.github.grossopa.playwright.component.html;

import com.github.grossopa.playwright.core.ComponentDriver;
import com.microsoft.playwright.Locator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link HtmlTable}
 *
 * @author Jack Yin
 * @since 1.12
 */
class HtmlTableTest {

    HtmlTable testSubject;
    Locator locator = mock(Locator.class);
    ComponentDriver driver = mock(ComponentDriver.class);

    @BeforeEach
    void setUp() {
        testSubject = new HtmlTable(locator, driver);
    }

    @Test
    void getComponentTagName() {
        assertEquals("table", testSubject.getComponentTagName());
    }

    @Test
    void validateTrue() {
        when(locator.evaluate("el => el.tagName")).thenReturn("TABLE");
        assertTrue(testSubject.validate());
    }

    @Test
    void validateFalse() {
        when(locator.evaluate("el => el.tagName")).thenReturn("div");
        assertFalse(testSubject.validate());
    }

    @Test
    void getRows() {
        Locator trLocator = mock(Locator.class);
        Locator row1 = mock(Locator.class);
        Locator row2 = mock(Locator.class);

        when(locator.locator("tr")).thenReturn(trLocator);
        when(trLocator.all()).thenReturn(Arrays.asList(row1, row2));

        List<HtmlTableRow> rows = testSubject.getRows();
        assertEquals(2, rows.size());
        assertInstanceOf(HtmlTableRow.class, rows.get(0));
        assertInstanceOf(HtmlTableRow.class, rows.get(1));
    }

    @Test
    void getRowsEmpty() {
        Locator trLocator = mock(Locator.class);
        when(locator.locator("tr")).thenReturn(trLocator);
        when(trLocator.all()).thenReturn(Collections.emptyList());

        List<HtmlTableRow> rows = testSubject.getRows();
        assertTrue(rows.isEmpty());
    }

    @Test
    void getHeaderLabels() {
        Locator headerRowLocator = mock(Locator.class);
        Locator headerRow = mock(Locator.class);
        Locator thLocator = mock(Locator.class);
        Locator th1 = mock(Locator.class);
        Locator th2 = mock(Locator.class);

        when(locator.locator("tr:has(th)")).thenReturn(headerRowLocator);
        when(headerRowLocator.all()).thenReturn(List.of(headerRow));
        when(headerRow.locator("th")).thenReturn(thLocator);
        when(thLocator.all()).thenReturn(Arrays.asList(th1, th2));
        when(th1.innerText()).thenReturn("Name");
        when(th2.innerText()).thenReturn("Age");

        List<String> labels = testSubject.getHeaderLabels();
        assertEquals(2, labels.size());
        assertEquals("Name", labels.get(0));
        assertEquals("Age", labels.get(1));
    }

    @Test
    void getHeaderLabelsEmpty() {
        Locator headerRowLocator = mock(Locator.class);
        when(locator.locator("tr:has(th)")).thenReturn(headerRowLocator);
        when(headerRowLocator.all()).thenReturn(Collections.emptyList());

        List<String> labels = testSubject.getHeaderLabels();
        assertTrue(labels.isEmpty());
    }

    @Test
    void getHeaderRow() {
        Locator headerRowLocator = mock(Locator.class);
        Locator headerRow = mock(Locator.class);
        Locator thLocator = mock(Locator.class);
        Locator th1 = mock(Locator.class);

        when(locator.locator("tr:has(th)")).thenReturn(headerRowLocator);
        when(headerRowLocator.all()).thenReturn(List.of(headerRow));
        when(headerRow.locator("th")).thenReturn(thLocator);
        when(thLocator.all()).thenReturn(List.of(th1));
        when(th1.innerText()).thenReturn("Header");

        HtmlTableRow headerRowResult = testSubject.getHeaderRow();
        assertNotNull(headerRowResult);
    }

    @Test
    void getHeaderRows() {
        Locator headerRowLocator = mock(Locator.class);
        Locator headerRow1 = mock(Locator.class);
        Locator headerRow2 = mock(Locator.class);
        Locator thLocator = mock(Locator.class);
        Locator th1 = mock(Locator.class);

        when(locator.locator("tr:has(th)")).thenReturn(headerRowLocator);
        when(headerRowLocator.all()).thenReturn(Arrays.asList(headerRow1, headerRow2));
        when(headerRow1.locator("th")).thenReturn(thLocator);
        when(thLocator.all()).thenReturn(List.of(th1));
        when(th1.innerText()).thenReturn("Header");

        List<HtmlTableRow> headerRows = testSubject.getHeaderRows();
        assertEquals(2, headerRows.size());
    }

    @Test
    void getHeader() {
        Locator headerRowLocator = mock(Locator.class);
        Locator headerRow = mock(Locator.class);
        Locator thLocator = mock(Locator.class);
        Locator th1 = mock(Locator.class);

        when(locator.locator("tr:has(th)")).thenReturn(headerRowLocator);
        when(headerRowLocator.all()).thenReturn(List.of(headerRow));
        when(headerRow.locator("th")).thenReturn(thLocator);
        when(thLocator.all()).thenReturn(List.of(th1));
        when(th1.innerText()).thenReturn("Header");

        HtmlTableRow header = testSubject.getHeader();
        assertNotNull(header);
    }

    @Test
    void getBodyRow() {
        Locator headerRowLocator = mock(Locator.class);
        Locator headerRow = mock(Locator.class);
        Locator thLocator = mock(Locator.class);
        Locator th1 = mock(Locator.class);
        
        Locator bodyRowLocator = mock(Locator.class);
        Locator bodyRow1 = mock(Locator.class);
        Locator bodyRow2 = mock(Locator.class);

        when(locator.locator("tr:has(th)")).thenReturn(headerRowLocator);
        when(headerRowLocator.all()).thenReturn(List.of(headerRow));
        when(headerRow.locator("th")).thenReturn(thLocator);
        when(thLocator.all()).thenReturn(List.of(th1));
        when(th1.innerText()).thenReturn("Header");
        
        when(locator.locator("tr:has(td)")).thenReturn(bodyRowLocator);
        when(bodyRowLocator.all()).thenReturn(Arrays.asList(bodyRow1, bodyRow2));

        HtmlTableRow bodyRow = testSubject.getBodyRow(0);
        assertNotNull(bodyRow);
    }

    @Test
    void getBodyRows() {
        Locator headerRowLocator = mock(Locator.class);
        Locator headerRow = mock(Locator.class);
        Locator thLocator = mock(Locator.class);
        Locator th1 = mock(Locator.class);
        
        Locator bodyRowLocator = mock(Locator.class);
        Locator bodyRow1 = mock(Locator.class);
        Locator bodyRow2 = mock(Locator.class);
        Locator bodyRow3 = mock(Locator.class);

        when(locator.locator("tr:has(th)")).thenReturn(headerRowLocator);
        when(headerRowLocator.all()).thenReturn(List.of(headerRow));
        when(headerRow.locator("th")).thenReturn(thLocator);
        when(thLocator.all()).thenReturn(List.of(th1));
        when(th1.innerText()).thenReturn("Header");
        
        when(locator.locator("tr:has(td)")).thenReturn(bodyRowLocator);
        when(bodyRowLocator.all()).thenReturn(Arrays.asList(bodyRow1, bodyRow2, bodyRow3));

        List<HtmlTableRow> bodyRows = testSubject.getBodyRows();
        assertEquals(3, bodyRows.size());
    }

    @Test
    void getDataRows() {
        Locator headerRowLocator = mock(Locator.class);
        Locator headerRow = mock(Locator.class);
        Locator thLocator = mock(Locator.class);
        Locator th1 = mock(Locator.class);
        
        Locator bodyRowLocator = mock(Locator.class);
        Locator bodyRow1 = mock(Locator.class);

        when(locator.locator("tr:has(th)")).thenReturn(headerRowLocator);
        when(headerRowLocator.all()).thenReturn(List.of(headerRow));
        when(headerRow.locator("th")).thenReturn(thLocator);
        when(thLocator.all()).thenReturn(List.of(th1));
        when(th1.innerText()).thenReturn("Header");
        
        when(locator.locator("tr:has(td)")).thenReturn(bodyRowLocator);
        when(bodyRowLocator.all()).thenReturn(List.of(bodyRow1));

        List<HtmlTableRow> dataRows = testSubject.getDataRows();
        assertEquals(1, dataRows.size());
    }

    @Test
    void getDataRowsEmpty() {
        Locator headerRowLocator = mock(Locator.class);
        when(locator.locator("tr:has(th)")).thenReturn(headerRowLocator);
        when(headerRowLocator.all()).thenReturn(Collections.emptyList());
        
        Locator bodyRowLocator = mock(Locator.class);
        when(locator.locator("tr:has(td)")).thenReturn(bodyRowLocator);
        when(bodyRowLocator.all()).thenReturn(Collections.emptyList());

        List<HtmlTableRow> dataRows = testSubject.getDataRows();
        assertTrue(dataRows.isEmpty());
    }
}
