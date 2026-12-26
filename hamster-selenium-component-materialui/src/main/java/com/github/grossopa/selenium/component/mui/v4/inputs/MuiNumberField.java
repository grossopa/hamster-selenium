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
package com.github.grossopa.selenium.component.mui.v4.inputs;

import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.component.mui.v4.AbstractMuiComponent;
import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.WebComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.EnumSet;
import java.util.Set;

import static com.github.grossopa.selenium.component.mui.MuiVersion.V6;
import static com.github.grossopa.utils.consts.HtmlConstants.CLASS;

/**
 * Represents a Material UI NumberField component introduced in MUI v9.
 *
 * <p>The NumberField is an input component for capturing numeric values. It is not a native MUI component but
 * rather a <strong>component recipe</strong> composed from Base UI's NumberField primitive styled with standard
 * MUI building blocks: {@code FormControl}, {@code OutlinedInput}, {@code InputLabel}, {@code FormHelperText},
 * and {@code IconButton} for increment/decrement adornments.</p>
 *
 * <p>The root element is a {@code FormControl} wrapper. The internal structure typically contains:
 * <ul>
 *   <li>An input element with CSS class {@code MuiOutlinedInput-input}</li>
 *   <li>Increment and decrement buttons using {@code MuiIconButton-root} inside {@code InputAdornment}</li>
 *   <li>Error state indicated by {@code Mui-error} CSS class on the FormControl root</li>
 * </ul>
 *
 * <p>Key features:
 * <ul>
 *   <li>Get and set numeric values via {@link #getValue()} and {@link #setValue(String)}</li>
 *   <li>Increment and decrement via {@link #increment()} and {@link #decrement()}</li>
 *   <li>Access to min, max and step constraints from the underlying input element</li>
 *   <li>Error state detection via {@link #isError()}</li>
 *   <li>Supports MUI version V6+</li>
 * </ul>
 *
 * @author Jack Yin
 * @since 1.18
 * @see <a href="https://mui.com/material-ui/react-number-field/">
 *     https://mui.com/material-ui/react-number-field/</a>
 */
public class MuiNumberField extends AbstractMuiComponent {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "NumberField";

    /**
     * Constructs a MuiNumberField instance with the delegated element and root driver.
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI configuration
     */
    public MuiNumberField(WebElement element, ComponentWebDriver driver, MuiConfig config) {
        super(element, driver, config);
    }

    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }

    @Override
    public Set<MuiVersion> versions() {
        return EnumSet.of(V6);
    }

    @Override
    public boolean validate() {
        return attributeContains(CLASS, config.getCssPrefix() + "FormControl-root");
    }

    /**
     * Gets the current numeric value of the input.
     *
     * @return the current value as string, or empty string if not set
     */
    public String getValue() {
        WebComponent input = findInput();
        return input.getAttribute("value");
    }

    /**
     * Sets the numeric value by clearing the input and typing the new value.
     *
     * @param value the value to set
     */
    public void setValue(String value) {
        WebComponent input = findInput();
        input.clear();
        input.sendKeys(value);
    }

    /**
     * Clicks the increment button to increase the value. The increment button is the first
     * {@code MuiIconButton} within the number field adornments.
     */
    public void increment() {
        WebComponent button = findIncrementButton();
        button.click();
    }

    /**
     * Clicks the decrement button to decrease the value. The decrement button is the last
     * {@code MuiIconButton} within the number field adornments.
     */
    public void decrement() {
        WebComponent button = findDecrementButton();
        button.click();
    }

    /**
     * Gets the minimum allowed value from the input element.
     *
     * @return the min attribute value, or null if not set
     */
    public String getMin() {
        return findInput().getAttribute("min");
    }

    /**
     * Gets the maximum allowed value from the input element.
     *
     * @return the max attribute value, or null if not set
     */
    public String getMax() {
        return findInput().getAttribute("max");
    }

    /**
     * Gets the step value from the input element.
     *
     * @return the step attribute value, or null if not set
     */
    public String getStep() {
        return findInput().getAttribute("step");
    }

    /**
     * Checks whether the number field is in an error state. The error state is indicated by the
     * {@code Mui-error} CSS class on the FormControl root element.
     *
     * @return true if the component has the error CSS class
     */
    public boolean isError() {
        return attributeContains(CLASS, config.getCssPrefix() + "-error");
    }

    /**
     * Finds the input element within this number field. Uses the standard MUI OutlinedInput
     * input CSS class.
     *
     * @return the input web component
     */
    private WebComponent findInput() {
        return findComponent(By.className(config.getCssPrefix() + "OutlinedInput-input"));
    }

    /**
     * Finds the increment button (first IconButton in the number field adornments,
     * with aria-label "Increment").
     *
     * @return the increment button web component
     */
    private WebComponent findIncrementButton() {
        return findComponent(By.className(config.getCssPrefix() + "IconButton-root"));
    }

    /**
     * Finds the decrement button (last IconButton in the number field adornments,
     * with aria-label "Decrement").
     *
     * @return the decrement button web component
     */
    private WebComponent findDecrementButton() {
        var buttons = findComponents(By.className(config.getCssPrefix() + "IconButton-root"));
        return buttons.get(buttons.size() - 1);
    }
}
