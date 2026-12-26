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

import com.github.grossopa.selenium.component.mui.v4.inputs.MuiSelect;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.core.locator.By2;
import com.github.grossopa.selenium.core.util.SeleniumUtils;
import com.github.grossopa.selenium.examples.helper.AbstractBrowserSupport;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static com.github.grossopa.selenium.component.mui.MuiComponents.muiV5;
import static com.github.grossopa.selenium.core.driver.WebDriverType.EDGE;
import static org.apache.commons.lang3.StringUtils.join;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test cases for {@link MuiSelect}
 *
 * @author Jack Yin
 * @since 1.7
 */
public class MuiSelectTestCases extends AbstractBrowserSupport {

    /**
     * Test the basics of the select.
     *
     * @see <a href="https://mui.com/material-ui/react-select/#basic-select">
     * https://mui.com/material-ui/react-select/#basic-select</a>
     */
    public void testBasicSelect() {
        MuiSelect select = driver.findComponent(By.id("BasicSelect.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiSelect-select")).as(muiV5()).toSelect(By.className("MuiMenuItem-root"),
                        builder -> builder.optionValueAttribute("data-value").build());

        final long animationMs = 800L;

        List<WebComponent> options = select.getOptions2(animationMs);

        assertEquals(3, options.size());
        assertEquals("Ten", options.get(0).getText());
        assertEquals("Twenty", options.get(1).getText());
        assertEquals("Thirty", options.get(2).getText());

        select.selectByValue("10", animationMs);
        assertEquals("Ten", select.getText());
        driver.threadSleep(animationMs);

        options = select.getOptions2(animationMs);
        assertEquals("true", options.get(0).getDomAttribute("aria-selected"));
        assertFalse(SeleniumUtils.isTrueAttribute(options.get(1), "aria-selected"));
        assertFalse(SeleniumUtils.isTrueAttribute(options.get(2), "aria-selected"));

        select.selectByIndex(1, animationMs);
        assertEquals("Twenty", select.getText());
        driver.threadSleep(animationMs);

        options = select.getOptions2(animationMs);
        assertFalse(SeleniumUtils.isTrueAttribute(options.get(0), "aria-selected"));
        assertEquals("true", options.get(1).getDomAttribute("aria-selected"));
        assertFalse(SeleniumUtils.isTrueAttribute(options.get(2), "aria-selected"));

        select.selectByVisibleText("Thirty", animationMs);
        assertEquals("Thirty", select.getText());
        driver.threadSleep(animationMs);

        options = select.getOptions2(animationMs);
        assertFalse(SeleniumUtils.isTrueAttribute(options.get(0), "aria-selected"));
        assertFalse(SeleniumUtils.isTrueAttribute(options.get(1), "aria-selected"));
        assertEquals("true", options.get(2).getDomAttribute("aria-selected"));

        select.closeOptions(animationMs);
    }

    /**
     * Tests other properties
     *
     * @see <a href="https://mui.com/material-ui/react-select/#other-props">
     * https://mui.com/material-ui/react-select/#other-props</a>
     */
    public void testOtherProps() {
        List<MuiSelect> selectList = driver.findComponent(By.id("SelectOtherProps.js")).findComponent(By2.parent())
                .findComponentsAs(By.className("MuiSelect-select"), c -> c.as(muiV5())
                        .toSelect(By.className("MuiMenuItem-root"),
                                builder -> builder.optionValueAttribute("data-value").build()));

        assertFalse(selectList.get(0).isEnabled());
    }

    /**
     * Tests for Multiple Select default features.
     *
     * @see <a href="https://mui.com/material-ui/react-select/#multiple-select">
     * https://mui.com/material-ui/react-select/#multiple-select</a>
     */
    public void testMultipleSelectDefault() {
        MuiSelect select = driver.findComponent(By.id("MultipleSelect.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiSelect-select")).as(muiV5()).toSelect(By.className("MuiMenuItem-root"),
                        builder -> builder.multiple(true).optionValueAttribute("data-value").build());

        final long animationMs = 1200L;

        select.selectByVisibleText("Omar Alexander", animationMs);
        select.selectByVisibleText("Bradley Wilkerson", animationMs);
        select.selectByValue("Kelly Snyder", animationMs);
        assertEquals("Omar Alexander, Bradley Wilkerson, Kelly Snyder", select.getText());

        select.deselectByVisibleText("Bradley Wilkerson", animationMs);
        assertEquals("Omar Alexander, Kelly Snyder", select.getText());

        select.deselectAll(animationMs);
        assertEquals("", select.getText());

        select.closeOptions(animationMs);
    }

    /**
     * Tests for Multiple Select default checkmarks features. the behaviours should be consistent with default one.
     *
     * @see <a href="https://mui.com/material-ui/react-select/#checkmarks">
     * https://mui.com/material-ui/react-select/#checkmarks</a>
     */
    public void testMultipleSelectCheckmarks() {
        MuiSelect select = driver.findComponent(By.id("MultipleSelectCheckmarks.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiSelect-select")).as(muiV5()).toSelect(By.className("MuiMenuItem-root"),
                        builder -> builder.multiple(true).optionValueAttribute("data-value").build());

        final long animationMs = 800L;

        select.selectByVisibleText("Omar Alexander", animationMs);
        select.selectByVisibleText("Bradley Wilkerson", animationMs);
        select.selectByValue("Kelly Snyder", animationMs);
        assertEquals("Omar Alexander, Bradley Wilkerson, Kelly Snyder", select.getText());

        select.deselectByVisibleText("Bradley Wilkerson", animationMs);
        assertEquals("Omar Alexander, Kelly Snyder", select.getText());

        select.deselectAll(animationMs);
        assertEquals("", select.getText());

        select.closeOptions(animationMs);
    }

    /**
     * Tests for Multiple Select default Chip features. as the chip is customized by developer so this framework will
     * not provide additional support for it.
     *
     * @see <a href="https://mui.com/material-ui/react-select/#chip">
     * https://mui.com/material-ui/react-select/#chip</a>
     */
    public void testMultipleSelectChips() {
        MuiSelect select = driver.findComponent(By.id("MultipleSelectChip.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiSelect-select")).as(muiV5()).toSelect(By.className("MuiMenuItem-root"),
                        builder -> builder.multiple(true).optionValueAttribute("data-value").build());

        final long animationMs = 800L;

        select.selectByVisibleText("Omar Alexander", animationMs);
        select.selectByVisibleText("Bradley Wilkerson", animationMs);
        select.selectByVisibleText("Kelly Snyder", animationMs);

        // move to next anchor to ensure the selected chip to display on the screen
        driver.moveTo(driver.findComponent(By.id("placeholder")));
        driver.threadSleep(animationMs);
        List<String> selectedValues = select.findComponents(By.className("MuiChip-label")).stream()
                .map(WebElement::getText).toList();
        assertEquals("Omar Alexander, Bradley Wilkerson, Kelly Snyder", join(selectedValues, ", "));
        driver.threadSleep(animationMs);

        select.deselectByVisibleText("Bradley Wilkerson", animationMs);
        driver.threadSleep(animationMs);

        selectedValues = select.findComponents(By.className("MuiChip-label")).stream().map(WebElement::getText)
                .filter(StringUtils::isNotBlank).toList();
        assertEquals("Omar Alexander, Kelly Snyder", join(selectedValues, ", "));

        select.deselectAll(animationMs);
        driver.threadSleep(animationMs);
        assertEquals("", select.getText());

        select.closeOptions(animationMs);
    }

    public static void main(String[] args) {
        MuiSelectTestCases test = new MuiSelectTestCases();
        test.setUpDriver(EDGE);
        driver.navigate().to("https://mui.com/material-ui/react-select/");

        test.testBasicSelect();
        test.testOtherProps();
        test.testMultipleSelectDefault();
        test.testMultipleSelectCheckmarks();
        test.testMultipleSelectChips();
    }
}
