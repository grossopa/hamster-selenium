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
package com.github.grossopa.hamster.selenium.component.mat.main;

import com.github.grossopa.hamster.selenium.component.mat.AbstractMatComponent;
import com.github.grossopa.hamster.selenium.component.mat.config.MatConfig;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.utils.component.HasInput;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static com.github.grossopa.utils.consts.HtmlConstants.CLASS;
import static com.github.grossopa.selenium.core.locator.By2.xpathBuilder;

/**
 * {@code <mat-form-field>} is a component used to wrap several Angular Material components and apply common Text field
 * styles such as the underline, floating label, and hint messages.
 *
 * @author Jack Yin
 * @see <a href="https://material.angular.io/components/form-field/overview">
 * https://material.angular.io/components/form-field/overview</a>
 * @since 1.6
 */
public class MatFormField extends AbstractMatComponent implements HasInput<WebComponent> {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "FormField";

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI configuration
     */
    public MatFormField(WebElement element, ComponentWebDriver driver, MatConfig config) {
        super(element, driver, config);
    }

    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }

    @Override
    public boolean validate() {
        return this.attributeContains(CLASS, config.getComponentCssPrefix() + "form-field");
    }

    /**
     * Gets the prefix container that before the input tag.
     *
     * @return the prefix container that before the input tag.
     */
    public WebComponent getPrefix() {
        // MDC uses .mat-mdc-form-field-text-prefix; legacy uses .mat-form-field-prefix
        List<WebComponent> mdcPrefix = this.findComponents(
                By.className(config.getComponentCssPrefix() + "form-field-text-prefix"));
        if (!mdcPrefix.isEmpty()) {
            return mdcPrefix.get(0);
        }
        return this.findComponent(By.className(config.getComponentCssPrefix() + "form-field-prefix"));
    }

    /**
     * Gets the primary container that contains the input tag.
     *
     * @return the primary container that contains the input tag.
     */
    public WebComponent getInfix() {
        return this.findComponent(By.className(config.getComponentCssPrefix() + "form-field-infix"));
    }

    /**
     * Gets the prefix container that after the input tag.
     *
     * @return the prefix container that after the input tag.
     */
    public WebComponent getSuffix() {
        // MDC uses .mat-mdc-form-field-text-suffix; legacy uses .mat-form-field-suffix
        List<WebComponent> mdcSuffix = this.findComponents(
                By.className(config.getComponentCssPrefix() + "form-field-text-suffix"));
        if (!mdcSuffix.isEmpty()) {
            return mdcSuffix.get(0);
        }
        return this.findComponent(By.className(config.getComponentCssPrefix() + "form-field-suffix"));
    }

    /**
     * Gets the hint label.
     *
     * @return the hint label.
     */
    public WebComponent getHint() {
        // MDC uses .mat-mdc-form-field-hint; legacy uses .mat-hint
        List<WebComponent> mdcHints = this.findComponents(
                By.className(config.getComponentCssPrefix() + "form-field-hint"));
        if (!mdcHints.isEmpty()) {
            return mdcHints.get(0);
        }
        return this.findComponent(By.className(config.getComponentCssPrefix() + "hint"));
    }

    /**
     * Gets the inner input element
     *
     * @return the inner input element
     */
    @Override
    public WebComponent getInput() {
        return this.getInfix().findComponent(By.xpath("./input"));
    }

    /**
     * Gets the label element
     *
     * @return the label element
     */
    public WebComponent getLabel() {
        // MDC uses .mat-mdc-floating-label (nested inside label wrapper); legacy uses label-wrapper > label > mat-label
        List<WebComponent> mdcLabels = this.findComponents(
                By.cssSelector("." + config.getComponentCssPrefix() + "floating-label"));
        if (!mdcLabels.isEmpty()) {
            return mdcLabels.get(0);
        }
        return this.getInfix().findComponent(xpathBuilder().anywhereRelative().attr(CLASS)
                .contains(config.getComponentCssPrefix() + "form-field-label-wrapper").child("label").axes().child("mat-label")
                .build());
    }

    /**
     * Gets the error label element
     *
     * @return the error label element
     */
    public WebComponent getError() {
        // MDC uses .mat-mdc-form-field-error; legacy uses .mat-error
        WebComponent wrapper = this.findComponent(
                By.className(config.getComponentCssPrefix() + "form-field-subscript-wrapper"));
        List<WebComponent> mdcErrors = wrapper.findComponents(
                By.className(config.getComponentCssPrefix() + "form-field-error"));
        if (!mdcErrors.isEmpty()) {
            return mdcErrors.get(0);
        }
        return wrapper.findComponent(
                By.className(config.getComponentCssPrefix() + "error"));
    }
}
