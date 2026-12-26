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
package com.github.grossopa.selenium.component.mui.v4.lab;

import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.component.mui.action.CloseOptionsAction;
import com.github.grossopa.selenium.component.mui.action.OpenOptionsAction;
import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.component.mui.v4.AbstractMuiComponent;
import com.github.grossopa.selenium.component.mui.exception.OptionNotClosedException;
import com.github.grossopa.selenium.component.mui.v4.finder.MuiModalFinder;
import com.github.grossopa.selenium.component.mui.v4.inputs.MuiButton;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.core.component.api.DelayedSelect;
import com.github.grossopa.selenium.core.component.api.Select;
import com.github.grossopa.selenium.core.locator.By2;
import com.github.grossopa.selenium.core.util.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import jakarta.annotation.Nullable;
import java.util.*;

import static com.github.grossopa.selenium.component.mui.MuiVersion.V4;
import static com.github.grossopa.selenium.component.mui.MuiVersion.V5;
import static com.github.grossopa.utils.consts.HtmlConstants.CLASS;
import static org.apache.commons.lang3.ObjectUtils.getIfNull;
import static com.github.grossopa.selenium.component.mui.MuiVersion.V6;
import static org.apache.commons.lang3.Strings.CS;

/**
 * The autocomplete is a normal text input enhanced by a panel of suggested options.
 *
 * @author Jack Yin
 * @see <a href="https://material-ui.com/components/autocomplete/">https://material-ui.com/components/autocomplete/</a>
 * @since 1.3
 */
public class MuiAutocomplete extends AbstractMuiComponent implements Select, DelayedSelect {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "Autocomplete";

    /**
     * The inner input component name
     */
    public static final String INPUT_NAME = "Autocomplete-inputRoot";

    private final MuiModalFinder modalFinder;
    private final By optionLocator;
    private final OpenOptionsAction openOptionsAction;
    private final CloseOptionsAction closeOptionsAction;
    private final MuiAutocompleteTagLocators tagLocators;

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI configuration
     */
    public MuiAutocomplete(WebElement element, ComponentWebDriver driver, MuiConfig config) {
        this(element, driver, config, null, null, null, null);
    }

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI configuration
     * @param optionLocator optional, the locator for finding the option
     */
    public MuiAutocomplete(WebElement element, ComponentWebDriver driver, MuiConfig config,
            @Nullable By optionLocator) {
        this(element, driver, config, optionLocator, null, null, null);
    }

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI configuration
     * @param optionLocator optional, the locator for finding the option
     * @param tagLocators optional for the multiple value tag locators
     */
    public MuiAutocomplete(WebElement element, ComponentWebDriver driver, MuiConfig config, @Nullable By optionLocator,
            @Nullable MuiAutocompleteTagLocators tagLocators) {
        this(element, driver, config, optionLocator, tagLocators, null, null);
    }

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI configuration
     * @param optionLocator optional, the locator for finding the option
     * @param tagLocators optional for the multiple value tag locators
     * @param openOptionsAction the action to open the options
     * @param closeOptionsAction the action to close the options
     */
    public MuiAutocomplete(WebElement element, ComponentWebDriver driver, MuiConfig config, @Nullable By optionLocator,
            @Nullable MuiAutocompleteTagLocators tagLocators, @Nullable OpenOptionsAction openOptionsAction,
            @Nullable CloseOptionsAction closeOptionsAction) {
        super(element, driver, config);
        this.modalFinder = new MuiModalFinder(driver, config);
        this.optionLocator = getIfNull(optionLocator, () -> By.className(config.getCssPrefix() + "Autocomplete-option"));
        this.tagLocators = getIfNull(tagLocators, () -> MuiAutocompleteTagLocators.chipLocators(config));
        this.openOptionsAction = getIfNull(openOptionsAction, () -> (component, d) -> getInput().click());
        this.closeOptionsAction = getIfNull(closeOptionsAction,
                () -> (component, options, d) -> getInput().sendKeys(Keys.ESCAPE));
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
    public boolean isEnabled() {
        return !config.isDisabled(this.findComponent(By.className(config.getCssPrefix() + INPUT_NAME)));
    }

    /**
     * Whether the AutoComplete is readonly or not.
     *
     * @return the AutoComplete is readonly or not.
     */
    public boolean isReadOnly() {
        return SeleniumUtils.isTrueAttribute(getInput(), "readonly");
    }

    /**
     * Whether the autocomplete is loading.
     *
     * @return true if the autocomplete is loading the data from backend.
     */
    public boolean isLoading() {
        WebComponent overlay = this.tryLocateOverlay();
        if (overlay != null) {
            List<WebComponent> loadings = overlay.findComponents(
                    By.className(config.getCssPrefix() + "Autocomplete-loading"));
            return !loadings.isEmpty() && loadings.get(0).isDisplayed();
        }
        return false;
    }

    /**
     * Finds the input component within the Autocomplete.
     *
     * @return the input component within the Autocomplete.
     */
    public WebComponent getLabel() {
        return this.findComponent(By.tagName("label"));
    }

    /**
     * Finds the input component within the Autocomplete.
     *
     * @return the input component within the Autocomplete.
     */
    public WebComponent getInput() {
        return this.findComponent(By.tagName("input"));
    }

    /**
     * Finds the clear button, note the button might be not interactable if it's not shown.
     *
     * @return the clear button
     */
    public MuiButton getClearButton() {
        return findComponentAs(By.className(config.getCssPrefix() + "Autocomplete-clearIndicator"),
                c -> new MuiButton(c, driver, config));
    }

    /**
     * Finds the popup button, note the button might be not interactable if it's not shown.
     *
     * @return the popup button
     */
    public MuiButton getPopupButton() {
        return findComponentAs(By.className(config.getCssPrefix() + "Autocomplete-popupIndicator"),
                c -> new MuiButton(c, driver, config));
    }

    @Override
    public List<WebComponent> getOptions2() {
        WebComponent overlay = openOptions();
        return overlay.findComponents(optionLocator);
    }

    @Override
    public List<WebComponent> getOptions2(Long delayInMillis) {
        WebComponent overlay = openOptions(delayInMillis);
        return overlay.findComponents(optionLocator);
    }

    /**
     * The selected options within the body, this method will only work under Multiple values model.
     *
     * @return the selected {@link MuiAutocompleteTag} components.
     */
    @Override
    public List<WebComponent> getAllSelectedOptions2() {
        return new ArrayList<>(getVisibleTags());
    }

    /**
     * Gets the selected Options within the body, however the delay is not necessary as the tags are always displaying.
     * use {@link #getAllSelectedOptions2()} instead.
     *
     * @param delayInMillis no-use, the delays in milliseconds
     * @return the found tags
     */
    @Override
    public List<WebComponent> getAllSelectedOptions2(Long delayInMillis) {
        return getAllSelectedOptions2();
    }


    @Override
    public WebComponent openOptions() {
        return openOptions(0L);
    }

    @Override
    public WebComponent openOptions(Long delayInMillis) {
        WebComponent overlay = tryLocateOverlay();
        if (overlay != null) {
            return overlay;
        }

        WebComponent input = this.getInput();
        if (!input.isFocused()) {
            // Make sure the input is focused so we have only one overlay there
            driver.moveTo(input);
        }

        this.openOptionsAction.open(this, driver);

        if (delayInMillis > 0L) {
            WebDriverWait wait = driver.createWait(delayInMillis);
            overlay = wait.until(d -> tryLocateOverlay());
        } else {
            overlay = tryLocateOverlay();
        }

        if (overlay == null) {
            throw new NoSuchElementException("Failed to open overlay for element:" + this);
        }
        return overlay;
    }

    @Override
    public void closeOptions() {
        closeOptions(0L);
    }

    @Override
    public void closeOptions(Long delayInMillis) {
        WebComponent overlay = tryLocateOverlay();
        if (overlay == null) {
            return;
        }

        closeOptionsAction.close(this, getOptions2(), driver);
        if (delayInMillis > 0L) {
            WebDriverWait wait = driver.createWait(delayInMillis);
            wait.until(d -> tryLocateOverlay() == null);
        } else {
            overlay = tryLocateOverlay();
            if (overlay != null && overlay.isDisplayed()) {
                throw new OptionNotClosedException("Autocomplete Popover is not properly closed");
            }
        }
    }

    @Override
    public boolean isMultiple() {
        return true;
    }

    @Override
    public WebElement getFirstSelectedOption() {
        return getFirstSelectedOption(0L);
    }

    @Override
    public WebElement getFirstSelectedOption(Long delayInMillis) {
        List<WebComponent> selectedOptions = getAllSelectedOptions2(delayInMillis);
        return selectedOptions.isEmpty() ? null : selectedOptions.get(0);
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
    public void selectByIndex(int index) {
        selectByIndex(index, 0L);
    }

    @Override
    public void selectByIndex(int index, Long delayInMillis) {
        WebComponent component = getOptions2(delayInMillis).get(index);
        component.click();
    }

    @Override
    public void selectByValue(String value) {
        selectByVisibleText(value);
    }

    @Override
    public void selectByValue(String value, Long delayInMillis) {
        selectByVisibleText(value, delayInMillis);
    }

    @Override
    @SuppressWarnings("java:S6212")
    public void deselectAll() {
        int index = 0;
        List<MuiAutocompleteTag> options;
        // refreshes the visible tags for each while loop as all components will be recreated after removing an element.
        while ((options = getVisibleTags()).size() > index) {
            if (!options.get(index).isEnabled()) {
                // skip disabled
                index++;
                continue;
            }
            options.get(index).getDeleteButton().click();
        }
    }


    @Override
    public void deselectAll(Long delayInMillis) {
        deselectAll();
    }

    @Override
    public void deselectByValue(String value) {
        List<MuiAutocompleteTag> options = getVisibleTags();
        for (MuiAutocompleteTag option : options) {
            if (CS.equals(value, option.getValue())) {
                option.getDeleteButton().click();
                // return here as all components will be recreated after removing the element that caused
                // the options are not valid after deletion. A potential side effect is that the deselect action
                // will only remove one element (e.g. duplicated value).
                return;
            }
        }
    }


    @Override
    public void deselectByValue(String value, Long delayInMillis) {
        deselectByValue(value);
    }

    @Override
    public void deselectByIndex(int index) {
        List<MuiAutocompleteTag> options = getVisibleTags();
        options.get(index).getDeleteButton().click();
    }

    @Override
    public void deselectByIndex(int index, Long delayInMillis) {
        deselectByIndex(index);
    }

    @Override
    public void deselectByVisibleText(String text) {
        List<MuiAutocompleteTag> options = getVisibleTags();
        for (MuiAutocompleteTag option : options) {
            if (CS.equals(text, option.getLabel())) {
                option.getDeleteButton().click();
                // return here as all components will be recreated after removing the element that caused
                // the options are not valid after deletion. A potential side effect is that the deselect action
                // will only remove one element (e.g. duplicated visible text).
                return;
            }
        }
    }

    @Override
    public void deSelectByContainsVisibleText(String text) {
        List<MuiAutocompleteTag> options = getVisibleTags();
        for (MuiAutocompleteTag option : options) {
            if (CS.contains(option.getLabel(), text)) {
                option.getDeleteButton().click();
                // return here as all components will be recreated after removing the element that caused
                // the options are not valid after deletion. A potential side effect is that the deselect action
                // will only remove one element (e.g. duplicated visible text).
                return;
            }
        }
    }

    @Override
    public void deselectByVisibleText(String text, Long delayInMillis) {
        deselectByVisibleText(text);
    }

    @Override
    public void deSelectByContainsVisibleText(String text, Long delayInMillis) {
        deSelectByContainsVisibleText(text);
    }

    /**
     * Whether there is no options.
     *
     * @return true if there is no options and "No Options" is shown.
     */
    public boolean isNoOptions() {
        WebComponent overlay = this.openOptions();
        List<WebComponent> noOptions = overlay.findComponents(
                By.className(config.getCssPrefix() + "Autocomplete-noOptions"));
        return !noOptions.isEmpty();
    }

    @Nullable
    private WebComponent tryLocateOverlay() {
        List<WebComponent> overlays = modalFinder.findOverlays(Set.of(config.getCssPrefix() + "Autocomplete-popper"),
                false);
        if (overlays.isEmpty()) {
            // try to locate the next sibling if disablePortal is set to true
            overlays = this.findComponents(By2.axesBuilder().followingSibling("div").attr(CLASS)
                            .contains(config.getCssPrefix() + "Autocomplete-popperDisablePortal").build()
                    //        By.xpath("following-sibling::div[contains(@class,\"MuiAutocomplete-popperDisablePortal\")]")
            );
        }
        return overlays.isEmpty() ? null : overlays.get(0);
    }

    private List<MuiAutocompleteTag> getVisibleTags() {
        return this.findComponent(By.className(config.getCssPrefix() + INPUT_NAME))
                .findComponentsAs(By.className(config.getCssPrefix() + MuiAutocompleteTag.COMPONENT_NAME),
                        c -> new MuiAutocompleteTag(c, driver, config, tagLocators));
    }

    /**
     * Gets the modal finder for locating the popup modal / overlay.
     *
     * @return the modal finder instance.
     */
    public MuiModalFinder getModalFinder() {
        return modalFinder;
    }

    /**
     * Gets the option locator.
     *
     * @return the option locator.
     */
    public By getOptionLocator() {
        return optionLocator;
    }

    /**
     * Gets the action for open the options.
     *
     * @return the action for open the options.
     */
    public OpenOptionsAction getOpenOptionsAction() {
        return openOptionsAction;
    }

    /**
     * Gets the action for closing the options.
     *
     * @return the action for closing the options.
     */
    public CloseOptionsAction getCloseOptionsAction() {
        return closeOptionsAction;
    }

    /**
     * Gets the locators for tag component.
     *
     * @return the locators for tag component.
     */
    public MuiAutocompleteTagLocators getTagLocators() {
        return tagLocators;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MuiAutocomplete that)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        return modalFinder.equals(that.modalFinder) && optionLocator.equals(that.optionLocator)
                && openOptionsAction.equals(that.openOptionsAction) && closeOptionsAction.equals(
                that.closeOptionsAction) && tagLocators.equals(that.tagLocators);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), modalFinder, optionLocator, openOptionsAction, closeOptionsAction,
                tagLocators);
    }

    @Override
    public String toString() {
        return "MuiAutocomplete{" + "modalFinder=" + modalFinder + ", optionLocator=" + optionLocator
                + ", openOptionsAction=" + openOptionsAction + ", closeOptionsAction=" + closeOptionsAction
                + ", tagLocators=" + tagLocators + '}';
    }
}
