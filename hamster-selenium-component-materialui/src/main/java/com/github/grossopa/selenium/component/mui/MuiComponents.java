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

package com.github.grossopa.selenium.component.mui;

import com.github.grossopa.selenium.component.mui.action.CloseOptionsAction;
import com.github.grossopa.selenium.component.mui.action.OpenOptionsAction;
import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.component.mui.config.MuiSelectConfig;
import com.github.grossopa.selenium.component.mui.exception.InvalidVersionException;
import com.github.grossopa.selenium.component.mui.v4.core.MuiGrid;
import com.github.grossopa.selenium.component.mui.v4.datadisplay.*;
import com.github.grossopa.selenium.component.mui.v4.feedback.*;
import com.github.grossopa.selenium.component.mui.v4.finder.MuiModalFinder;
import com.github.grossopa.selenium.component.mui.v4.inputs.*;
import com.github.grossopa.selenium.component.mui.v4.lab.MuiAutocomplete;
import com.github.grossopa.selenium.component.mui.v4.lab.MuiAutocompleteTagLocators;
import com.github.grossopa.selenium.component.mui.v4.lab.MuiPagination;
import com.github.grossopa.selenium.component.mui.v4.lab.MuiPaginationLocators;
import com.github.grossopa.selenium.component.mui.v4.navigation.*;
import com.github.grossopa.selenium.component.mui.v4.pickers.MuiPickersDialog;
import com.github.grossopa.selenium.component.mui.v4.surfaces.MuiAppBar;
import com.github.grossopa.selenium.component.mui.v4.surfaces.MuiPager;
import com.github.grossopa.selenium.component.mui.v5.datetime.MuiCalendarPicker;
import com.github.grossopa.selenium.component.mui.v5.datetime.MuiCalendarPicker.ViewType;
import com.github.grossopa.selenium.component.mui.v5.datetime.MuiDatePickerFormField;
import com.github.grossopa.selenium.component.mui.v5.datetime.sub.MuiMonthPicker;
import com.github.grossopa.selenium.component.mui.v5.inputs.MuiCheckboxV5;
import com.github.grossopa.selenium.component.mui.v5.inputs.MuiSliderV5;
import com.github.grossopa.selenium.component.mui.v5.inputs.MuiSwitchV5;
import com.github.grossopa.selenium.core.component.AbstractComponents;
import com.github.grossopa.selenium.core.component.WebComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import jakarta.annotation.Nullable;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import static com.github.grossopa.selenium.component.mui.MuiVersion.V4;
import static com.github.grossopa.selenium.component.mui.MuiVersion.V5;
import static com.google.common.collect.Lists.newArrayList;
import static java.util.Objects.requireNonNull;

/**
 * Contains the definition of Material UI components.
 *
 * <p>This class serves as the main entry point for creating and working with Material UI components
 * in web automation tests. It provides factory methods for creating all supported MUI component types
 * for both v4 and v5 versions of the library.</p>
 *
 * <p>The class is organized by component categories following the Material UI documentation structure:
 * <ul>
 *   <li><strong>Inputs:</strong> Buttons, TextFields, Selects, Checkboxes, Switches, Sliders, etc.</li>
 *   <li><strong>Data Display:</strong> Lists, Tables, Chips, Avatars, Icons, etc.</li>
 *   <li><strong>Feedback:</strong> Dialogs, Snackbars, Backdrops, Progress indicators, etc.</li>
 *   <li><strong>Navigation:</strong> Tabs, Menus, Drawers, Breadcrumbs, etc.</li>
 *   <li><strong>Layout:</strong> Grids, Containers, Paper, etc.</li>
 *   <li><strong>Surfaces:</strong> AppBars, Toolbars, Cards, etc.</li>
 *   <li><strong>Pickers:</strong> Date/time pickers and related components</li>
 *   <li><strong>Lab Components:</strong> Experimental and lab components like Autocomplete</li>
 * </ul>
 *
 * <p>Key features:
 * <ul>
 *   <li><strong>Version Support:</strong> Supports both MUI v4 and v5 with version-specific implementations</li>
 *   <li><strong>Configuration:</strong> Customizable behavior through {@link MuiConfig} and related config classes</li>
 *   <li><strong>Actions:</strong> Specialized actions for complex interactions like opening/closing options</li>
 *   <li><strong>Finders:</strong> Specialized finders for locating modals and other overlay components</li>
 *   <li><strong>Validation:</strong> Built-in validation to ensure components match expected MUI patterns</li>
 * </ul>
 *
 * <p>Example usage:
 * <pre>{@code
 * // Create MUI components instance
 * MuiComponents mui = MuiComponents.mui();
 * 
 * // Find and interact with a button
 * MuiButton button = mui.findComponentAs(ByRole.button(), MuiComponents.mui()::toButton);
 * button.click();
 * 
 * // Work with selects
 * MuiSelect select = mui.toSelect(element);
 * select.selectOptionByIndex(2);
 * 
 * // Work with dialogs
 * MuiDialog dialog = mui.toDialog(element);
 * dialog.close();
 * 
 * // Configure with custom settings
 * MuiConfig config = new MuiConfig();
 * config.setButtonComponentVersion(V5);
 * MuiComponents muiV5 = new MuiComponents(config);
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.0
 * @see MuiConfig
 * @see MuiVersion
 * @see WebComponent
 */
@SuppressWarnings({"java:S1188", "java:S1401"})
public class MuiComponents extends AbstractComponents {

    private final MuiConfig config;

    /**
     * Constructs an instance with default {@link MuiConfig}.
     */
    public MuiComponents() {
        this(new MuiConfig());
    }

    /**
     * Constructs an instance with provided {@link MuiConfig}.
     *
     * @param config the MUI configuration instance
     */
    public MuiComponents(MuiConfig config) {
        this.config = requireNonNull(config);
    }

    /**
     * Creates an instance of {@link MuiComponents} with default {@link MuiConfig}.
     *
     * @return the newly created instance with default {@link MuiConfig}.
     */
    public static MuiComponents mui() {
        return new MuiComponents();
    }

    /**
     * Creates an instance of {@link MuiComponents} with {@link MuiConfig} for Material UI version v5.
     *
     * @return the newly created instance with {@link MuiConfig} for Material UI version v5
     */
    public static MuiComponents muiV5() {
        MuiConfig config = new MuiConfig();
        config.setVersion(V5);
        return new MuiComponents(config);
    }

    /**
     * Creates an instance of {@link MuiComponents} with given {@link MuiConfig}.
     *
     * @param config the config instance
     * @return the instance of {@link MuiComponents} with given {@link MuiConfig}.
     */
    public static MuiComponents mui(MuiConfig config) {
        return new MuiComponents(config);
    }

    // Inputs Components

    /**
     * Wraps the current {@link WebComponent} to {@link MuiAutocomplete}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have css class "MuiAutocomplete-root".
     * </p>
     *
     * @return the wrapped {@link MuiAutocomplete} instance on the given component
     */
    public MuiAutocomplete toAutocomplete() {
        return create(() -> new MuiAutocomplete(component, driver, config),
                () -> new MuiAutocomplete(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiAutocomplete} with customized optionLocator.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have css class "MuiAutocomplete-root".
     * </p>
     *
     * @param optionLocator the option locator for finding the option elements
     * @return the wrapped {@link MuiAutocomplete} instance on the given component
     */
    public MuiAutocomplete toAutocomplete(@Nullable By optionLocator) {
        return create(() -> new MuiAutocomplete(component, driver, config, optionLocator),
                () -> new MuiAutocomplete(component, driver, config, optionLocator));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiAutocomplete} with customized optionLocator and tagLocators
     * (for multiple selection feature).
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have css class "MuiAutocomplete-root".
     * </p>
     *
     * @param optionLocator the option locator for finding the option elements
     * @param tagLocators the tag locators for finding the selected option elements
     * @return the wrapped {@link MuiAutocomplete} instance on the given component
     */
    public MuiAutocomplete toAutocomplete(@Nullable By optionLocator,
            @Nullable MuiAutocompleteTagLocators tagLocators) {
        return create(() -> new MuiAutocomplete(component, driver, config, optionLocator, tagLocators),
                () -> new MuiAutocomplete(component, driver, config, optionLocator, tagLocators));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiAutocomplete} with customized optionLocator, tagLocators (for
     * multiple selection feature), and actions for opening and closing the options.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have css class "MuiAutocomplete-root".
     * </p>
     *
     * @param optionLocator the option locator for finding the option elements
     * @param tagLocators the tag locators for finding the selected option elements
     * @param openOptionsAction the customized open options action
     * @param closeOptionsAction the customized close options action
     * @return the wrapped {@link MuiAutocomplete} instance on the given component
     */
    public MuiAutocomplete toAutocomplete(@Nullable By optionLocator, @Nullable MuiAutocompleteTagLocators tagLocators,
            @Nullable OpenOptionsAction openOptionsAction, @Nullable CloseOptionsAction closeOptionsAction) {
        return create(
                () -> new MuiAutocomplete(component, driver, config, optionLocator, tagLocators, openOptionsAction,
                        closeOptionsAction),
                () -> new MuiAutocomplete(component, driver, config, optionLocator, tagLocators, openOptionsAction,
                        closeOptionsAction));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiButton} instance.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have css class "MuiButton-root".
     * </p>
     *
     * @return wrapped {@link MuiButton} instance on the given component
     */
    public MuiButton toButton() {
        return create(() -> new MuiButton(component, driver, config), () -> new MuiButton(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiButtonGroup} instance.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have below structure: {@code
     * <div class="MuiButtonGroup-root">
     *     <div class="MuiButton-root ..."></div>
     *     <div class="MuiButton-root ..."></div>
     *     <div class="MuiButton-root ..."></div>
     * </div>
     * }
     * </p>
     *
     * @return wrapped {@link MuiButtonGroup} instance on the given component
     */
    public MuiButtonGroup toButtonGroup() {
        return create(() -> new MuiButtonGroup(component, driver, config),
                () -> new MuiButtonGroup(component, driver, config));
    }


    /**
     * Wraps the current {@link WebComponent} to {@link MuiCheckbox} instance for {@link MuiVersion#V4} and {@link
     * MuiCheckboxV5} for {@link MuiVersion#V5}. Developer should cast the class to {@link MuiCheckboxV5} for additional
     * APIs such as {@link MuiCheckboxV5#isIndeterminate()}.
     *
     * <p>
     * The {@link WebElement} should have css class "MuiCheckbox-root".
     * </p>
     *
     * @return wrapped {@link MuiCheckbox} instance on the given component
     */
    public MuiCheckbox toCheckbox() {
        return create(() -> new MuiCheckbox(component, driver, config),
                () -> new MuiCheckboxV5(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiFab} instance.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have css class "MuiFab-root".
     * </p>
     *
     * @return wrapped {@link MuiFab} instance on the given component
     */
    public MuiFab toFab() {
        return create(() -> new MuiFab(component, driver, config), () -> new MuiFab(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiRadio}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have css class "MuiRadio-root".
     * </p>
     *
     * @return the wrapped {@link MuiRadio} instance on the given component
     */
    public MuiRadio toRadio() {
        return create(() -> new MuiRadio(component, driver, config), () -> new MuiRadio(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiRadioGroup}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have below structure: {@code
     * <div class="MuiFormGroup-root">
     *     ....
     *     <span class="MuiRadio-root ..."></span>
     *     <span class="MuiRadio-root ..."></span>
     *     <span class="MuiRadio-root ..."></span>
     * </div>
     * }
     * </p>
     *
     * @return the wrapped {@link MuiRadioGroup} instance on the given component
     */
    public MuiRadioGroup toRadioGroup() {
        return create(() -> new MuiRadioGroup(component, driver, config),
                () -> new MuiRadioGroup(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiSelect} instance.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have css class "MuiSelect-root".
     * </p>
     *
     * @param optionLocator the locator for locating the options (NOTE: it is the option element NOT the option
     * container)
     * @return wrapped {@link MuiSelect} instance on the given component
     */
    public MuiSelect toSelect(By optionLocator) {
        return create(() -> new MuiSelect(component, driver, config, MuiSelectConfig.builder(optionLocator).build()),
                () -> new MuiSelect(component, driver, config, MuiSelectConfig.builder(optionLocator).build()));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiSelect} instance.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have css class "MuiSelect-root".
     * </p>
     *
     * @param optionLocator the locator for locating the options (NOTE: it is the option element NOT the option
     * container)
     * @param optionValueAttribute if the option value will be marked somewhere in the element. with this attribute it
     * will make sure {@link MuiSelect#selectByValue(String)} and {@link MuiSelect#deselectByValue(String)} works
     * properly.
     * @return wrapped {@link MuiSelect} instance on the given component
     */
    public MuiSelect toSelect(By optionLocator, String optionValueAttribute) {
        MuiSelectConfig selectConfig = MuiSelectConfig.builder(optionLocator).optionValueAttribute(optionValueAttribute)
                .build();
        return create(() -> new MuiSelect(component, driver, config, selectConfig),
                () -> new MuiSelect(component, driver, config, selectConfig));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiSelect} instance.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiSelect-root".</p>
     *
     * @param optionLocator the locator for locating the options (NOTE: it is the option element NOT the option
     * container)
     * @param configEnrichConsumer allows developer to configure using the builder
     * @return wrapped {@link MuiSelect} instance on the given component
     */
    public MuiSelect toSelect(By optionLocator, Consumer<MuiSelectConfig.MuiSelectConfigBuilder> configEnrichConsumer) {
        MuiSelectConfig.MuiSelectConfigBuilder builder = MuiSelectConfig.builder(optionLocator);
        configEnrichConsumer.accept(builder);
        return create(() -> new MuiSelect(component, driver, config, builder.build()),
                () -> new MuiSelect(component, driver, config, builder.build()));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiSlider} for {@link MuiVersion#V4} and {@link MuiSliderV5} for
     * {@link MuiVersion#V5}
     *
     * <p>The {@link WebElement} should have css class "MuiSlider-root".</p>
     *
     * @return the wrapped {@link MuiSlider} instance on the given component
     */
    public MuiSlider toSlider() {
        return create(() -> new MuiSlider(component, driver, config), () -> new MuiSliderV5(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiSlider} instance with scale function configured. {@link
     * MuiSlider} for {@link MuiVersion#V4} and {@link MuiSliderV5} for {@link MuiVersion#V5}.
     *
     * <p>The {@link WebElement} should have css class "MuiSlider-root".</p>
     *
     * @param inverseScaleFunction the non-null customized inverse scale function
     * @return the wrapped {@link MuiSlider} instance on the given component
     */
    public MuiSlider toSlider(UnaryOperator<Double> inverseScaleFunction) {
        return create(() -> new MuiSlider(component, driver, config, inverseScaleFunction),
                () -> new MuiSliderV5(component, driver, config, inverseScaleFunction));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiSwitch} instance with scale function configured. {@link
     * MuiSwitch} for {@link MuiVersion#V4} and {@link MuiSwitchV5} for {@link MuiVersion#V5}.
     *
     * <p>The {@link WebElement} should have css class "MuiSwitch-root".</p>
     *
     * @return the wrapped {@link MuiSwitch} instance on the given component
     */
    public MuiSwitch toSwitch() {
        return create(() -> new MuiSwitch(component, driver, config), () -> new MuiSwitchV5(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiTextField}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiTextField-root".</p>
     *
     * @return the wrapped {@link MuiTextField} instance on the given component
     */
    public MuiTextField toTextField() {
        return create(() -> new MuiTextField(component, driver, config),
                () -> new MuiTextField(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiNumberField}.
     *
     * <p>It supports Material UI version {@link MuiVersion#V6}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiFormControl-root". The component is a recipe composed
     * from Base UI's NumberField primitive styled with MUI building blocks, providing numeric input with
     * increment and decrement buttons.</p>
     *
     * @return the wrapped {@link MuiNumberField} instance on the given component
     * @since 1.18
     */
    public MuiNumberField toNumberField() {
        return new MuiNumberField(component, driver, config);
    }

    // Data Display Components

    /**
     * Wraps the current {@link WebComponent} to {@link MuiAvatar}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiAvatar-root".</p>
     *
     * @return the wrapped {@link MuiAvatar} instance on the given component
     */
    public MuiAvatar toAvatar() {
        return create(() -> new MuiAvatar(component, driver, config), () -> new MuiAvatar(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiBadge}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiBadge-root".</p>
     *
     * @return the wrapped {@link MuiBadge} instance on the given component
     */
    public MuiBadge toBadge() {
        return create(() -> new MuiBadge(component, driver, config), () -> new MuiBadge(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiChip}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiChip-root".</p>
     *
     * @return the wrapped {@link MuiChip} instance on the given component
     */
    public MuiChip toChip() {
        return create(() -> new MuiChip(component, driver, config), () -> new MuiChip(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiDivider}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiDivider-root".</p>
     *
     * @return the wrapped {@link MuiDivider} instance on the given component
     */
    public MuiDivider toDivider() {
        return create(() -> new MuiDivider(component, driver, config), () -> new MuiDivider(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiList}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiList-root".</p>
     *
     * @return the wrapped {@link MuiList} instance on the given component
     */
    public MuiList toList() {
        return create(() -> new MuiList(component, driver, config), () -> new MuiList(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiListItem}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiListItem-root".</p>
     *
     * @return the wrapped {@link MuiListItem} instance on the given component
     */
    public MuiListItem toListItem() {
        return create(() -> new MuiListItem(component, driver, config),
                () -> new MuiListItem(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiRating}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiRating-root".</p>
     *
     * @return the wrapped {@link MuiRating} instance on the given component
     */
    public MuiRating toRating() {
        return create(() -> new MuiRating(component, driver, config), () -> new MuiRating(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiTable}.
     *
     * <p>It supports Material UI version {@link MuiVersion#V4}, {@link MuiVersion#V5} and {@link MuiVersion#V6}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiTable-root". The underlying DOM structure uses native HTML
     * table elements ({@code <tr>}, {@code <th>}, {@code <td>}) with MUI-specific CSS classes.</p>
     *
     * @return the wrapped {@link MuiTable} instance on the given component
     * @since 1.18
     */
    public MuiTable toTable() {
        return new MuiTable(component, driver, config);
    }

    // Feedback Components

    /**
     * Wraps the current {@link WebComponent} to {@link MuiBackdrop}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiBackdrop-root".</p>
     *
     * @return the wrapped {@link MuiBackdrop} instance on the given component
     */
    public MuiBackdrop toBackdrop() {
        return create(() -> new MuiBackdrop(component, driver, config),
                () -> new MuiBackdrop(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiDialog}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>Using {@link MuiModalFinder#findTopVisibleOverlay()} to locate the top overlay and find the component inside.
     * The {@link WebElement} should have css class "MuiDialog-root".</p>
     *
     * @return the wrapped {@link MuiDialog} instance on the given component
     */
    public MuiDialog toDialog() {
        return create(() -> new MuiDialog(component, driver, config), () -> new MuiDialog(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiSnackbar}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiSnackbar-root".</p>
     *
     * @return the wrapped {@link MuiSnackbar} instance on the given component
     */
    public MuiSnackbar toSnackbar() {
        return create(() -> new MuiSnackbar(component, driver, config),
                () -> new MuiSnackbar(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiSnackbar} with custom auto hide duration for further
     * checking.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiSnackbar-root".</p>
     *
     * @param autoHideDuration the autoHideDuration, should be a little longer than the value set in the component.
     * @return the wrapped {@link MuiSnackbar} instance on the given component
     */
    public MuiSnackbar toSnackbar(long autoHideDuration) {
        return create(() -> new MuiSnackbar(component, driver, config, autoHideDuration),
                () -> new MuiSnackbar(component, driver, config, autoHideDuration));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiCircularProgress}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiCircularProgress-root".</p>
     *
     * @return the wrapped {@link MuiCircularProgress} instance on the given component
     * @since 1.15
     */
    public MuiCircularProgress toCircularProgress() {
        return create(() -> new MuiCircularProgress(component, driver, config),
                () -> new MuiCircularProgress(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiLinearProgress}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiLinearProgress-root".</p>
     *
     * @return the wrapped {@link MuiLinearProgress} instance on the given component
     * @since 1.15
     */
    public MuiLinearProgress toLinearProgress() {
        return create(() -> new MuiLinearProgress(component, driver, config),
                () -> new MuiLinearProgress(component, driver, config));
    }

    // Surfaces Components

    /**
     * Wraps the current {@link WebComponent} to {@link MuiAccordion}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiAccordion-root".</p>
     *
     * @return the wrapped {@link MuiAccordion} instance on the given component
     */
    public MuiAccordion toAccordion() {
        return create(() -> new MuiAccordion(component, driver, config),
                () -> new MuiAccordion(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiAppBar}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiAppBar-root". Note there is usually another layer named
     * "MuiToolbar-root" from the Material UI example. within with contains the actual children.</p>
     *
     * @return the wrapped {@link MuiAppBar} instance on the given component
     */
    public MuiAppBar toAppBar() {
        return create(() -> new MuiAppBar(component, driver, config), () -> new MuiAppBar(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiBottomNavigation}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiBottomNavigation-root".</p>
     *
     * @return the wrapped {@link MuiBottomNavigation} instance on the given component
     */
    public MuiBottomNavigation toBottomNavigation() {
        return create(() -> new MuiBottomNavigation(component, driver, config),
                () -> new MuiBottomNavigation(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiBreadcrumbs}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiBreadcrumbs-root".</p>
     *
     * @return the wrapped {@link MuiBreadcrumbs} instance on the given component
     */
    public MuiBreadcrumbs toBreadcrumbs() {
        return create(() -> new MuiBreadcrumbs(component, driver, config),
                () -> new MuiBreadcrumbs(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiLink}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiLink-root".</p>
     *
     * @return the wrapped {@link MuiLink} instance on the given component
     */
    public MuiLink toLink() {
        return create(() -> new MuiLink(component, driver, config), () -> new MuiLink(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiMenu}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiMenu-root". it is the top layer of the overlay.</p>
     *
     * @return the wrapped {@link MuiMenu} instance on the given component
     */
    public MuiMenu toMenu() {
        return create(() -> new MuiMenu(component, driver, config), () -> new MuiMenu(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiPagination}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiPagination-root". it is the top layer of the overlay.</p>
     *
     * @return the wrapped {@link MuiPagination} instance on the given component
     */
    public MuiPagination toPagination() {
        return create(() -> new MuiPagination(component, driver, config),
                () -> new MuiPagination(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiPagination} with customized button locators
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiPagination-root". it is the top layer of the overlay.</p>
     *
     * @param locators the customized locators for pagination buttons and index
     * @return the wrapped {@link MuiPagination} instance on the given component
     */
    public MuiPagination toPagination(@Nullable MuiPaginationLocators locators) {
        return create(() -> new MuiPagination(component, driver, config, locators),
                () -> new MuiPagination(component, driver, config, locators));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiTabs}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have below structure: {@code
     * <div class="MuiTabs-root">
     *    ....
     *    <button class="MuiTab-root ..."></span>
     *    <button class="MuiTab-root ..."></span>
     *    <button class="MuiTab-root ..."></span>
     * </div>
     * }
     * </p>
     *
     * @return the wrapped {@link MuiTabs} instance on the given component
     */
    public MuiTabs toTabs() {
        return create(() -> new MuiTabs(component, driver, config), () -> new MuiTabs(component, driver, config));
    }

    // Lab Components

    /**
     * Wraps the current {@link WebComponent} to {@link MuiCalendarPicker}.
     *
     * <p>It supports {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have below structure:
     * </p>
     *
     * <pre>
     * {@code
     * <div class="MuiCalendarPicker-root ...">
     *  <div>
     *     <div>
     *       <div class="PrivatePickersFadeTransitionGroup-root ...">October</div>
     *       <div class="PrivatePickersFadeTransitionGroup-root ...">2021</div>
     *       <button class="MuiIconButton-root ..." data-testid="ArrowDropDownIcon">...</button>
     *     </div>
     *     <div>
     *       <button class="MuiIconButton-root ..." title="Previous month"></span>
     *       <button class="MuiIconButton-root ..." title="Next month"></span>
     *     </div>
     *   </div>
     *
     *   <div class="MuiCalendarPicker-viewTransitionContainer ...">
     *     <!-- could either be below snippets or MuiYearPicker if year selection is open -->
     *     <div>
     *       <div>
     *         <span class="MuiTypography-root ...">S</span>
     *         <span class="MuiTypography-root ...">M</span>
     *         <span class="MuiTypography-root ...">T</span>
     *         <span class="MuiTypography-root ...">W</span>
     *         <span class="MuiTypography-root ...">T</span>
     *         <span class="MuiTypography-root ...">F</span>
     *         <span class="MuiTypography-root ...">S</span>
     *       </div>
     *       <div class="PrivatePickersSlideTransition-root">
     *         <div role="grid">
     *           {Array.from(Array(5 or 6).keys()).map(key ->
     *           <div role="row">
     *             Array.from(Array(7).keys()).map(key ->
     *             <div role="cell">
     *               <div class="MuiPickersDay-root ...">${either empty or day number}</div>
     *             </div>)
     *           </div>)}
     *         </div>
     *       </div>
     *   </div>
     * </div>
     * }
     * </pre>
     *
     * @return the wrapped {@link MuiCalendarPicker} instance on the given component
     */
    public MuiCalendarPicker toCalendarPicker() {
        return toCalendarPicker(List.of(ViewType.YEAR, ViewType.DAY));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiCalendarPicker}.
     *
     * <p>It supports {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have below structure:
     * </p>
     *
     * <pre>
     * {@code
     * <div class="MuiCalendarPicker-root ...">
     *  <div>
     *     <div>
     *       <div class="PrivatePickersFadeTransitionGroup-root ...">October</div>
     *       <div class="PrivatePickersFadeTransitionGroup-root ...">2021</div>
     *       <button class="MuiIconButton-root ..." data-testid="ArrowDropDownIcon">...</button>
     *     </div>
     *     <div>
     *       <button class="MuiIconButton-root ..." title="Previous month"></span>
     *       <button class="MuiIconButton-root ..." title="Next month"></span>
     *     </div>
     *   </div>
     *
     *   <div class="MuiCalendarPicker-viewTransitionContainer ...">
     *     <!-- could either be below snippets or MuiYearPicker if year selection is open -->
     *     <div>
     *       <div>
     *         <span class="MuiTypography-root ...">S</span>
     *         <span class="MuiTypography-root ...">M</span>
     *         <span class="MuiTypography-root ...">T</span>
     *         <span class="MuiTypography-root ...">W</span>
     *         <span class="MuiTypography-root ...">T</span>
     *         <span class="MuiTypography-root ...">F</span>
     *         <span class="MuiTypography-root ...">S</span>
     *       </div>
     *       <div class="PrivatePickersSlideTransition-root">
     *         <div role="grid">
     *           {Array.from(Array(5 or 6).keys()).map(key ->
     *           <div role="row">
     *             Array.from(Array(7).keys()).map(key ->
     *             <div role="cell">
     *               <div class="MuiPickersDay-root ...">${either empty or day number}</div>
     *             </div>)
     *           </div>)}
     *         </div>
     *       </div>
     *   </div>
     * </div>
     * }
     * </pre>
     *
     * @param view the view type of the calendar, could be {@link ViewType#YEAR}, {@link ViewType#MONTH} or {@link
     * ViewType#DAY}
     * @return the wrapped {@link MuiCalendarPicker} instance on the given component
     */
    public MuiCalendarPicker toCalendarPicker(List<ViewType> view) {
        return create(() -> {
            throw new VersionNotSupportedException("Version V4 is not supported for MuiCalendarPicker.");
        }, () -> new MuiCalendarPicker(component, driver, config, view));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiMonthPicker}.
     *
     * <p>It supports {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have below structure:
     * </p>
     * <pre>
     * {@code
     * <div class="MuiMonthPicker-root ...">
     *  <button class="PrivatePickersMonth-root ...">Jan</button>
     *  ...
     *  <button class="PrivatePickersMonth-root ...">Dec</button>
     * </div>
     * }
     * </pre>
     *
     * @return the wrapped {@link MuiMonthPicker} instance on the given component
     */
    public MuiMonthPicker toMonthPicker() {
        return create(() -> {
            throw new VersionNotSupportedException("Version V4 is not supported for MuiMonthPicker.");
        }, () -> new MuiMonthPicker(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiDatePickerFormField}.
     *
     * <p>It only supports Material UI {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have below structure: {@code
     * <div class="MuiTextField-root ...">
     *   <div class="MuiInputBase-root ...">
     *     <input .../>
     *     <div ...>
     *       <button class="MuiIconButton-root" aria-label="Choose Date">
     *         <svg data-testid="CalendarIcon">
     *           ...
     *         </svg>
     *       </button>
     *     </div>
     *   </div>
     * </div>
     * }
     * </p>
     *
     * @return the wrapped {@link MuiDatePickerFormField} instance on the given component
     */
    public MuiDatePickerFormField toDatePickerFormField() {
        return create(() -> {
            throw new VersionNotSupportedException("Version V4 is not supported for MuiDatePickerFormField.");
        }, () -> new MuiDatePickerFormField(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiDatePickerFormField} with specific views.
     *
     * <p>It only supports Material UI {@link MuiVersion#V5}.</p>
     *
     * <p>
     * The {@link WebElement} should have below structure: {@code
     * <div class="MuiTextField-root ...">
     *   <div class="MuiInputBase-root ...">
     *     <input .../>
     *     <div ...>
     *       <button class="MuiIconButton-root" aria-label="Choose Date">
     *         <svg data-testid="CalendarIcon">
     *           ...
     *         </svg>
     *       </button>
     *     </div>
     *   </div>
     * </div>
     * }
     * </p>
     * <p>
     *
     * @param views the view type of the calendar, could be {@link ViewType#YEAR}, {@link ViewType#MONTH} and/or {@link
     * ViewType#DAY} should follow the same defined in components in order.
     * @return the wrapped {@link MuiDatePickerFormField} instance on the given component
     */
    public MuiDatePickerFormField toDatePickerFormField(ViewType... views) {
        return create(() -> {
            throw new VersionNotSupportedException("Version V4 is not supported for MuiDatePickerFormField.");
        }, () -> new MuiDatePickerFormField(component, driver, config, newArrayList(views)));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiGrid} instance.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * @return wrapped {@link MuiGrid} instance on the given component
     */
    public MuiGrid toGrid() {

        return new MuiGrid(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiPager}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * @return the wrapped {@link MuiPager} instance on the given component
     */
    public MuiPager toPager() {
        return new MuiPager(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiPickersDialog}.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * @return the wrapped {@link MuiPickersDialog} instance on the given component
     */
    public MuiPickersDialog toPickersDialog() {
        return new MuiPickersDialog(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiStepper} instance.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * <p>The {@link WebElement} should have css class "MuiStepper-root".</p>
     *
     * @return the wrapped {@link MuiStepper} instance on the given component
     */
    public MuiStepper toStepper() {
        return create(() -> new MuiStepper(component, driver, config),
                () -> new MuiStepper(component, driver, config));
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiTooltip} instance.
     *
     * <p>It supports both Material UI version {@link MuiVersion#V4} and {@link MuiVersion#V5}.</p>
     *
     * @return the wrapped {@link MuiTooltip} instance on the given component
     */
    public MuiTooltip toTooltip() {
        return new MuiTooltip(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link MuiMenubar} instance.
     *
     * <p>It supports Material UI version {@link MuiVersion#V6}.</p>
     *
     * <p>The {@link WebElement} should have {@code role="menubar"} attribute. The menubar contains a horizontal list
     * of menu triggers that can open dropdown menus.</p>
     *
     * @return the wrapped {@link MuiMenubar} instance on the given component
     * @since 1.18
     */
    public MuiMenubar toMenubar() {
        return new MuiMenubar(component, driver, config);
    }

    private <T> T create(Supplier<T> v4creatorFunc, Supplier<T> v5creatorFunc) {
        if (config.getVersion() == V4) {
            return v4creatorFunc.get();
        } else if (config.getVersion() == V5) {
            return v5creatorFunc.get();
        }
        throw new InvalidVersionException("Given version is not recognizable. " + config.getVersion());
    }

    /**
     * Gets the Mui configuration
     *
     * @return the Mui configuration
     */
    public MuiConfig getConfig() {
        return config;
    }

}
