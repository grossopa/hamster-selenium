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
import com.github.grossopa.selenium.core.component.util.WebComponentUtils;
import com.github.grossopa.selenium.core.element.NoOpWebElementDecorator;
import com.github.grossopa.selenium.core.element.TextNodeElement;
import com.github.grossopa.selenium.core.element.WebElementDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import jakarta.annotation.Nullable;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

import static com.github.grossopa.selenium.core.util.SeleniumUtils.findChildTextNodes;
import static org.apache.commons.lang3.ObjectUtils.getIfNull;

/**
 * The default implementation of {@link WebComponent}.
 *
 * @author Jack Yin
 * @since 1.0
 */
public class DefaultWebComponent extends AbstractDelegatedWebElement implements WebComponent {

    protected final ComponentWebDriver driver;
    protected final WebElementDecorator decorator;

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver root driver
     */
    public DefaultWebComponent(WebElement element, ComponentWebDriver driver) {
        this(element, driver, null);
    }

    /**
     * Constructs an instance with the delegated element, root driver and
     *
     * @param element the delegated element
     * @param driver root driver
     * @param decorator the decorator for decorating the found sub {@link WebElement} instances
     */
    public DefaultWebComponent(WebElement element, ComponentWebDriver driver, @Nullable WebElementDecorator decorator) {
        super(element);
        this.driver = driver;
        this.decorator = getIfNull(decorator, NoOpWebElementDecorator::new);
    }

    @Override
    public ComponentWebDriver driver() {
        return driver;
    }

    @Override
    public List<WebComponent> findComponents(By by) {
        return element.findElements(by).stream().<WebComponent>map(e -> {
            WebElement decoratedElement = decorator.decorate(e, driver);
            return new DefaultWebComponent(decoratedElement, driver);
        }).toList();
    }

    @Override
    public WebComponent findComponent(By by) {
        WebElement result = element.findElement(by);
        return new DefaultWebComponent(decorator.decorate(result, driver), driver);
    }

    @Override
    public <T extends WebComponent> List<T> findComponentsAs(By by, Function<WebComponent, T> mappingFunction) {
        return findComponents(by).stream().map(mappingFunction).toList();
    }

    @Override
    public <T extends WebComponent> T findComponentAs(By by, Function<WebComponent, T> mappingFunction) {
        return mappingFunction.apply(findComponent(by));
    }

    @Override
    public <T extends WebComponent> T to(WebComponentFactory<T> factory) {
        return factory.apply(element, driver);
    }

    @Override
    public boolean attributeContains(String attributeName, String attributeValue) {
        return WebComponentUtils.attributeContains(element, attributeName, attributeValue);
    }

    @Override
    public boolean styleContains(String styleName, String styleValue) {
        return WebComponentUtils.styleContains(element, styleName, styleValue);
    }

    @Override
    public boolean isFocused() {
        return element.equals(driver.switchTo().activeElement());
    }

    @Override
    public String outerHTML() {
        return element.getDomProperty("outerHTML");
    }

    @Override
    public boolean validate() {
        // always return true as this simply wraps the inner element
        return true;
    }

    @Override
    public String getId() {
        return ((RemoteWebElement) element).getId();
    }

    /**
     * Gets the text and comment nodes.
     *
     * @return the text and comment nodes.
     */
    @Override
    public List<TextNodeElement> findTextNodes() {
        return findChildTextNodes(driver, element, true);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DefaultWebComponent that)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        return driver.equals(that.driver);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), driver);
    }

    @Override
    public <T extends Components> T as(T components) {
        components.setContext(this, driver);
        return components;
    }

    @Override
    public String toString() {
        return "DefaultWebComponent{element=" + element + '}';
    }
}
