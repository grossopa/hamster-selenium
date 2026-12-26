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

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for {@link SimpleXpathBuilder}
 *
 * @author Jack Yin
 * @since 1.5
 */
class SimpleXpathBuilderTest {

    SimpleXpathBuilder.PrefixBuilder builder = new SimpleXpathBuilder.PrefixBuilder();

    @Test
    void testConstructor() {
        boolean asserted = false;
        Constructor<?> constructor = SimpleXpathBuilder.class.getDeclaredConstructors()[0];
        constructor.setAccessible(true);
        try {
            constructor.newInstance();
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException e) {
            assertEquals(AssertionError.class, e.getCause().getClass());
            asserted = true;
        }

        assertTrue(asserted);
    }

    @Test
    void testBuilder1() {
        assertEquals(By2.xpath("//*[contains(@some-attr,\"some-value\")]"),
                builder.anywhere().attr("some-attr").contains("some-value").build());
    }

    @Test
    void testBuilder2() {
        assertEquals(By2.xpath("//div[contains(@some-attr,\"some-value\")]"),
                builder.anywhere("div").attr("some-attr").contains("some-value").build());
    }

    @Test
    void testBuilder3() {
        assertEquals(By2.xpath(".//*[contains(@some-attr,\"some-value\")]"),
                builder.anywhereRelative().attr("some-attr").contains("some-value").build());
    }

    @Test
    void testBuilder4() {
        assertEquals(By2.xpath(".//div[contains(@some-attr,\"some-value\")]"),
                builder.anywhereRelative("div").attr("some-attr").contains("some-value").build());
    }

    @Test
    void testBuilder5() {
        assertEquals(By2.xpath("./*[contains(@some-attr,\"some-value\")]"),
                builder.relative().attr("some-attr").contains("some-value").build());
    }

    @Test
    void testBuilder6() {
        assertEquals(By2.xpath("./div[contains(@some-attr,\"some-value\")]"),
                builder.relative("div").attr("some-attr").contains("some-value").build());
    }

    @Test
    void testBuilder7() {
        assertEquals(By2.xpath("*[contains(@some-attr,\"some-value\")]"),
                builder.empty().attr("some-attr").contains("some-value").build());
    }

    @Test
    void testBuilder8() {
        assertEquals(By2.xpath("div[contains(@some-attr,\"some-value\")]"),
                builder.empty("div").attr("some-attr").contains("some-value").build());
    }

    @Test
    void testBuilder9() {
        assertEquals(By2.xpath("*[contains(text(),\"some-value\")]"),
                builder.empty().text().contains("some-value").build());
    }

    @Test
    void testBuilder10() {
        assertEquals(By2.xpath("div[contains(name(),\"some-tag\")]"),
                builder.empty("div").name().contains("some-tag").build());
    }

    @Test
    void testBuilder11() {
        assertEquals(By2.xpath("div[@some-attr=\"some-value\"]"),
                builder.empty("div").attr("some-attr").exact("some-value").build());
    }

    @Test
    void testBuilder12() {
        assertEquals(By2.xpath("div[matches(@some-attr,\"[0-9]\")]"),
                builder.empty("div").attr("some-attr").matches("[0-9]").build());
    }

    @Test
    void testBuilder13() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,\"startchar\")]"),
                builder.empty("div").attr("some-attr").startsWith("startchar").build());
    }

    @Test
    void testBuilder14() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,\"start'char\")]"),
                builder.empty("div").attr("some-attr").startsWith("start'char").build());
    }

    @Test
    void testBuilder15() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").build());
    }

    @Test
    void testBuilder16() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/following::*"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").following().build());
    }

    @Test
    void testBuilder17() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/following::span"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").following("span").build());
    }

    @Test
    void testBuilder18() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/ancestor::*"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").ancestor().build());
    }

    @Test
    void testBuilder19() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/ancestor::span"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").ancestor("span").build());
    }

    @Test
    void testBuilder20() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/child::*"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").child().build());
    }

    @Test
    void testBuilder21() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/child::span"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").child("span").build());
    }

    @Test
    void testBuilder22() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/descendant::*"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").descendant().build());
    }

    @Test
    void testBuilder23() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/descendant::span"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").descendant("span").build());
    }

    @Test
    void testBuilder24() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/following-sibling::*"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").followingSibling().build());
    }

    @Test
    void testBuilder25() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/following-sibling::span"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").followingSibling("span").build());
    }

    @Test
    void testBuilder26() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/preceding-sibling::*"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").precedingSibling().build());
    }

    @Test
    void testBuilder27() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/preceding-sibling::span"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").precedingSibling("span").build());
    }

    @Test
    void testBuilder28() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/preceding::*"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").preceding().build());
    }

    @Test
    void testBuilder29() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/preceding::span"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").preceding("span").build());
    }

    @Test
    void testBuilder30() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/parent::*"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").parent().build());
    }

    @Test
    void testBuilder31() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]/parent::span"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").parent("span").build());
    }

    @Test
    void testBuilder32() {
        assertEquals(By2.xpath("div[starts-with(@some-attr,'start\"char')]"
                        + "/preceding::span/following-sibling::tag[matches(@data-value,\"some-pattern\")]"),
                builder.empty("div").attr("some-attr").startsWith("start\"char").preceding("span").axes()
                        .followingSibling("tag").attr("data-value").matches("some-pattern").build());
    }

    @Test
    void testBuilder33() {
        assertEquals(By2.xpath("./div"), builder.relative("div").build());
    }

    @Test
    void testBuilder34() {
        assertEquals(By2.xpath("div[not(starts-with(@some-attr,'start\"char'))]"
                        + "/preceding::span/following-sibling::tag[not(matches(@data-value,\"some-pattern\"))]"),
                builder.empty("div").attr("some-attr").not().startsWith("start\"char").preceding("span").axes()
                        .followingSibling("tag").attr("data-value").not().matches("some-pattern").build());
    }

    @Test
    void testBuilder35() {
        assertEquals(By2.xpath(
                        "div[not(starts-with(@some-attr,'start\"char')) and text()=\"some char\" or starts-with(name(),\"abc\")]"
                                + "/preceding::span/following-sibling::tag[not(matches(@data-value,\"some-pattern\"))]"),
                builder.empty("div").attr("some-attr").not().startsWith("start\"char").and().text().exact("some char")
                        .or().name().startsWith("abc").preceding("span").axes().followingSibling("tag")
                        .attr("data-value").not().matches("some-pattern").build());
    }

    @Test
    void testBuilder36() {
        assertEquals(builder.anywhereRelative("div").attr("abc").not().contains("123").build(),
                builder.anywhereRelative("div").attr("@abc").not().contains("123").build());
    }

    @Test
    void testXpathString1() {
        assertEquals("//*[contains(text(),\"abc\")]", builder.anywhere().text().contains("abc").xpathString());
    }

    @Test
    void testXpathString2() {
        assertEquals("//*[contains(text(),\"abc\")]/ancestor::*",
                builder.anywhere().text().contains("abc").ancestor().xpathString());
    }

    @Test
    void testNormalizeSpaceExact() {
        assertEquals(By2.xpath("//button[normalize-space()=\"Login\"]"),
                builder.anywhere("button").normalizeSpace().exact("Login").build());
    }

    @Test
    void testNormalizeSpaceContains() {
        assertEquals(By2.xpath("//*[contains(normalize-space(),\"some text\")]"),
                builder.anywhere().normalizeSpace().contains("some text").build());
    }

    @Test
    void testNormalizeSpaceWithSingleQuote() {
        assertEquals(By2.xpath("//button[normalize-space()=\"it's\"]"),
                builder.anywhere("button").normalizeSpace().exact("it's").build());
    }

    @Test
    void testNormalizeSpaceXpathString() {
        assertEquals("//button[normalize-space()=\"Login\"]",
                builder.anywhere("button").normalizeSpace().exact("Login").xpathString());
    }

    @Test
    void testHasChild1() {
        assertEquals(By2.xpath(".//tr[./th]"), builder.anywhereRelative("tr").hasChild("th").build());
    }

    @Test
    void testHasChild2() {
        assertEquals(By2.xpath(".//tr[./td]"), builder.anywhereRelative("tr").hasChild("td").build());
    }

    @Test
    void testHasChild3() {
        assertEquals(By2.xpath(".//div[./span]"), builder.anywhereRelative("div").hasChild("span").build());
    }

    @Test
    void testHasChild4() {
        assertEquals(By2.xpath(".//tr[./*]"), builder.anywhereRelative("tr").hasChild(null).build());
    }

    @Test
    void testHasChild5() {
        assertEquals(By2.xpath(".//tr[./*]"), builder.anywhereRelative("tr").hasChild("").build());
    }

    @Test
    void testHasChildXpathString() {
        assertEquals(".//tr[./th]", builder.anywhereRelative("tr").hasChild("th").xpathString());
    }

}
