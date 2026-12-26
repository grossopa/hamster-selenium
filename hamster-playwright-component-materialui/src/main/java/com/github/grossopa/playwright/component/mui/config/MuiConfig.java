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
package com.github.grossopa.playwright.component.mui.config;

import static com.github.grossopa.utils.consts.HtmlConstants.CLASS;

import com.github.grossopa.playwright.component.mui.MuiVersion;
import com.github.grossopa.playwright.core.WebComponent;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * The root configuration for Material UI components in Playwright.
 *
 * <p>This class provides configuration options for customizing the behavior of Material UI components,
 * including CSS prefixes, version settings, and overlay paths.</p>
 *
 * @author Jack Yin
 * @since 1.12
 */
public class MuiConfig {

    /**
     * The MUI version
     */
    private MuiVersion version = MuiVersion.V4;

    /**
     * Default CSS prefix by Material UI framework
     */
    private String cssPrefix = "Mui";

    @SuppressWarnings("java:S1075")
    private String overlayAbsolutePath = "/html/body";

    /**
     * The overlays are displayed in the root level of React applications, this attribute helps to locate the container
     * of the overlays such as Modal, Dialog, etc.
     *
     * <p>The default value is {@code /html/body}.</p>
     *
     * @param overlayAbsolutePath the new overlay absolute path to set
     */
    public void setOverlayAbsolutePath(String overlayAbsolutePath) {
        this.overlayAbsolutePath = overlayAbsolutePath;
    }

    /**
     * The overlays are displayed in the root level of React applications, this attribute helps to locate the container
     * of the overlays such as Modal, Dialog, etc.
     *
     * <p>The default value is {@code /html/body}.</p>
     *
     * @return the overlay absolute xpath.
     */
    public String getOverlayAbsolutePath() {
        return overlayAbsolutePath;
    }

    /**
     * Builds the root component CSS name from the component name.
     *
     * @param componentName the component name in camel format
     * @return the built CSS class name
     */
    public String getRootCss(String componentName) {
        return cssPrefix + componentName + "-root";
    }

    /**
     * Gets the modals class list: Drawer, Dialog, Popover, Pager, and Menu.
     *
     * @return the modals class list
     */
    public Set<String> getModalClasses() {
        Set<String> classes = new HashSet<>();
        classes.add(getRootCss("Drawer"));
        classes.add(getRootCss("Dialog"));
        classes.add(getRootCss("Popover"));
        classes.add(getRootCss("Pager"));
        classes.add(getRootCss("Menu"));
        return classes;
    }

    /**
     * Gets the CSS prefix
     *
     * @return the CSS prefix
     */
    public String getCssPrefix() {
        return cssPrefix;
    }

    /**
     * Sets the global CSS prefix
     *
     * @param cssPrefix the global CSS prefix
     */
    public void setCssPrefix(String cssPrefix) {
        this.cssPrefix = cssPrefix;
    }

    /**
     * Gets the MUI version
     *
     * @return the MUI version
     */
    public MuiVersion getVersion() {
        return version;
    }

    /**
     * Sets the MUI version
     *
     * @param version the MUI version
     */
    public void setVersion(MuiVersion version) {
        this.version = version;
    }

    /**
     * For locating the thumb element of the Slider.
     *
     * @return the CSS selector for Slider thumb
     */
    public String sliderThumbLocator() {
        return "." + cssPrefix + "Slider-thumb";
    }

    /**
     * Checks whether the component has the checked CSS class present.
     *
     * @param component the component to check
     * @return whether the checked CSS presents
     */
    public boolean isChecked(WebComponent component) {
        if (component == null) {
            return false;
        }
        String className = component.getAttribute(CLASS);
        return className != null && className.contains(getIsCheckedCss());
    }

    /**
     * Checks whether the component has the selected CSS class present.
     *
     * @param component the component to check
     * @return whether the selected CSS presents
     */
    public boolean isSelected(WebComponent component) {
        if (component == null) {
            return false;
        }
        String className = component.getAttribute(CLASS);
        return className != null && className.contains(getIsSelectedCss());
    }

    /**
     * Checks whether the component has the disabled CSS class present.
     *
     * @param component the component to check
     * @return whether the disabled CSS presents
     */
    public boolean isDisabled(WebComponent component) {
        if (component == null) {
            return true;
        }
        String className = component.getAttribute(CLASS);
        return className != null && className.contains(getIsDisabledCss());
    }

    /**
     * Gets the isChecked CSS. Default value is "Mui-checked"
     *
     * @return the isChecked CSS
     */
    public String getIsCheckedCss() {
        return cssPrefix + "-checked";
    }

    /**
     * Gets the isSelected CSS. Default value is "Mui-selected"
     *
     * @return the isSelected CSS
     */
    public String getIsSelectedCss() {
        return cssPrefix + "-selected";
    }

    /**
     * Gets the isDisabled CSS. Default value is "Mui-disabled"
     *
     * @return the isDisabled CSS
     */
    public String getIsDisabledCss() {
        return cssPrefix + "-disabled";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MuiConfig muiConfig)) {
            return false;
        }
        return version == muiConfig.version &&
                Objects.equals(cssPrefix, muiConfig.cssPrefix) &&
                Objects.equals(overlayAbsolutePath, muiConfig.overlayAbsolutePath);
    }

    @Override
    public int hashCode() {
        return Objects.hash(version, cssPrefix, overlayAbsolutePath);
    }

    @Override
    public String toString() {
        return "MuiConfig{" +
                "version=" + version +
                ", cssPrefix='" + cssPrefix + '\'' +
                ", overlayAbsolutePath='" + overlayAbsolutePath + '\'' +
                '}';
    }
}
