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
package com.github.grossopa.playwright.component.mui.v4.lab;

import static com.github.grossopa.utils.consts.HtmlConstants.CLASS;
import static com.github.grossopa.utils.consts.HtmlConstants.INPUT;

import com.github.grossopa.playwright.component.mui.AbstractMuiComponent;
import com.github.grossopa.playwright.component.mui.MuiVersion;
import com.github.grossopa.playwright.component.mui.config.MuiConfig;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.WebComponent;
import com.microsoft.playwright.Locator;
import org.apache.commons.lang3.StringUtils;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import static com.github.grossopa.playwright.component.mui.MuiVersion.V4;
import static com.github.grossopa.playwright.component.mui.MuiVersion.V5;
import static com.github.grossopa.playwright.component.mui.MuiVersion.V6;

/**
 * The autocomplete is a normal text input enhanced by a panel of suggested options.
 *
 * <p>Autocomplete provides intelligent suggestions as users type, supporting both single 
 * and multiple selection modes with customizable options.</p>
 *
 * @see <a href="https://material-ui.com/components/autocomplete/">
 * https://material-ui.com/components/autocomplete/</a>
 * @author Jack Yin
 * @since 1.12
 */
public class MuiAutocomplete extends AbstractMuiComponent {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "Autocomplete";

    /**
     * Constructs an instance with the delegated locator and driver
     *
     * @param locator the delegated Locator
     * @param driver the ComponentDriver
     * @param config the Material UI configuration
     */
    public MuiAutocomplete(Locator locator, ComponentDriver driver, MuiConfig config) {
        super(locator, driver, config);
    }

    @Override
    public Set<MuiVersion> versions() {
        return EnumSet.of(V4, V5, V6);
    }

    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }

    /**
     * Gets the input field element.
     *
     * @return the input WebComponent
     */
    public WebComponent getInput() {
        return findComponent(INPUT);
    }

    /**
     * Types text into the autocomplete input field.
     *
     * @param text the text to type
     */
    public void typeInput(String text) {
        WebComponent input = getInput();
        if (input != null) {
            input.fill(text);
        }
    }

    /**
     * Gets the list of available options.
     *
     * @return list of option WebComponents
     */
    public List<WebComponent> getOptions() {
        return driver.findComponents("[role=\"option\"]");
    }

    /**
     * Gets the count of available options.
     *
     * @return the number of options
     */
    public int getOptionCount() {
        return getOptions().size();
    }

    /**
     * Selects an option by its text.
     *
     * @param optionText the text of the option to select
     * @return the option text list
     * @throws IllegalArgumentException if option not found
     */
    @Override
    public List<String> selectOption(String optionText) {
        List<WebComponent> options = getOptions();
        WebComponent targetOption = options.stream()
                .filter(option -> optionText.equals(option.innerText()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Option with text '" + optionText + "' not found"));
        targetOption.click();
        return List.of(targetOption.textContent());
    }

    /**
     * Gets the currently selected value(s).
     *
     * @return list of selected option texts
     */
    public List<String> getSelectedValues() {
        // For single select
        WebComponent input = getInput();
        if (input != null) {
            String value = input.getAttribute("value");
            if (StringUtils.isNotEmpty(value)) {
                return List.of(value);
            }
        }
        
        // For multiple select - look for chips/tags
        List<WebComponent> chips = findComponents("." + config.getCssPrefix() + "Chip-root");
        return chips.stream()
                .map(Locator::innerText)
                .toList();
    }

    /**
     * Checks if the autocomplete allows multiple selections.
     *
     * @return true if multiple selection is enabled
     */
    public boolean isMultiple() {
        return getAttribute("aria-multiselectable") != null || 
               !findComponents("." + config.getCssPrefix() + "Chip-root").isEmpty();
    }

    /**
     * Checks if the autocomplete is in loading state.
     *
     * @return true if loading, false otherwise
     */
    public boolean isLoading() {
        String className = getAttribute(CLASS);
        return className != null && className.contains(config.getCssPrefix() + "Autocomplete-loading");
    }

    /**
     * Checks if the autocomplete is read-only.
     *
     * @return true if read-only, false otherwise
     */
    public boolean isReadOnly() {
        WebComponent input = getInput();
        return input != null && "true".equals(input.getAttribute("readonly"));
    }

    /**
     * Clears the selected value(s).
     */
    @Override
    public void clear() {
        WebComponent input = getInput();
        if (input != null) {
            input.fill("");
        }
    }

    /**
     * Opens the options dropdown.
     */
    public void open() {
        WebComponent input = getInput();
        if (input != null) {
            input.click();
        }
    }

    /**
     * Closes the options dropdown.
     */
    public void close() {
        locator.press("Escape");
    }

    /**
     * Checks if the options dropdown is open.
     *
     * @return true if options are visible, false otherwise
     */
    public boolean isOpen() {
        return !getOptions().isEmpty();
    }
}
