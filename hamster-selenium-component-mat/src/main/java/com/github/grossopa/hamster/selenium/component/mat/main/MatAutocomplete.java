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
import com.github.grossopa.hamster.selenium.component.mat.action.AutocompleteCloseOptionsAction;
import com.github.grossopa.hamster.selenium.component.mat.action.AutocompleteOpenOptionsAction;
import com.github.grossopa.hamster.selenium.component.mat.action.CloseOptionsAction;
import com.github.grossopa.hamster.selenium.component.mat.action.OpenOptionsAction;
import com.github.grossopa.hamster.selenium.component.mat.config.MatConfig;
import com.github.grossopa.hamster.selenium.component.mat.exception.OptionNotClosedException;
import com.github.grossopa.hamster.selenium.component.mat.finder.MatOverlayFinder;
import com.github.grossopa.hamster.selenium.component.mat.main.sub.MatOption;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.utils.component.HasInput;
import com.github.grossopa.selenium.core.component.api.DelayedSelect;
import com.github.grossopa.selenium.core.component.api.Select;
import com.github.grossopa.selenium.core.util.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import jakarta.annotation.Nullable;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static com.github.grossopa.selenium.core.locator.By2.*;
import static com.github.grossopa.utils.consts.HtmlConstants.CLASS;
import static com.google.common.collect.Lists.newArrayList;
import static org.apache.commons.lang3.ObjectUtils.getIfNull;
import static org.apache.commons.lang3.Strings.CS;

/**
 * The autocomplete is a normal text input enhanced by a panel of suggested options.
 *
 * @author Jack Yin
 * @see <a href="https://material.angular.io/components/autocomplete/overview">
 * https://material.angular.io/components/autocomplete/overview</a>
 * @since 1.6
 */
public class MatAutocomplete extends AbstractMatComponent implements HasInput<WebComponent>, Select, DelayedSelect {

    /**
     * The default open options action
     */
    protected static final AutocompleteOpenOptionsAction DEFAULT_OPEN_ACTION = new AutocompleteOpenOptionsAction();

    /**
     * The default close options action
     */
    protected static final AutocompleteCloseOptionsAction DEFAULT_CLOSE_ACTION = new AutocompleteCloseOptionsAction();

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "Autocomplete";

    private final MatOverlayFinder overlayFinder;
    private final By optionLocator;
    private final OpenOptionsAction openOptionsAction;
    private final CloseOptionsAction closeOptionsAction;

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI Angular configuration
     */
    public MatAutocomplete(WebElement element, ComponentWebDriver driver, MatConfig config) {
        this(element, driver, config, null, null, null, null);
    }

    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }

    @Override
    public boolean validate() {
        return this.attributeContains(CLASS, config.getComponentCssPrefix() + "autocomplete-trigger");
    }

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI Angular configuration
     * @param overlayFinder optional, the overlay finder for locating the overlay container
     */
    public MatAutocomplete(WebElement element, ComponentWebDriver driver, MatConfig config,
            @Nullable MatOverlayFinder overlayFinder) {
        this(element, driver, config, overlayFinder, null, null, null);
    }

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI Angular configuration
     * @param overlayFinder optional, the overlay finder for locating the overlay container
     * @param optionLocator optional, the option locator for locating the options within the overlay container
     */
    public MatAutocomplete(WebElement element, ComponentWebDriver driver, MatConfig config,
            @Nullable MatOverlayFinder overlayFinder, @Nullable By optionLocator) {
        this(element, driver, config, overlayFinder, optionLocator, null, null);
    }

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI Angular configuration
     * @param overlayFinder optional, the overlay finder for locating the overlay container
     * @param optionLocator optional, the option locator for locating the options within the overlay container
     * @param openOptionsAction optional, the action to open the option locator
     * @param closeOptionsAction optional, the action to close the option locator
     */
    public MatAutocomplete(WebElement element, ComponentWebDriver driver, MatConfig config,
            @Nullable MatOverlayFinder overlayFinder, @Nullable By optionLocator,
            @Nullable OpenOptionsAction openOptionsAction, @Nullable CloseOptionsAction closeOptionsAction) {
        super(element, driver, config);
        this.overlayFinder = getIfNull(overlayFinder, () -> new MatOverlayFinder(driver, config));
        this.optionLocator = getIfNull(optionLocator, () -> tagName(config.getTagPrefix() + "option"));
        this.openOptionsAction = getIfNull(openOptionsAction, () -> DEFAULT_OPEN_ACTION);
        this.closeOptionsAction = getIfNull(closeOptionsAction, () -> DEFAULT_CLOSE_ACTION);
    }

    @Override
    public WebComponent getInput() {
        return this.findComponent(xpathBuilder().anywhereRelative("input").attr(CLASS)
                .contains(config.getComponentCssPrefix() + "autocomplete-trigger").build());
    }

    @Override
    public List<WebComponent> getOptions2(Long delayInMillis) {
        return newArrayList(
                openOptions(delayInMillis).findComponentsAs(optionLocator, c -> new MatOption(c, driver, config)));
    }

    @Override
    public List<WebComponent> getAllSelectedOptions2(Long delayInMillis) {
        return getOptions2().stream().filter(WebElement::isSelected).toList();
    }

    @Override
    public WebComponent openOptions(Long delayInMillis) {
        Optional<WebComponent> autocompletePanel = tryToFindAutocompletePanel();
        if (autocompletePanel.isEmpty()) {
            openOptionsAction.open(this, driver);
        }

        if (delayInMillis <= 0) {
            autocompletePanel = tryToFindAutocompletePanel();
        } else {
            autocompletePanel = Optional.ofNullable(
                    driver.createWait(delayInMillis).until(d -> tryToFindAutocompletePanel().orElse(null)));
        }
        return autocompletePanel.orElseThrow(
                () -> new NoSuchElementException("failed to locate the autocomplete panel."));
    }

    @Override
    public void closeOptions(Long delayInMillis) {
        Optional<WebComponent> autocompletePanel = tryToFindAutocompletePanel();
        if (autocompletePanel.isEmpty()) {
            return;
        }

        List<WebComponent> options = autocompletePanel.get().findComponents(optionLocator);

        closeOptionsAction.close(this, options, driver);
        if (delayInMillis <= 0) {
            autocompletePanel = tryToFindAutocompletePanel();
            if (autocompletePanel.isPresent() && autocompletePanel.get().isDisplayed()) {
                throw new OptionNotClosedException("Autocomplete panel is not properly closed.");
            }
        } else {
            WebDriverWait wait = driver.createWait(delayInMillis);
            wait.until(d -> {
                Optional<WebComponent> temp = tryToFindAutocompletePanel();
                return !(temp.isPresent() && temp.get().isDisplayed());
            });
        }
    }

    @Override
    public WebElement getFirstSelectedOption(Long delayInMillis) {
        List<WebComponent> components = getAllSelectedOptions2(delayInMillis);
        return components.isEmpty() ? null : components.get(0);
    }

    @Override
    public void selectByVisibleText(String text, Long delayInMillis) {
        List<WebComponent> options = getOptions2(delayInMillis);
        for (WebComponent option : options) {
            if (CS.equals(text, option.getText())) {
                option.click();
                return;
            }
        }
    }

    @Override
    public void selectByContainsVisibleText(String text, Long delayInMillis) {
        List<WebComponent> options = getOptions2(delayInMillis);
        for (WebComponent option : options) {
            if (CS.contains(option.getText(), text)) {
                option.click();
                return;
            }
        }
    }

    @Override
    public void selectByIndex(int index, Long delayInMillis) {
        getOptions2(delayInMillis).get(index).click();
    }

    @Override
    public void selectByValue(String value, Long delayInMillis) {
        selectByVisibleText(value, delayInMillis);
    }

    @Override
    public void deselectAll(Long delayInMillis) {
        SeleniumUtils.cleanText(this.getInput());
    }

    @Override
    public void deselectByValue(String value, Long delayInMillis) {
        SeleniumUtils.cleanText(this.getInput());
    }

    @Override
    public void deselectByIndex(int index, Long delayInMillis) {
        SeleniumUtils.cleanText(this.getInput());
    }

    @Override
    public void deselectByVisibleText(String text, Long delayInMillis) {
        SeleniumUtils.cleanText(this.getInput());
    }

    @Override
    public void deSelectByContainsVisibleText(String text, Long delayInMillis) {
        SeleniumUtils.cleanText(this.getInput());
    }

    @Override
    public List<WebComponent> getOptions2() {
        return getOptions2(0L);
    }

    @Override
    public List<WebComponent> getAllSelectedOptions2() {
        return getAllSelectedOptions2(0L);
    }

    @Override
    public WebComponent openOptions() {
        return openOptions(0L);
    }

    @Override
    public void closeOptions() {
        closeOptions(0L);
    }

    @Override
    public boolean isMultiple() {
        return false;
    }

    @Override
    public WebElement getFirstSelectedOption() {
        return getFirstSelectedOption(0L);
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
    public void selectByIndex(int i) {
        selectByIndex(i, 0L);
    }

    @Override
    public void selectByValue(String value) {
        selectByValue(value, 0L);
    }

    @Override
    public void deselectAll() {
        deselectAll(0L);
    }

    @Override
    public void deselectByValue(String value) {
        deselectByValue(value, 0L);
    }

    @Override
    public void deselectByIndex(int i) {
        deselectByIndex(i, 0L);
    }

    @Override
    public void deselectByVisibleText(String visibleText) {
        deselectByVisibleText(visibleText, 0L);
    }

    @Override
    public void deSelectByContainsVisibleText(String text) {
        deSelectByContainsVisibleText(text, 0L);
    }

    protected Optional<WebComponent> tryToFindAutocompletePanel() {
        // MDC renders the autocomplete panel inline within the component rather than in the
        // body-level cdk-overlay-container; search the full page first
        String panelSelector = config.getComponentCssPrefix() + "autocomplete-panel";
        List<WebComponent> pagePanels = driver.findComponents(By.className(panelSelector));
        List<WebComponent> visiblePanels = pagePanels.stream().filter(WebComponent::isDisplayed).toList();
        if (!visiblePanels.isEmpty()) {
            return Optional.of(visiblePanels.get(0));
        }
        // fall back to the legacy body-level overlay container lookup
        MatOverlayContainer container = overlayFinder.findTopVisibleContainer();
        if (container != null) {
            List<WebComponent> panels = container.findComponents(className(panelSelector));
            return panels.isEmpty() ? Optional.empty() : Optional.of(panels.get(panels.size() - 1));
        }
        return Optional.empty();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MatAutocomplete that)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        return overlayFinder.equals(that.overlayFinder) && optionLocator.equals(that.optionLocator);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), overlayFinder, optionLocator);
    }

    @Override
    public String toString() {
        return "MatAutocomplete{" + "overlayFinder=" + overlayFinder + ", optionLocator=" + optionLocator
                + ", openOptionsAction=" + openOptionsAction + ", closeOptionsAction=" + closeOptionsAction
                + ", element=" + element + '}';
    }
}
