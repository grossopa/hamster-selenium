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
package com.github.grossopa.playwright.component.mui.v4.inputs;

import com.github.grossopa.playwright.component.mui.AbstractMuiComponent;
import com.github.grossopa.playwright.component.mui.MuiVersion;
import com.github.grossopa.playwright.component.mui.config.MuiConfig;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.WebComponent;
import com.microsoft.playwright.Locator;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import static com.github.grossopa.playwright.component.mui.MuiVersion.*;

/**
 * A Material UI Select wrapper which supports the Popover-based options.
 *
 * <p>This component represents a Material UI Select dropdown which displays options in a popover overlay.
 * The options are not direct children of the select element, but are rendered in a separate layer that
 * appears in front of the page when the select is activated.</p>
 *
 * <p>Key features:
 * <ul>
 *   <li>Popover-based option display with animation support</li>
 *   <li>Single selection support</li>
 *   <li>Various selection methods (by index, value, visible text)</li>
 *   <li>Option management (select, get selected options)</li>
 * </ul>
 *
 * <p><strong>Usage notes:</strong>
 * <ul>
 *   <li>Options show and hide usually requires a wait time for the animation</li>
 *   <li>Once the options are displayed, subsequent operations can be called immediately</li>
 * </ul>
 *
 * @see <a href="https://material-ui.com/components/selects/">
 * https://material-ui.com/components/selects/</a>
 * @author Jack Yin
 * @since 1.12
 */
public class MuiSelect extends AbstractMuiComponent {

    /**
     * The component name used for identification and validation.
     */
    public static final String COMPONENT_NAME = "Select";

    /**
     * The CSS selector for option elements.
     */
    private static final String OPTION_SELECTOR = "[role=\"option\"]";

    /**
     * Constructs a MuiSelect instance with the specified locator, driver, and configuration.
     *
     * @param locator the Locator representing the select component in the DOM
     * @param driver the ComponentDriver for browser interactions
     * @param config the Material UI configuration for styling and behavior
     */
    public MuiSelect(Locator locator, ComponentDriver driver, MuiConfig config) {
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
     * Gets the currently selected value as text.
     *
     * @return the selected option text, or null if no option is selected
     */
    public String getSelectedValue() {
        return locator.innerText();
    }

    /**
     * Selects an option by its value attribute.
     *
     * @param value the value attribute of the option to select
     */
    public void selectByValue(String value) {
        locator.selectOption(value);
    }

    /**
     * Selects an option by its visible text.
     *
     * @param text the visible text of the option to select
     */
    public void selectByVisibleText(String text) {
        List<WebComponent> options = getOptions();
        WebComponent targetOption = options.stream()
                .filter(option -> text.equals(option.innerText()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Option with text '" + text + "' not found"));
        targetOption.click();
    }

    /**
     * Selects an option by its index position.
     *
     * @param index the zero-based index of the option to select
     */
    public void selectByIndex(int index) {
        List<WebComponent> options = getOptions();
        if (index < 0 || index >= options.size()) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of bounds for options size " + options.size());
        }
        options.get(index).click();
    }

    /**
     * Gets all available options in the select.
     *
     * <p>Note: For MUI Select, you may need to click/open the select first to make options visible.</p>
     *
     * @return list of all option components
     */
    public List<WebComponent> getOptions() {
        // Try to find options within the select first
        List<WebComponent> options = findComponents(OPTION_SELECTOR);
        if (!options.isEmpty()) {
            return options;
        }
        
        // If not found, look for options in the popover/menu
        options = driver.findComponents(OPTION_SELECTOR);
        return options;
    }

    /**
     * Checks if the select is currently open (showing options).
     *
     * @return true if options are visible, false otherwise
     */
    public boolean isOpen() {
        List<WebComponent> options = driver.findComponents(OPTION_SELECTOR);
        return !options.isEmpty() && options.get(0).isVisible();
    }

    /**
     * Opens the select dropdown to show options.
     */
    public void open() {
        if (!isOpen()) {
            locator.click();
        }
    }

    /**
     * Closes the select dropdown.
     */
    public void close() {
        if (isOpen()) {
            // Press Escape to close
            locator.press("Escape");
        }
    }
}
