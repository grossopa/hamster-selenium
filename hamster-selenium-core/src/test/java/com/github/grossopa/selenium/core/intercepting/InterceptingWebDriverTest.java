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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import static com.github.grossopa.selenium.core.intercepting.InterceptingMethods.*;
import static com.github.grossopa.selenium.core.intercepting.InterceptingTestHelper.afterEachVerify;
import static com.google.common.collect.Sets.newHashSet;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link InterceptingWebDriver}
 *
 * @author Jack Yin
 * @since 1.4
 */
class InterceptingWebDriverTest {

    InterceptingWebDriver testSubject;
    RemoteWebDriver driver = mock(RemoteWebDriver.class);
    InterceptingHandler handler = mock(InterceptingHandler.class);

    WebElement element = mock(WebElement.class);
    List<WebElement> elements = Collections.singletonList(element);

    @BeforeEach
    void setUp() {
        when(handler.execute(any(), any())).thenCallRealMethod();
        testSubject = new InterceptingWebDriver(driver, handler);
    }

    @Test
    void get() {
        testSubject.get("http://www.google.com");
        verify(driver, times(1)).get("http://www.google.com");
        afterEachVerify(handler, driver, DRIVER_GET, null, "http://www.google.com");
    }

    @Test
    void getCurrentUrl() {
        when(driver.getCurrentUrl()).thenReturn("http://www.google.com");
        String result = testSubject.getCurrentUrl();
        assertEquals("http://www.google.com", result);
        verify(driver, times(1)).getCurrentUrl();
        afterEachVerify(handler, driver, DRIVER_GET_CURRENT_URL, "http://www.google.com");
    }

    @Test
    void getTitle() {
        when(driver.getTitle()).thenReturn("http://www.google.com");
        String result = testSubject.getTitle();
        assertEquals("http://www.google.com", result);
        verify(driver, times(1)).getTitle();
        afterEachVerify(handler, driver, DRIVER_GET_TITLE, "http://www.google.com");
    }

    @Test
    void findElements() {
        when(driver.findElements(By.id("aa"))).thenReturn(elements);
        List<WebElement> result = testSubject.findElements(By.id("aa"));
        assertEquals(1, result.size());
        verify(driver, times(1)).findElements(By.id("aa"));
        afterEachVerify(handler, driver, DRIVER_FIND_ELEMENTS,
                elements.stream().map(el -> new InterceptingWebElement(el, handler)).toList(),
                By.id("aa"));
    }

    @Test
    void findElement() {
        when(driver.findElement(By.id("aa"))).thenReturn(element);
        WebElement result = testSubject.findElement(By.id("aa"));
        assertEquals(new InterceptingWebElement(element, handler), result);
        verify(driver, times(1)).findElement(By.id("aa"));
        afterEachVerify(handler, driver, DRIVER_FIND_ELEMENT, new InterceptingWebElement(element, handler),
                By.id("aa"));
    }

    @Test
    void getPageSource() {
        when(driver.getPageSource()).thenReturn("http://www.google.com");
        String result = testSubject.getPageSource();
        assertEquals("http://www.google.com", result);
        verify(driver, times(1)).getPageSource();
        afterEachVerify(handler, driver, DRIVER_GET_PAGE_SOURCE, "http://www.google.com");
    }

    @Test
    void close() {
        testSubject.close();
        verify(driver, times(1)).close();
        afterEachVerify(handler, driver, DRIVER_CLOSE, null);
    }

    @Test
    void quit() {
        testSubject.quit();
        verify(driver, times(1)).quit();
        afterEachVerify(handler, driver, DRIVER_QUIT, null);
    }

    @Test
    void getWindowHandles() {
        when(driver.getWindowHandles()).thenReturn(newHashSet("http://www.google.com"));
        Set<String> result = testSubject.getWindowHandles();
        assertEquals(newHashSet("http://www.google.com"), result);
        verify(driver, times(1)).getWindowHandles();
        afterEachVerify(handler, driver, DRIVER_GET_WINDOW_HANDLES, newHashSet("http://www.google.com"));
    }

    @Test
    void getWindowHandle() {
        when(driver.getWindowHandle()).thenReturn("http://www.google.com");
        String result = testSubject.getWindowHandle();
        assertEquals("http://www.google.com", result);
        verify(driver, times(1)).getWindowHandle();
        afterEachVerify(handler, driver, DRIVER_GET_WINDOW_HANDLE, "http://www.google.com");
    }

    @Test
    void switchTo() {
        var mock = mock(WebDriver.TargetLocator.class);
        when(driver.switchTo()).thenReturn(mock);
        assertInstanceOf(InterceptingTargetLocator.class, testSubject.switchTo());
    }

    @Test
    void navigate() {
        var mockResult = mock(WebDriver.Navigation.class);
        when(driver.navigate()).thenReturn(mockResult);
        assertInstanceOf(InterceptingNavigation.class, testSubject.navigate());
    }

    @Test
    void manage() {
        var options = mock(WebDriver.Options.class);
        when(driver.manage()).thenReturn(options);
        assertEquals(options, testSubject.manage());
    }

    @Test
    void getCapabilities() {
        Capabilities capabilities = mock(Capabilities.class);
        when(driver.getCapabilities()).thenReturn(capabilities);
        assertEquals(capabilities, testSubject.getCapabilities());
    }

    @Test
    void executeScript() {
        when(driver.executeScript("script", "a", "r")).thenReturn("http://www.google.com");
        Object result = testSubject.executeScript("script", "a", "r");
        assertEquals("http://www.google.com", result);
        verify(driver, times(1)).executeScript("script", "a", "r");
        afterEachVerify(handler, driver, DRIVER_EXECUTE_SCRIPT, "http://www.google.com", "script",
                new Object[]{"a", "r"});
    }

    @Test
    void executeAsyncScript() {
        when(driver.executeAsyncScript("script", "a", "r")).thenReturn("http://www.google.com");
        Object result = testSubject.executeAsyncScript("script", "a", "r");
        assertEquals("http://www.google.com", result);
        verify(driver, times(1)).executeAsyncScript("script", "a", "r");
        afterEachVerify(handler, driver, DRIVER_EXECUTE_ASYNC_SCRIPT, "http://www.google.com", "script",
                new Object[]{"a", "r"});
    }

    @Test
    void getScreenshotAs() {
        byte[] bs = {'a'};
        when(driver.getScreenshotAs(OutputType.BYTES)).thenReturn(bs);
        byte[] result = testSubject.getScreenshotAs(OutputType.BYTES);
        assertEquals(bs, result);
        verify(driver, times(1)).getScreenshotAs(OutputType.BYTES);
        afterEachVerify(handler, driver, DRIVER_GET_SCREENSHOT_AS, bs, OutputType.BYTES);
    }

    @Test
    void perform() {
        var seq = mock(Sequence.class);
        testSubject.perform(List.of(seq));
        verify(driver, times(1)).perform(any());
    }

    @Test
    void resetInputState() {
        testSubject.resetInputState();
        verify(driver, times(1)).resetInputState();
    }
}
