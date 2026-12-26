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
import com.github.grossopa.playwright.component.mui.v4.datadisplay.*;
import com.github.grossopa.playwright.component.mui.v4.feedback.*;
import com.github.grossopa.playwright.core.WebComponent;
import com.github.grossopa.playwright.examples.helper.AbstractBrowserSupport;

import java.util.List;

/**
 * Tests for MUI Data Display and Feedback components
 * Covers Avatar, Badge, Chip, Divider, List, Tooltip, Alert, Dialog, Snackbar, etc.
 *
 * @author Jack Yin
 * @since 1.12
 */
@SuppressWarnings("all")
public class MuiDataDisplayFeedbackTest extends AbstractBrowserSupport {

    private static final MuiComponents mui = MuiComponents.mui();

    /**
     * Test MUI Avatar component
     */
    public void testAvatar() {
        System.out.println("=== Testing MUI Avatar ===");
        driver.navigate("https://mui.com/material-ui/react-avatar/", 600_000);
        
        List<WebComponent> avatars = driver.findComponents(".MuiAvatar-root");
        System.out.println("Found " + avatars.size() + " avatars");
        
        if (!avatars.isEmpty()) {
            mui.setContext(avatars.get(0), driver);
            MuiAvatar avatar = mui.toAvatar();
            System.out.println("Avatar found");
            
            // Check if avatar has image
            String imgSrc = avatar.getAttribute("src");
            System.out.println("Avatar source: " + (imgSrc != null ? "Has image" : "Text/Icon avatar"));
        }
    }

    /**
     * Test MUI Badge component
     */
    public void testBadge() {
        System.out.println("\n=== Testing MUI Badge ===");
        driver.navigate("https://mui.com/material-ui/react-badge/", 600_000);
        
        List<WebComponent> badges = driver.findComponents(".MuiBadge-root");
        System.out.println("Found " + badges.size() + " badges");
        
        if (!badges.isEmpty()) {
            mui.setContext(badges.get(0), driver);
            MuiBadge badge = mui.toBadge();
            System.out.println("Badge component found");
            
            // Get badge content
            List<WebComponent> badgeContent = badge.findComponents(".MuiBadge-badge");
            if (!badgeContent.isEmpty()) {
                System.out.println("Badge text: " + badgeContent.get(0).innerText());
            }
        }
    }

    /**
     * Test MUI Chip component with actions
     */
    public void testChipWithActions() {
        System.out.println("\n=== Testing MUI Chip with Actions ===");
        driver.navigate("https://mui.com/material-ui/react-chip/", 600_000);
        
        List<WebComponent> chips = driver.findComponents(".MuiChip-root");
        System.out.println("Found " + chips.size() + " chips");
        
        if (chips.size() >= 2) {
            // Test regular chip
            mui.setContext(chips.get(0), driver);
            MuiChip regularChip = mui.toChip();
            System.out.println("Chip label: " + regularChip.innerText());
            
            // Test chip with delete action
            List<WebComponent> deletableChips = driver.findComponents(".MuiChip-deletable");
            if (!deletableChips.isEmpty()) {
                mui.setContext(deletableChips.get(0), driver);
                MuiChip deletableChip = mui.toChip();
                System.out.println("Deletable chip found");
                
                // Check for delete icon
                List<WebComponent> deleteIcons = deletableChip.findComponents(".MuiChip-deleteIcon");
                System.out.println("Has delete icon: " + !deleteIcons.isEmpty());
            }
        }
    }

    /**
     * Test MUI Divider component
     */
    public void testDivider() {
        System.out.println("\n=== Testing MUI Divider ===");
        driver.navigate("https://mui.com/material-ui/react-divider/", 600_000);
        
        List<WebComponent> dividers = driver.findComponents(".MuiDivider-root");
        System.out.println("Found " + dividers.size() + " dividers");
        
        if (!dividers.isEmpty()) {
            mui.setContext(dividers.get(0), driver);
            MuiDivider divider = mui.toDivider();
            System.out.println("Divider component found");
            
            // Check divider orientation
            String orientation = divider.getAttribute("aria-orientation");
            System.out.println("Divider orientation: " + (orientation != null ? orientation : "horizontal"));
        }
    }

    /**
     * Test MUI List component
     */
    public void testList() {
        System.out.println("\n=== Testing MUI List ===");
        driver.navigate("https://mui.com/material-ui/react-list/", 600_000);
        
        List<WebComponent> lists = driver.findComponents(".MuiList-root");
        System.out.println("Found " + lists.size() + " lists");
        
        if (!lists.isEmpty()) {
            mui.setContext(lists.get(0), driver);
            MuiList list = mui.toList();
            System.out.println("List component found");
            
            // Get list items
            List<WebComponent> listItems = list.findComponents(".MuiListItem-root");
            System.out.println("List contains " + listItems.size() + " items");
            
            if (!listItems.isEmpty()) {
                System.out.println("First item: " + listItems.get(0).innerText());
            }
        }
    }

    /**
     * Test MUI Tooltip component
     */
    public void testTooltip() {
        System.out.println("\n=== Testing MUI Tooltip ===");
        driver.navigate("https://mui.com/material-ui/react-tooltip/", 600_000);
        
        List<WebComponent> tooltips = driver.findComponents("[title]");
        System.out.println("Found " + tooltips.size() + " elements with title attribute");
        
        // Find tooltip wrapped elements
        List<WebComponent> tooltipWrappers = driver.findComponents(".MuiTooltip-popper");
        System.out.println("Found " + tooltipWrappers.size() + " tooltip poppers");
        
        if (!tooltipWrappers.isEmpty()) {
            System.out.println("Tooltip component structure found");
        }
    }

    /**
     * Test MUI Alert component
     */
    public void testAlert() {
        System.out.println("\n=== Testing MUI Alert ===");
        driver.navigate("https://mui.com/material-ui/react-alert/", 600_000);
        
        List<WebComponent> alerts = driver.findComponents(".MuiAlert-root");
        System.out.println("Found " + alerts.size() + " alerts");
        
        if (!alerts.isEmpty()) {
            mui.setContext(alerts.get(0), driver);
            MuiAlert alert = mui.toAlert();
            System.out.println("Alert component found");
            
            // Check alert severity
            String severity = alert.getAttribute("data-severity");
            System.out.println("Alert severity: " + (severity != null ? severity : "default"));
            
            // Get alert message
            System.out.println("Alert message: " + alert.innerText());
        }
    }

    /**
     * Test MUI Snackbar component
     */
    public void testSnackbar() {
        System.out.println("\n=== Testing MUI Snackbar ===");
        driver.navigate("https://mui.com/material-ui/react-snackbar/", 600_000);
        
        // Find snackbar trigger buttons
        List<WebComponent> buttons = driver.findComponents(".MuiButton-root");
        System.out.println("Found " + buttons.size() + " buttons (potential snackbar triggers)");
        
        // Look for snackbar container
        List<WebComponent> snackbars = driver.findComponents(".MuiSnackbar-root");
        System.out.println("Found " + snackbars.size() + " snackbar containers");
        
        if (!snackbars.isEmpty()) {
            mui.setContext(snackbars.get(0), driver);
            MuiSnackbar snackbar = mui.toSnackbar();
            System.out.println("Snackbar component found");
        }
    }

    /**
     * Test MUI Backdrop component
     */
    public void testBackdrop() {
        System.out.println("\n=== Testing MUI Backdrop ===");
        driver.navigate("https://mui.com/material-ui/react-backdrop/", 600_000);
        
        List<WebComponent> backdrops = driver.findComponents(".MuiBackdrop-root");
        System.out.println("Found " + backdrops.size() + " backdrop components");
        
        if (!backdrops.isEmpty()) {
            mui.setContext(backdrops.get(0), driver);
            MuiBackdrop backdrop = mui.toBackdrop();
            System.out.println("Backdrop component found");
            
            // Check visibility
            boolean isVisible = backdrop.isVisible();
            System.out.println("Backdrop visible: " + isVisible);
        }
    }

    /**
     * Test MUI Skeleton component (loading state)
     */
    public void testSkeleton() {
        System.out.println("\n=== Testing MUI Skeleton ===");
        driver.navigate("https://mui.com/material-ui/react-skeleton/", 600_000);
        
        List<WebComponent> skeletons = driver.findComponents(".MuiSkeleton-root");
        System.out.println("Found " + skeletons.size() + " skeleton loaders");
        
        if (!skeletons.isEmpty()) {
            mui.setContext(skeletons.get(0), driver);
            var skeleton = mui.toSkeleton();
            System.out.println("Skeleton loader found");
            
            // Check skeleton variant
            String variant = skeleton.getAttribute("data-variant");
            System.out.println("Skeleton variant: " + (variant != null ? variant : "text"));
        }
    }

    /**
     * Test combined data display scenario
     */
    public void testCombinedDataDisplay() {
        System.out.println("\n=== Testing Combined Data Display Scenario ===");
        driver.navigate("https://mui.com/material-ui/react-list/", 600_000);
        
        // Find list with avatars and badges
        List<WebComponent> lists = driver.findComponents(".MuiList-root");
        if (!lists.isEmpty()) {
            System.out.println("Found list component");
            
            // Look for avatars within list
            List<WebComponent> avatarsInList = lists.get(0).findComponents(".MuiAvatar-root");
            System.out.println("Avatars in list: " + avatarsInList.size());
            
            // Look for badges within list
            List<WebComponent> badgesInList = lists.get(0).findComponents(".MuiBadge-root");
            System.out.println("Badges in list: " + badgesInList.size());
        }
        
        // Find chips
        List<WebComponent> chips = driver.findComponents(".MuiChip-root");
        System.out.println("Total chips on page: " + chips.size());
    }

    /**
     * Main entry point. Starts the Playwright driver, runs all MUI data display and feedback tests and
     * prints a summary report.
     *
     * <p>Optional first argument or {@code MUI_DATA_DISPLAY_FILTER} environment variable to run
     * a single test by name.</p>
     *
     * @param args optional: first argument is the test name filter
     */
    public static void main(String[] args) {
        MuiDataDisplayFeedbackTest test = new MuiDataDisplayFeedbackTest();
        test.setUpDriver();

        String filter = args.length > 0 ? args[0] : System.getenv("MUI_DATA_DISPLAY_FILTER");

        try {
            test.runTestClass("MuiDataDisplayFeedbackTest", () -> {
                test.runIf(filter, "testAvatar", test::testAvatar);
                test.runIf(filter, "testBadge", test::testBadge);
                test.runIf(filter, "testChipWithActions", test::testChipWithActions);
                test.runIf(filter, "testDivider", test::testDivider);
                test.runIf(filter, "testList", test::testList);
                test.runIf(filter, "testTooltip", test::testTooltip);
                test.runIf(filter, "testAlert", test::testAlert);
                test.runIf(filter, "testSnackbar", test::testSnackbar);
                test.runIf(filter, "testBackdrop", test::testBackdrop);
                test.runIf(filter, "testSkeleton", test::testSkeleton);
                test.runIf(filter, "testCombinedDataDisplay", test::testCombinedDataDisplay);
            });
        } finally {
            test.tearDownAndReport();
        }

        if (test.hasFailures()) {
            System.exit(1);
        }
    }
}
