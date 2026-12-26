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

import com.github.grossopa.selenium.core.component.AbstractDelegatedWebElement;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.utils.intercepting.InterceptingHandler;
import com.github.grossopa.utils.intercepting.MethodInfo;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Coordinates;

import java.util.List;
import java.util.Objects;

import static com.github.grossopa.selenium.core.intercepting.InterceptingMethods.*;
import static java.util.Objects.requireNonNull;

/**
 * Intercepting the actions with customized handlers.
 *
 * @author Jack Yin
 * @since 1.4
 */
public class InterceptingWebElement extends AbstractDelegatedWebElement {

    private final InterceptingHandler handler;

    /**
     * Constructs an instance with target delegated {@link WebElement} instance.
     *
     * @param element the element to delegate. it will find the ultimate {@link WebElement} element if given object is
     * actually a {@link WebComponent}. Note it will not try to find the wrapped element if the given element is a
     * {@link WrapsElement}.
     * @param handler the handler for before, after and on exception actions.
     */
    public InterceptingWebElement(WebElement element, InterceptingHandler handler) {
        super(element);
        requireNonNull(handler);
        this.handler = handler;
    }

    @Override
    public void click() {
        handler.execute(() -> {
            super.click();
            return null;
        }, MethodInfo.create(element, ELEMENT_CLICK));
    }

    @Override
    public void submit() {
        handler.execute(() -> {
            super.submit();
            return null;
        }, MethodInfo.create(element, ELEMENT_SUBMIT));
    }

    @Override
    public void sendKeys(CharSequence... keysToSend) {
        handler.execute(() -> {
            super.sendKeys(keysToSend);
            return null;
        }, MethodInfo.create(element, ELEMENT_SEND_KEYS, (Object) keysToSend));
    }

    @Override
    public void clear() {
        handler.execute(() -> {
            super.clear();
            return null;
        }, MethodInfo.create(element, ELEMENT_CLEAR));
    }

    @Override
    public String getTagName() {
        return handler.execute(super::getTagName, MethodInfo.create(element, ELEMENT_GET_TAG_NAME));
    }

    @Override
    public String getAttribute(String name) {
        return handler.execute(() -> super.getAttribute(name), MethodInfo.create(element, ELEMENT_GET_ATTRIBUTE, name));
    }

    @Override
    public String getDomAttribute(String name) {
        return handler.execute(() -> super.getDomAttribute(name),
                MethodInfo.create(element, ELEMENT_GET_DOM_ATTRIBUTE, name));
    }

    @Override
    public boolean isSelected() {
        return handler.execute(super::isSelected, MethodInfo.create(element, ELEMENT_IS_SELECTED));
    }

    @Override
    public boolean isEnabled() {
        return handler.execute(super::isEnabled, MethodInfo.create(element, ELEMENT_IS_ENABLED));
    }

    @Override
    public String getText() {
        return handler.execute(super::getText, MethodInfo.create(element, ELEMENT_GET_TEXT));
    }

    @Override
    public List<WebElement> findElements(By by) {
        return handler.execute(() -> super.findElements(by).stream().<WebElement>map(el -> new InterceptingWebElement(el, handler))
                .toList(), MethodInfo.create(element, ELEMENT_FIND_ELEMENTS, by));
    }

    @Override
    public WebElement findElement(By by) {
        return handler.execute(() -> new InterceptingWebElement(super.findElement(by), handler),
                MethodInfo.create(element, ELEMENT_FIND_ELEMENT, by));
    }

    @Override
    public boolean isDisplayed() {
        return handler.execute(super::isDisplayed, MethodInfo.create(element, ELEMENT_IS_DISPLAYED));
    }

    @Override
    public Point getLocation() {
        return handler.execute(super::getLocation, MethodInfo.create(element, ELEMENT_GET_LOCATION));
    }

    @Override
    public Dimension getSize() {
        return handler.execute(super::getSize, MethodInfo.create(element, ELEMENT_GET_SIZE));
    }

    @Override
    public Rectangle getRect() {
        return handler.execute(super::getRect, MethodInfo.create(element, ELEMENT_GET_RECT));
    }

    @Override
    public String getCssValue(String propertyName) {
        return handler.execute(() -> super.getCssValue(propertyName),
                MethodInfo.create(element, ELEMENT_GET_CSS_VALUE, propertyName));
    }

    @Override
    public <X> X getScreenshotAs(OutputType<X> target) {
        return handler.execute(() -> super.getScreenshotAs(target),
                MethodInfo.create(element, ELEMENT_GET_SCREENSHOT_AS, target));
    }

    @Override
    public String getDomProperty(String name) {
        return handler.execute(() -> super.getDomProperty(name),
                MethodInfo.create(element, ELEMENT_GET_DOM_PROPERTY, name));
    }

    @Override
    public String getAriaRole() {
        return handler.execute(super::getAriaRole, MethodInfo.create(element, ELEMENT_GET_ARIA_ROLE));
    }

    @Override
    public String getAccessibleName() {
        return handler.execute(super::getAccessibleName, MethodInfo.create(element, ELEMENT_GET_ACCESSIBLE_NAME));
    }

    @Override
    public SearchContext getShadowRoot() {
        return handler.execute(super::getShadowRoot, MethodInfo.create(element, ELEMENT_GET_SHADOW_ROOT));
    }

    @Override
    public Coordinates getCoordinates() {
        return handler.execute(super::getCoordinates, MethodInfo.create(element, ELEMENT_GET_COORDINATES));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InterceptingWebElement)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        InterceptingWebElement that = (InterceptingWebElement) o;
        return handler.equals(that.handler);
    }

    /**
     * Gets the intercepting handler
     *
     * @return the intercepting handler
     */
    public InterceptingHandler getHandler() {
        return handler;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), handler);
    }

    @Override
    public String toString() {
        return "InterceptingWebElement{" + "element=" + element + ", handler=" + handler + '}';
    }
}
