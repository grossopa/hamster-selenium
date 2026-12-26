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
package com.github.grossopa.selenium.examples.html;

import com.github.grossopa.selenium.component.html.HtmlSelect;
import com.github.grossopa.selenium.component.html.HtmlTable;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.core.component.api.TableRow;
import com.github.grossopa.selenium.core.driver.WebDriverType;
import com.github.grossopa.selenium.core.element.TextNodeElement;
import com.github.grossopa.selenium.core.util.SeleniumUtils;
import com.github.grossopa.selenium.examples.helper.AbstractBrowserSupport;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import static com.github.grossopa.selenium.component.html.HtmlComponents.html;
import static com.github.grossopa.selenium.core.element.TextNodeType.COMMENT;
import static com.github.grossopa.selenium.core.element.TextNodeType.TEXT;
import static com.github.grossopa.selenium.core.locator.By2.xpathBuilder;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

/**
 * Tests HTML
 *
 * @author Jack Yin
 * @since 1.0
 */
public class HtmlShowCase extends AbstractBrowserSupport {

    public void testTable() {
        driver.navigate().to("https://www.w3schools.com/html/html_tables.asp");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(10L));
        wait.until(visibilityOfElementLocated(By.id("customers")));
        HtmlTable table = driver.findComponent(By.id("customers")).as(html()).toTable();
        TableRow header = table.getHeaderRow();
        assertEquals("Company", header.getCells().get(0).getText());
        assertEquals("Contact", header.getCells().get(1).getText());
        assertEquals("Country", header.getCells().get(2).getText());
        assertEquals("Contact", table.getHeaderLabels().get(1));
        assertEquals("Yoshi Tannamuri", table.getBodyRow(4).getCell("Contact").getText());
        assertEquals(6, table.getBodyRows().size());
        assertEquals("Alfreds Futterkiste", table.getBodyRows().get(0).getCells().get(0).getText());
    }

    public void testTableNoHeader() {
        driver.navigate().to("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_table_basic");
        driver.switchTo().frame("iframeResult");

        HtmlTable table = driver.findComponent(
                        xpathBuilder().anywhere().text().exact("3 Rows and 3 Columns:").followingSibling("table").build())
                .as(html()).toTable();
        assertEquals(3, table.getBodyRows().size());

        assertEquals("100", table.getBodyRow(0).getCells().get(0).getText());
        assertEquals("200", table.getBodyRow(0).getCells().get(1).getText());
        assertEquals("300", table.getBodyRow(0).getCells().get(2).getText());
        assertEquals("400", table.getBodyRow(1).getCells().get(0).getText());
        assertEquals("500", table.getBodyRow(1).getCells().get(1).getText());
        assertEquals("600", table.getBodyRow(1).getCells().get(2).getText());
        assertEquals("700", table.getBodyRow(2).getCells().get(0).getText());
        assertEquals("800", table.getBodyRow(2).getCells().get(1).getText());
        assertEquals("900", table.getBodyRow(2).getCells().get(2).getText());

        List<WebComponent> components = table.findComponents(
                xpathBuilder().anywhereRelative("td").text().not().exact("200").build());
        assertEquals(8, components.size());
        assertEquals("100", components.get(0).getText());
        assertEquals("300", components.get(1).getText());
        assertEquals("400", components.get(2).getText());
        assertEquals("500", components.get(3).getText());
        assertEquals("600", components.get(4).getText());
        assertEquals("700", components.get(5).getText());
        assertEquals("800", components.get(6).getText());
        assertEquals("900", components.get(7).getText());


        components = table.findComponents(
                xpathBuilder().anywhereRelative("td").text().exact("400").or().text().contains("6").build());
        assertEquals(2, components.size());
        assertEquals("400", components.get(0).getText());
        assertEquals("600", components.get(1).getText());
    }

    public void testSelect() {
        driver.navigate().to("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_select");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(10L));
        wait.until(visibilityOfElementLocated(By.id("iframeResult")));
        driver.switchTo().frame("iframeResult");

        HtmlSelect select = driver.findComponent(By.id("cars")).as(html()).toSelect();
        assertEquals(4, select.getOptions().size());
        assertEquals("Volvo", select.getOptions().get(0).getText());
        assertEquals("Saab", select.getOptions().get(1).getText());
        assertEquals("Opel", select.getOptions().get(2).getText());
        assertEquals("Audi", select.getOptions().get(3).getText());

        select.selectByIndex(3);
        assertEquals("Audi", select.getFirstSelectedOption().getText());
    }

    public void testTextNode() {
        // Use W3schools to test
        String htmlContent = "\"<div id='test-container'>\\n" + "  <!-- this is comment -->\\n" + "  plain text\\n"
                + "  <span>this is span tag</span>\\n" + "  <!-- this is another comment -->\\n"
                + "  another plain text\\n" + "</div>\"";

        driver.navigate().to("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_default");
        WebComponent iframeWrapper = driver.findComponent(By.id("iframewrapper"));
        driver.executeScript("arguments[0].innerHTML=" + htmlContent, iframeWrapper);

        WebComponent testContainer = driver.findComponent(By.id("test-container"));

        List<Object> items = SeleniumUtils.findChildNodes(driver, testContainer.getWrappedElement());
        assertTrue(items.stream().anyMatch(Map.class::isInstance));
        assertTrue(items.stream().anyMatch(WebElement.class::isInstance));

        List<TextNodeElement> textNodeElements = SeleniumUtils.findChildTextNodes(driver, testContainer, true);
        assertTrue(textNodeElements.stream()
                .anyMatch(t -> COMMENT == t.getType() && t.getText().equals("this is comment")));
        assertTrue(textNodeElements.stream()
                .anyMatch(t -> COMMENT == t.getType() && t.getText().equals("this is another comment")));
        assertTrue(textNodeElements.stream().anyMatch(t -> TEXT == t.getType() && t.getText().equals("plain text")));
        assertTrue(textNodeElements.stream()
                .anyMatch(t -> TEXT == t.getType() && t.getText().equals("another plain text")));
    }

    /**
     * Main entry point. Starts the Edge driver, runs all HTML component tests and
     * prints a summary report.
     *
     * <p>Optional first argument or {@code HTML_FILTER} environment variable to run
     * a single test by name (e.g. {@code "testTable"}).</p>
     *
     * @param args optional: first argument is the test name filter
     */
    public static void main(String[] args) {
        HtmlShowCase test = new HtmlShowCase();
        test.setUpDriver(WebDriverType.EDGE);

        String filter = args.length > 0 ? args[0] : System.getenv("HTML_FILTER");

        try {
            test.runTestClass("HtmlShowCase", () -> {
                test.runIf(filter, "testTable", test::testTable);
                test.runIf(filter, "testTableNoHeader", test::testTableNoHeader);
                test.runIf(filter, "testSelect", test::testSelect);
                test.runIf(filter, "testTextNode", test::testTextNode);
            });
        } finally {
            test.tearDownAndReport();
        }

        if (test.hasFailures()) {
            System.exit(1);
        }
    }
}
