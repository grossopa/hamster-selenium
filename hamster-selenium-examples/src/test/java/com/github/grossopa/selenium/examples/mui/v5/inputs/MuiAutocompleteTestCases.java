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

import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.component.mui.v4.finder.MuiModalFinder;
import com.github.grossopa.selenium.component.mui.v4.lab.MuiAutocomplete;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.core.locator.By2;
import com.github.grossopa.selenium.examples.helper.AbstractBrowserSupport;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.logging.Logger;

import static com.github.grossopa.selenium.component.mui.MuiComponents.muiV5;
import static com.github.grossopa.selenium.core.driver.WebDriverType.EDGE;
import static com.github.grossopa.selenium.core.util.SeleniumUtils.cleanText;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test cases for {@link com.github.grossopa.selenium.component.mui.v4.lab.MuiAutocomplete}.
 *
 * @author Jack Yin
 * @since 1.7
 */
public class MuiAutocompleteTestCases extends AbstractBrowserSupport {

    private static final Logger log = Logger.getLogger("MuiAutocompleteTests");

    /**
     * Simple combobox testing
     *
     * @see <a href="https://mui.com/material-ui/react-autocomplete/#combo-box">
     * https://mui.com/material-ui/react-autocomplete/#combo-box</a>
     */
    public void testComboBox() {
        MuiAutocomplete autocomplete = driver.findComponent(By.id("ComboBox.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiAutocomplete-root")).as(muiV5()).toAutocomplete();

        assertTrue(autocomplete.validate());

        autocomplete.getInput().sendKeys("se");

        List<String> options = autocomplete.getOptions2().stream().map(WebElement::getText).toList();

        assertTrue(options.contains("Apocalypse Now"));
        assertTrue(options.contains("Seven Samurai"));
        assertTrue(options.contains("Witness for the Prosecution"));

        // test auto complete search
        autocomplete.selectByVisibleText("Witness for the Prosecution");
        assertEquals("Witness for the Prosecution", autocomplete.getInput().getDomAttribute("value"));
        cleanText(autocomplete.getInput());

        // test directly select
        autocomplete.selectByValue("Eternal Sunshine of the Spotless Mind");
        assertEquals("Eternal Sunshine of the Spotless Mind", autocomplete.getInput().getDomAttribute("value"));
        cleanText(autocomplete.getInput());
    }

    /**
     * With multiple components with different options - but their behaviours is expected to be consistent
     *
     * @see <a href="https://mui.com/material-ui/react-autocomplete/#playground">
     * https://mui.com/material-ui/react-autocomplete/#playground</a>
     */
    public void testPlayground() {
        WebComponent container = driver.findComponent(By.id("Playground.js")).findComponent(By2.parent());

        List<MuiAutocomplete> autocompleteList = container.findComponentsAs(By.className("MuiAutocomplete-root"),
                c -> c.as(muiV5()).toAutocomplete());

        autocompleteList.forEach(autocomplete -> {
            log.info("Testing MuiAutocomplete" + autocomplete.getInput().getDomAttribute("value"));
            assertTrue(autocomplete.validate());

            if (!autocomplete.isEnabled() || autocomplete.isReadOnly()) {
                log.info("Skipping disabled / readonly autocomplete component");
                return;
            }

            autocomplete.getInput().sendKeys("se");

            List<String> options = autocomplete.getOptions2().stream().map(WebElement::getText).toList();

            assertTrue(options.contains("Apocalypse Now"));
            assertTrue(options.contains("Seven Samurai"));
            assertTrue(options.contains("Witness for the Prosecution"));

            // test auto complete search
            autocomplete.selectByVisibleText("Witness for the Prosecution");
            assertEquals("Witness for the Prosecution", autocomplete.getInput().getDomAttribute("value"));
            cleanText(autocomplete.getInput());

            // test directly select
            autocomplete.selectByValue("Eternal Sunshine of the Spotless Mind");
            assertEquals("Eternal Sunshine of the Spotless Mind", autocomplete.getInput().getDomAttribute("value"));
            cleanText(autocomplete.getInput());
        });
    }

    /**
     * A country list
     *
     * @see <a href="https://mui.com/material-ui/react-autocomplete/#country-select">
     * https://mui.com/material-ui/react-autocomplete/#country-select</a>
     */
    public void testCountry() {
        MuiAutocomplete autocomplete = driver.findComponent(By.id("CountrySelect.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiAutocomplete-root")).as(muiV5()).toAutocomplete();

        assertTrue(autocomplete.validate());

        assertTrue(autocomplete.getOptions2().size() >= 100);
        autocomplete.getInput().sendKeys("china");
        assertEquals(1, autocomplete.getOptions2().size());
        assertEquals("China (CN) +86", autocomplete.getOptions2().get(0).getText());
        cleanText(autocomplete.getInput());

        autocomplete.closeOptions();
        autocomplete.getPopupButton().click();

        driver.threadSleep(200L);

        MuiModalFinder finder = new MuiModalFinder(driver, new MuiConfig());
        List<WebComponent> options = driver.findComponent(
                        By.xpath("/html/body/div[contains(@class,'MuiAutocomplete-popper')]"))
                .findComponents(By.className("MuiAutocomplete-option"));

        assertTrue(options.size() >= 100);
        autocomplete.getPopupButton().click();

        assertNull(finder.findTopVisibleOverlay("Paper"));
    }

    /**
     * Controlled states testing
     *
     * @see <a href="https://mui.com/material-ui/react-autocomplete/#controlled-states">
     * https://mui.com/material-ui/react-autocomplete/#controlled-states</a>
     */
    public void testControlledStates() {
        MuiAutocomplete autocomplete = driver.findComponent(By.id("ControllableStates.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiAutocomplete-root")).as(muiV5()).toAutocomplete();

        assertTrue(autocomplete.validate());

        autocomplete.getInput().sendKeys("ffffdddd");
        // The "no options" selection should not be caught by #getOptions2()
        assertEquals(0, autocomplete.getOptions2().size());
        // but it should be present
        assertDoesNotThrow(() -> driver.findComponent(
                By.xpath("/html/body/div[contains(@class,'MuiAutocomplete-popper')]/div/div[text()='No options']")));

        assertTrue(autocomplete.isNoOptions());
        cleanText(autocomplete.getInput());
        assertFalse(autocomplete.isNoOptions());
        assertEquals(2, autocomplete.getOptions2().size());
    }

    /**
     * free solo will not display the "No Options" for none matches
     *
     * @see <a href="https://mui.com/material-ui/react-autocomplete/#free-solo">
     * https://mui.com/material-ui/react-autocomplete/#free-solo</a>
     */
    @SuppressWarnings("all")
    public void testFreeSolo() {
        MuiAutocomplete autocomplete = driver.findComponent(By.id("FreeSolo.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiAutocomplete-root")).as(muiV5()).toAutocomplete();

        assertTrue(autocomplete.validate());

        autocomplete.getInput().sendKeys("abcdefg");
        assertThrows(NoSuchElementException.class, autocomplete::getOptions2);
        assertThrows(NoSuchElementException.class, () -> driver.findComponent(
                By.xpath("/html/body/div[contains(@class,'MuiAutocomplete-popper')]/div/div[text()='No options']")));
        autocomplete.getClearButton().click();
        assertEquals("", autocomplete.getInput().getDomAttribute("value"));
        autocomplete.closeOptions();
    }

    /**
     * option 0 is disabled and 1 is enabled.
     *
     * @see <a href="https://mui.com/material-ui/react-autocomplete/#disabled-options">
     * https://mui.com/material-ui/react-autocomplete/#disabled-options</a>
     */
    public void testDisabledOptions() {
        MuiAutocomplete autocomplete = driver.findComponent(By.id("DisabledOptions.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiAutocomplete-root")).as(muiV5()).toAutocomplete();

        assertTrue(autocomplete.validate());

        List<WebComponent> components = autocomplete.getOptions2();
        // tricky - the option does have aria-disabled as true but nothing else
        assertEquals("true", components.get(0).getDomAttribute("aria-disabled"));
        assertEquals("false", components.get(1).getDomAttribute("aria-disabled"));
        autocomplete.closeOptions();
    }

    /**
     * Multiple values testing
     *
     * @see <a href="https://mui.com/material-ui/react-autocomplete/#multiple-values">
     * https://mui.com/material-ui/react-autocomplete/#multiple-values</a>
     */
    public void testMultipleValues() {
        MuiAutocomplete autocomplete = driver.findComponent(By.id("Tags.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiAutocomplete-root")).as(muiV5()).toAutocomplete();

        assertTrue(autocomplete.validate());

        assertEquals(1, autocomplete.getAllSelectedOptions2().size());
        autocomplete.deselectByValue("Inception");

        autocomplete.selectByVisibleText("The Dark Knight");
        assertEquals(1, autocomplete.getAllSelectedOptions2().size());
        assertEquals("The Dark Knight", autocomplete.getAllSelectedOptions2().get(0).getText());

        autocomplete.selectByVisibleText("Star Wars: Episode V - The Empire Strikes Back");
        assertEquals(2, autocomplete.getAllSelectedOptions2().size());

        autocomplete.deselectByValue("The Dark Knight");
        assertEquals(1, autocomplete.getAllSelectedOptions2().size());
        assertEquals("Star Wars: Episode V - The Empire Strikes Back",
                autocomplete.getAllSelectedOptions2().get(0).getText());

        autocomplete.selectByVisibleText("Raiders of the Lost Ark");
        assertEquals(2, autocomplete.getAllSelectedOptions2().size());
        assertEquals("Star Wars: Episode V - The Empire Strikes Back",
                autocomplete.getAllSelectedOptions2().get(0).getText());
        assertEquals("Raiders of the Lost Ark", autocomplete.getAllSelectedOptions2().get(1).getText());

        autocomplete.deselectAll();
        assertEquals(0, autocomplete.getAllSelectedOptions2().size());
    }


    /**
     * Fixed options testing with first one is disabled
     *
     * @see <a href="https://mui.com/material-ui/react-autocomplete/#fixed-options">
     * https://mui.com/material-ui/react-autocomplete/#fixed-options</a>
     */
    public void testFixedOptions() {
        MuiAutocomplete autocomplete = driver.findComponent(By.id("FixedTags.js")).findComponent(By2.parent())
                .findComponent(By.className("MuiAutocomplete-root")).as(muiV5()).toAutocomplete();

        assertTrue(autocomplete.validate());

        assertFalse(autocomplete.getAllSelectedOptions2().get(0).isEnabled());
        assertEquals(2, autocomplete.getAllSelectedOptions2().size());

        // deselectAll should not be impacted by disabled one
        autocomplete.deselectAll();
        assertEquals(1, autocomplete.getAllSelectedOptions2().size());
    }

    public static void main(String[] args) {
        MuiAutocompleteTestCases test = new MuiAutocompleteTestCases();
        test.setUpDriver(EDGE);
        driver.navigate().to("https://mui.com/material-ui/react-autocomplete/");

        test.testComboBox();
        test.testPlayground();
        test.testCountry();
        test.testControlledStates();
        test.testFreeSolo();
        test.testDisabledOptions();
        test.testMultipleValues();
        test.testFixedOptions();
    }

}
