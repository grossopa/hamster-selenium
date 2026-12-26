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

package com.github.grossopa.selenium.core.locator;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests for {@link By2}
 *
 * @author Jack Yin
 * @since 1.0
 */
class By2Test {

    @Test
    void constructor() {
        assertEquals(By.class, By2.class.getSuperclass());
    }

    @Test
    void id() {
        By result = By2.id("some-id");
        assertEquals("By.id: some-id", result.toString());
    }

    @Test
    void linkText() {
        By result = By2.linkText("some-link-text");
        assertEquals("By.linkText: some-link-text", result.toString());
    }

    @Test
    void partialLinkText() {
        By result = By2.partialLinkText("some-partial-link-text");
        assertEquals("By.partialLinkText: some-partial-link-text", result.toString());
    }

    @Test
    void name() {
        By result = By2.name("some-name");
        assertEquals("By.name: some-name", result.toString());
    }

    @Test
    void tagName() {
        By result = By2.tagName("some-tag-name");
        assertEquals("By.tagName: some-tag-name", result.toString());
    }

    @Test
    void xpath() {
        By result = By2.xpath("/div/div/span");
        assertEquals("By.xpath: /div/div/span", result.toString());
    }

    @Test
    void className() {
        By result = By2.className("some-class-name");
        assertEquals("By.className: some-class-name", result.toString());
    }

    @Test
    void cssSelector() {
        By result = By2.cssSelector("some-css");
        assertEquals("By.cssSelector: some-css", result.toString());
    }

    @Test
    void exact() {
        By result = By2.attrExact("some-name", "some-attr");
        assertEquals("By.xpath: .//*[@some-name=\"some-attr\"]", result.toString());
    }

    @Test
    void exactWithTag() {
        By result = By2.attrExact("some-name", "some-attr", "div");
        assertEquals("By.xpath: .//div[@some-name=\"some-attr\"]", result.toString());
    }

    @Test
    void containsWithTag() {
        By result = By2.attrContains("some-name", "some-attr", "div");
        assertEquals("By.xpath: .//div[contains(@some-name,\"some-attr\")]", result.toString());
    }

    @Test
    void attrContains() {
        By result = By2.attrContains("some-name", "some-attr");
        assertEquals("By.xpath: .//*[contains(@some-name,\"some-attr\")]", result.toString());
    }

    @Test
    void textContains() {
        By result = By2.textContains("some-test ''sbc");
        assertEquals("By.xpath: .//*[contains(text(),\"some-test ''sbc\")]", result.toString());
    }

    @Test
    void textExact() {
        By result = By2.textExact("some-test ''sbc");
        assertEquals("By.xpath: .//*[text()=\"some-test ''sbc\"]", result.toString());
    }

    @Test
    void parent() {
        By result = By2.parent();
        assertEquals("By.xpath: parent::*", result.toString());
    }

    @Test
    void axesBuilder() {
        By result = By2.axesBuilder().parent().build();
        assertEquals("By.xpath: ./parent::*", result.toString());
    }

    @Test
    void visible() {
        By baseLocator = By.tagName("div");
        By result = By2.visible(baseLocator);
        assertEquals("By.xpath: .//*[local-name()='div' and not(@hidden) and not(contains(@style,'display:none'))]",
                result.toString());
    }

    @Test
    void enabled() {
        By baseLocator = By.tagName("input");
        By result = By2.enabled(baseLocator);
        assertEquals("By.xpath: .//*[local-name()='input' and not(@disabled)]", result.toString());
    }

    @Test
    void selected() {
        By baseLocator = By.tagName("option");
        By result = By2.selected(baseLocator);
        assertEquals("By.xpath: .//*[local-name()='option' and (@selected or @checked)]", result.toString());
    }

    @Test
    void index() {
        By baseLocator = By.tagName("li");
        By result = By2.index(baseLocator, 2);
        assertEquals("By.xpath: .//*[local-name()='li'][3]", result.toString());
    }

    @Test
    void cssPropertyValue() {
        By baseLocator = By.className("text");
        By result = By2.cssPropertyValue(baseLocator, "color", "red");
        assertEquals("By.xpath: .//*[contains(@class, 'text') and contains(@style, 'color:red')]", result.toString());
    }

    @Test
    void and() {
        By locator1 = By.tagName("div");
        By locator2 = By.className("container");
        By result = By2.and(locator1, locator2);
        assertEquals("By.xpath: .//*[local-name()='div' and contains(@class, 'container')]", result.toString());
    }

    @Test
    void andWithSingleLocator() {
        By locator1 = By.tagName("div");
        By result = By2.and(locator1);
        assertEquals("By.xpath: .//*[local-name()='div']", result.toString());
    }

    @Test
    void andWithNoLocators() {
        assertThrows(IllegalArgumentException.class, By2::and);
    }

    @Test
    void xpathFromById() {
        By baseLocator = By.id("test-id");
        By result = By2.visible(baseLocator);
        assertEquals("By.xpath: .//*[@id='test-id' and not(@hidden) and not(contains(@style,'display:none'))]",
                result.toString());
    }

    @Test
    void xpathFromByClassName() {
        By baseLocator = By.className("test-class");
        By result = By2.enabled(baseLocator);
        assertEquals("By.xpath: .//*[contains(@class, 'test-class') and not(@disabled)]", result.toString());
    }

    @Test
    void xpathFromByName() {
        By baseLocator = By.name("test-name");
        By result = By2.selected(baseLocator);
        assertEquals("By.xpath: .//*[@name='test-name' and (@selected or @checked)]", result.toString());
    }

    @Test
    void xpathFromByLinkText() {
        By baseLocator = By.linkText("Click me");
        By result = By2.index(baseLocator, 0);
        assertEquals("By.xpath: .//*[text()='Click me'][1]", result.toString());
    }

    @Test
    void xpathFromByPartialLinkText() {
        By baseLocator = By.partialLinkText("Click");
        By result = By2.index(baseLocator, 0);
        assertEquals("By.xpath: .//*[contains(text(), 'Click')][1]", result.toString());
    }

    @Test
    void xpathFromByXpath() {
        By baseLocator = By.xpath("@id='test'");
        By result = By2.visible(baseLocator);
        assertEquals("By.xpath: .//*[@id='test' and not(@hidden) and not(contains(@style,'display:none'))]",
                result.toString());
    }

    @Test
    void xpathFromByCssSelector() {
        By baseLocator = By.cssSelector("div.test");
        By result = By2.visible(baseLocator);
        assertEquals("By.xpath: .//*[ and not(@hidden) and not(contains(@style,'display:none'))]",
                result.toString());
    }

    @Test
    void xpathFromByLinkTextViaAnd() {
        By locator1 = By.linkText("Click me");
        By locator2 = By.tagName("a");
        By result = By2.and(locator1, locator2);
        assertEquals("By.xpath: .//*[text()='Click me' and local-name()='a']", result.toString());
    }

    @Test
    void xpathFromByFallback() {
        // Create a custom By that produces an unrecognized toString prefix
        By customBy = new By() {
            @Override
            public java.util.List<WebElement> findElements(org.openqa.selenium.SearchContext context) {
                return java.util.Collections.emptyList();
            }

            @Override
            public String toString() {
                return "By.custom: something";
            }
        };
        By result = By2.visible(customBy);
        assertEquals("By.xpath: .//*[By.custom: something and not(@hidden) and not(contains(@style,'display:none'))]",
                result.toString());
    }
}