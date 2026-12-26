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
package com.github.grossopa.selenium.core;

import com.github.grossopa.selenium.core.component.DefaultWebComponent;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.core.element.WebElementDecorator;
import com.github.grossopa.utils.GracefulThreadSleep;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

import static com.google.common.collect.Lists.newArrayList;
import static java.util.Collections.emptyList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link DefaultComponentWebDriver}
 *
 * @author Jack Yin
 * @since 1.0
 */
@SuppressWarnings("deprecation")
class DefaultComponentWebDriverTest {

    DefaultComponentWebDriver testSubject;
    ComponentWebDriver driver = mock(ComponentWebDriver.class);

    @BeforeEach
    void setUp() {
        testSubject = new DefaultComponentWebDriver(driver);
    }


    @Test
    void findComponents() {
        WebElement mockElement1 = mock(WebElement.class);
        WebElement mockElement2 = mock(WebElement.class);
        when(driver.findElements(any())).thenReturn(Arrays.asList(mockElement1, mockElement2));
        List<WebComponent> result = testSubject.findComponents(By.id("some"));
        assertEquals(mockElement1, result.get(0).getWrappedElement());
        assertEquals(mockElement2, result.get(1).getWrappedElement());
    }

    @Test
    void findComponent() {
        WebElement mockElement1 = mock(WebElement.class);
        when(driver.findElement(any())).thenReturn(mockElement1);
        WebComponent component = testSubject.findComponent(By.id("some"));
        assertEquals(mockElement1, component.getWrappedElement());
    }

    @Test
    void get() {
        testSubject.get("some-url");
        verify(driver, only()).get("some-url");
    }

    @Test
    void getCurrentUrl() {
        testSubject.getCurrentUrl();
        verify(driver, only()).getCurrentUrl();
    }

    @Test
    void getTitle() {
        testSubject.getTitle();
        verify(driver, only()).getTitle();
    }

    @Test
    void findElements() {
        WebElement mockElement1 = mock(WebElement.class);
        WebElement mockElement2 = mock(WebElement.class);
        when(driver.findElements(any())).thenReturn(Arrays.asList(mockElement1, mockElement2));
        List<WebElement> result = testSubject.findElements(By.id("some"));
        assertEquals(mockElement1, result.get(0));
        assertEquals(mockElement2, result.get(1));
    }

    @Test
    void findElement() {
        WebElement mockElement1 = mock(WebElement.class);
        when(driver.findElement(any())).thenReturn(mockElement1);
        WebElement component = testSubject.findElement(By.id("some"));
        assertEquals(mockElement1, component);
    }

    @Test
    void mapElement() {
        WebElement element = mock(WebElement.class);
        WebComponent component = testSubject.mapElement(element);
        assertEquals(element, component.getWrappedElement());
    }

    @Test
    void getPageSource() {
        testSubject.getPageSource();
        verify(driver, only()).getPageSource();
    }

    @Test
    void close() {
        testSubject.close();
        verify(driver, only()).close();
    }

    @Test
    void quit() {
        testSubject.quit();
        verify(driver, only()).quit();
    }

    @Test
    void getWindowHandles() {
        testSubject.getWindowHandles();
        verify(driver, only()).getWindowHandles();
    }

    @Test
    void getWindowHandle() {
        testSubject.getWindowHandle();
        verify(driver, only()).getWindowHandle();
    }

    @Test
    void switchTo() {
        testSubject.switchTo();
        verify(driver, only()).switchTo();
    }

    @Test
    void navigate() {
        testSubject.navigate();
        verify(driver, only()).navigate();
    }

    @Test
    void manage() {
        testSubject.manage();
        verify(driver, only()).manage();
    }

    @Test
    void getCapabilities() {
        testSubject.getCapabilities();
        verify(driver, only()).getCapabilities();
    }

    @Test
    void executeScript() {
        testSubject.executeScript("abc");
        verify(driver, only()).executeScript("abc");
    }

    @Test
    void executeAsyncScript() {
        testSubject.executeAsyncScript("abc");
        verify(driver, only()).executeAsyncScript("abc");
    }

    @Test
    void getScreenshotAs() {
        testSubject.getScreenshotAs(OutputType.BASE64);
        verify(driver, only()).getScreenshotAs(OutputType.BASE64);
    }

    @Test
    void perform() {
        testSubject.perform(emptyList());
        verify(driver, only()).perform(emptyList());
    }

    @Test
    void resetInputState() {
        testSubject.resetInputState();
        verify(driver, only()).resetInputState();
    }

    @Test
    void getDriver() {
        assertEquals(driver, testSubject.getWrappedDriver());
    }

    @Test
    void getWrappedDriver() {
        assertEquals(driver, testSubject.getWrappedDriver());
    }

    @Test
    void moveTo() {
        RemoteWebElement element = mock(RemoteWebElement.class);
        testSubject.moveTo(element);
        verify(element, never()).getLocation();
    }

    @Test
    void scrollTo() {
        RemoteWebElement element = mock(RemoteWebElement.class);
        testSubject.scrollTo(element);
        verify(driver, only()).executeScript("arguments[0].scrollIntoView();", element);
    }

    @Test
    void createWait() {
        WebDriverWait wait = testSubject.createWait(100L);
        assertNotNull(wait);
    }

    @Test
    @SuppressWarnings("unchecked")
    void findComponentsAs() {
        WebElement component1 = mock(WebElement.class);
        WebElement component2 = mock(WebElement.class);
        WebElement component3 = mock(WebElement.class);
        Function<WebComponent, WebComponent> mappingFunction = mock(Function.class);
        when(driver.findElements(By.id("ddd"))).thenReturn(newArrayList(component1, component2, component3));
        testSubject.findComponentsAs(By.id("ddd"), mappingFunction);
        verify(mappingFunction, times(3)).apply(any());
    }

    @Test
    @SuppressWarnings("unchecked")
    void findComponentAs() {
        WebElement component1 = mock(WebElement.class);
        Function<WebComponent, WebComponent> mappingFunction = mock(Function.class);
        when(driver.findElement(By.id("ddd"))).thenReturn(component1);
        testSubject.findComponentAs(By.id("ddd"), mappingFunction);
        verify(mappingFunction, times(1)).apply(any());
    }

    @Test
    void threadSleep() {
        GracefulThreadSleep mockThreadSleep = mock(GracefulThreadSleep.class);
        testSubject = new DefaultComponentWebDriver(driver, mockThreadSleep);
        testSubject.threadSleep(3565);
        verify(mockThreadSleep, only()).sleep(3565);
    }

    @Test
    void mapElementDecorator() {
        WebElementDecorator decorator = mock(WebElementDecorator.class);
        GracefulThreadSleep mockThreadSleep = mock(GracefulThreadSleep.class);
        WebElement element = mock(WebElement.class);
        testSubject = new DefaultComponentWebDriver(driver, mockThreadSleep, decorator);
        when(decorator.decorate(element, driver)).then(answer -> new DefaultWebComponent(element, driver));
        WebComponent component = testSubject.mapElement(element);
        assertTrue(component instanceof DefaultWebComponent);
        verify(decorator, times(1)).decorate(any(), any());
    }

    @Test
    void mapElementDecoratorWebComponent() {
        WebElementDecorator decorator = mock(WebElementDecorator.class);
        GracefulThreadSleep mockThreadSleep = mock(GracefulThreadSleep.class);
        WebComponent component = mock(WebComponent.class);
        testSubject = new DefaultComponentWebDriver(driver, mockThreadSleep, decorator);
        WebComponent component2 = testSubject.mapElement(component);
        assertSame(component, component2);
    }


}
