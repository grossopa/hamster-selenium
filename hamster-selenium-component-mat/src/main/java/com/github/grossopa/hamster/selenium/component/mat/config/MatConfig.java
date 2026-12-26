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
package com.github.grossopa.hamster.selenium.component.mat.config;

import com.github.grossopa.selenium.core.component.ComponentConfig;
import com.github.grossopa.selenium.core.component.WebComponent;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static com.github.grossopa.utils.consts.HtmlConstants.CLASS;
import static java.util.Objects.requireNonNull;
import static org.apache.commons.lang3.Strings.CS;

/**
 * The root configuration for Material UI Angular components
 *
 * @author Jack Yin
 * @since 1.6
 */
public class MatConfig implements ComponentConfig {

    private String tagPrefix = "mat-";

    private final String componentCssPrefix;

    private String cdkPrefix = "cdk-";

    @SuppressWarnings("java:S1075")
    private String overlayAbsolutePath = "/html/body";

    private MatVersion version = MatVersion.MDC;

    private final Map<String, String> internalSelectors = new HashMap<>(Map.of(
            "checkbox-input", "mdc-checkbox__native-control",
            "radio-input", "mdc-radio__native-control",
            "radio-label", "mdc-form-field"
    ));

    /**
     * Default constructor creating an MDC config with {@code "mat-mdc-"} component CSS prefix.
     */
    public MatConfig() {
        this("mat-mdc-");
    }

    /**
     * Constructs a config with the given immutable component CSS prefix.
     *
     * @param componentCssPrefix the CSS prefix for all components, must not be {@code null}
     */
    private MatConfig(String componentCssPrefix) {
        this.componentCssPrefix = requireNonNull(componentCssPrefix);
    }

    /**
     * Gets the prefix of the html tag, e.g. &lt;mat-option&gt;....default value is "mat-".
     *
     * @return the prefix of the html tag
     */
    public String getTagPrefix() {
        return tagPrefix;
    }

    /**
     * Sets the prefix of the html tag.
     *
     * @param tagPrefix the new tag prefix to set
     */
    public void setTagPrefix(String tagPrefix) {
        requireNonNull(tagPrefix);
        this.tagPrefix = tagPrefix;
    }

    /**
     * Gets the prefix of the css classes. Returns the same value as {@link #getComponentCssPrefix()}.
     *
     * @return the immutable component CSS prefix
     */
    @Override
    public String getCssPrefix() {
        return componentCssPrefix;
    }

    /**
     * Gets the prefix of the CDK (Component Dev Kit) classes, e.g. &lt;dev class="<b>cdk-overlay-container</b>"
     * &gt;....default value is "cdk-".
     *
     * @return the prefix of the cdk classes
     */
    public String getCdkPrefix() {
        return cdkPrefix;
    }

    /**
     * Sets the prefix of the CDK (Component Dev Kit) classes.
     *
     * @param cdkPrefix the new prefix of the cdk prefix to set
     */
    public void setCdkPrefix(String cdkPrefix) {
        requireNonNull(cdkPrefix);
        this.cdkPrefix = cdkPrefix;
    }

    /**
     * Gets the overlay absolute path., default value is "/html/body".
     *
     * @return the overlay absolute path.
     */
    public String getOverlayAbsolutePath() {
        return overlayAbsolutePath;
    }

    /**
     * Sets the overlay absolute path.
     *
     * @param overlayAbsolutePath the overlay absolute path to set
     */
    public void setOverlayAbsolutePath(String overlayAbsolutePath) {
        requireNonNull(overlayAbsolutePath);
        this.overlayAbsolutePath = overlayAbsolutePath;
    }

    /**
     * Gets the Angular Material version used for CSS selector resolution.
     *
     * @return the current version, default is {@link MatVersion#MDC}
     */
    public MatVersion getVersion() {
        return version;
    }

    /**
     * Sets the Angular Material version.
     *
     * @param version the version to set
     */
    public void setVersion(MatVersion version) {
        requireNonNull(version);
        this.version = version;
    }

    /**
     * Returns the immutable CSS prefix for all components, e.g. {@code "mat-mdc-"} in MDC mode or {@code "mat-"}
     * in legacy mode. The prefix is determined at construction time and does not change based on component name.
     *
     * @return the immutable CSS prefix
     */
    public String getComponentCssPrefix() {
        return getCssPrefix();
    }

    // =====================================================================
    // Internal selector overrides
    // =====================================================================

    /**
     * Gets the internal CSS selector for the given key.
     *
     * @param key the internal selector key, e.g. "checkbox-input", "radio-input", "radio-label"
     * @return the CSS selector string
     */
    public String getInternalSelector(String key) {
        return internalSelectors.getOrDefault(key, key);
    }

    /**
     * Sets an internal CSS selector override.
     *
     * @param key the internal selector key
     * @param selector the CSS selector to use
     */
    public void setInternalSelector(String key, String selector) {
        requireNonNull(key);
        requireNonNull(selector);
        internalSelectors.put(key, selector);
    }

    /**
     * Gets the internal selector map.
     *
     * @return the mutable internal selector map
     */
    public Map<String, String> getInternalSelectors() {
        return internalSelectors;
    }

    // =====================================================================
    // State CSS methods
    // =====================================================================

    /**
     * Gets the isChecked CSS for the given component, default value is "mat-mdc-checkbox-checked".
     *
     * @return the isChecked CSS
     */
    @Override
    public String getIsCheckedCss() {
        return componentCssPrefix + "checkbox-checked";
    }

    /**
     * Gets the isSelected CSS, default value is "mat-mdc-selected".
     *
     * @return the isSelected CSS
     */
    @Override
    public String getIsSelectedCss() {
        return componentCssPrefix + "selected";
    }

    /**
     * Gets the isDisabled CSS. default value is "mat-mdc-disabled"
     *
     * @return the isDisabled CSS
     */
    @Override
    public String getIsDisabledCss() {
        return componentCssPrefix + "disabled";
    }

    /**
     * Checks whether the given component is checked by its class attribute.
     *
     * @param component the component to check
     * @return true if the component is checked
     */
    @Override
    public boolean isChecked(WebComponent component) {
        return attributeContains(component, getIsCheckedCss());
    }

    /**
     * Checks whether the given component is selected by its class attribute.
     *
     * @param component the component to check
     * @return true if the component is selected
     */
    @Override
    public boolean isSelected(WebComponent component) {
        return attributeContains(component, getIsSelectedCss());
    }

    /**
     * Checks whether the given component is disabled by its native disabled state, class attribute
     * or aria-disabled attribute.
     *
     * @param component the component to check
     * @return true if the component is disabled
     */
    @Override
    public boolean isDisabled(WebComponent component) {
        if (component == null) {
            return true;
        }
        try {
            if (!component.getWrappedElement().isEnabled()) {
                return true;
            }
        } catch (Exception e) {
            // Ignore exceptions from getWrappedElement()
        }
        return attributeContains(component, getIsDisabledCss())
                || "true".equalsIgnoreCase(component.getDomAttribute("aria-disabled"));
    }

    private boolean attributeContains(WebComponent component, String value) {
        return CS.contains(component.getDomAttribute(CLASS), value);
    }

    // =====================================================================
    // Factory methods
    // =====================================================================

    /**
     * Creates a config for the latest Angular Material (MDC-based) version. This is the default.
     *
     * @return a new MDC config instance
     */
    public static MatConfig mdc() {
        return new MatConfig();
    }

    /**
     * Creates a config for the legacy Angular Material v12 version where all components use the {@code mat-} prefix.
     *
     * @return a new legacy config instance
     */
    public static MatConfig legacy() {
        MatConfig config = new MatConfig("mat-");
        config.version = MatVersion.LEGACY;
        config.setInternalSelector("checkbox-input", "mat-checkbox-input");
        config.setInternalSelector("radio-input", "mat-radio-input");
        config.setInternalSelector("radio-label", "mat-radio-label");
        return config;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MatConfig matConfig)) {
            return false;
        }
        return tagPrefix.equals(matConfig.tagPrefix) && componentCssPrefix.equals(matConfig.componentCssPrefix)
                && cdkPrefix.equals(matConfig.cdkPrefix) && overlayAbsolutePath.equals(
                matConfig.overlayAbsolutePath) && version == matConfig.version && internalSelectors.equals(
                matConfig.internalSelectors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tagPrefix, componentCssPrefix, cdkPrefix, overlayAbsolutePath, version,
                internalSelectors);
    }

    @Override
    public String toString() {
        return "MatConfig{" + "tagPrefix='" + tagPrefix + '\''
                + ", componentCssPrefix='" + componentCssPrefix + '\''
                + ", cdkPrefix='" + cdkPrefix + '\''
                + ", overlayAbsolutePath='" + overlayAbsolutePath + '\''
                + ", version=" + version
                + ", internalSelectors=" + internalSelectors
                + '}';
    }

    /**
     * Creates an instance with custom tag prefix, CDK prefix, overlay path and the default MDC component CSS prefix.
     *
     * @param tagPrefix the prefix of the html tag.
     * @param cdkPrefix the prefix of the cdk tag.
     * @param overlayAbsolutePath the prefix of the CDK (Component Dev Kit) classes,
     * @return the created instance
     */
    public static MatConfig create(String tagPrefix, String cdkPrefix, String overlayAbsolutePath) {
        MatConfig config = new MatConfig();
        config.setTagPrefix(tagPrefix);
        config.setCdkPrefix(cdkPrefix);
        config.setOverlayAbsolutePath(overlayAbsolutePath);
        return config;
    }

    /**
     * Creates an instance with all values including a custom component CSS prefix.
     *
     * @param tagPrefix the prefix of the html tag.
     * @param componentCssPrefix the immutable component CSS prefix
     * @param cdkPrefix the prefix of the cdk tag.
     * @param overlayAbsolutePath the prefix of the CDK (Component Dev Kit) classes,
     * @return the created instance
     */
    public static MatConfig create(String tagPrefix, String componentCssPrefix, String cdkPrefix,
                                   String overlayAbsolutePath) {
        MatConfig config = new MatConfig(componentCssPrefix);
        config.setTagPrefix(tagPrefix);
        config.setCdkPrefix(cdkPrefix);
        config.setOverlayAbsolutePath(overlayAbsolutePath);
        return config;
    }
}
