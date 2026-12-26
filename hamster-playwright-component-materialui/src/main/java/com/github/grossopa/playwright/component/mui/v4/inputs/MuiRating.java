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

import static com.github.grossopa.utils.consts.HtmlConstants.CLASS;

import com.github.grossopa.playwright.component.mui.AbstractMuiComponent;
import com.github.grossopa.playwright.component.mui.MuiVersion;
import com.github.grossopa.playwright.component.mui.config.MuiConfig;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.WebComponent;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.BoundingBox;
import org.apache.commons.lang3.StringUtils;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import static com.github.grossopa.playwright.component.mui.MuiVersion.V4;
import static com.github.grossopa.playwright.component.mui.MuiVersion.V5;
import static com.github.grossopa.playwright.component.mui.MuiVersion.V6;

/**
 * The Material UI Rating implementation for Playwright.
 *
 * <p>Ratings provide insight regarding others' opinions and experiences,
 * and can allow the user to submit a rating of their own.</p>
 *
 * @see <a href="https://material-ui.com/components/rating/">
 * https://material-ui.com/components/rating/</a>
 * @author Jack Yin
 * @since 1.12
 */
public class MuiRating extends AbstractMuiComponent {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "Rating";

    /**
     * Constructs an MuiRating instance with the delegated locator and driver
     *
     * @param locator the delegated Locator
     * @param driver the ComponentDriver
     * @param config the Material UI configuration
     */
    public MuiRating(Locator locator, ComponentDriver driver, MuiConfig config) {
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
     * Gets the current rating value.
     *
     * @return the current rating value (0 if no stars are filled)
     */
    public double getValue() {
        // editable ratings expose the current value via the checked radio input, including fractional values
        List<WebComponent> checkedInputs = findComponents("input:checked");
        if (!checkedInputs.isEmpty()) {
            String value = checkedInputs.get(0).getAttribute("value");
            return StringUtils.isEmpty(value) ? 0 : Double.parseDouble(value);
        }
        // read-only ratings render without radio inputs, calculate the value based on the filled icons
        List<WebComponent> stars = getStars();
        double precision = getPrecision();
        if (precision < 1) {
            double filledIcons = (double) stars.stream()
                    .filter(star -> {
                        String className = star.getAttribute(CLASS);
                        return className != null && className.contains(config.getCssPrefix() + "Rating-iconFilled");
                    })
                    .count();
            return filledIcons * precision;
        }
        for (int i = stars.size() - 1; i >= 0; i--) {
            WebComponent star = stars.get(i);
            String className = star.getAttribute(CLASS);
            if (className != null && className.contains(config.getCssPrefix() + "Rating-iconFilled")) {
                return i + 1d;
            }
        }
        return 0;
    }

    /**
     * Sets the rating value by clicking on the appropriate star.
     *
     * @param value the rating value to set (must be between 0 and max stars)
     * @throws IllegalArgumentException if value is out of valid range
     */
    public void setValue(int value) {
        setValue((double) value);
    }

    /**
     * Sets the rating value by clicking on the appropriate position, fractional values are supported when the rating
     * has a precision smaller than 1 (e.g. half stars with precision 0.5).
     *
     * @param value the rating value to set (must be between 0 and max stars)
     * @throws IllegalArgumentException if value is out of valid range
     * @since 1.15
     */
    public void setValue(double value) {
        int maxValue = getMaxValue();
        if (value < 0 || value > maxValue) {
            throw new IllegalArgumentException("Invalid rating value: " + value + ". Must be between 0 and " + maxValue);
        }
        if (value == 0d) {
            return;
        }
        double precision = getPrecision();
        if (precision >= 1) {
            // In MUI, each star is wrapped in a clickable label/button
            getStars().get((int) Math.round(value) - 1).click();
            return;
        }
        // for fractional values click the corresponding position of the target star,
        // the mouse move event of the rating will resolve the fractional value
        int starIndex = (int) Math.ceil(value);
        double fraction = value - (starIndex - 1);
        int iconsPerStar = (int) Math.round(1 / precision);
        // parent of the full value icon is the clickable label element
        Locator label = getStars().get(starIndex * iconsPerStar - 1).locator("xpath=..");
        BoundingBox box = label.boundingBox();
        double xOffset = box.width * (fraction - precision / 4);
        label.click(new Locator.ClickOptions().setPosition(xOffset, box.height / 2));
    }

    /**
     * Gets all star components in the rating.
     *
     * @return list of star WebComponents
     */
    public List<WebComponent> getStars() {
        return findComponents("." + config.getCssPrefix() + "Rating-icon");
    }

    /**
     * Checks if the rating component is read-only.
     *
     * @return true if the rating is read-only, false otherwise
     */
    public boolean isReadOnly() {
        String className = getAttribute(CLASS);
        return className != null && className.contains(config.getCssPrefix() + "-readOnly");
    }

    /**
     * Gets the precision of the rating, e.g. 0.5 for half star ratings.
     *
     * @return the precision, 1 by default for whole star ratings
     * @since 1.15
     */
    public double getPrecision() {
        List<WebComponent> stars = getStars();
        List<WebComponent> decimals = findComponents("." + config.getCssPrefix() + "Rating-decimal");
        if (decimals.isEmpty() || stars.isEmpty()) {
            return 1;
        }
        return (double) decimals.size() / stars.size();
    }

    /**
     * Gets the maximum possible rating value (number of stars).
     *
     * @return the maximum rating value
     */
    public int getMaxValue() {
        return (int) Math.round(getStars().size() * getPrecision());
    }
}
