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
import com.github.grossopa.hamster.selenium.component.mat.config.MatConfig;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.DefaultWebComponent;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.core.component.api.Slider;
import com.github.grossopa.selenium.core.component.util.WebComponentUtils;
import org.apache.commons.math3.util.Precision;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;
import java.util.function.DoubleConsumer;

import static com.github.grossopa.utils.consts.HtmlConstants.CLASS;
import static java.util.Collections.singletonList;

/**
 * {@code <mat-slider>} allows for the selection of a value from a range via mouse, touch, or keyboard, similar to
 * {@code <input type="range">}.
 *
 * @author Jack Yin
 * @since 1.7
 */
public class MatSlider extends AbstractMatComponent implements Slider<WebComponent> {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "Slider";

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI Angular configuration
     */
    public MatSlider(WebElement element, ComponentWebDriver driver, MatConfig config) {
        super(element, driver, config);
    }

    /**
     * Returns the component name.
     *
     * @return the component name
     */
    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }

    @Override
    public boolean validate() {
        return this.attributeContains(CLASS, config.getComponentCssPrefix() + "slider");
    }

    /**
     * Gets the raw value.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>59049</b></p>
     *
     * @return the raw value in String.
     */
    @Override
    public String getValue() {
        String val = getDomAttribute("aria-valuenow");
        if (val == null) {
            // MDC slider stores value on the child input element
            val = getInputAttribute("aria-valuenow", "aria-valuetext", "value");
        }
        return val;
    }

    /**
     * Gets value in Integer.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>59049</b></p>
     *
     * @return the value in Integer.
     */
    @Override
    public Integer getValueInteger() {
        return getValueDouble().intValue();
    }

    /**
     * Gets value in Long.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>59049</b></p>
     *
     * @return the value in Long
     */
    @Override
    public Long getValueLong() {
        return getValueDouble().longValue();
    }

    /**
     * Gets value in Double.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>59049</b></p>
     *
     * @return the value in double
     */
    @Override
    public Double getValueDouble() {
        return Double.valueOf(getValue());
    }

    /**
     * Gets raw min value.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={2}, max={8}, scale={(x) =&gt; x ** 10}, then it should return <b>1024</b></p>
     *
     * @return the raw min value.
     */
    @Override
    public String getMinValue() {
        String val = getDomAttribute("aria-valuemin");
        if (val == null) {
            // MDC slider stores min on the child input element
            val = getInputAttribute("min", "aria-valuemin");
        }
        return val;
    }

    /**
     * Gets min value in Integer.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={2}, max={8}, scale={(x) =&gt; x ** 10}, then it should return <b>1024</b></p>
     *
     * @return the min value in Integer.
     */
    @Override
    public Integer getMinValueInteger() {
        return getMinValueDouble().intValue();
    }

    /**
     * Gets min value in Long.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={2}, max={8}, scale={(x) =&gt; x ** 10}, then it should return <b>1024</b></p>
     *
     * @return the min value in Long
     */
    @Override
    public Long getMinValueLong() {
        return getMinValueDouble().longValue();
    }

    /**
     * Gets min value in Double.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={2}, max={8}, scale={(x) =&gt; x ** 10}, then it should return <b>1024</b></p>
     *
     * @return the min value in double
     */
    @Override
    public Double getMinValueDouble() {
        return Double.valueOf(getMinValue());
    }

    /**
     * Gets raw max value.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>60466176</b></p>
     *
     * @return the raw max value.
     */
    @Override
    public String getMaxValue() {
        String val = getDomAttribute("aria-valuemax");
        if (val == null) {
            // MDC slider stores max on the child input element
            val = getInputAttribute("max", "aria-valuemax");
        }
        return val;
    }

    /**
     * Gets max value in Integer.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>60466176</b></p>
     *
     * @return the max value in Integer.
     */
    @Override
    public Integer getMaxValueInteger() {
        return getMaxValueDouble().intValue();
    }

    /**
     * Gets max value in Long.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>60466176</b></p>
     *
     * @return the max value in Long
     */
    @Override
    public Long getMaxValueLong() {
        return getMaxValueDouble().longValue();
    }

    /**
     * Gets max value in Double.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>60466176</b></p>
     *
     * @return the max value in double
     */
    @Override
    public Double getMaxValueDouble() {
        return Double.valueOf(getMaxValue());
    }

    /**
     * Gets the first Thumb element.
     *
     * @return the first Thumb element.
     */
    @Override
    public WebComponent getFirstThumb() {
        // MDC structure uses .mdc-slider__thumb; legacy uses .{prefix}slider-thumb
        List<WebElement> mdcThumbs = element.findElements(By.className("mdc-slider__thumb"));
        if (!mdcThumbs.isEmpty()) {
            return new DefaultWebComponent(mdcThumbs.get(0), driver);
        }
        return this.findComponent(By.className(config.getComponentCssPrefix() + "slider-thumb"));
    }

    /**
     * Gets the all Thumb elements. they are sorted by the value in ascending order.
     *
     * @return the all Thumb elements.
     */
    @Override
    public List<WebComponent> getAllThumbs() {
        return singletonList(getFirstThumb());
    }

    /**
     * Is the slider vertical.
     *
     * @return true if the slider is vertical
     */
    @Override
    public boolean isVertical() {
        return attributeContains(CLASS, config.getComponentCssPrefix() + "slider-vertical");
    }

    /**
     * Is the slider tracker inverted.
     *
     * @return true if the slide is inverted
     */
    @Override
    public boolean isInverted() {
        return attributeContains(CLASS, config.getComponentCssPrefix() + "slider-axis-inverted");
    }

    /**
     * Move the first thumb to the specified value in Integer.
     *
     * <p>Please note that due to this action is to simulate the user web page behaviour so it is possible that the
     * specified value may not accurately reflect the real value, an example is that:</p>
     * <ul>
     *     <li>min value : 0</li>
     *     <li>min value : 1000</li>
     *     <li>slide width: 100px</li>
     * </ul>
     * <p>
     * so it is not possible to accurately set the value as 555 as the only possible locations are 55px and 56px
     * for 550 and 560.
     * </p>
     *
     * <p>If the slider is with scale function configured, it will accept the value as scaled value, for example, when
     * when the expected position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then the value should be
     * <b>59049</b></p>
     *
     * @param value the new integer value to set
     * @see #moveThumb(double)
     */
    @Override
    public void setValue(Integer value) {
        setValue(value.doubleValue());
    }

    /**
     * Move the target thumb to the specified value in Integer. Note the MUI thumb is always ordered by value in
     * ascending order.
     *
     * <p>Please note that due to this action is to simulate the user web page behaviour so it is possible that the
     * specified value may not accurately reflect the real value, an example is that:</p>
     * <ul>
     *     <li>min value : 0</li>
     *     <li>min value : 1000</li>
     *     <li>slide width: 100px</li>
     * </ul>
     * <p>
     * so it is not possible to accurately set the value as 555 as the only possible locations are 55px and 56px
     * for 550 and 560.
     * </p>
     *
     * <p>If the slider is with scale function configured, it will accept the value as scaled value, for example, when
     * when the expected position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then the value should be
     * <b>59049</b></p>
     *
     * @param index the thumb index
     * @param value the new integer value to set
     * @see #moveThumb(double)
     */
    @Override
    public void setValue(int index, Integer value) {
        setValue(index, value.doubleValue());
    }

    /**
     * Move the target thumb to the specified value in Integer.
     *
     * <p>Please note that due to this action is to simulate the user web page behaviour so it is possible that the
     * specified value may not accurately reflect the real value, an example is that:</p>
     * <ul>
     *     <li>min value : 0</li>
     *     <li>min value : 1000</li>
     *     <li>slide width: 100px</li>
     * </ul>
     * <p>
     * so it is not possible to accurately set the value as 555 as the only possible locations are 55px and 56px
     * for 550 and 560.
     * </p>
     *
     * <p>If the slider is with scale function configured, it will accept the value as scaled value, for example, when
     * when the expected position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then the value should be
     * <b>59049</b></p>
     *
     * @param thumb the target thumb to move
     * @param value the new double value to set
     * @see #moveThumb(double)
     */
    @Override
    public void setValue(WebComponent thumb, Integer value) {
        setValue(thumb, value.doubleValue());
    }

    /**
     * Move the first thumb by value.
     *
     * <p>Please note that due to this action is to simulate the user web page behaviour so it is possible that the
     * specified value may not accurately reflect the real value, an example is that:</p>
     * <ul>
     *     <li>min value : 0</li>
     *     <li>min value : 1000</li>
     *     <li>slide width: 100px</li>
     * </ul>
     * <p>
     * so it is not possible to accurately set the value as 555 as the only possible locations are 55px and 56px
     * for 550 and 560.
     * </p>
     *
     * <p>If the slider is with scale function configured, it will accept the value as scaled value, for example, when
     * when the expected position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then the value should be
     * <b>59049</b></p>
     *
     * @param value the new long value to set
     * @see #moveThumb(double)
     */
    @Override
    public void setValue(Long value) {
        setValue(value.doubleValue());
    }

    /**
     * Move the target thumb to the specified value in long. Note the MUI thumb is always ordered by value in ascending
     * order.
     *
     * <p>Please note that due to this action is to simulate the user web page behaviour so it is possible that the
     * specified value may not accurately reflect the real value, an example is that:</p>
     * <ul>
     *     <li>min value : 0</li>
     *     <li>min value : 1000</li>
     *     <li>slide width: 100px</li>
     * </ul>
     * <p>
     * so it is not possible to accurately set the value as 555 as the only possible locations are 55px and 56px
     * for 550 and 560.
     * </p>
     *
     * <p>If the slider is with scale function configured, it will accept the value as scaled value, for example, when
     * when the expected position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then the value should be
     * <b>59049</b></p>
     *
     * @param index the thumb index
     * @param value the new integer value to set
     * @see #moveThumb(double)
     */
    @Override
    public void setValue(int index, Long value) {
        setValue(index, value.doubleValue());
    }

    /**
     * Move the target thumb to the specified value in long.
     *
     * <p>Please note that due to this action is to simulate the user web page behaviour so it is possible that the
     * specified value may not accurately reflect the real value, an example is that:</p>
     * <ul>
     *     <li>min value : 0</li>
     *     <li>min value : 1000</li>
     *     <li>slide width: 100px</li>
     * </ul>
     * <p>
     * so it is not possible to accurately set the value as 555 as the only possible locations are 55px and 56px
     * for 550 and 560.
     * </p>
     *
     * <p>If the slider is with scale function configured, it will accept the value as scaled value, for example, when
     * when the expected position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then the value should be
     * <b>59049</b></p>
     *
     * @param thumb the target thumb to move
     * @param value the new double value to set
     * @see #moveThumb(double)
     */
    @Override
    public void setValue(WebComponent thumb, Long value) {
        setValue(thumb, value.doubleValue());
    }

    /**
     * Move the first thumb to the specified value in double.
     *
     * <p>Please note that due to this action is to simulate the user web page behaviour so it is possible that the
     * specified value may not accurately reflect the real value, an example is that:</p>
     * <ul>
     *     <li>min value : 0</li>
     *     <li>min value : 1000</li>
     *     <li>slide width: 100px</li>
     * </ul>
     * <p>
     * so it is not possible to accurately set the value as 555 as the only possible locations are 55px and 56px
     * for 550 and 560.
     * </p>
     *
     * <p>If the slider is with scale function configured, it will accept the value as scaled value, for example, when
     * when the expected position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then the value should be
     * <b>59049</b></p>
     *
     * @param value the new double value to set
     * @see #moveThumb(double)
     */
    @Override
    public void setValue(Double value) {
        doSetValue(value, this::moveThumb);
    }

    /**
     * Move the target thumb to the specified value in double. Note the MUI thumb is always ordered by value in
     * ascending order.
     *
     * <p>Please note that due to this action is to simulate the user web page behaviour so it is possible that the
     * specified value may not accurately reflect the real value, an example is that:</p>
     * <ul>
     *     <li>min value : 0</li>
     *     <li>min value : 1000</li>
     *     <li>slide width: 100px</li>
     * </ul>
     * <p>
     * so it is not possible to accurately set the value as 555 as the only possible locations are 55px and 56px
     * for 550 and 560.
     * </p>
     *
     * <p>If the slider is with scale function configured, it will accept the value as scaled value, for example, when
     * when the expected position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then the value should be
     * <b>59049</b></p>
     *
     * @param index the thumb index
     * @param value the new double value to set
     * @see #moveThumb(double)
     */
    @Override
    public void setValue(int index, Double value) {
        doSetValue(value, percentage -> moveThumb(index, percentage));
    }

    /**
     * Move the target thumb to the specified value in double.
     *
     * <p>Please note that due to this action is to simulate the user web page behaviour so it is possible that the
     * specified value may not accurately reflect the real value, an example is that:</p>
     * <ul>
     *     <li>min value : 0</li>
     *     <li>min value : 1000</li>
     *     <li>slide width: 100px</li>
     * </ul>
     * <p>
     * so it is not possible to accurately set the value as 555 as the only possible locations are 55px and 56px
     * for 550 and 560.
     * </p>
     *
     * <p>If the slider is with scale function configured, it will accept the value as scaled value, for example, when
     * when the expected position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then the value should be
     * <b>59049</b></p>
     *
     * @param thumb the target thumb to move
     * @param value the new double value to set
     * @see #moveThumb(double)
     */
    @Override
    public void setValue(WebComponent thumb, Double value) {
        doSetValue(value, percentage -> moveThumb(thumb, percentage));
    }

    /**
     * Moves the first thumb to the desired location in percentage.
     *
     * <p>Please note that due to this action is to simulate the user web page behaviour so it is possible that the
     * specified percentage may not accurately reflect the real value, an example is that:</p>
     * <ul>
     *     <li>min value : 0</li>
     *     <li>min value : 1000</li>
     *     <li>slide width: 100px</li>
     * </ul>
     * <p>
     * so it is not possible to accurately move the thumb to a position like 55.5% for value 555 as the only possible
     * locations are 55px and 56px for 550 and 560.
     * </p>
     *
     * @param percentage the percentage to move to, must between [0.0, 1.0]
     */
    @Override
    public void moveThumb(double percentage) {
        moveThumb(getFirstThumb(), percentage);
    }

    /**
     * Moves the thumb to the desired location in percentage.
     *
     * <p>Please note that due to this action is to simulate the user web page behaviour so it is possible that the
     * specified percentage may not accurately reflect the real value, an example is that:</p>
     * <ul>
     *     <li>min value : 0</li>
     *     <li>min value : 1000</li>
     *     <li>slide width: 100px</li>
     * </ul>
     * <p>
     * so it is not possible to accurately move the thumb to a position like 55.5% for value 555 as the only possible
     * locations are 55px and 56px for 550 and 560.
     * </p>
     *
     * @param index the index of the thumbs
     * @param percentage the percentage to move to, must between [0.0, 1.0]
     */
    @Override
    public void moveThumb(int index, double percentage) {
        moveThumb(getAllThumbs().get(index), percentage);
    }

    private void doSetValue(Double value, DoubleConsumer moveThumbAction) {
        Double maxValue = getMaxValueDouble();
        Double minValue = getMinValueDouble();
        if (Precision.compareTo(value, maxValue, 0.0001d) == 1 || Precision.compareTo(value, minValue, 0.0001d) == -1) {
            throw new IllegalArgumentException(
                    String.format("value %.2f is not in the range of %.2f, %.2f", value, minValue, maxValue));
        }

        moveThumbAction.accept((value - minValue) / (maxValue - minValue));
    }

    /**
     * Moves the thumb to the desired location in percentage.
     *
     * <p>Please note that due to this action is to simulate the user web page behaviour so it is possible that the
     * specified percentage may not accurately reflect the real value, an example is that:</p>
     * <ul>
     *     <li>min value : 0</li>
     *     <li>min value : 1000</li>
     *     <li>slide width: 100px</li>
     * </ul>
     * <p>
     * so it is not possible to accurately move the thumb to a position like 55.5% for value 555 as the only possible
     * locations are 55px and 56px for 550 and 560.
     * </p>
     *  @param thumb the thumb component to move
     *
     * @param percentage the percentage to move to, must between [0.0, 1.0]
     */
    @Override
    @SuppressWarnings("java:S2184")
    public void moveThumb(WebComponent thumb, double percentage) {
        if (Precision.compareTo(percentage, 1, 0.0001d) == 1 || Precision.compareTo(percentage, 0, 0.0001d) == -1) {
            throw new IllegalArgumentException("Percentage must be in range of [0.0, 1.0]");
        }
        Rectangle rect = element.findElement(By.className(config.getComponentCssPrefix() + "slider-wrapper")).getRect();

        boolean vertical = isVertical();
        boolean inverted = isInverted();
        double start;
        double end;
        if (vertical) {
            start = rect.y + rect.height;
            end = rect.y;
        } else {
            start = rect.x;
            end = rect.x + rect.width;
        }

        if (vertical != inverted) {
            percentage = 1 - percentage;
        }
        Point thumbCenter = WebComponentUtils.getCenter(thumb.getRect());
        Actions actions = driver.createActions();
        int target = (int) Math.ceil(start + (end - start) * percentage);
        if (vertical) {
            actions.moveToElement(element).clickAndHold(thumb).moveByOffset(0, target - thumbCenter.y).release()
                    .perform();
        } else {
            actions.moveToElement(element).clickAndHold(thumb).moveByOffset(target - thumbCenter.x, 0).release()
                    .perform();
        }
    }

    /**
     * Reads an attribute from the child input element using JavaScript.
     *
     * <p>The MDC slider stores value/min/max on the child {@code <input>} element rather than the
     * {@code <mat-slider>} host. Selenium's {@code findElements} may not locate the input inside
     * the component, so this method falls back to JavaScript evaluation.</p>
     *
     * @param attributeNames the attribute names to try in order
     * @return the first non-null attribute value, or {@code null} if none found
     */
    private String getInputAttribute(String... attributeNames) {
        for (String attr : attributeNames) {
            Object result = driver.executeScript(
                    "var slider = document.querySelector('.mat-mdc-slider input, .mat-slider input');" +
                    "if (!slider) {" +
                    "  var sliders = document.querySelectorAll('mat-slider input');" +
                    "  slider = sliders.length > 0 ? sliders[0] : null;" +
                    "}" +
                    "return slider ? slider.getAttribute(arguments[0]) : null;",
                    attr);
            if (result != null) {
                String val = result.toString();
                if (!val.isEmpty() && !"null".equals(val)) {
                    return val;
                }
            }
        }
        return null;
    }
}
