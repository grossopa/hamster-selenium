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
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Locatable;

import java.util.List;
import java.util.function.Function;

/**
 * Wrapper of an found {@link WebElement} to provide factory methods that to be able to convert itself to a
 * WebComponent.
 *
 * <p>This interface represents a higher-level abstraction over Selenium's {@link WebElement},
 * providing enhanced functionality for component-based web automation. WebComponent instances
 * encapsulate standard WebElements while adding capabilities for component discovery, type conversion,
 * and specialized interactions.</p>
 *
 * <p>Key features of WebComponent:
 * <ul>
 *   <li><strong>Component Discovery:</strong> Find nested components using {@link #findComponent(By)} and {@link #findComponents(By)}</li>
 *   <li><strong>Type Conversion:</strong> Convert to specific component types using {@link #to(WebComponentFactory)} or {@link #as(Components)}</li>
 *   <li><strong>Enhanced Queries:</strong> Check attributes and styles with {@link #attributeContains(String, String)} and {@link #styleContains(String, String)}</li>
 *   <li><strong>Context Awareness:</strong> All element finding operations are scoped to this component's context</li>
 * </ul>
 *
 * <p>Example usage:
 * <pre>{@code
 * // Find a component
 * WebComponent component = driver.findComponent(By.className("my-component"));
 *
 * // Find nested components
 * List<WebComponent> children = component.findComponents(By.tagName("li"));
 *
 * // Convert to specific component type
 * HtmlTable table = component.to(HtmlComponents.html()::toTable);
 *
 * // Check component properties
 * if (component.attributeContains("class", "active")) {
 *     // perform actions
 * }
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.0
 * @see ComponentWebDriver
 * @see AbstractComponents
 */
public interface WebComponent extends WrapsElement, WebElement, TakesScreenshot, Locatable, WrapsDriver {

    /**
     * Gets the web driver
     *
     * @return the web driver
     */
    ComponentWebDriver driver();

    /**
     * Find all elements within the current context using the given mechanism and encapsulate the {@link WebElement}
     * list into {@link WebComponent}.
     * <p>
     * When using xpath be aware that webdriver follows standard conventions: a search prefixed with "//" will search
     * the entire document, not just the children of this current node. Use ".//" to limit your search to the children
     * of this WebElement.
     * </p>
     * <p>
     * This method is affected by the 'implicit wait' times in force at the time of execution. When implicitly waiting,
     * this method will return as soon as there are more than 0 items in the found collection, or will return an empty
     * list if the timeout is reached.
     * </p>
     *
     * @param by The locating mechanism to use
     * @return A list of all {@link WebComponent}s, or an empty list if nothing matches.
     * @see org.openqa.selenium.By
     * @see org.openqa.selenium.WebDriver.Timeouts
     */
    List<WebComponent> findComponents(By by);

    /**
     * Find the first {@link WebComponent} using the given method and encapsulate it into {@link WebComponent}.
     * <p>
     * See the note in {@link #findElements(By)} about finding via XPath. This method is affected by the 'implicit wait'
     * times in force at the time of execution. The findElement(..) invocation will return a matching row, or try again
     * repeatedly until the configured timeout is reached.
     * </p>
     * <p>
     * findElement should not be used to look for non-present elements, use {@link #findComponents(By)} and assert zero
     * length response instead.
     * </p>
     *
     * @param by The locating mechanism
     * @return The first matching element on the current context.
     * @throws NoSuchElementException If no matching elements are found
     * @see org.openqa.selenium.By
     * @see org.openqa.selenium.WebDriver.Timeouts
     */
    WebComponent findComponent(By by);

    /**
     * Find all elements within the current context using the given mechanism and encapsulate the {@link WebElement}
     * list into {@link T}, which is a sub type of {@link WebComponent}.
     * <p>
     * See the note in {@link #findElements(By)} about finding via XPath. This method is affected by the 'implicit wait'
     * times in force at the time of execution. The findElement(..) invocation will return a matching row, or try again
     * repeatedly until the configured timeout is reached.
     * </p>
     * <p>
     * findElement should not be used to look for non-present elements, use {@link #findComponents(By)} and assert zero
     * length response instead.
     * </p>
     *
     * @param by The locating mechanism
     * @param mappingFunction mapping functions to convert component to instance of type {@link T}
     * @param <T> the target component type
     * @return A list of all {@link WebComponent}s, or an empty list if nothing matches.
     */
    <T extends WebComponent> List<T> findComponentsAs(By by, Function<WebComponent, T> mappingFunction);

    /**
     * Find the first {@link WebComponent} using the given method and encapsulate it into {@link T}, which is a sub type
     * of {@link WebComponent}.
     * <p>
     * See the note in {@link #findElements(By)} about finding via XPath. This method is affected by the 'implicit wait'
     * times in force at the time of execution. The findElement(..) invocation will return a matching row, or try again
     * repeatedly until the configured timeout is reached.
     * </p>
     * <p>
     * findElement should not be used to look for non-present elements, use {@link #findComponents(By)} and assert zero
     * length response instead.
     * </p>
     *
     * @param by The locating mechanism
     * @param mappingFunction mapping functions to convert component to instance of type {@link T}
     * @param <T> the target component type
     * @return The first matching element on the current context.
     * @throws NoSuchElementException If no matching elements are found
     * @see org.openqa.selenium.By
     * @see org.openqa.selenium.WebDriver.Timeouts
     */
    <T extends WebComponent> WebComponent findComponentAs(By by, Function<WebComponent, T> mappingFunction);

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
     * As a list of components.
     * <br>
     * For example, {@code HtmlTable table = driver.findComponent(By.id("customers")).as(HtmlComponents.html()).toTable();}
     *
     * @param components the components instance
     * @param <T> the components type
     * @return the created instance of {@link Components} with {@link Components#setContext(WebComponent,
     * ComponentWebDriver)} invoked.
     */
    <T extends Components> T as(T components);

    /**
     * Converts the current web component to particular component constructed by the factory.
     *
     * @param factory the factory instance to build the Component.
     * @param <T> the component type
     * @return the built {@link WebComponent} instance
     */
    <T extends WebComponent> T to(WebComponentFactory<T> factory);

    /**
     * Whether the attribute has the value, it uses space as the splitter.
     *
     * @param attributeName the name of the attribute
     * @param attributeValue the expected containing value of the attribute
     * @return true for contains, false otherwise
     */
    boolean attributeContains(String attributeName, String attributeValue);

    /**
     * WHether the style contains the name and value, e.g. display:block.
     *
     * @param styleName the name of the style
     * @param styleValue the value of the style
     * @return true for contains, false otherwise
     */
    boolean styleContains(String styleName, String styleValue);

    /**
     * Whether the underlying element is currently focused.
     *
     * @return true if the underlying element is currently focused.
     */
    boolean isFocused();

    /**
     * Gets the outerHTML of the current component
     *
     * @return outerHTML attribute
     */
    String outerHTML();

    /**
     * Validates whether current wrapped {@link WebElement} is expected and controllable by current instance.
     *
     * @return whether current wrapped {@link WebElement} is expected and controllable by current instance.
     */
    boolean validate();

    /**
     * Gets the element id
     *
     * @return the element id
     */
    String getId();

    /**
     * Gets the text and comment nodes.
     *
     * @return the text and comment nodes.
     */
    List<TextNodeElement> findTextNodes();
}
