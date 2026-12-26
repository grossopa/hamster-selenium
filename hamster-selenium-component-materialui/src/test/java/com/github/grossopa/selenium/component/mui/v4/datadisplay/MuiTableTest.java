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
package com.github.grossopa.selenium.component.mui.v4.datadisplay;

import com.github.grossopa.selenium.component.html.HtmlTableRow;
import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.api.TableRow;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static com.github.grossopa.selenium.component.mui.MuiVersion.V4;
import static com.github.grossopa.selenium.component.mui.MuiVersion.V5;
import static com.github.grossopa.selenium.component.mui.MuiVersion.V6;
import static java.util.Collections.emptyList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Tests for {@link MuiTable}
 *
 * @author Jack Yin
 * @since 1.18
 */
class MuiTableTest {

    MuiTable testSubject;
    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    MuiConfig config = mock(MuiConfig.class);

    // header elements
    WebElement headerRow = mock(WebElement.class);
    WebElement headerCol1 = mock(WebElement.class);
    WebElement headerCol2 = mock(WebElement.class);

    // body elements
    WebElement bodyRow1 = mock(WebElement.class);
    WebElement bodyRow1Col1 = mock(WebElement.class);
    WebElement bodyRow1Col2 = mock(WebElement.class);

    @BeforeEach
    void setUp() {
        when(config.getCssPrefix()).thenReturn("Mui");
        testSubject = new MuiTable(element, driver, config);
    }

    @Test
    void getComponentName() {
        assertEquals("Table", testSubject.getComponentName());
    }

    @Test
    void versions() {
        assertArrayEquals(new MuiVersion[]{V4, V5, V6}, testSubject.versions().toArray());
    }

    @Test
    void getHeaderRowsLocator() {
        assertEquals(By.xpath(".//tr[./th]"), testSubject.getHeaderRowsLocator());
    }

    @Test
    void getHeaderColsLocator() {
        assertEquals(By.xpath("./th"), testSubject.getHeaderColsLocator());
    }

    @Test
    void getRowsLocator() {
        assertEquals(By.xpath(".//tr[./td]"), testSubject.getRowsLocator());
    }

    @Test
    void getColsLocator() {
        assertEquals(By.xpath("./td"), testSubject.getColsLocator());
    }

    @Test
    void getHeaderRowsEmpty() {
        when(element.findElements(By.xpath(".//tr[./th]"))).thenReturn(emptyList());
        assertTrue(testSubject.getHeaderRows().isEmpty());
    }

    @Test
    void getHeaderRows() {
        when(element.findElements(By.xpath(".//tr[./th]"))).thenReturn(List.of(headerRow));
        when(headerRow.findElements(By.xpath("./th"))).thenReturn(List.of(headerCol1, headerCol2));
        when(headerCol1.getText()).thenReturn("Name");
        when(headerCol2.getText()).thenReturn("Age");

        List<TableRow> result = testSubject.getHeaderRows();
        assertEquals(1, result.size());
        assertInstanceOf(HtmlTableRow.class, result.get(0));
    }

    @Test
    void getHeaderLabels() {
        when(element.findElements(By.xpath(".//tr[./th]"))).thenReturn(List.of(headerRow));
        when(headerRow.findElements(By.xpath("./th"))).thenReturn(List.of(headerCol1, headerCol2));
        when(headerCol1.getText()).thenReturn("Name");
        when(headerCol2.getText()).thenReturn("Age");

        assertEquals(List.of("Name", "Age"), testSubject.getHeaderLabels());
    }

    @Test
    void getHeaderLabelsEmpty() {
        when(element.findElements(By.xpath(".//tr[./th]"))).thenReturn(emptyList());
        assertTrue(testSubject.getHeaderLabels().isEmpty());
    }

    @Test
    void getHeaderRow() {
        when(element.findElements(By.xpath(".//tr[./th]"))).thenReturn(List.of(headerRow));
        when(headerRow.findElements(By.xpath("./th"))).thenReturn(List.of(headerCol1, headerCol2));
        when(headerCol1.getText()).thenReturn("Name");
        when(headerCol2.getText()).thenReturn("Age");

        TableRow result = testSubject.getHeaderRow();
        assertEquals("Name", result.getCell("Name").getText());
    }

    @Test
    void getBodyRows() {
        // mock header labels
        when(element.findElements(By.xpath(".//tr[./th]"))).thenReturn(List.of(headerRow));
        when(headerRow.findElements(By.xpath("./th"))).thenReturn(List.of(headerCol1, headerCol2));
        when(headerCol1.getText()).thenReturn("Name");
        when(headerCol2.getText()).thenReturn("Age");

        // mock body rows
        when(element.findElements(By.xpath(".//tr[./td]"))).thenReturn(List.of(bodyRow1));
        when(bodyRow1.findElements(By.xpath("./td"))).thenReturn(List.of(bodyRow1Col1, bodyRow1Col2));

        List<TableRow> result = testSubject.getBodyRows();
        assertEquals(1, result.size());
        assertInstanceOf(HtmlTableRow.class, result.get(0));
    }

    @Test
    void getBodyRow() {
        // mock header labels
        when(element.findElements(By.xpath(".//tr[./th]"))).thenReturn(List.of(headerRow));
        when(headerRow.findElements(By.xpath("./th"))).thenReturn(List.of(headerCol1, headerCol2));
        when(headerCol1.getText()).thenReturn("Name");
        when(headerCol2.getText()).thenReturn("Age");

        // mock body rows
        when(element.findElements(By.xpath(".//tr[./td]"))).thenReturn(List.of(bodyRow1));
        when(bodyRow1.findElements(By.xpath("./td"))).thenReturn(List.of(bodyRow1Col1, bodyRow1Col2));

        TableRow result = testSubject.getBodyRow(0);
        assertInstanceOf(HtmlTableRow.class, result);
    }

    @Test
    void testToString() {
        when(element.toString()).thenReturn("element-toString");
        assertEquals("MuiTable{element=element-toString}", testSubject.toString());
    }
}
