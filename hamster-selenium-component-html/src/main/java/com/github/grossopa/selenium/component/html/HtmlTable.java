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
import com.github.grossopa.selenium.core.component.DefaultWebComponent;
import com.github.grossopa.selenium.core.component.api.Table;
import com.github.grossopa.selenium.core.component.api.TableRow;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

import static com.github.grossopa.selenium.core.locator.By2.xpathBuilder;


/**
 * Represents the native HTML table element.
 *
 * <p>This component provides a high-level abstraction for interacting with HTML table elements
 * (&lt;table&gt;). It implements the {@link Table} interface to provide standardized access to
 * table headers, body rows, and individual cells.</p>
 *
 * <p>The component automatically handles different table structures:
 * <ul>
 *   <li>Tables with explicit &lt;thead&gt; and &lt;tbody&gt; sections</li>
 *   <li>Tables with implicit header rows (rows containing &lt;th&gt; elements)</li>
 *   <li>Tables with mixed header and body row structures</li>
 * </ul>
 *
 * <p>Key features:
 * <ul>
 *   <li><strong>Header Access:</strong> Retrieve header rows and column labels with {@link #getHeaderRow()}, {@link #getHeaderRows()}, and {@link #getHeaderLabels()}</li>
 *   <li><strong>Body Access:</strong> Retrieve body rows with {@link #getBodyRow(int)} and {@link #getBodyRows()}</li>
 *   <li><strong>Customizable Locators:</strong> Override default XPath locators for specific table structures</li>
 *   <li><strong>Validation:</strong> Built-in validation to ensure the component wraps a valid table element</li>
 * </ul>
 *
 * <p>Example usage:
 * <pre>{@code
 * // Find a table component
 * HtmlTable table = driver.findComponentAs(By.tagName("table"), HtmlComponents.html()::toTable);
 * 
 * // Access header information
 * List<String> headers = table.getHeaderLabels();
 * 
 * // Access body rows
 * List<TableRow> rows = table.getBodyRows();
 * for (TableRow row : rows) {
 *     List<String> cellValues = row.getColumnValues();
 *     // Process cell values
 * }
 * 
 * // Access specific row and cell
 * TableRow firstRow = table.getBodyRow(0);
 * String cellValue = firstRow.getColumnValue(1); // Second column
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.0
 * @see Table
 * @see HtmlTableRow
 * @see HtmlComponents
 */
public class HtmlTable extends DefaultWebComponent implements Table {

    /**
     * Constructs an html table instance with element and driver.
     *
     * @param element the table element
     * @param driver the root driver
     */
    public HtmlTable(WebElement element, ComponentWebDriver driver) {
        super(element, driver);
    }

    @Override
    public boolean validate() {
        return "table".equalsIgnoreCase(element.getTagName());
    }

    @Override
    public TableRow getHeaderRow() {
        return getHeaderRows().get(0);
    }

    @Override
    public List<TableRow> getHeaderRows() {
        List<WebElement> headerContainers = element.findElements(getHeaderRowsLocator());
        if (headerContainers.isEmpty()) {
            return new ArrayList<>();
        }

        List<String> header = headerContainers.get(0).findElements(getHeaderColsLocator()).stream()
                .map(WebElement::getText).toList();
        return headerContainers.stream().<TableRow>map(e -> new HtmlTableRow(e, driver, getHeaderColsLocator(), header))
                .toList();
    }

    @Override
    public List<String> getHeaderLabels() {
        List<WebElement> headerContainers = element.findElements(getHeaderRowsLocator());
        if (headerContainers.isEmpty()) {
            return new ArrayList<>();
        }

        return headerContainers.get(0).findElements(getHeaderColsLocator()).stream().map(WebElement::getText)
                .toList();
    }

    @Override
    public TableRow getBodyRow(int rowIndex) {
        return getBodyRows().get(rowIndex);
    }

    @Override
    public List<TableRow> getBodyRows() {
        return element.findElements(getRowsLocator()).stream()
                .<TableRow>map(e -> new HtmlTableRow(e, driver, getColsLocator(), getHeaderLabels())).toList();
    }

    /**
     * Gets the new locator instance for locating the header rows
     *
     * @return the new locator instance for locating the header rows
     */
    public By getHeaderRowsLocator() {
        return xpathBuilder().anywhereRelative("tr").hasChild("th").build();
    }

    /**
     * Gets the new locator instance for locating the header columns within a row
     *
     * @return the new locator instance for locating the header columns within a row
     */
    public By getHeaderColsLocator() {
        return xpathBuilder().relative("th").build();
    }

    /**
     * Gets the new locator instance for locating the body rows
     *
     * @return the new locator instance for locating the body rows
     */
    public By getRowsLocator() {
        return xpathBuilder().anywhereRelative("tr").hasChild("td").build();
    }

    /**
     * Gets the new locator instance for locating the body columns within a row
     *
     * @return the new locator instance for locating the body  columns within a row
     */
    public By getColsLocator() {
        return xpathBuilder().relative("td").build();
    }

    @Override
    public String toString() {
        return "HtmlTable{" + "element=" + element + '}';
    }
}
