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
package com.github.grossopa.selenium.core.component.api;

import com.github.grossopa.selenium.core.component.WebComponent;

import java.util.List;

/**
 * Sliders allow users to make selections from a range of values.
 *
 * @param <T> the thumb type
 * @author Jack Yin
 * @since 1.7
 */
public interface Slider<T extends WebComponent> {

    /**
     * Gets the raw value.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>59049</b></p>
     *
     * @return the raw value in String.
     */
    String getValue();

    /**
     * Gets value in Integer.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>59049</b></p>
     *
     * @return the value in Integer.
     */
    Integer getValueInteger();

    /**
     * Gets value in Long.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>59049</b></p>
     *
     * @return the value in Long
     */
    Long getValueLong();

    /**
     * Gets value in Double.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>59049</b></p>
     *
     * @return the value in double
     */
    Double getValueDouble();

    /**
     * Gets raw min value.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={2}, max={8}, scale={(x) =&gt; x ** 10}, then it should return <b>1024</b></p>
     *
     * @return the raw min value.
     */
    String getMinValue();

    /**
     * Gets min value in Integer.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={2}, max={8}, scale={(x) =&gt; x ** 10}, then it should return <b>1024</b></p>
     *
     * @return the min value in Integer.
     */
    Integer getMinValueInteger();

    /**
     * Gets min value in Long.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={2}, max={8}, scale={(x) =&gt; x ** 10}, then it should return <b>1024</b></p>
     *
     * @return the min value in Long
     */
    Long getMinValueLong();

    /**
     * Gets min value in Double.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={2}, max={8}, scale={(x) =&gt; x ** 10}, then it should return <b>1024</b></p>
     *
     * @return the min value in double
     */
    Double getMinValueDouble();

    /**
     * Gets raw max value.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>60466176</b></p>
     *
     * @return the raw max value.
     */
    String getMaxValue();

    /**
     * Gets max value in Integer.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>60466176</b></p>
     *
     * @return the max value in Integer.
     */
    Integer getMaxValueInteger();

    /**
     * Gets max value in Long.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>60466176</b></p>
     *
     * @return the max value in Long
     */
    Long getMaxValueLong();

    /**
     * Gets max value in Double.
     *
     * <p>If the slider is with scale function configured, it will return the scaled value, for example, when the
     * position is at 50%, min={0}, max={6}, scale={(x) =&gt; x ** 10}, then it should return <b>60466176</b></p>
     *
     * @return the max value in double
     */
    Double getMaxValueDouble();

    /**
     * Gets the first Thumb element.
     *
     * @return the first Thumb element.
     */
    T getFirstThumb();

    /**
     * Gets the all Thumb elements. they are sorted by the value in ascending order.
     *
     * @return the all Thumb elements.
     */
    List<T> getAllThumbs();

    /**
     * Is the slider vertical.
     *
     * @return true if the slider is vertical
     */
    boolean isVertical();

    /**
     * Is the slider tracker inverted.
     *
     * @return true if the slide is inverted
     */
    boolean isInverted();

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
    void setValue(Integer value);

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
    void setValue(int index, Integer value);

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
    void setValue(T thumb, Integer value);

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
    void setValue(Long value);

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
    void setValue(int index, Long value);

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
    void setValue(T thumb, Long value);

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
    void setValue(Double value);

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
    void setValue(int index, Double value);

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
    void setValue(T thumb, Double value);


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
    void moveThumb(double percentage);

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
    void moveThumb(int index, double percentage);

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
     * @param thumb the thumb component to move
     * @param percentage the percentage to move to, must between [0.0, 1.0]
     */
    @SuppressWarnings("squid:S2184")
    void moveThumb(T thumb, double percentage);

}
