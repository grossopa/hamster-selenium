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
import com.github.grossopa.selenium.core.component.api.TableRow;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import java.util.List;

import static java.util.Arrays.asList;
import static java.util.Collections.emptyList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link HtmlTable}
 *
 * @author Jack Yin
 * @since 1.0
 */
class HtmlTableTest {

    HtmlTable testSubject;
    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);

    WebElement headerRow1 = mock(WebElement.class);
    WebElement headerRow2 = mock(WebElement.class);
    WebElement header1 = mock(WebElement.class);
    WebElement header2 = mock(WebElement.class);
    WebElement header3 = mock(WebElement.class);

    private WebElement createBodyRow(Integer index) {
        WebElement container = mock(WebElement.class);
        WebElement cellElement1 = mock(WebElement.class);
        WebElement cellElement2 = mock(WebElement.class);
        WebElement cellElement3 = mock(WebElement.class);
        when(cellElement1.getText()).thenReturn(index + "," + "cell 1 some text 123");
        when(cellElement2.getText()).thenReturn(index + "," + "cell 2 some text 223");
        when(cellElement3.getText()).thenReturn(index + "," + "cell 3");
        when(container.findElements(testSubject.getColsLocator()))
                .thenReturn(asList(cellElement1, cellElement2, cellElement3));
        return container;
    }

    @BeforeEach
    void setUp() {
        when(element.getTagName()).thenReturn("table");
        testSubject = new HtmlTable(element, driver);

        // header row
        when(header1.getText()).thenReturn("header 1");
        when(header2.getText()).thenReturn("header 2");
        when(header3.getText()).thenReturn("header 3");

        when(headerRow1.findElements(testSubject.getHeaderColsLocator())).thenReturn(asList(header1, header2, header3));
        when(element.findElements(testSubject.getHeaderRowsLocator())).thenReturn(asList(headerRow1, headerRow2));

        List<WebElement> bodyContainers = asList(createBodyRow(0), createBodyRow(1), createBodyRow(2), createBodyRow(3),
                createBodyRow(4));
        // body row
        when(element.findElements(testSubject.getRowsLocator())).thenReturn(bodyContainers);
    }

    @Test
    void constructorNotTable() {
        WebElement ele = mock(WebElement.class);
        when(ele.getTagName()).thenReturn("div");
        assertFalse(new HtmlTable(ele, driver).validate());
    }

    @Test
    void getHeaderRow() {
        TableRow row = testSubject.getHeaderRow();
        assertNotNull(row);
        assertEquals(3, row.getCells().size());
        assertEquals(header1, row.getCells().get(0).getWrappedElement());
        assertEquals(header2, row.getCells().get(1).getWrappedElement());
        assertEquals(header3, row.getCells().get(2).getWrappedElement());
    }

    @Test
    void getHeaderRows() {
        List<TableRow> rows = testSubject.getHeaderRows();
        assertNotNull(rows);
        assertEquals(2, rows.size());
        assertEquals(headerRow1, rows.get(0).getWrappedElement());
        assertEquals(headerRow2, rows.get(1).getWrappedElement());
    }

    @Test
    void getHeaderRowsEmpty() {
        when(element.findElements(testSubject.getHeaderRowsLocator())).thenReturn(emptyList());
        List<TableRow> rows = testSubject.getHeaderRows();
        assertNotNull(rows);
        assertEquals(0, rows.size());
    }

    @Test
    void getHeaderLabels() {
        List<String> labels = testSubject.getHeaderLabels();
        assertEquals(3, labels.size());
        assertTrue(labels.contains("header 1"));
        assertTrue(labels.contains("header 2"));
        assertTrue(labels.contains("header 3"));
    }

    @Test
    void getHeaderLabelsEmpty() {
        when(element.findElements(testSubject.getHeaderRowsLocator())).thenReturn(emptyList());
        List<String> labels = testSubject.getHeaderLabels();
        assertNotNull(labels);
        assertEquals(0, labels.size());
    }

    @Test
    void getBodyRow() {
        List<TableRow> bodyRows = testSubject.getBodyRows();
        assertEquals(5, bodyRows.size());
    }

    @Test
    void getBodyRows() {
        TableRow row = testSubject.getBodyRow(2);
        assertEquals("2,cell 1 some text 123", row.getCell("header 1").getText());
    }

    @Test
    void getBodyRowsNoSuchHeader() {
        TableRow row = testSubject.getBodyRow(2);
        assertThrows(NoSuchElementException.class, () -> row.getCell("header 888"));
    }

    @Test
    void getHeaderRowsLocator() {
        assertEquals("By.xpath: .//tr[./th]", testSubject.getHeaderRowsLocator().toString());
    }

    @Test
    void getHeaderColsLocator() {
        assertEquals("By.xpath: ./th", testSubject.getHeaderColsLocator().toString());
    }

    @Test
    void getRowsLocator() {
        assertEquals("By.xpath: .//tr[./td]", testSubject.getRowsLocator().toString());
    }

    @Test
    void getColsLocator() {
        assertEquals("By.xpath: ./td", testSubject.getColsLocator().toString());
    }

    @Test
    void testToString() {
        when(element.toString()).thenReturn("element-toString");
        assertEquals("HtmlTable{element=element-toString}", testSubject.toString());
    }
}
