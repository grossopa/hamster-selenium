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
package com.github.grossopa.playwright.component.html;

import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.DefaultWebComponent;

import static com.github.grossopa.utils.consts.HtmlConstants.SELECT;
import com.github.grossopa.playwright.core.WebComponent;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.SelectOption;

import java.util.List;

/**
 * The HTML select component.
 *
 * @author Jack Yin
 * @since 1.12
 */
public class HtmlSelect extends DefaultWebComponent {

    /**
     * Consructs an instance.
     *
     * @param locator the locator
     * @param driver  the driver
     */
    public HtmlSelect(Locator locator, ComponentDriver driver) {
        super(locator, driver);
    }

    @Override
    public String getComponentTagName() {
        return SELECT;
    }

    /**
     * Selects the option by value
     *
     * @param value the option value to select
     */
    public void selectByValue(String value) {
        locator.selectOption(new String[]{value});
    }

    /**
     * Selects the option by visible text
     *
     * @param text the option text to select
     */
    public void selectByVisibleText(String text) {
        locator.selectOption(new SelectOption().setLabel(text));
    }

    /**
     * Gets the first selected option text
     *
     * @return the first selected option text
     */
    public String getFirstSelectedOptionText() {
        return this.locator.innerText();
    }

    /**
     * Checks whether this select element supports multiple selections
     *
     * @return true if multiple selections are supported
     */
    public boolean isMultiple() {
        String multiple = this.locator.getAttribute("multiple");
        return multiple != null;
    }

    /**
     * Gets all options in this select element
     *
     * @return list of all option components
     */
    public List<WebComponent> getOptions() {
        return findComponents("option");
    }

    /**
     * Gets all selected options
     *
     * @return list of selected option components
     */
    public List<WebComponent> getAllSelectedOptions() {
        return findComponents("option:checked");
    }

    /**
     * Gets the first selected option component
     *
     * @return the first selected option component
     */
    public WebComponent getFirstSelectedOption() {
        return findComponent("option:checked");
    }

    /**
     * Selects the option by index
     *
     * @param index the index of the option to select
     */
    public void selectByIndex(int index) {
        String value = locator.evaluate(
                "el => el.options[arguments[0]].value",
                index
        ).toString();
        locator.selectOption(new String[]{value});
    }

    /**
     * Deselects all options (only for multi-select)
     */
    public void deselectAll() {
        locator.selectOption(new String[]{});
    }

    /**
     * Deselects the option by value
     *
     * @param value the option value to deselect
     */
    @SuppressWarnings("unused")
    public void deselectByValue(String value) {
        // Playwright doesn't have direct deselect, re-select with remaining options
        Object result = locator.evaluate(
                "el => Array.from(el.selectedOptions).map(o => o.value).filter(v => v !== arguments[0])",
                value
        );
        @SuppressWarnings("unchecked")
        List<String> currentValues = result instanceof List ? (List<String>) result : List.of();
        locator.selectOption(currentValues.toArray(new String[0]));
    }

    /**
     * Deselects the option by index
     *
     * @param index the index of the option to deselect
     */
    @SuppressWarnings("unused")
    public void deselectByIndex(int index) {
        Object result = locator.evaluate(
                "el => Array.from(el.options).map((o, i) => o.selected && i !== arguments[0] ? o.value : null).filter(v => v !== null)",
                index
        );
        @SuppressWarnings("unchecked")
        List<String> currentValues = result instanceof List ? (List<String>) result : List.of();
        locator.selectOption(currentValues.toArray(new String[0]));
    }

    /**
     * Deselects the option by visible text
     *
     * @param text the option text to deselect
     */
    @SuppressWarnings("unused")
    public void deselectByVisibleText(String text) {
        Object result = locator.evaluate(
                "el => Array.from(el.selectedOptions).filter(o => o.text !== arguments[0]).map(o => o.value)",
                text
        );
        @SuppressWarnings("unchecked")
        List<String> currentValues = result instanceof List ? (List<String>) result : List.of();
        locator.selectOption(currentValues.toArray(new String[0]));
    }

    /**
     * Selects the option by visible text that contains the given string.
     *
     * @param text the text to match (partial match)
     * @since 1.15
     */
    public void selectByContainsVisibleText(String text) {
        locator.evaluate(
                "el => { const opt = Array.from(el.options).find(o => o.text.includes(arguments[0])); if (opt) el.value = opt.value; }",
                text
        );
    }

    /**
     * Deselects the option by visible text that contains the given string (only for multi-select).
     *
     * @param text the text to match (partial match)
     * @since 1.15
     */
    @SuppressWarnings("unused")
    public void deselectByContainsVisibleText(String text) {
        Object result = locator.evaluate(
                "el => Array.from(el.selectedOptions).filter(o => !o.text.includes(arguments[0])).map(o => o.value)",
                text
        );
        @SuppressWarnings("unchecked")
        List<String> currentValues = result instanceof List ? (List<String>) result : List.of();
        locator.selectOption(currentValues.toArray(new String[0]));
    }
}
