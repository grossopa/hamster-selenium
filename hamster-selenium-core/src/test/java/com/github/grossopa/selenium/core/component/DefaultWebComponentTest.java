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
package com.github.grossopa.selenium.core.component;

import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.factory.WebComponentFactory;
import com.github.grossopa.selenium.core.element.TextNodeElement;
import com.github.grossopa.selenium.core.element.TextNodeType;
import com.github.grossopa.selenium.core.element.WebElementDecorator;
import com.github.grossopa.selenium.core.util.SimpleEqualsTester;
import com.google.common.collect.ImmutableMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import static com.google.common.collect.Lists.newArrayList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link DefaultWebComponent}
 *
 * @author Jack Yin
 * @since 1.0
 */
class DefaultWebComponentTest {

    DefaultWebComponent testSubject;
    RemoteWebElement element = mock(RemoteWebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);

    @BeforeEach
    void setUp() {
        testSubject = new DefaultWebComponent(element, driver);
    }

    @Test
    void getWrappedElement() {
        assertEquals(element, testSubject.getWrappedElement());
    }

    @Test
    void findComponents() {
        WebElement result1 = mock(WebElement.class);
        WebElement result2 = mock(WebElement.class);
        when(element.findElements(any())).thenReturn(Arrays.asList(result1, result2));
        List<WebComponent> result = testSubject.findComponents(By.id("some-id"));
        assertEquals(result1, result.get(0).getWrappedElement());
        assertEquals(result2, result.get(1).getWrappedElement());
    }

    @Test
    void findComponent() {
        WebElement result1 = mock(WebElement.class);
        when(element.findElement(any())).thenReturn(result1);
        WebComponent result = testSubject.findComponent(By.id("sss"));
        assertEquals(result1, result.getWrappedElement());
    }

    @Test
    @SuppressWarnings("all")
    void to() {
        WebComponentFactory<WebComponent> factory = mock(WebComponentFactory.class);
        testSubject.to(factory);
        verify(factory, only()).apply(element, driver);
    }

    @Test
    void attributeContains() {
        when(element.getDomAttribute("aaa")).thenReturn("aaa bbb ccc");
        assertTrue(testSubject.attributeContains("aaa", "bbb"));
        verify(element, only()).getDomAttribute("aaa");
    }

    @Test
    void as() {
        Components components = mock(Components.class);
        assertEquals(components, testSubject.as(components));
        verify(components, only()).setContext(testSubject, driver);
    }

    @Test
    @SuppressWarnings("unchecked")
    void findComponentsAs() {
        WebElement component1 = mock(WebElement.class);
        WebElement component2 = mock(WebElement.class);
        WebElement component3 = mock(WebElement.class);
        Function<WebComponent, WebComponent> mappingFunction = mock(Function.class);
        when(element.findElements(By.id("ddd"))).thenReturn(newArrayList(component1, component2, component3));
        testSubject.findComponentsAs(By.id("ddd"), mappingFunction);
        verify(mappingFunction, times(3)).apply(any());
    }

    @Test
    @SuppressWarnings("unchecked")
    void findComponentAs() {
        WebElement component1 = mock(WebElement.class);
        Function<WebComponent, WebComponent> mappingFunction = mock(Function.class);
        when(element.findElement(By.id("ddd"))).thenReturn(component1);
        testSubject.findComponentAs(By.id("ddd"), mappingFunction);
        verify(mappingFunction, times(1)).apply(any());
    }

    @Test
    void isFocusedTrue() {
        WebDriver.TargetLocator targetLocator = mock(WebDriver.TargetLocator.class);
        when(driver.switchTo()).thenReturn(targetLocator);
        when(targetLocator.activeElement()).thenReturn(element);

        assertTrue(testSubject.isFocused());
    }

    @Test
    void isFocusedFalse() {
        WebDriver.TargetLocator targetLocator = mock(WebDriver.TargetLocator.class);
        when(driver.switchTo()).thenReturn(targetLocator);
        when(targetLocator.activeElement()).thenReturn(null);

        assertFalse(testSubject.isFocused());
    }

    @Test
    void outerHTML() {
        when(element.getDomProperty("outerHTML")).thenReturn("some-outer-html");
        assertEquals("some-outer-html", testSubject.outerHTML());
    }

    @Test
    void driver() {
        assertEquals(driver, testSubject.driver());
    }

    @Test
    void validate() {
        assertTrue(testSubject.validate());
    }

    @Test
    void testEquals() {
        WebElement element1 = mock(WebElement.class);
        WebElement element2 = mock(WebElement.class);
        ComponentWebDriver driver1 = mock(ComponentWebDriver.class);
        ComponentWebDriver driver2 = mock(ComponentWebDriver.class);
        WebElementDecorator decorator = mock(WebElementDecorator.class);

        SimpleEqualsTester tester = new SimpleEqualsTester();
        tester.addEqualityGroup(new DefaultWebComponent(element1, driver1, decorator),
                new DefaultWebComponent(element1, driver1, decorator));
        tester.addEqualityGroup(new DefaultWebComponent(element1, driver2, decorator));
        tester.addEqualityGroup(new DefaultWebComponent(element2, driver1, decorator));
        tester.addEqualityGroup(new DefaultWebComponent(element2, driver2, decorator));

        tester.testEquals();
    }

    @Test
    void testToString() {
        when(element.toString()).thenReturn("element-string");
        assertEquals("DefaultWebComponent{element=element-string}", testSubject.toString());
    }

    @Test
    void styleContains() {
        when(element.getDomAttribute("style")).thenReturn("display:block; background-color : black");
        assertTrue(testSubject.styleContains("background-color", "black"));
        assertFalse(testSubject.styleContains("background-color", "white"));
    }

    @Test
    void getId() {
        when(element.getId()).thenReturn("abc");
        assertEquals("abc", testSubject.getId());
    }

    @Test
    void findTextNodes() {
        List<Object> childNodesResult = newArrayList();

        //@formatter:off
        when(driver.executeScript(""
                + "var nodes = arguments[0].childNodes;"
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

        List<TextNodeElement> textNodeElements = testSubject.findTextNodes();

        assertEquals(2, textNodeElements.size());
        assertEquals(TextNodeType.TEXT, textNodeElements.get(0).getType());
        assertEquals("some value", textNodeElements.get(0).getText());

        assertEquals(TextNodeType.COMMENT, textNodeElements.get(1).getType());
        assertEquals("some comment", textNodeElements.get(1).getText());
    }
}
