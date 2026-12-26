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
import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.component.mui.config.MuiSelectConfig;
import com.github.grossopa.selenium.component.mui.exception.OptionContainerNotFoundException;
import com.github.grossopa.selenium.component.mui.exception.OptionNotClosedException;
import com.github.grossopa.selenium.component.mui.v4.AbstractMuiComponent;
import com.github.grossopa.selenium.component.mui.v4.core.MuiPopover;
import com.github.grossopa.selenium.component.mui.v4.finder.MuiModalFinder;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.core.component.api.DelayedSelect;
import com.github.grossopa.selenium.core.component.api.Select;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;

import static com.github.grossopa.selenium.component.mui.MuiVersion.*;
import static java.util.Objects.requireNonNull;
import static org.apache.commons.lang3.Strings.CS;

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
 *   <li>Delayed operations to handle animation timing</li>
 *   <li>Single and multiple selection support</li>
 *   <li>Various selection methods (by index, value, visible text)</li>
 *   <li>Option management (select, deselect, get selected options)</li>
 * </ul>
 * 
 * <p><strong>Usage notes:</strong>
 * <ul>
 *   <li>Options show and hide usually requires a wait time for the animation, which is why methods like 
 *       {@link #getOptions2(Long)} accept a timeout parameter.</li>
 *   <li>Once the options are displayed, subsequent operations don't necessarily require a wait time, 
 *       e.g. {@link #getOptions2()} can be called immediately to get displayed items.</li>
 * </ul>
 *
 * @author Jack Yin
 * @see <a href="https://material-ui.com/components/selects/">
 * https://material-ui.com/components/selects/</a>
 * @since 1.0
 */
public class MuiSelect extends AbstractMuiComponent implements Select, DelayedSelect {

    /**
     * The component name used for identification and validation.
     */
    public static final String COMPONENT_NAME = "Select";

    private final MuiModalFinder modalFinder;
    private final MuiSelectConfig selectConfig;

    /**
     * Constructs a MuiSelect instance with the specified element, driver, and configuration.
     *
     * @param element the WebElement representing the select component in the DOM
     * @param driver the ComponentWebDriver for browser interactions
     * @param config the Material UI configuration for styling and behavior
     * @param selectConfig the component configuration class for select-specific behavior
     */
    public MuiSelect(WebElement element, ComponentWebDriver driver, MuiConfig config, MuiSelectConfig selectConfig) {
        super(element, driver, config);
        requireNonNull(selectConfig);
        this.modalFinder = new MuiModalFinder(driver, config);
        this.selectConfig = selectConfig;
    }

    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }

    @Override
    public Set<MuiVersion> versions() {
        return EnumSet.of(V4, V5, V6);
    }

    @Override
    public boolean isMultiple() {
        return false;
    }

    @Override
    public List<WebComponent> getOptions2() {
        return getOptions2(0L);
    }

    @Override
    public List<WebComponent> getOptions2(Long delayInMillis) {
        WebComponent container = this.openOptions(delayInMillis);
        if (container == null) {
            throw new OptionContainerNotFoundException("The options container is not found.");
        }
        return container.findComponents(selectConfig.getOptionsLocator());
    }

    @Override
    public List<WebComponent> getAllSelectedOptions2() {
        return getOptions2().stream().filter(config::isSelected).toList();
    }

    @Override
    public List<WebComponent> getAllSelectedOptions2(Long delayInMillis) {
        return getOptions2(delayInMillis).stream().filter(config::isSelected).toList();
    }

    @Override
    public WebComponent openOptions() {
        return openOptions(0L);
    }

    @Override
    public WebComponent openOptions(Long delayInMillis) {
        WebComponent component = modalFinder.findTopVisibleOverlay(MuiPopover.COMPONENT_NAME);
        if (component != null) {
            return component;
        }

        this.selectConfig.getOpenOptionsAction().open(this, driver);

        WebComponent container;
        if (delayInMillis > 0L) {
            WebDriverWait wait = driver.createWait(delayInMillis);
            container = driver.mapElement(
                    wait.until(d -> modalFinder.findTopVisibleOverlay(MuiPopover.COMPONENT_NAME)));
        } else {
            container = modalFinder.findTopVisibleOverlay(MuiPopover.COMPONENT_NAME);
        }
        return container;
    }

    @Override
    public void closeOptions() {
        closeOptions(0L);
    }

    @Override
    public void closeOptions(Long delayInMillis) {
        WebComponent component = modalFinder.findTopVisibleOverlay(MuiPopover.COMPONENT_NAME);
        if (component == null) {
            return;
        }

        List<WebComponent> options = getOptions2();
        selectConfig.getCloseOptionsAction().close(this, options, driver);

        if (delayInMillis > 0L) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(delayInMillis));
            wait.withTimeout(Duration.ofMillis(delayInMillis));
            wait.until(d -> modalFinder.findTopVisibleOverlay(MuiPopover.COMPONENT_NAME) == null);
        } else {
            WebComponent closedComponents = modalFinder.findTopVisibleOverlay(MuiPopover.COMPONENT_NAME);
            if (closedComponents != null && closedComponents.isDisplayed()) {
                throw new OptionNotClosedException("Option Popover is not properly closed.");
            }
        }
    }

    @Override
    public WebElement getFirstSelectedOption() {
        return getOptions2().stream().filter(config::isSelected).findFirst().orElse(null);
    }

    @Override
    public WebElement getFirstSelectedOption(Long delayInMillis) {
        return getOptions2(delayInMillis).stream().filter(config::isSelected).findFirst().orElse(null);
    }

    @Override
    public void selectByVisibleText(String text) {
        selectByVisibleText(text, 0L);
    }

    @Override
    public void selectByContainsVisibleText(String text) {
        selectByContainsVisibleText(text, 0L);
    }

    @Override
    public void selectByVisibleText(String text, Long delayInMillis) {
        doFilterAndAction(getOptions2(delayInMillis),
                option -> !config.isSelected(option) && CS.equals(text, option.getText()));
    }

    @Override
    public void selectByContainsVisibleText(String text, Long delayInMillis) {
        doFilterAndAction(getOptions2(delayInMillis),
                option -> !config.isSelected(option) && CS.contains(option.getText(), text));
    }

    @Override
    public void selectByIndex(int index) {
        selectByIndex(index, 0L);
    }

    @Override
    @SuppressWarnings("javabugs:S2259")
    public void selectByIndex(int index, Long delayInMillis) {
        WebComponent component = getOptions2(delayInMillis).get(index);
        if (!config.isSelected(component)) {
            component.click();
        }
    }

    @Override
    public void selectByValue(String value) {
        selectByValue(value, 0L);
    }

    @Override
    public void selectByValue(String value, Long delayInMillis) {
        doFilterAndAction(getOptions2(delayInMillis), option -> !config.isSelected(option) && CS.equals(value,
                option.getDomAttribute(selectConfig.getOptionValueAttribute())));
    }

    @Override
    public void deselectAll() {
        deselectAll(0L);
    }

    @Override
    public void deselectAll(Long delayInMillis) {
        getOptions2(delayInMillis).stream().filter(config::isSelected).forEach(WebComponent::click);
    }


    @Override
    public void deselectByValue(String value) {
        deselectByValue(value, 0L);
    }

    @Override
    public void deselectByValue(String value, Long delayInMillis) {
        doFilterAndAction(getOptions2(delayInMillis), option -> config.isSelected(option) && CS.equals(value,
                option.getDomAttribute(selectConfig.getOptionValueAttribute())));
    }

    @Override
    public void deselectByIndex(int index) {
        deselectByIndex(index, 0L);
    }

    @Override
    public void deselectByIndex(int index, Long delayInMillis) {
        WebComponent component = getOptions2(delayInMillis).get(index);
        if (config.isSelected(component)) {
            component.click();
        }
    }

    @Override
    public void deselectByVisibleText(String text) {
        deselectByVisibleText(text, 0L);
    }

    @Override
    public void deSelectByContainsVisibleText(String text) {
        deSelectByContainsVisibleText(text, 0L);
    }

    @Override
    public void deselectByVisibleText(String text, Long delayInMillis) {
        doFilterAndAction(getOptions2(delayInMillis),
                option -> config.isSelected(option) && CS.equals(text, option.getText()));
    }

    @Override
    public void deSelectByContainsVisibleText(String text, Long delayInMillis) {
        doFilterAndAction(getOptions2(delayInMillis),
                option -> config.isSelected(option) && CS.contains(option.getText(), text));
    }

    private void doFilterAndAction(List<WebComponent> options, Predicate<WebComponent> isTrue) {
        for (WebComponent option : options) {
            if (isTrue.test(option)) {
                driver.scrollTo(option);
                option.click();
                if (!selectConfig.isMultiple()) {
                    return;
                }
            }
        }
    }

    /**
     * Gets the select configuration
     *
     * @return the select configuration
     */
    public MuiSelectConfig selectConfig() {
        return selectConfig;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MuiSelect)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        MuiSelect muiSelect = (MuiSelect) o;
        return Objects.equals(modalFinder, muiSelect.modalFinder) && Objects.equals(selectConfig,
                muiSelect.selectConfig);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), modalFinder, selectConfig);
    }

    @Override
    public String toString() {
        return "MuiSelect{" + "modalFinder=" + modalFinder + ", selectConfig=" + selectConfig + ", element=" + element
                + '}';
    }
}
