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
import com.github.grossopa.playwright.component.mat.config.MatConfig;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.DefaultWebComponent;
import com.github.grossopa.playwright.core.WebComponent;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.BoundingBox;

import java.util.List;

import static java.util.Collections.singletonList;

/**
 * {@code <mat-slider>} allows for the selection of a value from a range via mouse, touch, or keyboard, similar to
 * {@code <input type="range">}.
 *
 * @author Jack Yin
 * @see <a href="https://material.angular.io/components/slider/overview">
 * https://material.angular.io/components/slider/overview</a>
 * @since 1.15
 */
public class MatSlider extends AbstractMatComponent {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "Slider";

    /**
     * The CSS selector for the input element within MDC slider.
     */
    private static final String INPUT_SELECTOR = "input";

    /**
     * Constructs an instance with the delegated locator and root driver.
     *
     * @param locator the delegated locator
     * @param driver the root driver
     * @param config the Material UI Angular configuration
     */
    public MatSlider(Locator locator, ComponentDriver driver, MatConfig config) {
        super(locator, driver, config);
    }

    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }

    @Override
    public boolean validate() {
        return attributeContains(CLASS, config.getComponentCssPrefix() + "slider");
    }

    /**
     * Gets the raw value.
     *
     * @return the raw value in String
     */
    public String getValue() {
        String val = getAttribute("aria-valuenow");
        if (val == null) {
            // MDC slider stores value on the child input element
            val = locator.locator(INPUT_SELECTOR).first().getAttribute("aria-valuetext");
        }
        return val;
    }

    /**
     * Gets value in Integer.
     *
     * @return the value in Integer
     */
    public Integer getValueInteger() {
        return getValueDouble().intValue();
    }

    /**
     * Gets value in Long.
     *
     * @return the value in Long
     */
    public Long getValueLong() {
        return getValueDouble().longValue();
    }

    /**
     * Gets value in Double.
     *
     * @return the value in Double
     */
    public Double getValueDouble() {
        return Double.valueOf(getValue());
    }

    /**
     * Gets raw min value.
     *
     * @return the raw min value
     */
    public String getMinValue() {
        String val = getAttribute("aria-valuemin");
        if (val == null) {
            // MDC slider stores min on the child input element
            val = locator.locator(INPUT_SELECTOR).first().getAttribute("min");
        }
        return val;
    }

    /**
     * Gets min value in Integer.
     *
     * @return the min value in Integer
     */
    public Integer getMinValueInteger() {
        return getMinValueDouble().intValue();
    }

    /**
     * Gets min value in Long.
     *
     * @return the min value in Long
     */
    public Long getMinValueLong() {
        return getMinValueDouble().longValue();
    }

    /**
     * Gets min value in Double.
     *
     * @return the min value in Double
     */
    public Double getMinValueDouble() {
        return Double.valueOf(getMinValue());
    }

    /**
     * Gets raw max value.
     *
     * @return the raw max value
     */
    public String getMaxValue() {
        String val = getAttribute("aria-valuemax");
        if (val == null) {
            // MDC slider stores max on the child input element
            val = locator.locator(INPUT_SELECTOR).first().getAttribute("max");
        }
        return val;
    }

    /**
     * Gets max value in Integer.
     *
     * @return the max value in Integer
     */
    public Integer getMaxValueInteger() {
        return getMaxValueDouble().intValue();
    }

    /**
     * Gets max value in Long.
     *
     * @return the max value in Long
     */
    public Long getMaxValueLong() {
        return getMaxValueDouble().longValue();
    }

    /**
     * Gets max value in Double.
     *
     * @return the max value in Double
     */
    public Double getMaxValueDouble() {
        return Double.valueOf(getMaxValue());
    }

    /**
     * Gets the first thumb element.
     *
     * @return the first thumb element
     */
    public WebComponent getFirstThumb() {
        // MDC structure uses .mdc-slider__thumb; legacy uses .{prefix}slider-thumb
        Locator legacy = locator.locator(
                "." + config.getComponentCssPrefix() + "slider-thumb");
        Locator mdc = locator.locator(".mdc-slider__thumb");
        return new DefaultWebComponent(mdc.or(legacy).first(), driver);
    }

    /**
     * Gets all thumb elements.
     *
     * @return all thumb elements
     */
    public List<WebComponent> getAllThumbs() {
        return singletonList(getFirstThumb());
    }

    /**
     * Is the slider vertical.
     *
     * @return true if the slider is vertical
     */
    public boolean isVertical() {
        return attributeContains(CLASS, config.getComponentCssPrefix() + "slider-vertical");
    }

    /**
     * Is the slider tracker inverted.
     *
     * @return true if the slider is inverted
     */
    public boolean isInverted() {
        return attributeContains(CLASS, config.getComponentCssPrefix() + "slider-axis-inverted");
    }

    /**
     * Moves the thumb to the specified value by clicking on the calculated position of the slider track.
     *
     * <p>Please note that due to this action is to simulate the user web page behaviour so it is possible that the
     * specified value may not accurately reflect the real value.</p>
     *
     * @param value the new value to set
     */
    public void setValue(double value) {
        double min = getMinValueDouble();
        double max = getMaxValueDouble();
        double percentage = (value - min) / (max - min);
        BoundingBox box = locator().boundingBox();
        double x;
        double y;
        if (isVertical()) {
            x = box.x + box.width / 2;
            y = box.y + box.height * (1 - percentage);
        } else {
            x = box.x + box.width * percentage;
            y = box.y + box.height / 2;
        }
        driver.page().mouse().click(x, y);
    }

    /**
     * Moves the thumb to the specified value by clicking on the calculated position of the slider track.
     *
     * @param value the new value to set
     */
    public void setValue(Integer value) {
        setValue(value.doubleValue());
    }

    /**
     * Moves the thumb to the specified value by clicking on the calculated position of the slider track.
     *
     * @param value the new value to set
     */
    public void setValue(Long value) {
        setValue(value.doubleValue());
    }
}
