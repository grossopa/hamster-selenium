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
package com.github.grossopa.playwright.component.mui;

import com.github.grossopa.playwright.component.mui.config.MuiConfig;
import com.github.grossopa.playwright.component.mui.v4.feedback.MuiAlert;
import com.github.grossopa.playwright.component.mui.v4.feedback.MuiCircularProgress;
import com.github.grossopa.playwright.component.mui.v4.feedback.MuiDialog;
import com.github.grossopa.playwright.component.mui.v4.feedback.MuiLinearProgress;
import com.github.grossopa.playwright.component.mui.v4.feedback.MuiSnackbar;
import com.github.grossopa.playwright.component.mui.v4.inputs.MuiButton;
import com.github.grossopa.playwright.component.mui.v4.inputs.MuiSelect;
import com.github.grossopa.playwright.component.mui.v4.inputs.MuiSlider;
import com.github.grossopa.playwright.component.mui.v4.lab.MuiAutocomplete;
import com.github.grossopa.playwright.component.mui.v4.lab.MuiPagination;
import com.github.grossopa.playwright.component.mui.v4.navigation.MuiAccordionActions;
import com.github.grossopa.playwright.component.mui.v4.navigation.MuiAccordionDetails;
import com.github.grossopa.playwright.component.mui.v4.navigation.MuiAccordionSummary;
import com.github.grossopa.playwright.component.mui.v4.navigation.MuiBottomNavigation;
import com.github.grossopa.playwright.component.mui.v4.navigation.MuiBottomNavigationAction;
import com.github.grossopa.playwright.component.mui.v4.navigation.MuiBreadcrumbs;
import com.github.grossopa.playwright.component.mui.v4.navigation.MuiLink;
import com.github.grossopa.playwright.component.mui.v4.navigation.MuiStepper;
import com.github.grossopa.playwright.component.mui.v4.navigation.MuiTabs;
import com.github.grossopa.playwright.component.mui.v4.surfaces.MuiCard;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.WebComponent;
import com.microsoft.playwright.Locator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Tests for {@link MuiComponents}
 *
 * @author Jack Yin
 * @since 1.12
 */
class MuiComponentsTest {

    MuiComponents testSubject;
    ComponentDriver driver = mock(ComponentDriver.class);
    WebComponent component = mock(WebComponent.class);
    Locator locator = mock(Locator.class);

    @BeforeEach
    void setUp() {
        testSubject = new MuiComponents();
        testSubject.setContext(component, driver);
        when(component.locator()).thenReturn(locator);
    }

    @Test
    void testDefaultConstructor() {
        MuiComponents instance = new MuiComponents();
        assertNotNull(instance);
    }

    @Test
    void testConfigConstructor() {
        MuiConfig config = new MuiConfig();
        MuiComponents instance = new MuiComponents(config);
        assertNotNull(instance);
    }

    @Test
    void mui() {
        MuiComponents instance = MuiComponents.mui();
        assertNotNull(instance);
    }

    @Test
    void muiV5() {
        MuiComponents instance = MuiComponents.muiV5();
        assertNotNull(instance);
    }

    @Test
    void toButtonReturnsCorrectType() {
        assertInstanceOf(MuiButton.class, testSubject.toButton());
    }

    @Test
    void toSelectReturnsCorrectType() {
        assertInstanceOf(MuiSelect.class, testSubject.toSelect());
    }

    @Test
    void toSliderReturnsCorrectType() {
        assertInstanceOf(MuiSlider.class, testSubject.toSlider());
    }

    @Test
    void toDialogReturnsCorrectType() {
        assertInstanceOf(MuiDialog.class, testSubject.toDialog());
    }

    @Test
    void toAlertReturnsCorrectType() {
        assertInstanceOf(MuiAlert.class, testSubject.toAlert());
    }

    @Test
    void toSnackbarReturnsCorrectType() {
        assertInstanceOf(MuiSnackbar.class, testSubject.toSnackbar());
    }

    @Test
    void toCircularProgressReturnsCorrectType() {
        assertNotNull(testSubject.toCircularProgress());
        assertInstanceOf(MuiCircularProgress.class, testSubject.toCircularProgress());
    }

    @Test
    void toLinearProgressReturnsCorrectType() {
        assertNotNull(testSubject.toLinearProgress());
        assertInstanceOf(MuiLinearProgress.class, testSubject.toLinearProgress());
    }

    @Test
    void toCardReturnsCorrectType() {
        assertInstanceOf(MuiCard.class, testSubject.toCard());
    }

    @Test
    void toAutocompleteReturnsCorrectType() {
        assertInstanceOf(MuiAutocomplete.class, testSubject.toAutocomplete());
    }

    @Test
    void toPaginationReturnsCorrectType() {
        assertInstanceOf(MuiPagination.class, testSubject.toPagination());
    }

    @Test
    void toTabsReturnsCorrectType() {
        assertInstanceOf(MuiTabs.class, testSubject.toTabs());
    }

    @Test
    void toBottomNavigationReturnsCorrectType() {
        assertInstanceOf(MuiBottomNavigation.class, testSubject.toBottomNavigation());
    }

    @Test
    void toBottomNavigationActionReturnsCorrectType() {
        assertInstanceOf(MuiBottomNavigationAction.class, testSubject.toBottomNavigationAction());
    }

    @Test
    void toBreadcrumbsReturnsCorrectType() {
        assertInstanceOf(MuiBreadcrumbs.class, testSubject.toBreadcrumbs());
    }

    @Test
    void toLinkReturnsCorrectType() {
        assertInstanceOf(MuiLink.class, testSubject.toLink());
    }

    @Test
    void toStepperReturnsCorrectType() {
        assertInstanceOf(MuiStepper.class, testSubject.toStepper());
    }

    @Test
    void toAccordionActionsReturnsCorrectType() {
        assertInstanceOf(MuiAccordionActions.class, testSubject.toAccordionActions());
    }

    @Test
    void toAccordionDetailsReturnsCorrectType() {
        assertInstanceOf(MuiAccordionDetails.class, testSubject.toAccordionDetails());
    }

    @Test
    void toAccordionSummaryReturnsCorrectType() {
        assertInstanceOf(MuiAccordionSummary.class, testSubject.toAccordionSummary());
    }

    @Test
    void muiWithConfig() {
        MuiConfig config = new MuiConfig();
        MuiComponents instance = MuiComponents.mui(config);
        assertNotNull(instance);
    }

    // Inputs Components

    @Test
    void toButton() {
        assertNotNull(testSubject.toButton());
    }

    @Test
    void toTextField() {
        assertNotNull(testSubject.toTextField());
    }

    @Test
    void toCheckbox() {
        assertNotNull(testSubject.toCheckbox());
    }

    @Test
    void toSelect() {
        assertNotNull(testSubject.toSelect());
    }

    @Test
    void toRadio() {
        assertNotNull(testSubject.toRadio());
    }

    @Test
    void toSwitch() {
        assertNotNull(testSubject.toSwitch());
    }

    @Test
    void toSlider() {
        assertNotNull(testSubject.toSlider());
    }

    @Test
    void toFab() {
        assertNotNull(testSubject.toFab());
    }

    @Test
    void toRating() {
        assertNotNull(testSubject.toRating());
    }

    @Test
    void toButtonGroup() {
        assertNotNull(testSubject.toButtonGroup());
    }

    @Test
    void toRadioGroup() {
        assertNotNull(testSubject.toRadioGroup());
    }

    // Data Display Components

    @Test
    void toAvatar() {
        assertNotNull(testSubject.toAvatar());
    }

    @Test
    void toBadge() {
        assertNotNull(testSubject.toBadge());
    }

    @Test
    void toChip() {
        assertNotNull(testSubject.toChip());
    }

    @Test
    void toDivider() {
        assertNotNull(testSubject.toDivider());
    }

    @Test
    void toList() {
        assertNotNull(testSubject.toList());
    }

    @Test
    void toListItem() {
        assertNotNull(testSubject.toListItem());
    }

    @Test
    void toTooltip() {
        assertNotNull(testSubject.toTooltip());
    }

    // Feedback Components

    @Test
    void toAlert() {
        assertNotNull(testSubject.toAlert());
    }

    @Test
    void toBackdrop() {
        assertNotNull(testSubject.toBackdrop());
    }

    @Test
    void toDialog() {
        assertNotNull(testSubject.toDialog());
    }

    @Test
    void toSkeleton() {
        assertNotNull(testSubject.toSkeleton());
    }

    @Test
    void toSnackbar() {
        assertNotNull(testSubject.toSnackbar());
    }

    @Test
    void toSnackbarContent() {
        assertNotNull(testSubject.toSnackbarContent());
    }

    // Navigation Components

    @Test
    void toAccordion() {
        assertNotNull(testSubject.toAccordion());
    }

    @Test
    void toDrawer() {
        assertNotNull(testSubject.toDrawer());
    }

    @Test
    void toMenu() {
        assertNotNull(testSubject.toMenu());
    }

    @Test
    void toMenuItem() {
        assertNotNull(testSubject.toMenuItem());
    }

    @Test
    void toTab() {
        assertNotNull(testSubject.toTab());
    }

    @Test
    void toTabs() {
        assertNotNull(testSubject.toTabs());
    }

    @Test
    void toBottomNavigation() {
        assertNotNull(testSubject.toBottomNavigation());
    }

    @Test
    void toBottomNavigationAction() {
        assertNotNull(testSubject.toBottomNavigationAction());
    }

    @Test
    void toBreadcrumbs() {
        assertNotNull(testSubject.toBreadcrumbs());
    }

    @Test
    void toLink() {
        assertNotNull(testSubject.toLink());
    }

    @Test
    void toStepper() {
        assertNotNull(testSubject.toStepper());
    }

    @Test
    void toAccordionActions() {
        assertNotNull(testSubject.toAccordionActions());
    }

    @Test
    void toAccordionDetails() {
        assertNotNull(testSubject.toAccordionDetails());
    }

    @Test
    void toAccordionSummary() {
        assertNotNull(testSubject.toAccordionSummary());
    }

    // Surface Components

    @Test
    void toAppBar() {
        assertNotNull(testSubject.toAppBar());
    }

    @Test
    void toCard() {
        assertNotNull(testSubject.toCard());
    }

    @Test
    void toPaper() {
        assertNotNull(testSubject.toPaper());
    }

    @Test
    void toToolbar() {
        assertNotNull(testSubject.toToolbar());
    }

    // Core Components

    @Test
    void toGrid() {
        assertNotNull(testSubject.toGrid());
    }

    @Test
    void toContainer() {
        assertNotNull(testSubject.toContainer());
    }

    @Test
    void toBox() {
        assertNotNull(testSubject.toBox());
    }

    // Lab Components

    @Test
    void toAutocomplete() {
        assertNotNull(testSubject.toAutocomplete());
    }

    @Test
    void toPagination() {
        assertNotNull(testSubject.toPagination());
    }
}
