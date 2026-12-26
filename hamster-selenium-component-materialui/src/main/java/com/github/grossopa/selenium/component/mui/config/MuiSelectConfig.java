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
package com.github.grossopa.selenium.component.mui.config;

import com.github.grossopa.selenium.component.mui.action.CloseOptionsAction;
import com.github.grossopa.selenium.component.mui.action.DefaultCloseOptionsAction;
import com.github.grossopa.selenium.component.mui.action.DefaultOpenOptionsAction;
import com.github.grossopa.selenium.component.mui.action.OpenOptionsAction;
import com.github.grossopa.selenium.component.mui.v4.inputs.MuiSelect;
import org.apache.commons.lang3.builder.Builder;
import org.openqa.selenium.By;

import jakarta.annotation.Nullable;
import java.util.Objects;
import java.util.function.Supplier;

import static java.util.Objects.requireNonNull;
import static org.apache.commons.lang3.StringUtils.defaultIfBlank;

/**
 * The configuration for {@link MuiSelect}.
 *
 * @author Jack Yin
 * @since 1.6
 */
public class MuiSelectConfig {

    private final String optionValueAttribute;
    private final By optionsLocator;
    private final OpenOptionsAction openOptionsAction;
    private final CloseOptionsAction closeOptionsAction;
    private final boolean isMultiple;

    /**
     * Constructs an instance, all params are required.
     *
     * @param optionsLocator the options locator
     * @param optionValueAttribute the option value attribute name
     * @param openOptionsAction the action to open the options
     * @param closeOptionsAction the action to close the options
     * @param isMultiple whether the component supports multiple selection
     */
    public MuiSelectConfig(By optionsLocator, String optionValueAttribute, OpenOptionsAction openOptionsAction,
            CloseOptionsAction closeOptionsAction, boolean isMultiple) {
        requireNonNull(optionsLocator);
        requireNonNull(optionValueAttribute);
        requireNonNull(openOptionsAction);
        requireNonNull(closeOptionsAction);

        this.optionsLocator = optionsLocator;
        this.optionValueAttribute = optionValueAttribute;
        this.openOptionsAction = openOptionsAction;
        this.closeOptionsAction = closeOptionsAction;
        this.isMultiple = isMultiple;
    }

    /**
     * Gets the option value attribute configuration, the default value is "data-value".
     *
     * @return the name of option value attribute
     */
    public String getOptionValueAttribute() {
        return optionValueAttribute;
    }

    /**
     * Gets the locator for locating the popup options. {@link MuiSelect} will first locate the popover element then use
     * the locator for finding the option elements. Use {@code * By.className("MuiMenuItem-root")} if the MuiSelect code
     * is copied from Material UI official website.
     *
     * @return the locator for locating the popup options.
     */
    public By getOptionsLocator() {
        return optionsLocator;
    }

    /**
     * Gets the action to open the options layer, default value is {@link DefaultOpenOptionsAction}
     *
     * @return the action to open the options layer
     */
    public OpenOptionsAction getOpenOptionsAction() {
        return openOptionsAction;
    }

    /**
     * Gets the action to close the options layer, default value is {@link DefaultCloseOptionsAction}
     *
     * @return the action to close the options layer
     */
    public CloseOptionsAction getCloseOptionsAction() {
        return closeOptionsAction;
    }

    /**
     * whether the select component allows multiple selection, default value is false.
     *
     * @return whether the select component allows multiple selection
     */
    public boolean isMultiple() {
        return isMultiple;
    }

    /**
     * Creates the builder.
     *
     * @param optionsLocator the locator for locating the popup options. {@link MuiSelect} will first locate the popover
     * element then use the locator for finding the option elements. Use {@code By.className("MuiMenuItem-root")} if the
     * MuiSelect code is copied from Material UI official website.
     * @return the newly created builder instance
     */
    public static MuiSelectConfigBuilder builder(By optionsLocator) {
        return new MuiSelectConfigBuilder(optionsLocator);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MuiSelectConfig that)) {
            return false;
        }
        return isMultiple == that.isMultiple && Objects.equals(optionValueAttribute, that.optionValueAttribute)
                && Objects.equals(optionsLocator, that.optionsLocator) && Objects.equals(openOptionsAction,
                that.openOptionsAction) && Objects.equals(closeOptionsAction, that.closeOptionsAction);
    }

    @Override
    public int hashCode() {
        return Objects.hash(optionValueAttribute, optionsLocator, openOptionsAction, closeOptionsAction, isMultiple);
    }

    @Override
    public String toString() {
        return "MuiSelectConfig{" + "optionValueAttribute='" + optionValueAttribute + '\'' + ", optionsLocator="
                + optionsLocator + ", openOptionsAction=" + openOptionsAction + ", closeOptionsAction="
                + closeOptionsAction + ", isMultiple=" + isMultiple + '}';
    }

    /**
     * The builder for {@link MuiSelectConfig}.
     *
     * @author Jack Yin
     * @since 1.6
     */
    public static class MuiSelectConfigBuilder implements Builder<MuiSelectConfig> {
        private final By optionsLocator;

        private String optionValueAttribute;
        private OpenOptionsAction openOptionsAction;
        private CloseOptionsAction closeOptionsAction;
        private boolean isMultiple = false;

        /**
         * Constructs an instance with options locator.
         *
         * @param optionsLocator the locator for locating the popup options. {@link MuiSelect} will first locate the
         * popover element then * use the locator for finding the option elements. Use {@code
         * By.className("MuiMenuItem-root")} if the MuiSelect code is copied from Material UI official website.
         */
        public MuiSelectConfigBuilder(By optionsLocator) {
            requireNonNull(optionsLocator);
            this.optionsLocator = optionsLocator;
        }

        /**
         * Sets the value attribute of each option item
         *
         * @param optionValueAttribute the option value attribute, by default it is "data-value".
         * @return this builder instance
         */
        public MuiSelectConfigBuilder optionValueAttribute(@Nullable String optionValueAttribute) {
            this.optionValueAttribute = optionValueAttribute;
            return this;
        }

        /**
         * Sets the action to open the options.
         *
         * @param openOptionsAction the action to open the options layer, default value is {@link
         * DefaultOpenOptionsAction}
         * @return this builder instance
         */
        public MuiSelectConfigBuilder openOptionsAction(OpenOptionsAction openOptionsAction) {
            this.openOptionsAction = openOptionsAction;
            return this;
        }

        /**
         * Sets the action to close the options.
         *
         * @param closeOptionsAction the action to close the options layer, default value is {@link
         * DefaultCloseOptionsAction}
         * @return this builder instance
         */
        public MuiSelectConfigBuilder closeOptionsAction(CloseOptionsAction closeOptionsAction) {
            this.closeOptionsAction = closeOptionsAction;
            return this;
        }

        /**
         * As of current Material UI version there is no flags indicates whether the component is single or multiple
         * select. So developers should set their own isMultiple flag in the configuration.
         *
         * @param isMultiple whether the select component allows multiple selection, default value is false.
         * @return this builder instance
         */
        public MuiSelectConfigBuilder multiple(boolean isMultiple) {
            this.isMultiple = isMultiple;
            return this;
        }

        @Override
        public MuiSelectConfig build() {
            String optionValueAttributeVal = defaultIfBlank(this.optionValueAttribute, "data-value");
            OpenOptionsAction openOptionsActionVal = getIfNull(this.openOptionsAction,
                    DefaultOpenOptionsAction::new);
            CloseOptionsAction closeOptionsActionVal = getIfNull(this.closeOptionsAction,
                    DefaultCloseOptionsAction::new);

            return new MuiSelectConfig(this.optionsLocator, optionValueAttributeVal, openOptionsActionVal,
                    closeOptionsActionVal, this.isMultiple);
        }

        private <T> T getIfNull(T object, Supplier<T> supplier) {
            if (object == null) {
                return supplier.get();
            }
            return object;
        }
    }
}
