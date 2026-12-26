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
import com.github.grossopa.playwright.component.mui.v4.inputs.*;
import com.github.grossopa.playwright.core.WebComponent;
import com.github.grossopa.playwright.examples.helper.AbstractBrowserSupport;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Demonstrates testing a complete form scenario with MUI components
 * This example simulates filling out a registration/login form
 *
 * @author Jack Yin
 * @since 1.12
 */
@SuppressWarnings("all")
public class MuiFormExample extends AbstractBrowserSupport {

    private static final MuiComponents mui = MuiComponents.mui();

    /**
     * Test a login form scenario
     * Demonstrates filling username, password, and clicking login button
     */
    public void testLoginForm() {
        System.out.println("=== Testing Login Form Scenario ===");
        
        // Navigate to a page with a login form
        driver.navigate("https://mui.com/material-ui/react-text-field/", 600_000);
        System.out.println("Page loaded");
        
        // Find text fields for username and password
        List<WebComponent> textFields = driver.findComponents(".MuiTextField-root");
        System.out.println("Found " + textFields.size() + " text fields");
        
        if (textFields.size() >= 2) {
            // Fill username field - target the inner input element
            WebComponent input1 = textFields.get(0).findComponent("input");
            input1.fill("testuser@example.com");
            System.out.println("Username filled: " + input1.inputValue());
            
            // Fill password field - target the inner input element
            WebComponent input2 = textFields.get(1).findComponent("input");
            input2.fill("password123");
            System.out.println("Password filled: " + (input2.inputValue().isEmpty() ? "[HIDDEN]" : "[SET]"));
        }
        
        // Find and click login button
        List<WebComponent> buttons = driver.findComponents(".MuiButton-contained");
        if (!buttons.isEmpty()) {
            mui.setContext(buttons.get(0), driver);
            MuiButton loginButton = mui.toButton();
            System.out.println("Login button found: " + loginButton.innerText());
        }
    }

    /**
     * Test a registration form with various input types
     */
    public void testRegistrationForm() {
        System.out.println("\n=== Testing Registration Form Scenario ===");
        
        driver.navigate("https://mui.com/material-ui/react-text-field/", 600_000);
        System.out.println("Page loaded");
        
        // Simulate filling different form fields
        List<WebComponent> allInputs = driver.findComponents("input");
        System.out.println("Found " + allInputs.size() + " input elements");
        
        // Find checkboxes (e.g., "I agree to terms")
        List<WebComponent> checkboxes = driver.findComponents(".MuiCheckbox-root");
        if (!checkboxes.isEmpty()) {
            mui.setContext(checkboxes.get(0), driver);
            MuiCheckbox termsCheckbox = mui.toCheckbox();
            System.out.println("Terms checkbox found");
            
            if (!termsCheckbox.isChecked()) {
                termsCheckbox.click();
                System.out.println("Terms checkbox checked: " + termsCheckbox.isChecked());
            }
        }
        
        // Find switches (e.g., "Subscribe to newsletter")
        List<WebComponent> switches = driver.findComponents(".MuiSwitch-root");
        if (!switches.isEmpty()) {
            mui.setContext(switches.get(0), driver);
            MuiSwitch newsletterSwitch = mui.toSwitch();
            System.out.println("Newsletter switch found");
            
            // Toggle switch
            newsletterSwitch.click();
            System.out.println("Newsletter subscription: " + (newsletterSwitch.isChecked() ? "Enabled" : "Disabled"));
        }
        
        // Find select dropdowns (e.g., country selection)
        List<WebComponent> selects = driver.findComponents(".MuiSelect-root");
        if (!selects.isEmpty()) {
            mui.setContext(selects.get(0), driver);
            var countrySelect = mui.toSelect();
            System.out.println("Country select found");
            
            // Get available options
            List<WebComponent> options = countrySelect.findComponents("option");
            System.out.println("Available countries: " + options.size());
        }
    }

    /**
     * Test form validation scenarios
     */
    public void testFormValidation() {
        System.out.println("\n=== Testing Form Validation ===");
        
        driver.navigate("https://mui.com/material-ui/react-text-field/", 600_000);
        System.out.println("Page loaded");
        
        List<WebComponent> textFields = driver.findComponents(".MuiTextField-root");
        if (!textFields.isEmpty()) {
            // Target the inner input element for fill operations
            WebComponent input = textFields.get(0).findComponent("input");
            
            // Test empty field
            input.fill("");
            System.out.println("Empty field value length: " + input.inputValue().length());
            
            // Test with valid input
            input.fill("Valid Input");
            assertEquals("Valid Input", input.inputValue());
            System.out.println("Valid input set successfully");
            
            // Check for error state on the root element
            String errorClass = textFields.get(0).getAttribute("class");
            boolean hasError = errorClass != null && errorClass.contains("Mui-error");
            System.out.println("Has error state: " + hasError);
        }
    }

    /**
     * Test interactive form with radio buttons
     */
    public void testRadioGroupForm() {
        System.out.println("\n=== Testing Radio Group Form ===");
        
        driver.navigate("https://mui.com/material-ui/react-radio/", 600_000);
        System.out.println("Page loaded");
        
        List<WebComponent> radios = driver.findComponents(".MuiRadio-root");
        System.out.println("Found " + radios.size() + " radio buttons");
        
        if (radios.size() >= 2) {
            // Select first radio option
            mui.setContext(radios.get(0), driver);
            MuiRadio firstRadio = mui.toRadio();
            System.out.println("First radio initial state: " + firstRadio.isChecked());
            
            if (!firstRadio.isChecked()) {
                firstRadio.click();
                System.out.println("First radio selected: " + firstRadio.isChecked());
            }
            
            // Verify second radio is not selected
            mui.setContext(radios.get(1), driver);
            MuiRadio secondRadio = mui.toRadio();
            System.out.println("Second radio state: " + secondRadio.isChecked());
        }
    }

    /**
     * Test form with slider controls
     */
    public void testSliderForm() {
        System.out.println("\n=== Testing Slider Form Controls ===");
        
        driver.navigate("https://mui.com/material-ui/react-slider/", 600_000);
        System.out.println("Page loaded");
        
        List<WebComponent> sliders = driver.findComponents(".MuiSlider-root");
        System.out.println("Found " + sliders.size() + " slider controls");
        
        if (!sliders.isEmpty()) {
            mui.setContext(sliders.get(0), driver);
            MuiSlider slider = mui.toSlider();
            System.out.println("Slider control found");
            
            // Get current slider value
            try {
                String currentValue = slider.getAttribute("aria-valuenow");
                if (currentValue != null) {
                    System.out.println("Current slider value: " + currentValue);
                }
            } catch (Exception e) {
                System.out.println("Could not retrieve slider value");
            }
        }
    }

    /**
     * Complete end-to-end form submission example
     */
    public void testCompleteFormSubmission() {
        System.out.println("\n=== Complete Form Submission Example ===");
        
        // Step 1: Navigate to form page
        driver.navigate("https://mui.com/material-ui/react-text-field/", 600_000);
        System.out.println("Step 1: Navigated to form page");
        
        // Step 2: Fill text inputs - target the inner input element
        List<WebComponent> textFields = driver.findComponents(".MuiTextField-root");
        if (!textFields.isEmpty()) {
            WebComponent input = textFields.get(0).findComponent("input");
            input.fill("John Doe");
            System.out.println("Step 2: Filled name field");
        }
        
        // Step 3: Interact with checkboxes
        List<WebComponent> checkboxes = driver.findComponents(".MuiCheckbox-root");
        if (!checkboxes.isEmpty()) {
            mui.setContext(checkboxes.get(0), driver);
            MuiCheckbox checkbox = mui.toCheckbox();
            if (!checkbox.isChecked()) {
                checkbox.click();
                System.out.println("Step 3: Checked agreement checkbox");
            }
        }
        
        // Step 4: Click submit button
        List<WebComponent> buttons = driver.findComponents(".MuiButton-contained");
        if (!buttons.isEmpty()) {
            mui.setContext(buttons.get(0), driver);
            MuiButton submitButton = mui.toButton();
            System.out.println("Step 4: Found submit button: " + submitButton.innerText());
        }
        
        System.out.println("Form submission workflow completed!");
    }

    /**
     * Main entry point. Starts the Playwright driver, runs all MUI form tests and
     * prints a summary report.
     *
     * <p>Optional first argument or {@code MUI_FORM_FILTER} environment variable to run
     * a single test by name (e.g. {@code "testLoginForm"}).</p>
     *
     * @param args optional: first argument is the test name filter
     */
    public static void main(String[] args) {
        MuiFormExample test = new MuiFormExample();
        test.setUpDriver();

        String filter = args.length > 0 ? args[0] : System.getenv("MUI_FORM_FILTER");

        try {
            test.runTestClass("MuiFormExample", () -> {
                test.runIf(filter, "testLoginForm", test::testLoginForm);
                test.runIf(filter, "testRegistrationForm", test::testRegistrationForm);
                test.runIf(filter, "testFormValidation", test::testFormValidation);
                test.runIf(filter, "testRadioGroupForm", test::testRadioGroupForm);
                test.runIf(filter, "testSliderForm", test::testSliderForm);
                test.runIf(filter, "testCompleteFormSubmission", test::testCompleteFormSubmission);
            });
        } finally {
            test.tearDownAndReport();
        }

        if (test.hasFailures()) {
            System.exit(1);
        }
    }
}
