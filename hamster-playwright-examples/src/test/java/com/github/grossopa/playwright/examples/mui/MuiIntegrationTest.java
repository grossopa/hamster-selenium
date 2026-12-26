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
import com.github.grossopa.playwright.component.mui.v4.navigation.MuiTabs;
import com.github.grossopa.playwright.core.WebComponent;
import com.github.grossopa.playwright.examples.helper.AbstractBrowserSupport;

import java.util.List;

/**
 * Integration tests demonstrating real-world MUI component scenarios
 * Combines multiple components in realistic user workflows
 *
 * @author Jack Yin
 * @since 1.12
 */
@SuppressWarnings("all")
public class MuiIntegrationTest extends AbstractBrowserSupport {

    private static final MuiComponents mui = MuiComponents.mui();

    /**
     * Test e-commerce product filter scenario
     * Simulates filtering products by category, price range, and rating
     */
    public void testEcommerceFilterScenario() {
        System.out.println("=== E-Commerce Filter Scenario ===");
        driver.navigate("https://mui.com/material-ui/react-select/", 600_000);
        
        // Step 1: Select category (using Select component)
        List<WebComponent> selects = driver.findComponents(".MuiSelect-root");
        if (!selects.isEmpty()) {
            mui.setContext(selects.get(0), driver);
            var categorySelect = mui.toSelect();
            System.out.println("Step 1: Category selector found");
            
            // Get available options
            List<WebComponent> options = categorySelect.findComponents("option");
            System.out.println("  Available categories: " + options.size());
        }
        
        // Step 2: Set price range (using Slider component)
        driver.navigate("https://mui.com/material-ui/react-slider/", 600_000);
        List<WebComponent> sliders = driver.findComponents(".MuiSlider-root");
        if (!sliders.isEmpty()) {
            mui.setContext(sliders.get(0), driver);
            MuiSlider priceSlider = mui.toSlider();
            System.out.println("Step 2: Price range slider found");
            
            String currentValue = priceSlider.getAttribute("aria-valuenow");
            System.out.println("  Current price range: " + (currentValue != null ? currentValue : "N/A"));
        }
        
        // Step 3: Apply filters (using Button component)
        driver.navigate("https://mui.com/material-ui/react-button/", 600_000);
        List<WebComponent> buttons = driver.findComponents(".MuiButton-contained");
        if (!buttons.isEmpty()) {
            mui.setContext(buttons.get(0), driver);
            MuiButton applyButton = mui.toButton();
            System.out.println("Step 3: Apply filter button found");
            System.out.println("  Button text: " + applyButton.innerText());
        }
        
        System.out.println("E-commerce filter workflow completed!");
    }

    /**
     * Test user profile editing scenario
     * Simulates editing user information with various input types
     */
    public void testUserProfileEditScenario() {
        System.out.println("\n=== User Profile Edit Scenario ===");
        driver.navigate("https://mui.com/material-ui/react-text-field/", 600_000);
        
        // Step 1: Fill text fields (name, email, bio)
        List<WebComponent> textFields = driver.findComponents(".MuiTextField-root");
        System.out.println("Step 1: Found " + textFields.size() + " text input fields");
        
        if (textFields.size() >= 3) {
            // Target inner input elements for fill operations
            textFields.get(0).findComponent("input").fill("John Doe");
            System.out.println("  Name filled");
            
            textFields.get(1).findComponent("input").fill("john.doe@example.com");
            System.out.println("  Email filled");
            
            textFields.get(2).findComponent("input").fill("Software developer passionate about testing");
            System.out.println("  Bio filled");
        }
        
        // Step 2: Select gender (using Radio)
        driver.navigate("https://mui.com/material-ui/react-radio/", 600_000);
        List<WebComponent> radios = driver.findComponents(".MuiRadio-root");
        if (!radios.isEmpty()) {
            System.out.println("Step 2: Gender selection radios found (" + radios.size() + " options)");
        }
        
        // Step 3: Toggle notifications (using Switch)
        driver.navigate("https://mui.com/material-ui/react-switch/", 600_000);
        List<WebComponent> switches = driver.findComponents(".MuiSwitch-root");
        if (!switches.isEmpty()) {
            System.out.println("Step 3: Notification toggle found");
            // Click the switch root to toggle
            switches.get(0).click();
            System.out.println("  Notifications toggled");
        }
        
        // Step 4: Save changes (using Button)
        driver.navigate("https://mui.com/material-ui/react-button/", 600_000);
        List<WebComponent> saveButtons = driver.findComponents(".MuiButton-containedPrimary");
        if (!saveButtons.isEmpty()) {
            mui.setContext(saveButtons.get(0), driver);
            MuiButton saveButton = mui.toButton();
            System.out.println("Step 4: Save button found - " + saveButton.innerText());
        }
        
        System.out.println("User profile edit workflow completed!");
    }

    /**
     * Test dashboard navigation scenario
     * Simulates navigating through a dashboard with tabs and menus
     */
    public void testDashboardNavigationScenario() {
        System.out.println("\n=== Dashboard Navigation Scenario ===");
        driver.navigate("https://mui.com/material-ui/react-tabs/", 600_000);
        
        // Step 1: Navigate between dashboard sections using tabs
        List<WebComponent> tabContainers = driver.findComponents(".MuiTabs-root");
        if (!tabContainers.isEmpty()) {
            mui.setContext(tabContainers.get(0), driver);
            MuiTabs dashboardTabs = mui.toTabs();
            List<WebComponent> tabs = dashboardTabs.findComponents(".MuiTab-root");
            
            System.out.println("Step 1: Dashboard sections available: " + tabs.size());
            
            // Navigate to different sections
            String[] sections = {"Overview", "Analytics", "Settings"};
            for (int i = 0; i < Math.min(tabs.size(), sections.length); i++) {
                System.out.println("  Navigating to: " + sections[i]);
                tabs.get(i).click();
                
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        
        // Step 2: Access user menu
        driver.navigate("https://mui.com/material-ui/react-menu/", 600_000);
        List<WebComponent> menuTriggers = driver.findComponents("button[aria-haspopup='true']");
        if (!menuTriggers.isEmpty()) {
            System.out.println("Step 2: User menu trigger found");
            System.out.println("  Menu options would include: Profile, Settings, Logout");
        }
        
        // Step 3: View notifications (using Badge)
        driver.navigate("https://mui.com/material-ui/react-badge/", 600_000);
        List<WebComponent> badges = driver.findComponents(".MuiBadge-root");
        if (!badges.isEmpty()) {
            System.out.println("Step 3: Notification badge found");
            
            List<WebComponent> badgeContent = badges.get(0).findComponents(".MuiBadge-badge");
            if (!badgeContent.isEmpty()) {
                System.out.println("  Unread notifications: " + badgeContent.get(0).innerText());
            }
        }
        
        System.out.println("Dashboard navigation workflow completed!");
    }

    /**
     * Test data table with pagination scenario
     * Simulates viewing and paginating through a data table
     */
    public void testDataTablePaginationScenario() {
        System.out.println("\n=== Data Table with Pagination Scenario ===");
        driver.navigate("https://mui.com/material-ui/react-table/", 600_000);
        
        // Step 1: View data table
        List<WebComponent> tables = driver.findComponents("table");
        System.out.println("Step 1: Found " + tables.size() + " data tables");
        
        if (!tables.isEmpty()) {
            // Count rows
            List<WebComponent> rows = tables.get(0).findComponents("tr");
            System.out.println("  Table contains " + rows.size() + " rows");
        }
        
        // Step 2: Use pagination controls
        driver.navigate("https://mui.com/material-ui/react-pagination/", 600_000);
        List<WebComponent> paginations = driver.findComponents(".MuiPagination-root");
        if (!paginations.isEmpty()) {
            System.out.println("Step 2: Pagination controls found");
            
            List<WebComponent> pageItems = paginations.get(0).findComponents(".MuiPaginationItem-root");
            System.out.println("  Available pages: " + pageItems.size());
            
            // Navigate to next page
            for (WebComponent item : pageItems) {
                String ariaLabel = item.getAttribute("aria-label");
                if ("Go to next page".equals(ariaLabel)) {
                    System.out.println("  Next page button found");
                    break;
                }
            }
        }
        
        // Step 3: Adjust items per page (using Select)
        driver.navigate("https://mui.com/material-ui/react-select/", 600_000);
        List<WebComponent> selects = driver.findComponents(".MuiSelect-root");
        if (!selects.isEmpty()) {
            System.out.println("Step 3: Items per page selector found");
        }
        
        System.out.println("Data table pagination workflow completed!");
    }

    /**
     * Test form validation and error handling scenario
     */
    public void testFormValidationScenario() {
        System.out.println("\n=== Form Validation & Error Handling Scenario ===");
        driver.navigate("https://mui.com/material-ui/react-text-field/", 600_000);
        
        // Step 1: Submit form with empty fields
        List<WebComponent> textFields = driver.findComponents(".MuiTextField-root");
        if (!textFields.isEmpty()) {
            // Target inner input element for fill operations
            WebComponent input = textFields.get(0).findComponent("input");
            input.fill("");
            System.out.println("Step 1: Required field left empty");
            
            // Check for error state on root element
            String className = textFields.get(0).getAttribute("class");
            boolean hasError = className != null && className.contains("Mui-error");
            System.out.println("  Error state detected: " + hasError);
        }
        
        // Step 2: Show error message (using Alert)
        driver.navigate("https://mui.com/material-ui/react-alert/", 600_000);
        List<WebComponent> alerts = driver.findComponents(".MuiAlert-root");
        if (!alerts.isEmpty()) {
            mui.setContext(alerts.get(0), driver);
            var errorAlert = mui.toAlert();
            String severity = errorAlert.getAttribute("data-severity");
            
            if ("error".equals(severity)) {
                System.out.println("Step 2: Error alert displayed");
                System.out.println("  Message: " + errorAlert.innerText());
            }
        }
        
        // Step 3: Fix validation errors
        driver.navigate("https://mui.com/material-ui/react-text-field/", 600_000);
        textFields = driver.findComponents(".MuiTextField-root");
        if (!textFields.isEmpty()) {
            WebComponent input = textFields.get(0).findComponent("input");
            input.fill("Valid input value");
            System.out.println("Step 3: Field corrected with valid input");
            
            // Verify error cleared on root element
            String className = textFields.get(0).getAttribute("class");
            boolean stillHasError = className != null && className.contains("Mui-error");
            System.out.println("  Error cleared: " + !stillHasError);
        }
        
        System.out.println("Form validation workflow completed!");
    }

    /**
     * Test multi-step wizard scenario
     */
    public void testMultiStepWizardScenario() {
        System.out.println("\n=== Multi-Step Wizard Scenario ===");
        driver.navigate("https://mui.com/material-ui/react-stepper/", 600_000);
        
        // Step 1: Display stepper
        List<WebComponent> steppers = driver.findComponents(".MuiStepper-root");
        if (!steppers.isEmpty()) {
            System.out.println("Step 1: Wizard stepper found");
            
            List<WebComponent> steps = steppers.get(0).findComponents(".MuiStep-root");
            System.out.println("  Total steps: " + steps.size());
            
            // Print step labels
            for (int i = 0; i < steps.size(); i++) {
                System.out.println("    Step " + (i + 1) + ": " + steps.get(i).innerText());
            }
        }
        
        // Step 2: Fill step 1 form
        driver.navigate("https://mui.com/material-ui/react-text-field/", 600_000);
        List<WebComponent> fields = driver.findComponents(".MuiTextField-root");
        if (!fields.isEmpty()) {
            System.out.println("Step 2: Step 1 form fields found (" + fields.size() + " fields)");
            
            mui.setContext(fields.get(0), driver);
            WebComponent step1Input = fields.get(0).findComponent("input");
            step1Input.fill("Step 1 data");
            System.out.println("  Step 1 data entered");
        }
        
        // Step 3: Click Next button
        driver.navigate("https://mui.com/material-ui/react-button/", 600_000);
        List<WebComponent> nextButtons = driver.findComponents(".MuiButton-contained");
        if (!nextButtons.isEmpty()) {
            mui.setContext(nextButtons.get(0), driver);
            MuiButton nextButton = mui.toButton();
            System.out.println("Step 3: Next button found - " + nextButton.innerText());
        }
        
        // Step 4: Complete final step and submit
        System.out.println("Step 4: Final step - Review and Submit");
        List<WebComponent> submitButtons = driver.findComponents(".MuiButton-containedPrimary");
        if (!submitButtons.isEmpty()) {
            mui.setContext(submitButtons.get(0), driver);
            MuiButton submitButton = mui.toButton();
            System.out.println("  Submit button: " + submitButton.innerText());
        }
        
        System.out.println("Multi-step wizard workflow completed!");
    }

    /**
     * Main entry point. Starts the Playwright driver, runs all MUI integration tests and
     * prints a summary report.
     *
     * <p>Optional first argument or {@code MUI_INTEGRATION_FILTER} environment variable to run
     * a single test by name.</p>
     *
     * @param args optional: first argument is the test name filter
     */
    public static void main(String[] args) {
        MuiIntegrationTest test = new MuiIntegrationTest();
        test.setUpDriver();

        String filter = args.length > 0 ? args[0] : System.getenv("MUI_INTEGRATION_FILTER");

        try {
            test.runTestClass("MuiIntegrationTest", () -> {
                test.runIf(filter, "testEcommerceFilterScenario", test::testEcommerceFilterScenario);
                test.runIf(filter, "testUserProfileEditScenario", test::testUserProfileEditScenario);
                test.runIf(filter, "testDashboardNavigationScenario", test::testDashboardNavigationScenario);
                test.runIf(filter, "testDataTablePaginationScenario", test::testDataTablePaginationScenario);
                test.runIf(filter, "testFormValidationScenario", test::testFormValidationScenario);
                test.runIf(filter, "testMultiStepWizardScenario", test::testMultiStepWizardScenario);
            });
        } finally {
            test.tearDownAndReport();
        }

        if (test.hasFailures()) {
            System.exit(1);
        }
    }
}
