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
package com.github.grossopa.selenium.core.intercepting;

import com.github.grossopa.utils.intercepting.InterceptingHandler;
import com.github.grossopa.selenium.core.util.SimpleEqualsTester;
import com.openpojo.reflection.PojoClass;
import com.openpojo.reflection.impl.PojoClassFactory;
import com.openpojo.validation.Validator;
import com.openpojo.validation.ValidatorBuilder;
import com.openpojo.validation.rule.impl.GetterMustExistRule;
import com.openpojo.validation.test.impl.GetterTester;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Coordinates;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.List;

import static com.github.grossopa.selenium.core.intercepting.InterceptingMethods.*;
import static com.github.grossopa.selenium.core.intercepting.InterceptingTestHelper.afterEachVerify;
import static com.google.common.collect.Lists.newArrayList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link InterceptingWebElement}
 *
 * @author Jack Yin
 * @since 1.4
 */
class InterceptingWebElementTest {

    InterceptingWebElement testSubject;
    RemoteWebElement element = mock(RemoteWebElement.class);
    InterceptingHandler handler = mock(InterceptingHandler.class);

    @BeforeEach
    void setUp() {
        when(handler.execute(any(), any())).thenCallRealMethod();
        testSubject = new InterceptingWebElement(element, handler);
    }

    @Test
    void click() {
        testSubject.click();
        verify(element, times(1)).click();
        afterEachVerify(handler, element, ELEMENT_CLICK, null);
    }

    @Test
    void submit() {
        testSubject.submit();
        verify(element, times(1)).submit();
        afterEachVerify(handler, element, ELEMENT_SUBMIT, null);
    }

    @Test
    void sendKeys() {
        testSubject.sendKeys("some-key");
        verify(element, times(1)).sendKeys("some-key");
        String[] params = {"some-key"};
        afterEachVerify(handler, element, ELEMENT_SEND_KEYS, null, (Object) params);
    }

    @Test
    void clear() {
        testSubject.clear();
        verify(element, times(1)).clear();
        afterEachVerify(handler, element, ELEMENT_CLEAR, null);
    }

    @Test
    void getTagName() {
        when(element.getTagName()).thenReturn("DIV");
        String result = testSubject.getTagName();
        assertEquals("DIV", result);
        verify(element, times(1)).getTagName();
        afterEachVerify(handler, element, ELEMENT_GET_TAG_NAME, "DIV");
    }

    @Test
    void getDomAttribute() {
        when(element.getDomAttribute("some-attr")).thenReturn("some-value");
        String result = testSubject.getDomAttribute("some-attr");
        assertEquals("some-value", result);
        verify(element, times(1)).getDomAttribute("some-attr");
        afterEachVerify(handler, element, ELEMENT_GET_DOM_ATTRIBUTE, "some-value", "some-attr");
    }

    @Test
    void getDomProperty() {
        when(element.getDomProperty("some-attr")).thenReturn("some-value");
        String result = testSubject.getDomProperty("some-attr");
        assertEquals("some-value", result);
        verify(element, times(1)).getDomProperty("some-attr");
        afterEachVerify(handler, element, ELEMENT_GET_DOM_PROPERTY, "some-value", "some-attr");
    }

    @Test
    void getAttribute() {
        when(element.getAttribute("some-attr")).thenReturn("some-value");
        String result = testSubject.getAttribute("some-attr");
        assertEquals("some-value", result);
        verify(element, times(1)).getAttribute("some-attr");
        afterEachVerify(handler, element, ELEMENT_GET_ATTRIBUTE, "some-value", "some-attr");
    }

    @Test
    void isSelected() {
        when(element.isSelected()).thenReturn(true);
        boolean result = testSubject.isSelected();
        assertTrue(result);
        verify(element, times(1)).isSelected();
        afterEachVerify(handler, element, ELEMENT_IS_SELECTED, true);
    }

    @Test
    void isEnabled() {
        when(element.isEnabled()).thenReturn(true);
        boolean result = testSubject.isEnabled();
        assertTrue(result);
        verify(element, times(1)).isEnabled();
        afterEachVerify(handler, element, ELEMENT_IS_ENABLED, true);
    }

    @Test
    void getText() {
        when(element.getText()).thenReturn("DIV");
        String result = testSubject.getText();
        assertEquals("DIV", result);
        verify(element, times(1)).getText();
        afterEachVerify(handler, element, ELEMENT_GET_TEXT, "DIV");
    }

    @Test
    void findElements() {
        List<WebElement> resultElements = newArrayList(mock(WebElement.class), mock(WebElement.class));
        when(element.findElements(By.id("333"))).thenReturn(resultElements);
        List<WebElement> result = testSubject.findElements(By.id("333"));
        assertArrayEquals(resultElements.toArray(),
                result.stream().map(el -> ((InterceptingWebElement) el).getWrappedElement()).toArray());
        afterEachVerify(handler, element, ELEMENT_FIND_ELEMENTS, result, By.id("333"));
    }

    @Test
    void findElement() {
        WebElement resultElement = mock(WebElement.class);
        when(element.findElement(By.id("333"))).thenReturn(resultElement);
        WebElement result = testSubject.findElement(By.id("333"));
        assertEquals(resultElement, ((InterceptingWebElement) result).getWrappedElement());
        afterEachVerify(handler, element, ELEMENT_FIND_ELEMENT, result, By.id("333"));
    }

    @Test
    void isDisplayed() {
        when(element.isDisplayed()).thenReturn(true);
        boolean result = testSubject.isDisplayed();
        assertTrue(result);
        verify(element, times(1)).isDisplayed();
        afterEachVerify(handler, element, ELEMENT_IS_DISPLAYED, true);
    }

    @Test
    void getLocation() {
        Point p = new Point(1, 2);
        when(element.getLocation()).thenReturn(p);
        Point result = testSubject.getLocation();
        assertEquals(p, result);
        verify(element, times(1)).getLocation();
        afterEachVerify(handler, element, ELEMENT_GET_LOCATION, p);
    }

    @Test
    void getSize() {
        Dimension d = new Dimension(1, 2);
        when(element.getSize()).thenReturn(d);
        Dimension result = testSubject.getSize();
        assertEquals(d, result);
        verify(element, times(1)).getSize();
        afterEachVerify(handler, element, ELEMENT_GET_SIZE, d);
    }

    @Test
    void getRect() {
        Rectangle d = new Rectangle(1, 2, 3, 4);
        when(element.getRect()).thenReturn(d);
        Rectangle result = testSubject.getRect();
        assertEquals(d, result);
        verify(element, times(1)).getRect();
        afterEachVerify(handler, element, ELEMENT_GET_RECT, d);
    }

    @Test
    void getCssValue() {
        when(element.getCssValue("ddd")).thenReturn("DIV");
        String result = testSubject.getCssValue("ddd");
        assertEquals("DIV", result);
        verify(element, times(1)).getCssValue("ddd");
        afterEachVerify(handler, element, ELEMENT_GET_CSS_VALUE, "DIV", "ddd");
    }

    @Test
    void getScreenshotAs() {
        byte[] bs = {'a'};
        when(element.getScreenshotAs(OutputType.BYTES)).thenReturn(bs);
        byte[] result = testSubject.getScreenshotAs(OutputType.BYTES);
        assertEquals(bs, result);
        verify(element, times(1)).getScreenshotAs(OutputType.BYTES);
        afterEachVerify(handler, element, ELEMENT_GET_SCREENSHOT_AS, bs, OutputType.BYTES);
    }

    @Test
    void getAriaRole() {
        when(element.getAriaRole()).thenReturn("presentation");
        String result = testSubject.getAriaRole();
        assertEquals("presentation", result);
        verify(element, times(1)).getAriaRole();
        afterEachVerify(handler, element, ELEMENT_GET_ARIA_ROLE, "presentation");
    }

    @Test
    void getAccessibleName() {
        when(element.getAccessibleName()).thenReturn("input");
        String result = testSubject.getAccessibleName();
        assertEquals("input", result);
        verify(element, times(1)).getAccessibleName();
        afterEachVerify(handler, element, ELEMENT_GET_ACCESSIBLE_NAME, "input");
    }

    @Test
    void getShadowRoot() {
        SearchContext searchContext = mock(SearchContext.class);

        when(element.getShadowRoot()).thenReturn(searchContext);
        SearchContext result = testSubject.getShadowRoot();
        assertEquals(searchContext, result);
        verify(element, times(1)).getShadowRoot();
        afterEachVerify(handler, element, ELEMENT_GET_SHADOW_ROOT, searchContext);
    }

    @Test
    void getCoordinates() {
        Coordinates coordinates = mock(Coordinates.class);

        when(element.getCoordinates()).thenReturn(coordinates);
        Coordinates result = testSubject.getCoordinates();
        assertEquals(coordinates, result);
        verify(element, times(1)).getCoordinates();
        afterEachVerify(handler, element, ELEMENT_GET_COORDINATES, coordinates);
    }

    @Test
    void testGetter() {
        PojoClass pojoClass = PojoClassFactory.getPojoClass(InterceptingWebElement.class);
        Validator validator = ValidatorBuilder.create().with(new GetterMustExistRule()).with(new GetterTester())
                .build();
        validator.validate(pojoClass);
    }

    @Test
    void testEqualsAndHashCode() {
        WebElement element1 = mock(WebElement.class);
        WebElement element2 = mock(WebElement.class);
        InterceptingHandler handler1 = mock(InterceptingHandler.class);
        InterceptingHandler handler2 = mock(InterceptingHandler.class);

        SimpleEqualsTester tester = new SimpleEqualsTester();
        tester.addEqualityGroup(new InterceptingWebElement(element1, handler1),
                new InterceptingWebElement(element1, handler1));
        tester.addEqualityGroup(new InterceptingWebElement(element2, handler1),
                new InterceptingWebElement(element2, handler1));
        tester.addEqualityGroup(new InterceptingWebElement(element1, handler2),
                new InterceptingWebElement(element1, handler2));
        tester.addEqualityGroup(new InterceptingWebElement(element2, handler2),
                new InterceptingWebElement(element2, handler2));
        tester.testEquals();
    }

    @Test
    void testToString() {
        WebElement ele = mock(WebElement.class);
        InterceptingHandler h = mock(InterceptingHandler.class);
        when(ele.toString()).thenReturn("WebElement[aaabbb]");
        when(h.toString()).thenReturn("InterceptingHandler[cccddd]");
        assertEquals("InterceptingWebElement{element=WebElement[aaabbb], handler=InterceptingHandler[cccddd]}",
                new InterceptingWebElement(ele, h).toString());
    }


}
