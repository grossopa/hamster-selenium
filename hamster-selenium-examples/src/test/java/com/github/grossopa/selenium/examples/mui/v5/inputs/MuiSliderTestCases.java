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
package com.github.grossopa.selenium.examples.mui.v5.inputs;

import com.github.grossopa.selenium.component.mui.v4.inputs.MuiSlider;
import com.github.grossopa.selenium.component.mui.v4.inputs.MuiSliderThumb;
import com.github.grossopa.selenium.core.locator.By2;
import com.github.grossopa.selenium.examples.helper.AbstractBrowserSupport;
import org.openqa.selenium.By;

import java.util.List;

import static com.github.grossopa.selenium.component.mui.MuiComponents.muiV5;
import static com.github.grossopa.selenium.core.driver.WebDriverType.EDGE;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test cases for {@link MuiSlider}.
 *
 * @author Jack Yin
 * @since 1.7
 */
public class MuiSliderTestCases extends AbstractBrowserSupport {

    /**
     * Tests the basic continuous sliders
     *
     * @see <a href="https://mui.com/material-ui/react-slider/#continuous-sliders">
     * https://mui.com/material-ui/react-slider/#continuous-sliders</a>
     */
    public void testContinuousSliders() {
        List<MuiSlider> sliderList = driver.findComponent(By.id("ContinuousSlider.js")).findComponent(By2.parent())
                .findComponentsAs(By.className("MuiSlider-root"), c -> c.as(muiV5()).toSlider());
        MuiSlider slider = sliderList.get(0);
        assertTrue(slider.validate());

        assertEquals(0, slider.getMinValueInteger());
        assertEquals(100, slider.getMaxValueInteger());

        slider.setValue(0);
        assertEquals(0, slider.getValueInteger());
        slider.setValue(100);
        assertEquals(100, slider.getValueInteger());
        slider.setValue(50);
        assertEquals(50, slider.getValueInteger());
        slider.moveThumb(0.8);
        assertEquals(80, slider.getValueInteger());

        MuiSlider disabledSlider = sliderList.get(1);
        assertTrue(disabledSlider.validate());
        assertFalse(disabledSlider.isEnabled());
        assertEquals(30, disabledSlider.getValueInteger());
    }

    /**
     * Tests the basic discrete sliders.
     *
     * @see <a href="https://mui.com/material-ui/react-slider/#discrete-sliders">
     * https://mui.com/material-ui/react-slider/#discrete-sliders</a>
     */
    public void testDiscreteSliders() {
        MuiSlider slider = driver.findComponent(By.id("DiscreteSlider.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiSlider-root")).as(muiV5()).toSlider();
        assertTrue(slider.validate());
        assertEquals(10, slider.getMinValueInteger());
        assertEquals(110, slider.getMaxValueInteger());
        assertEquals(30, slider.getValueInteger());

        slider.moveThumb(0.78);
        assertEquals(90, slider.getValueInteger());
        slider.moveThumb(0.03);
        assertEquals(10, slider.getValueInteger());
        slider.setValue(72);
        assertEquals(70, slider.getValueInteger());
    }

    /**
     * to restrict the value to be selected.
     *
     * @see <a href="https://mui.com/material-ui/react-slider/#restricted-values">
     * https://mui.com/material-ui/react-slider/#restricted-values</a>
     */
    public void testRestrictedValues() {
        MuiSlider slider = driver.findComponent(By.id("DiscreteSliderValues.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiSlider-root")).as(muiV5()).toSlider();

        assertTrue(slider.validate());
        assertEquals(0, slider.getMinValueInteger());
        assertEquals(100, slider.getMaxValueInteger());
        assertEquals(20, slider.getValueInteger());
        slider.setValue(98);
        assertEquals(100, slider.getValueInteger());
    }

    /**
     * To select a range instead of a single value
     *
     * @see <a href="https://mui.com/material-ui/react-slider/#range-slider">
     * https://mui.com/material-ui/react-slider/#range-slider</a>
     */
    public void testRangeSlider() {
        MuiSlider slider = driver.findComponent(By.id("RangeSlider.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiSlider-root")).as(muiV5()).toSlider();
        assertTrue(slider.validate());
        assertEquals(0, slider.getMinValueInteger());
        assertEquals(100, slider.getMaxValueInteger());

        slider.setValue(0, 90);
        // some buffer time for switching the indexes
        driver.threadSleep(100L);
        // note the order of thumbs will revert, so the first 0 and second 0 are actually different thumbs
        slider.setValue(0, 30);

        List<MuiSliderThumb> thumbs = slider.getAllThumbs();
        assertEquals(2, thumbs.size());
        // note the order of thumbs will revert
        assertEquals("30", thumbs.get(0).getValue());
        assertEquals("90", thumbs.get(1).getValue());
    }

    /**
     * To test the vertical one if that works
     *
     * @see <a href="https://mui.com/material-ui/react-slider/#vertical-sliders">
     * https://mui.com/material-ui/react-slider/#vertical-sliders</a>
     */
    public void testVerticalSliders() {
        List<MuiSlider> sliderList = driver.findComponent(By.id("VerticalSlider.js")).findComponent(By2.parent())
                .findComponentsAs(By.className("MuiSlider-root"), c -> c.as(muiV5()).toSlider());
        sliderList.forEach(slider -> assertTrue(slider.validate()));
        assertEquals(3, sliderList.size());

        MuiSlider slider1 = sliderList.get(0);
        assertEquals(0, slider1.getMinValueInteger());
        assertEquals(100, slider1.getMaxValueInteger());
        slider1.setValue(10);
        assertEquals(10, slider1.getValueInteger());
        slider1.moveThumb(1);
        assertEquals(100, slider1.getValueInteger());
        slider1.moveThumb(0);
        assertEquals(0, slider1.getValueInteger());

        MuiSlider slider2 = sliderList.get(1);
        assertFalse(slider2.isEnabled());

        MuiSlider slider3 = sliderList.get(2);
        slider3.setValue(0, 20);
        slider3.setValue(1, 80);

        List<MuiSliderThumb> thumbs = slider3.getAllThumbs();
        assertEquals(2, thumbs.size());
        assertEquals("20", thumbs.get(0).getValue());
        assertEquals("80", thumbs.get(1).getValue());

        slider3.moveThumb(0, 0.1d);
        slider3.moveThumb(1, 0.9d);
        thumbs = slider3.getAllThumbs();
        assertEquals("10", thumbs.get(0).getValue());
        assertEquals("90", thumbs.get(1).getValue());
    }

    /**
     * Test the turned off track (no difference on actions).
     *
     * @see <a href="https://mui.com/material-ui/react-slider/#removed-track">
     * https://mui.com/material-ui/react-slider/#removed-track</a>
     */
    public void testRemovedTrack() {
        List<MuiSlider> sliderList = driver.findComponent(By.id("TrackFalseSlider.js")).findComponent(By2.parent())
                .findComponentsAs(By.className("MuiSlider-root"), c -> c.as(muiV5()).toSlider());
        sliderList.forEach(slider -> assertTrue(slider.validate()));
        assertEquals(2, sliderList.size());

        MuiSlider slider2 = sliderList.get(1);
        slider2.moveThumb(0, 0.2);
        slider2.moveThumb(1, 0.4);
        slider2.moveThumb(2, 0.6);

        List<MuiSliderThumb> thumbs = slider2.getAllThumbs();
        assertEquals("20", thumbs.get(0).getValue());
        assertEquals("40", thumbs.get(1).getValue());
        assertEquals("60", thumbs.get(2).getValue());
    }

    /**
     * Inverted track
     *
     * @see <a href="https://mui.com/material-ui/react-slider/#inverted-track">
     * https://mui.com/material-ui/react-slider/#inverted-track</a>
     */
    public void testInvertedTrack() {
        List<MuiSlider> sliderList = driver.findComponent(By.id("TrackInvertedSlider.js")).findComponent(By2.parent())
                .findComponentsAs(By.className("MuiSlider-root"), c -> c.as(muiV5()).toSlider());
        sliderList.forEach(slider -> assertTrue(slider.validate()));
        assertEquals(2, sliderList.size());

        MuiSlider slider1 = sliderList.get(0);
        slider1.moveThumb(0.4);
        assertEquals(40, slider1.getValueInteger());
        slider1.setValue(56);
        assertEquals(56, slider1.getValueInteger());

        MuiSlider slider2 = sliderList.get(1);
        slider2.moveThumb(0, 0.15);
        slider2.moveThumb(1, 0.85);

        List<MuiSliderThumb> thumbs = slider2.getAllThumbs();
        assertEquals("15", thumbs.get(0).getValue());
        assertEquals("85", thumbs.get(1).getValue());
    }

    /**
     * Tests scale with a function.
     *
     * @see <a href="https://mui.com/material-ui/react-slider/#non-linear-scale">
     * https://mui.com/material-ui/react-slider/#non-linear-scale</a>
     */
    public void testNonLinearScale() {
        // x -> Math.log(x) / Math.log(2) is inverse function of Math.pow(2, x)
        MuiSlider slider = driver.findComponent(By.id("NonLinearSlider.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiSlider-root")).as(muiV5()).toSlider(x -> Math.log(x) / Math.log(2));
        assertTrue(slider.validate());
        assertEquals(32, slider.getMinValueInteger());
        assertEquals(1073741824, slider.getMaxValueInteger());

        slider.setValue(32);
        assertEquals(32, slider.getValueInteger());
        slider.setValue(1073741824);
        assertEquals(1073741824, slider.getValueInteger());
        slider.setValue(8192);
        assertEquals(8192, slider.getValueInteger());
        slider.setValue(2097152);
        assertEquals(2097152, slider.getValueInteger());
    }

    public static void main(String[] args) {
        MuiSliderTestCases test = new MuiSliderTestCases();
        test.setUpDriver(EDGE);
        test.driver.navigate().to("https://mui.com/material-ui/react-slider/");

        test.testContinuousSliders();
        test.testDiscreteSliders();
        test.testRestrictedValues();
        test.testRangeSlider();
        test.testVerticalSliders();
        test.testRemovedTrack();
        test.testInvertedTrack();
        test.testNonLinearScale();
    }
}
