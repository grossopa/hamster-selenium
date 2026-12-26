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
package com.github.grossopa.playwright.examples.mui;

import com.github.grossopa.playwright.component.mui.MuiComponents;
import com.github.grossopa.playwright.component.mui.v4.datadisplay.MuiChip;
import com.github.grossopa.playwright.component.mui.v4.feedback.MuiDialog;
import com.github.grossopa.playwright.component.mui.v4.inputs.*;
import com.github.grossopa.playwright.component.mui.v4.navigation.MuiTabs;
import com.github.grossopa.playwright.core.WebComponent;
import com.github.grossopa.playwright.examples.helper.AbstractBrowserSupport;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Advanced tests for Material UI components with Playwright
 * Demonstrates more complex interactions and component combinations
 *
 * @author Jack Yin
 * @since 1.12
 */
@SuppressWarnings("all")
public class MuiAdvancedShowCase extends AbstractBrowserSupport {

    private static final MuiComponents mui = MuiComponents.mui();

    /**
     * Test MUI Button variants and states
     */
    public void testButtonVariants() {
        driver.navigate("https://mui.com/material-ui/react-button/", 600_000);
        System.out.println("Testing MUI Button Variants");
        
        // Find different button types
        List<WebComponent> containedButtons = driver.findComponents(".MuiButton-contained");
        List<WebComponent> outlinedButtons = driver.findComponents(".MuiButton-outlined");
        List<WebComponent> textButtons = driver.findComponents(".MuiButton-text");
        
        System.out.println("Found " + containedButtons.size() + " contained buttons");
        System.out.println("Found " + outlinedButtons.size() + " outlined buttons");
        System.out.println("Found " + textButtons.size() + " text buttons");
        
        // Test a contained button
        if (!containedButtons.isEmpty()) {
            mui.setContext(containedButtons.get(0), driver);
            MuiButton button = mui.toButton();
            assertTrue(button.isEnabled());
            System.out.println("Contained button: " + button.innerText());
        }
    }

    /**
     * Test MUI TextField with different states
     */
    public void testTextFieldStates() {
        driver.navigate("https://mui.com/material-ui/react-text-field/", 600_000);
        System.out.println("Testing MUI TextField States");
        
        // Find standard text fields
        List<WebComponent> standardFields = driver.findComponents(".MuiTextField-standard");
        List<WebComponent> filledFields = driver.findComponents(".MuiTextField-filled");
        List<WebComponent> outlinedFields = driver.findComponents(".MuiTextField-outlined");
        
        System.out.println("Found " + standardFields.size() + " standard text fields");
        System.out.println("Found " + filledFields.size() + " filled text fields");
        System.out.println("Found " + outlinedFields.size() + " outlined text fields");
        
        // Test filling an outlined text field
        if (!outlinedFields.isEmpty()) {
            mui.setContext(outlinedFields.get(0), driver);
            MuiTextField textField = mui.toTextField();
            textField.fill("Test input value");
            assertEquals("Test input value", textField.inputValue());
            System.out.println("Successfully filled outlined text field");
        }
    }

    /**
     * Test MUI Checkbox and Radio components
     */
    public void testCheckboxAndRadio() {
        driver.navigate("https://mui.com/material-ui/react-checkbox/", 600_000);
        System.out.println("Testing MUI Checkbox and Radio");
        
        // Find checkboxes
        List<WebComponent> checkboxes = driver.findComponents(".MuiCheckbox-root");
        System.out.println("Found " + checkboxes.size() + " checkboxes");
        
        if (!checkboxes.isEmpty()) {
            mui.setContext(checkboxes.get(0), driver);
            MuiCheckbox checkbox = mui.toCheckbox();
            boolean initialState = checkbox.isChecked();
            System.out.println("Initial checkbox state: " + initialState);
            
            // Toggle checkbox
            checkbox.click();
            boolean newState = checkbox.isChecked();
            System.out.println("New checkbox state: " + newState);
            assertNotEquals(initialState, newState);
        }
        
        // Navigate to radio page
        driver.navigate("https://mui.com/material-ui/react-radio/", 600_000);
        List<WebComponent> radios = driver.findComponents(".MuiRadio-root");
        System.out.println("Found " + radios.size() + " radio buttons");
        
        if (!radios.isEmpty()) {
            mui.setContext(radios.get(0), driver);
            MuiRadio radio = mui.toRadio();
            System.out.println("Radio checked: " + radio.isChecked());
        }
    }

    /**
     * Test MUI Switch component
     */
    public void testSwitch() {
        driver.navigate("https://mui.com/material-ui/react-switch/", 600_000);
        System.out.println("Testing MUI Switch");
        
        List<WebComponent> switches = driver.findComponents(".MuiSwitch-root");
        System.out.println("Found " + switches.size() + " switches");
        
        if (!switches.isEmpty()) {
            WebComponent switchRoot = switches.get(0);
            System.out.println("Switch component found");
            
            // Check initial state via the internal input element
            String checkedAttr = switchRoot.locator().locator("input[type='checkbox']").first().getAttribute("checked");
            System.out.println("Initial switch checked attribute: " + checkedAttr);
            
            // Toggle switch by clicking the root element
            switchRoot.click();
            System.out.println("Switch clicked");
            
            String newCheckedAttr = switchRoot.locator().locator("input[type='checkbox']").first().getAttribute("checked");
            System.out.println("New switch checked attribute: " + newCheckedAttr);
        }
    }

    /**
     * Test MUI Slider component
     */
    public void testSlider() {
        driver.navigate("https://mui.com/material-ui/react-slider/", 600_000);
        System.out.println("Testing MUI Slider");
        
        List<WebComponent> sliders = driver.findComponents(".MuiSlider-root");
        System.out.println("Found " + sliders.size() + " sliders");
        
        if (!sliders.isEmpty()) {
            mui.setContext(sliders.get(0), driver);
            MuiSlider slider = mui.toSlider();
            System.out.println("Slider found and accessible");
            
            // Get current value (if available)
            try {
                String ariaValue = slider.getAttribute("aria-valuenow");
                if (ariaValue != null) {
                    System.out.println("Slider value: " + ariaValue);
                }
            } catch (Exception e) {
                System.out.println("Could not get slider value: " + e.getMessage());
            }
        }
    }

    /**
     * Test MUI Chip component
     */
    public void testChip() {
        driver.navigate("https://mui.com/material-ui/react-chip/", 600_000);
        System.out.println("Testing MUI Chip");
        
        List<WebComponent> chips = driver.findComponents(".MuiChip-root");
        System.out.println("Found " + chips.size() + " chips");
        
        if (!chips.isEmpty()) {
            mui.setContext(chips.get(0), driver);
            MuiChip chip = mui.toChip();
            System.out.println("Chip label: " + chip.innerText());
            
            // Check if chip has delete action
            List<WebComponent> deleteIcons = chip.findComponents(".MuiChip-deleteIcon");
            System.out.println("Chip has delete icon: " + !deleteIcons.isEmpty());
        }
    }

    /**
     * Test MUI Tabs component
     */
    public void testTabs() {
        driver.navigate("https://mui.com/material-ui/react-tabs/", 600_000);
        System.out.println("Testing MUI Tabs");
        
        List<WebComponent> tabContainers = driver.findComponents(".MuiTabs-root");
        System.out.println("Found " + tabContainers.size() + " tab containers");
        
        if (!tabContainers.isEmpty()) {
            mui.setContext(tabContainers.get(0), driver);
            MuiTabs tabs = mui.toTabs();
            System.out.println("Tabs container found");
            
            // Get individual tabs
            List<WebComponent> tabList = tabs.findComponents(".MuiTab-root");
            System.out.println("Found " + tabList.size() + " tabs");
            
            if (!tabList.isEmpty()) {
                System.out.println("First tab: " + tabList.get(0).innerText());
            }
        }
    }

    /**
     * Test MUI Dialog component
     */
    public void testDialog() {
        driver.navigate("https://mui.com/material-ui/react-dialog/", 600_000);
        System.out.println("Testing MUI Dialog");
        
        // Find dialog trigger buttons
        List<WebComponent> openButtons = driver.findComponents("button");
        System.out.println("Found " + openButtons.size() + " buttons");
        
        // Look for dialog elements
        List<WebComponent> dialogs = driver.findComponents(".MuiDialog-root");
        System.out.println("Found " + dialogs.size() + " dialog containers");
        
        if (!dialogs.isEmpty()) {
            mui.setContext(dialogs.get(0), driver);
            MuiDialog dialog = mui.toDialog();
            System.out.println("Dialog component found");
        }
    }

    /**
     * Test MUI Rating component
     */
    public void testRating() {
        driver.navigate("https://mui.com/material-ui/react-rating/", 600_000);
        System.out.println("Testing MUI Rating");
        
        List<WebComponent> ratings = driver.findComponents(".MuiRating-root");
        System.out.println("Found " + ratings.size() + " rating components");
        
        if (!ratings.isEmpty()) {
            mui.setContext(ratings.get(0), driver);
            var rating = mui.toRating();
            System.out.println("Rating component found");
            
            // Get current rating value
            try {
                String value = rating.getAttribute("aria-valuenow");
                if (value != null) {
                    System.out.println("Current rating: " + value);
                }
            } catch (Exception e) {
                System.out.println("Could not get rating value");
            }
        }
    }

    /**
     * Test MUI Autocomplete component
     */
    public void testAutocomplete() {
        driver.navigate("https://mui.com/material-ui/react-autocomplete/", 600_000);
        System.out.println("Testing MUI Autocomplete");
        
        List<WebComponent> autocompleteComponents = driver.findComponents(".MuiAutocomplete-root");
        System.out.println("Found " + autocompleteComponents.size() + " autocomplete components");
        
        if (!autocompleteComponents.isEmpty()) {
            mui.setContext(autocompleteComponents.get(0), driver);
            var autocomplete = mui.toAutocomplete();
            System.out.println("Autocomplete component found");
        }
    }

    /**
     * Main entry point. Starts the Playwright driver, runs all advanced MUI component tests and
     * prints a summary report.
     *
     * <p>Optional first argument or {@code MUI_ADVANCED_FILTER} environment variable to run
     * a single test by name (e.g. {@code "testButtonVariants"}).</p>
     *
     * @param args optional: first argument is the test name filter
     */
    public static void main(String[] args) {
        MuiAdvancedShowCase test = new MuiAdvancedShowCase();
        test.setUpDriver();

        String filter = args.length > 0 ? args[0] : System.getenv("MUI_ADVANCED_FILTER");

        try {
            test.runTestClass("MuiAdvancedShowCase", () -> {
                test.runIf(filter, "testButtonVariants", test::testButtonVariants);
                test.runIf(filter, "testTextFieldStates", test::testTextFieldStates);
                test.runIf(filter, "testCheckboxAndRadio", test::testCheckboxAndRadio);
                test.runIf(filter, "testSwitch", test::testSwitch);
                test.runIf(filter, "testSlider", test::testSlider);
                test.runIf(filter, "testChip", test::testChip);
                test.runIf(filter, "testTabs", test::testTabs);
                test.runIf(filter, "testDialog", test::testDialog);
                test.runIf(filter, "testRating", test::testRating);
                test.runIf(filter, "testAutocomplete", test::testAutocomplete);
            });
        } finally {
            test.tearDownAndReport();
        }

        if (test.hasFailures()) {
            System.exit(1);
        }
    }
}
