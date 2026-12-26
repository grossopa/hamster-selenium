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
package com.github.grossopa.selenium.core.util;

import com.github.grossopa.selenium.core.element.TextNodeElement;
import com.github.grossopa.selenium.core.element.TextNodeType;
import com.github.grossopa.selenium.core.element.UnknownTextNodeTypeException;
import com.google.common.collect.ImmutableMap;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;

import static com.google.common.collect.Lists.newArrayList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.openqa.selenium.Keys.BACK_SPACE;

/**
 * Tests for {@link SeleniumUtils}
 *
 * @author Jack Yin
 * @since 1.0
 */
class SeleniumUtilsTest {

    @Test
    void testConstructor() {
        boolean asserted = false;
        Constructor<?> constructor = SeleniumUtils.class.getDeclaredConstructors()[0];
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
    void executeIgnoringStaleElementReference() {
        Object result1 = new Object();
        Object result2 = SeleniumUtils.executeIgnoringStaleElementReference(() -> result1, null);
        assertEquals(result1, result2);
    }

    @Test
    void executeIgnoringStaleElementReferenceThrow() {
        Object defaultValue = new Object();
        Object result2 = SeleniumUtils.executeIgnoringStaleElementReference(() -> {
            throw new StaleElementReferenceException("ddd");
        }, defaultValue);
        assertEquals(defaultValue, result2);
    }

    @Test
    void executeIgnoringStaleElementReferenceThrowOther() {
        Object defaultValue = new Object();
        assertThrows(IllegalArgumentException.class, () -> SeleniumUtils.executeIgnoringStaleElementReference(() -> {
            throw new IllegalArgumentException("ddd");
        }, defaultValue));

    }

    @Test
    void cleanText() {
        WebElement ele = mock(WebElement.class);
        when(ele.getDomAttribute("value")).thenReturn("aaaaaaaaaa");
        SeleniumUtils.cleanText(ele);
        verify(ele, times(10)).sendKeys(BACK_SPACE);
    }

    @Test
    void cleanTextEmpty() {
        WebElement ele = mock(WebElement.class);
        when(ele.getDomAttribute("value")).thenReturn("");
        SeleniumUtils.cleanText(ele);
        verify(ele, never()).sendKeys(BACK_SPACE);
    }

    @Test
    void cleanTextFallbackToDomProperty() {
        WebElement ele = mock(WebElement.class);
        when(ele.getDomAttribute("value")).thenReturn(null);
        when(ele.getDomProperty("value")).thenReturn("abc");
        SeleniumUtils.cleanText(ele);
        verify(ele, times(3)).sendKeys(BACK_SPACE);
    }

    @Test
    void cleanTextBothNull() {
        WebElement ele = mock(WebElement.class);
        when(ele.getDomAttribute("value")).thenReturn(null);
        when(ele.getDomProperty("value")).thenReturn(null);
        SeleniumUtils.cleanText(ele);
        verify(ele, never()).sendKeys(BACK_SPACE);
    }

    @Test
    void isNotDisplayedNotDisplayed() {
        WebElement ele = mock(WebElement.class);
        when(ele.isDisplayed()).thenReturn(false);
        assertTrue(SeleniumUtils.isNotDisplayed(ele));
    }

    @Test
    void isNotDisplayedNull() {
        assertTrue(SeleniumUtils.isNotDisplayed(null));
    }

    @Test
    void isNotDisplayedStale() {
        WebElement ele = mock(WebElement.class);
        when(ele.isDisplayed()).thenThrow(new StaleElementReferenceException(""));
        assertTrue(SeleniumUtils.isNotDisplayed(ele));
    }

    @Test
    void isNotDisplayedFalse() {
        WebElement ele = mock(WebElement.class);
        when(ele.isDisplayed()).thenReturn(true);
        assertFalse(SeleniumUtils.isNotDisplayed(ele));
    }

    JavascriptExecutor driver = mock(JavascriptExecutor.class);
    WebElement element = mock(WebElement.class);
    List<Object> childNodesResult = newArrayList();

    @Test
    void findChildNodes() {
        //@formatter:off
        when(driver.executeScript("var nodes = arguments[0].childNodes;"
                + "var result = [];"
                + "for (var i = 0; i < nodes.length; i++) {"
                + "  if (nodes[i].nodeName === '#text' || nodes[i].nodeName === '#comment') {"
                + "    result.push({nodeName:nodes[i].nodeName, nodeType:nodes[i].nodeType, "
                + "nodeValue:nodes[i].nodeValue, textContent:nodes[i].textContent, "
                + "wholeText:nodes[i].wholeText, data:nodes[i].data});"
                + "  } else {"
                + "    result.push(nodes[i]);"
                + "  }"
                + "}"
                + "return result;", element)).thenReturn(childNodesResult);
        //@formatter:on

        List<Object> executionResult = SeleniumUtils.findChildNodes(driver, element);
        assertEquals(0, executionResult.size());
        assertSame(childNodesResult, executionResult);
    }

    @Test
    void findChildNodesWithProperties() {
        //@formatter:off
        when(driver.executeScript("var nodes = arguments[0].childNodes;"
                + "var result = [];"
                + "for (var i = 0; i < nodes.length; i++) {"
                + "  if (nodes[i].nodeName === '#text' || nodes[i].nodeName === '#comment') {"
                + "    result.push({property1:nodes[i].property1, property2:nodes[i].property2});"
                + "  } else {"
                + "    result.push(nodes[i]);"
                + "  }"
                + "}"
                + "return result;", element)).thenReturn(childNodesResult);
        //@formatter:on

        List<Object> executionResult = SeleniumUtils.findChildNodes(driver, element, "property1", "property2");
        assertEquals(0, executionResult.size());
        assertSame(childNodesResult, executionResult);
    }

    @Test
    void findChildTextNodes() {
        //@formatter:off
        when(driver.executeScript("var nodes = arguments[0].childNodes;"
                + "var result = [];"
                + "for (var i = 0; i < nodes.length; i++) {"
                + "  if (nodes[i].nodeName === '#text' || nodes[i].nodeName === '#comment') {"
                + "    result.push({nodeName:nodes[i].nodeName, nodeType:nodes[i].nodeType, "
                + "nodeValue:nodes[i].nodeValue, textContent:nodes[i].textContent, "
                + "wholeText:nodes[i].wholeText, data:nodes[i].data});"
                + "  }"
                + "}"
                + "return result;", element)).thenReturn(childNodesResult);
        //@formatter:on

        Map<String, Object> map1 = ImmutableMap.of("nodeName", "#text", "nodeType", 3, "nodeValue", "some value",
                "textContent", "some value", "wholeText", "some value", "data", "some value");

        Map<String, Object> map2 = ImmutableMap.of("nodeName", "#comment", "nodeType", 8, "nodeValue", "some comment\n",
                "textContent", "some comment\n", "wholeText", "some comment\n", "data", "some comment\n");

        childNodesResult.add(map1);
        childNodesResult.add(map2);

        List<TextNodeElement> textNodeElements = SeleniumUtils.findChildTextNodes(driver, element);
        assertEquals(TextNodeType.TEXT, textNodeElements.get(0).getType());
        assertEquals("some value", textNodeElements.get(0).getText());

        assertEquals(TextNodeType.COMMENT, textNodeElements.get(1).getType());
        assertEquals("some comment", textNodeElements.get(1).getText());
    }

    @Test
    void findChildTextNodesNoStrip() {
        //@formatter:off
        when(driver.executeScript("var nodes = arguments[0].childNodes;"
                + "var result = [];"
                + "for (var i = 0; i < nodes.length; i++) {"
                + "  if (nodes[i].nodeName === '#text' || nodes[i].nodeName === '#comment') {"
                + "    result.push({nodeName:nodes[i].nodeName, nodeType:nodes[i].nodeType, "
                + "nodeValue:nodes[i].nodeValue, textContent:nodes[i].textContent, "
                + "wholeText:nodes[i].wholeText, data:nodes[i].data});"
                + "  }"
                + "}"
                + "return result;", element)).thenReturn(childNodesResult);
        //@formatter:on

        Map<String, Object> map1 = ImmutableMap.of("nodeName", "#text", "nodeType", 3, "nodeValue", "some value",
                "textContent", "some value", "wholeText", "some value", "data", "some value");

        Map<String, Object> map2 = ImmutableMap.of("nodeName", "#comment", "nodeType", 8, "nodeValue", "some comment\n",
                "textContent", "some comment\n", "wholeText", "some comment\n", "data", "some comment\n");

        childNodesResult.add(map1);
        childNodesResult.add(map2);

        List<TextNodeElement> textNodeElements = SeleniumUtils.findChildTextNodes(driver, element, false);
        assertEquals(TextNodeType.TEXT, textNodeElements.get(0).getType());
        assertEquals("some value", textNodeElements.get(0).getText());

        assertEquals(TextNodeType.COMMENT, textNodeElements.get(1).getType());
        assertEquals("some comment\n", textNodeElements.get(1).getText());
    }

    @Test
    void findChildTextNodesSkip() {
        //@formatter:off
        when(driver.executeScript("var nodes = arguments[0].childNodes;"
                + "var result = [];"
                + "for (var i = 0; i < nodes.length; i++) {"
                + "  if (nodes[i].nodeName === '#text' || nodes[i].nodeName === '#comment') {"
                + "    result.push({nodeName:nodes[i].nodeName, nodeType:nodes[i].nodeType, "
                + "nodeValue:nodes[i].nodeValue, textContent:nodes[i].textContent, "
                + "wholeText:nodes[i].wholeText, data:nodes[i].data});"
                + "  }"
                + "}"
                + "return result;", element)).thenReturn(childNodesResult);
        //@formatter:on

        Map<String, Object> map1 = ImmutableMap.of("nodeName", "#text", "nodeType", 3, "nodeValue", "some value",
                "textContent", "some value", "wholeText", "some value", "data", "some value");

        Map<String, Object> map2 = ImmutableMap.of("nodeName", "#comment", "nodeType", 8, "nodeValue", "some comment\n",
                "textContent", "some comment\n", "wholeText", "some comment\n", "data", "some comment\n");

        WebElement ignoredElement = mock(WebElement.class);

        childNodesResult.add(ignoredElement);
        childNodesResult.add(map1);
        childNodesResult.add(map2);

        List<TextNodeElement> textNodeElements = SeleniumUtils.findChildTextNodes(driver, element);

        assertEquals(2, textNodeElements.size());
        assertEquals(TextNodeType.TEXT, textNodeElements.get(0).getType());
        assertEquals("some value", textNodeElements.get(0).getText());

        assertEquals(TextNodeType.COMMENT, textNodeElements.get(1).getType());
        assertEquals("some comment", textNodeElements.get(1).getText());
    }

    @Test
    void findChildTextNodesIllegalNodes() {
        //@formatter:off
        when(driver.executeScript("var nodes = arguments[0].childNodes;"
                + "var result = [];"
                + "for (var i = 0; i < nodes.length; i++) {"
                + "  if (nodes[i].nodeName === '#text' || nodes[i].nodeName === '#comment') {"
                + "    result.push({nodeName:nodes[i].nodeName, nodeType:nodes[i].nodeType, "
                + "nodeValue:nodes[i].nodeValue, textContent:nodes[i].textContent, "
                + "wholeText:nodes[i].wholeText, data:nodes[i].data});"
                + "  }"
                + "}"
                + "return result;", element)).thenReturn(childNodesResult);
        //@formatter:on

        Map<String, Object> map1 = ImmutableMap.of("nodeName", "#text333", "nodeType", 3, "nodeValue", "some value",
                "textContent", "some value", "wholeText", "some value", "data", "some value");
        childNodesResult.add(map1);

        assertThrows(UnknownTextNodeTypeException.class, () -> SeleniumUtils.findChildTextNodes(driver, element));
    }

    @Test
    void findChildTextNodesEmptyValue() {
        //@formatter:off
        when(driver.executeScript("var nodes = arguments[0].childNodes;"
                + "var result = [];"
                + "for (var i = 0; i < nodes.length; i++) {"
                + "  if (nodes[i].nodeName === '#text' || nodes[i].nodeName === '#comment') {"
                + "    result.push({nodeName:nodes[i].nodeName, nodeType:nodes[i].nodeType, "
                + "nodeValue:nodes[i].nodeValue, textContent:nodes[i].textContent, "
                + "wholeText:nodes[i].wholeText, data:nodes[i].data});"
                + "  }"
                + "}"
                + "return result;", element)).thenReturn(childNodesResult);
        //@formatter:on

        Map<String, Object> map1 = ImmutableMap.of("nodeName", "#text", "nodeType", 3);
        childNodesResult.add(map1);

        List<TextNodeElement> textNodeElements = SeleniumUtils.findChildTextNodes(driver, element);
        assertEquals("", textNodeElements.get(0).getText());
    }

    @Test
    void enrichQuoteSingle() {
        assertEquals("'ddd\"ddd'", SeleniumUtils.enrichQuote("ddd\"ddd"));
    }

    @Test
    void enrichQuoteDouble() {
        assertEquals("\"ddd'ddd\"", SeleniumUtils.enrichQuote("ddd'ddd"));
    }

    @Test
    void isTrueAttribute() {
        when(element.getDomAttribute("readonly")).thenReturn("true");
        assertTrue(SeleniumUtils.isTrueAttribute(element, "readonly"));
    }

    @Test
    void isTrueAttributeNegative1() {
        when(element.getDomAttribute("readonly")).thenReturn(null);
        assertFalse(SeleniumUtils.isTrueAttribute(element, "readonly"));
    }

    @Test
    void isTrueAttributeNegative2() {
        when(element.getDomAttribute("readonly")).thenReturn("false");
        assertFalse(SeleniumUtils.isTrueAttribute(element, "readonly"));
    }
}
