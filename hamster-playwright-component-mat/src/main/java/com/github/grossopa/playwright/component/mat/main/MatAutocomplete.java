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
import com.github.grossopa.playwright.component.mat.action.AutocompleteCloseOptionsAction;
import com.github.grossopa.playwright.component.mat.action.AutocompleteOpenOptionsAction;
import com.github.grossopa.playwright.component.mat.action.CloseOptionsAction;
import com.github.grossopa.playwright.component.mat.action.OpenOptionsAction;
import com.github.grossopa.playwright.component.mat.config.MatConfig;
import com.github.grossopa.playwright.component.mat.exception.OptionNotClosedException;
import com.github.grossopa.playwright.component.mat.finder.MatOverlayFinder;
import com.github.grossopa.playwright.component.mat.main.sub.MatOption;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.WebComponent;
import com.github.grossopa.utils.component.HasInput;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;

import jakarta.annotation.Nullable;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;

/**
 * {@code <mat-autocomplete>} is a normal text input with a set of suggested options shown below the input as the user
 * types.
 *
 * @author Jack Yin
 * @see <a href="https://material.angular.io/components/autocomplete/overview">
 * https://material.angular.io/components/autocomplete/overview</a>
 * @since 1.15
 */
public class MatAutocomplete extends AbstractMatComponent implements HasInput<WebComponent> {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "Autocomplete";

    private static final OpenOptionsAction DEFAULT_OPEN_ACTION = new AutocompleteOpenOptionsAction();
    private static final CloseOptionsAction DEFAULT_CLOSE_ACTION = new AutocompleteCloseOptionsAction();

    private final MatOverlayFinder overlayFinder;
    private final String optionSelector;
    private final OpenOptionsAction openOptionsAction;
    private final CloseOptionsAction closeOptionsAction;

    /**
     * Constructs an instance with the delegated locator and root driver.
     *
     * @param locator the delegated locator
     * @param driver the root driver
     * @param config the Material UI Angular configuration
     */
    public MatAutocomplete(Locator locator, ComponentDriver driver, MatConfig config) {
        this(locator, driver, config, null, null, null, null);
    }

    /**
     * Constructs an instance with the delegated locator, root driver and customized overlay finder.
     *
     * @param locator the delegated locator
     * @param driver the root driver
     * @param config the Material UI Angular configuration
     * @param overlayFinder optional, the customized overlay finder for locating the overlay
     */
    public MatAutocomplete(Locator locator, ComponentDriver driver, MatConfig config,
            @Nullable MatOverlayFinder overlayFinder) {
        this(locator, driver, config, overlayFinder, null, null, null);
    }

    /**
     * Constructs an instance with the delegated locator, root driver, customized overlay finder and option selector.
     *
     * @param locator the delegated locator
     * @param driver the root driver
     * @param config the Material UI Angular configuration
     * @param overlayFinder optional, the customized overlay finder for locating the overlay
     * @param optionSelector optional, the customized selector for finding the options
     */
    public MatAutocomplete(Locator locator, ComponentDriver driver, MatConfig config,
            @Nullable MatOverlayFinder overlayFinder, @Nullable String optionSelector) {
        this(locator, driver, config, overlayFinder, optionSelector, null, null);
    }

    /**
     * Constructs an instance with all customizable attributes.
     *
     * @param locator the delegated locator
     * @param driver the root driver
     * @param config the Material UI Angular configuration
     * @param overlayFinder optional, the customized overlay finder for locating the overlay
     * @param optionSelector optional, the customized selector for finding the options
     * @param openOptionsAction optional, the action to open the options
     * @param closeOptionsAction optional, the action to close the options
     */
    public MatAutocomplete(Locator locator, ComponentDriver driver, MatConfig config,
            @Nullable MatOverlayFinder overlayFinder, @Nullable String optionSelector,
            @Nullable OpenOptionsAction openOptionsAction, @Nullable CloseOptionsAction closeOptionsAction) {
        super(locator, driver, config);
        this.overlayFinder = overlayFinder == null ? new MatOverlayFinder(driver, config) : overlayFinder;
        this.optionSelector = optionSelector == null ? config.getTagPrefix() + "option" : optionSelector;
        this.openOptionsAction = openOptionsAction == null ? DEFAULT_OPEN_ACTION : openOptionsAction;
        this.closeOptionsAction = closeOptionsAction == null ? DEFAULT_CLOSE_ACTION : closeOptionsAction;
    }

    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }

    @Override
    public boolean validate() {
        return attributeContains(CLASS, config.getComponentCssPrefix() + "autocomplete-trigger");
    }

    /**
     * Gets the inner input element.
     *
     * @return the inner input element
     */
    @Override
    public WebComponent getInput() {
        return this.findComponent("input." + config.getComponentCssPrefix() + "autocomplete-trigger");
    }

    /**
     * Opens the options panel and returns it.
     *
     * @return the opened options panel
     * @throws NoSuchElementException if the options panel cannot be located
     */
    public WebComponent openOptions() {
        Optional<WebComponent> autocompletePanel = tryToFindAutocompletePanel();
        if (autocompletePanel.isEmpty()) {
            openOptionsAction.open(this, driver);
            waitForPanelRendering();
            autocompletePanel = tryToFindAutocompletePanel();
        }
        return autocompletePanel.orElseThrow(
                () -> new NoSuchElementException("failed to locate the autocomplete panel."));
    }

    /**
     * Waits briefly for the asynchronous rendering of the autocomplete panel into the overlay.
     * The timeout error is swallowed as the subsequent panel lookup decides the final result.
     */
    private void waitForPanelRendering() {
        try {
            driver.page().waitForSelector("." + config.getComponentCssPrefix() + "autocomplete-panel",
                    new Page.WaitForSelectorOptions().setTimeout(3000));
        } catch (PlaywrightException ex) {
            // panel did not show up within the short timeout
        }
    }

    /**
     * Closes the options panel if it is opened.
     *
     * @throws OptionNotClosedException if the options panel is not properly closed
     */
    public void closeOptions() {
        Optional<WebComponent> autocompletePanel = tryToFindAutocompletePanel();
        if (autocompletePanel.isEmpty()) {
            return;
        }

        List<WebComponent> options = autocompletePanel.get().findComponents(optionSelector);
        closeOptionsAction.close(this, options, driver);

        autocompletePanel = tryToFindAutocompletePanel();
        if (autocompletePanel.isPresent() && autocompletePanel.get().isVisible()) {
            throw new OptionNotClosedException("Autocomplete panel is not properly closed.");
        }
    }

    /**
     * Gets the options with the panel opened.
     *
     * @return the option list
     */
    public List<MatOption> getOptions() {
        return openOptions().findComponents(optionSelector).stream().map(
                c -> new MatOption(c, driver, config)).toList();
    }

    /**
     * Gets all selected options.
     *
     * @return the selected option list
     */
    public List<MatOption> getAllSelectedOptions() {
        return getOptions().stream().filter(MatOption::isSelected).toList();
    }

    /**
     * Gets the first selected option.
     *
     * @return the first selected option or null if nothing is selected
     */
    @Nullable
    public MatOption getFirstSelectedOption() {
        List<MatOption> options = getAllSelectedOptions();
        return options.isEmpty() ? null : options.get(0);
    }

    /**
     * Selects the option by its exact visible text.
     *
     * @param text the option text to select
     */
    public void selectByVisibleText(String text) {
        for (MatOption option : getOptions()) {
            if (text.equals(option.innerText())) {
                option.click();
                return;
            }
        }
    }

    /**
     * Selects the option whose visible text contains the given text.
     *
     * @param text the contained option text to select
     */
    public void selectByContainsVisibleText(String text) {
        for (MatOption option : getOptions()) {
            String optionText = option.innerText();
            if (optionText != null && optionText.contains(text)) {
                option.click();
                return;
            }
        }
    }

    /**
     * Selects the option by its index.
     *
     * @param index the option index to select
     */
    public void selectByIndex(int index) {
        getOptions().get(index).click();
    }

    private Optional<WebComponent> tryToFindAutocompletePanel() {
        // MDC renders the autocomplete panel inline within the component rather than in the
        // body-level cdk-overlay-container; search the full page first
        String panelSelector = "." + config.getComponentCssPrefix() + "autocomplete-panel";
        List<WebComponent> pagePanels = driver.findComponents(panelSelector);
        List<WebComponent> visiblePanels = pagePanels.stream().filter(WebComponent::isVisible).toList();
        if (!visiblePanels.isEmpty()) {
            return Optional.of(visiblePanels.get(0));
        }
        // fall back to the legacy body-level overlay container lookup
        List<MatOverlayContainer> containers = overlayFinder.findVisibleContainers();
        if (containers.isEmpty()) {
            return Optional.empty();
        }
        MatOverlayContainer container = containers.get(containers.size() - 1);
        List<WebComponent> panels = container.findComponents(panelSelector);
        return panels.isEmpty() ? Optional.empty() : Optional.of(panels.get(0));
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
        return overlayFinder.equals(that.overlayFinder) && optionSelector.equals(that.optionSelector);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), overlayFinder, optionSelector);
    }

    @Override
    public String toString() {
        return "MatAutocomplete{" + "overlayFinder=" + overlayFinder + ", optionSelector=" + optionSelector
                + ", openOptionsAction=" + openOptionsAction + ", closeOptionsAction=" + closeOptionsAction
                + ", locator=" + locator() + '}';
    }
}
