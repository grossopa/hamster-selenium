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
import com.github.grossopa.playwright.component.mui.v4.inputs.MuiButton;
import com.github.grossopa.playwright.component.mui.v4.inputs.MuiTextField;
import com.github.grossopa.playwright.core.WebComponent;
import com.github.grossopa.playwright.examples.helper.AbstractBrowserSupport;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests Material UI components with Playwright
 *
 * @author Jack Yin
 * @since 1.12
 */
@SuppressWarnings("all")
public class MuiShowCase extends AbstractBrowserSupport {

    private static final MuiComponents mui = MuiComponents.mui();

    /**
     * Test MUI Button component
     * Demonstrates finding and interacting with Material UI buttons
     */
    public void testButton() {
        driver.navigate("https://mui.com/material-ui/react-button/", 600_000);
        System.out.println("MUI Button page loaded");
        
        // Find all buttons on the page
        List<WebComponent> buttonComponents = driver.findComponents(".MuiButton-root");
        System.out.println("Found " + buttonComponents.size() + " buttons");
        
        if (!buttonComponents.isEmpty()) {
            // Convert first button to MuiButton
            mui.setContext(buttonComponents.get(0), driver);
            MuiButton button = mui.toButton();
            System.out.println("Button text: " + button.innerText());
            System.out.println("Button enabled: " + button.isEnabled());
            
            // Verify button properties
            assertNotNull(button);
            assertTrue(button.isEnabled());
        }
    }

    /**
     * Test MUI TextField component
     * Demonstrates working with Material UI text fields
     */
    public void testTextField() {
        driver.navigate("https://mui.com/material-ui/react-text-field/", 600_000);
        System.out.println("MUI TextField page loaded");
        
        // Find text field components
        List<WebComponent> textFieldComponents = driver.findComponents(".MuiTextField-root");
        System.out.println("Found " + textFieldComponents.size() + " text fields");
        
        if (!textFieldComponents.isEmpty()) {
            // Convert to MuiTextField
            mui.setContext(textFieldComponents.get(0), driver);
            MuiTextField textField = mui.toTextField();
            System.out.println("Text field found");
            
            // Find the actual input element inside the TextField wrapper
            List<WebComponent> inputs = textField.findComponents("input");
            if (!inputs.isEmpty()) {
                // Fill the input element directly
                inputs.get(0).fill("Hello MUI with Playwright!");
                System.out.println("Text field filled");
                
                // Verify the value
                String value = inputs.get(0).inputValue();
                assertEquals("Hello MUI with Playwright!", value);
                System.out.println("Text field value: " + value);
            } else {
                System.out.println("Warning: No input element found in TextField");
            }
        }
    }

    /**
     * Test multiple MUI components together
     * Demonstrates working with various MUI components in a real scenario
     */
    public void testMultipleComponents() {
        driver.navigate("https://mui.com/material-ui/getting-started/templates/", 600_000);
        System.out.println("MUI Templates page loaded");
        
        // Find buttons
        List<WebComponent> buttons = driver.findComponents(".MuiButton-root");
        System.out.println("Found " + buttons.size() + " buttons");
        
        // Find text fields
        List<WebComponent> textFields = driver.findComponents(".MuiTextField-root");
        System.out.println("Found " + textFields.size() + " text fields");
        
        // Find input elements
        List<WebComponent> inputs = driver.findComponents("input");
        System.out.println("Found " + inputs.size() + " input elements");
        
        // Interact with first available button
        if (!buttons.isEmpty()) {
            mui.setContext(buttons.get(0), driver);
            MuiButton button = mui.toButton();
            System.out.println("First button: " + button.innerText());
        }
    }

    /**
     * Test MUI Select component
     * Demonstrates working with Material UI select dropdowns
     */
    public void testSelect() {
        driver.navigate("https://mui.com/material-ui/react-select/", 600_000);
        System.out.println("MUI Select page loaded");
        
        // Find select components
        List<WebComponent> selectComponents = driver.findComponents(".MuiSelect-root");
        System.out.println("Found " + selectComponents.size() + " select components");
        
        if (!selectComponents.isEmpty()) {
            mui.setContext(selectComponents.get(0), driver);
            var select = mui.toSelect();
            System.out.println("Select component found");
            
            // Get options
            List<WebComponent> options = select.findComponents("option");
            System.out.println("Found " + options.size() + " options");
            
            if (!options.isEmpty()) {
                System.out.println("First option: " + options.get(0).innerText());
            }
        }
    }

    /**
     * Test MUI Checkbox component
     * Demonstrates working with Material UI checkboxes
     */
    public void testCheckbox() {
        driver.navigate("https://mui.com/material-ui/react-checkbox/", 600_000);
        System.out.println("MUI Checkbox page loaded");
        
        // Find checkbox components
        List<WebComponent> checkboxComponents = driver.findComponents(".MuiCheckbox-root");
        System.out.println("Found " + checkboxComponents.size() + " checkbox components");
        
        if (!checkboxComponents.isEmpty()) {
            mui.setContext(checkboxComponents.get(0), driver);
            var checkbox = mui.toCheckbox();
            System.out.println("Checkbox found");
            System.out.println("Checkbox checked: " + checkbox.isChecked());
        }
    }

    /**
     * Main entry point. Starts the Playwright driver, runs all MUI component tests and
     * prints a summary report.
     *
     * <p>Optional first argument or {@code MUI_FILTER} environment variable to run
     * a single test by name (e.g. {@code "testButton"}).</p>
     *
     * @param args optional: first argument is the test name filter
     */
    public static void main(String[] args) {
        MuiShowCase test = new MuiShowCase();
        test.setUpDriver();

        String filter = args.length > 0 ? args[0] : System.getenv("MUI_FILTER");

        try {
            test.runTestClass("MuiShowCase", () -> {
                test.runIf(filter, "testButton", test::testButton);
                test.runIf(filter, "testTextField", test::testTextField);
                test.runIf(filter, "testMultipleComponents", test::testMultipleComponents);
                test.runIf(filter, "testSelect", test::testSelect);
                test.runIf(filter, "testCheckbox", test::testCheckbox);
            });
        } finally {
            test.tearDownAndReport();
        }

        if (test.hasFailures()) {
            System.exit(1);
        }
    }
}
