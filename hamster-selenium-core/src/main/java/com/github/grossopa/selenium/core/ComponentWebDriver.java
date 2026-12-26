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

import com.github.grossopa.selenium.core.component.WebComponent;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.Interactive;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.function.Function;

/**
 * An encapsulated {@link WebDriver} instance that supports to get the web element as {@link WebComponent}.
 *
 * <p>This interface extends Selenium's standard {@link WebDriver} to provide component-oriented
 * web automation capabilities. Instead of working directly with {@link WebElement} instances,
 * it allows finding and interacting with {@link WebComponent} objects that provide higher-level
 * abstractions for common UI components.</p>
 *
 * <p>Key benefits of using ComponentWebDriver:
 * <ul>
 *   <li><strong>Component-based approach:</strong> Work with high-level components instead of low-level elements</li>
 *   <li><strong>Type safety:</strong> Find components as specific subtypes using {@link #findComponentAs(By, Function)}</li>
 *   <li><strong>Enhanced utilities:</strong> Built-in support for common operations like scrolling and waiting</li>
 *   <li><strong>Seamless integration:</strong> Full compatibility with standard WebDriver operations</li>
 * </ul>
 *
 * <p>Example usage:
 * <pre>{@code
 * ComponentWebDriver driver = new DefaultComponentWebDriver(webDriver);
 * // Find a component and interact with it
 * WebComponent component = driver.findComponent(By.id("my-component"));
 * component.click();
 *
 * // Find a component as a specific type
 * HtmlButton button = driver.findComponentAs(By.tagName("button"), HtmlComponents.html()::toButton);
 * button.click();
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.0
 * @see WebComponent
 * @see AbstractComponentWebDriver
 */
public interface ComponentWebDriver
        extends WrapsDriver, WebDriver, JavascriptExecutor, HasCapabilities, Interactive,
        TakesScreenshot {

    /**
     * Finds all elements within the current page using the given mechanism and encapsulate the {@link WebElement} list
     * into {@link WebComponent}.
     * <p>
     * This method is affected by the 'implicit wait' times in force at the time of execution. When implicitly waiting,
     * this method will return as soon as there are more than 0 items in the found collection, or will return an empty
     * list if the timeout is reached.
     * </p>
     *
     * @param by The locating mechanism to use
     * @return A list of all {@link WebComponent}s, or an empty list if nothing matches
     * @see org.openqa.selenium.By
     * @see org.openqa.selenium.WebDriver.Timeouts
     */
    List<WebComponent> findComponents(By by);

    /**
     * Find the first {@link WebElement} using the given method and encapsulate it into {@link T} which is sub type of
     * WebComponent.
     * <p>
     * This method is affected by the 'implicit wait' times in force at the time of execution. The findElement(..)
     * invocation will return a matching row, or try again repeatedly until the configured timeout is reached.
     * </p>
     * <p>
     * findElement should not be used to look for non-present elements, use {@link #findComponents(By)} and assert zero
     * length response instead.
     * </p>
     *
     * @param by The locating mechanism
     * @param mappingFunction the mapping function to convert {@link WebComponent} to {@link T}.
     * @param <T> the target type
     * @return The first matching element on the current page
     * @throws NoSuchElementException If no matching elements are found
     * @see org.openqa.selenium.By
     * @see org.openqa.selenium.WebDriver.Timeouts
     */
    <T> T findComponentAs(By by, Function<WebComponent, T> mappingFunction);

    /**
     * Finds all elements within the current page using the given mechanism and encapsulate the {@link WebElement} list
     * into {@link T} which is sub type of WebComponent.
     * <p>
     * This method is affected by the 'implicit wait' times in force at the time of execution. When implicitly waiting,
     * this method will return as soon as there are more than 0 items in the found collection, or will return an empty
     * list if the timeout is reached.
     * </p>
     *
     * @param by The locating mechanism to use
     * @param mappingFunction the mapping function to convert {@link WebComponent} to {@link T}.
     * @param <T> the target type
     * @return A list of all {@link WebComponent}s, or an empty list if nothing matches
     * @see org.openqa.selenium.By
     * @see org.openqa.selenium.WebDriver.Timeouts
     */
    <T> List<T> findComponentsAs(By by, Function<WebComponent, T> mappingFunction);

    /**
     * Find the first {@link WebElement} using the given method and encapsulate it into {@link WebComponent}.
     * <p>
     * This method is affected by the 'implicit wait' times in force at the time of execution. The findElement(..)
     * invocation will return a matching row, or try again repeatedly until the configured timeout is reached.
     * </p>
     * <p>
     * findElement should not be used to look for non-present elements, use {@link #findComponents(By)} and assert zero
     * length response instead.
     * </p>
     *
     * @param by The locating mechanism
     * @return The first matching element on the current page
     * @throws NoSuchElementException If no matching elements are found
     * @see org.openqa.selenium.By
     * @see org.openqa.selenium.WebDriver.Timeouts
     */
    WebComponent findComponent(By by);

    /**
     * deprecated, in favor of {@link #findComponents(By)}
     *
     * @param by The locating mechanism to use
     * @return A list of all {@link WebElement}s, or an empty list if nothing matches
     * @deprecated in favor of {@link #findComponents(By)}
     */
    @Deprecated(since = "1.0")
    List<WebElement> findElements(By by);

    /**
     * deprecated, in favor of {@link #findComponent(By)}
     *
     * @param by The locating mechanism to use
     * @return A list of all {@link WebElement}s, or an empty list if nothing matches
     * @deprecated in favor of {@link #findComponent(By)}
     */
    @Deprecated(since = "1.0")
    WebElement findElement(By by);

    /**
     * Maps a given {@link WebElement} to {@link WebComponent}.
     *
     * @param element the element instance to map
     * @return the mapped {@link WebComponent} instance
     */
    WebComponent mapElement(WebElement element);

    /**
     * A shortcut for {@code new Actions(driver);}
     *
     * @return the created Actions instance
     */
    Actions createActions();

    /**
     * A shortcut to create new instance of {@link WebDriverWait} with milliseconds.
     *
     * @param timeOutInMilliseconds the timeout in milliseconds
     * @return the created {@link WebDriverWait} instance.
     */
    WebDriverWait createWait(long timeOutInMilliseconds);

    /**
     * Move mouse to the element. shortcut of {@code createActions().moveToElement(element).perform()}
     *
     * @param element the element to move to.
     */
    void moveTo(WebElement element);

    /**
     * A neat solution for scrolling to an element
     *
     * @param element the element to scroll to
     */
    void scrollTo(WebElement element);

    /**
     * Sleeps current thread in millisecond
     *
     * @param millis the time to sleep in millisecond, if negative or 0 then doing nothing
     */
    void threadSleep(long millis);


}
