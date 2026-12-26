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
package com.github.grossopa.playwright.component.mat.main;

import com.github.grossopa.playwright.component.mat.AbstractMatComponent;
import com.github.grossopa.playwright.component.mat.config.MatConfig;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.DefaultWebComponent;
import com.github.grossopa.playwright.core.WebComponent;
import com.github.grossopa.utils.component.HasInput;
import com.microsoft.playwright.Locator;

/**
 * {@code <mat-form-field>} is a component used to wrap several Angular Material components and apply common text
 * field styles such as the underline, floating label, and hint messages.
 *
 * @author Jack Yin
 * @see <a href="https://material.angular.io/components/form-field/overview">
 * https://material.angular.io/components/form-field/overview</a>
 * @since 1.15
 */
public class MatFormField extends AbstractMatComponent implements HasInput<WebComponent> {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "FormField";

    /**
     * Constructs an instance with the delegated locator and root driver.
     *
     * @param locator the delegated locator
     * @param driver the root driver
     * @param config the Material UI Angular configuration
     */
    public MatFormField(Locator locator, ComponentDriver driver, MatConfig config) {
        super(locator, driver, config);
    }

    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }

    @Override
    public boolean validate() {
        return attributeContains(CLASS, config.getComponentCssPrefix() + "form-field");
    }

    /**
     * Finds the prefix component.
     *
     * @return the prefix component
     */
    public WebComponent getPrefix() {
        // MDC uses .mat-mdc-form-field-text-prefix; legacy uses .mat-form-field-prefix
        Locator mdcPrefix = locator.locator("." + config.getComponentCssPrefix()
                + "form-field-text-prefix").first();
        if (mdcPrefix.count() > 0) {
            return new DefaultWebComponent(mdcPrefix, driver);
        }
        return this.findComponent("." + config.getComponentCssPrefix() + "form-field-prefix");
    }

    /**
     * Finds the infix component which contains the input element.
     *
     * @return the infix component
     */
    public WebComponent getInfix() {
        return this.findComponent("." + config.getComponentCssPrefix() + "form-field-infix");
    }

    /**
     * Finds the suffix component.
     *
     * @return the suffix component
     */
    public WebComponent getSuffix() {
        // MDC uses .mat-mdc-form-field-text-suffix; legacy uses .mat-form-field-suffix
        Locator mdcSuffix = locator.locator("." + config.getComponentCssPrefix()
                + "form-field-text-suffix").first();
        if (mdcSuffix.count() > 0) {
            return new DefaultWebComponent(mdcSuffix, driver);
        }
        return this.findComponent("." + config.getComponentCssPrefix() + "form-field-suffix");
    }

    /**
     * Finds the hint component.
     *
     * @return the hint component
     */
    public WebComponent getHint() {
        // MDC uses .mat-mdc-form-field-hint; legacy uses .mat-hint
        Locator mdcHint = locator.locator("." + config.getComponentCssPrefix()
                + "form-field-hint").first();
        if (mdcHint.count() > 0) {
            return new DefaultWebComponent(mdcHint, driver);
        }
        return this.findComponent("." + config.getComponentCssPrefix() + "hint");
    }

    /**
     * Finds the inner input element within the infix.
     *
     * @return the inner input element
     */
    @Override
    public WebComponent getInput() {
        return this.getInfix().findComponent("input");
    }

    /**
     * Finds the label element.
     *
     * @return the label element
     */
    public WebComponent getLabel() {
        // MDC structure uses .mat-mdc-floating-label; legacy uses .mat-form-field-label
        Locator legacy = locator.locator(
                "." + config.getComponentCssPrefix() + "form-field-label");
        Locator mdc = locator.locator(
                "." + config.getComponentCssPrefix() + "floating-label");
        return new DefaultWebComponent(legacy.or(mdc).first(), driver);
    }

    /**
     * Finds the error component.
     *
     * @return the error component
     */
    public WebComponent getError() {
        // MDC uses .mat-mdc-form-field-error; legacy uses .mat-error
        String mdcSelector = "." + config.getComponentCssPrefix()
                + "form-field-subscript-wrapper ." + config.getComponentCssPrefix() + "form-field-error";
        String legacySelector = "." + config.getComponentCssPrefix()
                + "form-field-subscript-wrapper ." + config.getComponentCssPrefix() + "error";
        Locator mdcLocator = locator.locator(mdcSelector);
        if (mdcLocator.count() > 0) {
            return new DefaultWebComponent(mdcLocator.first(), driver);
        }
        return new DefaultWebComponent(locator.locator(legacySelector).first(), driver);
    }
}
