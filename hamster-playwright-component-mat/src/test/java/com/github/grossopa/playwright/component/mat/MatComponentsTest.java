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
package com.github.grossopa.playwright.component.mat;

import com.github.grossopa.playwright.component.mat.config.MatConfig;
import com.github.grossopa.playwright.component.mat.finder.MatOverlayFinder;
import com.github.grossopa.playwright.component.mat.main.*;
import com.github.grossopa.playwright.component.mat.main.sub.MatMenuItem;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.WebComponent;
import com.microsoft.playwright.Locator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Tests for {@link MatComponents}
 *
 * @author Jack Yin
 * @since 1.15
 */
class MatComponentsTest {

    MatComponents testSubject;
    ComponentDriver driver = mock(ComponentDriver.class);
    WebComponent component = mock(WebComponent.class);
    Locator locator = mock(Locator.class);
    MatConfig config = new MatConfig();

    @BeforeEach
    void setUp() {
        testSubject = new MatComponents();
        testSubject.setContext(component, driver);
        when(component.locator()).thenReturn(locator);
    }

    @Test
    void testDefaultConstructor() {
        assertNotNull(new MatComponents());
    }

    @Test
    void testConfigConstructor() {
        assertNotNull(new MatComponents(config));
    }

    @Test
    void configConstructorNull() {
        assertThrows(NullPointerException.class, () -> new MatComponents(null));
    }

    @Test
    void mat() {
        assertNotNull(MatComponents.mat());
    }

    @Test
    void matWithConfig() {
        assertNotNull(MatComponents.mat(config));
    }

    @Test
    void getComponent() {
        assertSame(component, testSubject.getComponent());
    }

    @Test
    void getDriver() {
        assertSame(driver, testSubject.getDriver());
    }

    @Test
    void toAutocomplete() {
        assertInstanceOf(MatAutocomplete.class, testSubject.toAutocomplete());
    }

    @Test
    void toAutocompleteWithOverlayFinder() {
        MatOverlayFinder overlayFinder = mock(MatOverlayFinder.class);
        assertInstanceOf(MatAutocomplete.class, testSubject.toAutocomplete(overlayFinder));
    }

    @Test
    void toAutocompleteWithOptionSelector() {
        assertInstanceOf(MatAutocomplete.class, testSubject.toAutocomplete(null, ".custom-option"));
    }

    @Test
    void toAutocompleteWithAllAttributes() {
        assertInstanceOf(MatAutocomplete.class, testSubject.toAutocomplete(null, null, (c, d) -> {
        }, (c, o, d) -> {
        }));
    }

    @Test
    void toBadge() {
        assertInstanceOf(MatBadge.class, testSubject.toBadge());
    }

    @Test
    void toBottomSheet() {
        assertInstanceOf(MatBottomSheet.class, testSubject.toBottomSheet());
    }

    @Test
    void toButton() {
        assertInstanceOf(MatButton.class, testSubject.toButton());
    }

    @Test
    void toButtonToggleGroup() {
        assertInstanceOf(MatButtonToggleGroup.class, testSubject.toButtonToggleGroup());
    }

    @Test
    void toButtonToggle() {
        assertInstanceOf(MatButtonToggle.class, testSubject.toButtonToggle());
    }

    @Test
    void toCheckbox() {
        assertInstanceOf(MatCheckbox.class, testSubject.toCheckbox());
    }

    @Test
    void toChipList() {
        assertInstanceOf(MatChipList.class, testSubject.toChipList());
    }

    @Test
    void toDialog() {
        assertInstanceOf(MatDialog.class, testSubject.toDialog());
    }

    @Test
    void toAccordion() {
        assertInstanceOf(MatAccordion.class, testSubject.toAccordion());
    }

    @Test
    void toFormField() {
        assertInstanceOf(MatFormField.class, testSubject.toFormField());
    }

    @Test
    void toGridList() {
        assertInstanceOf(MatGridList.class, testSubject.toGridList());
    }

    @Test
    void toGridTile() {
        assertInstanceOf(MatGridTile.class, testSubject.toGridTile());
    }

    @Test
    void toList() {
        assertInstanceOf(MatList.class, testSubject.toList());
    }

    @Test
    void toSelectionList() {
        assertInstanceOf(MatSelectionList.class, testSubject.toSelectionList());
    }

    @Test
    void toMenu() {
        assertInstanceOf(MatMenu.class, testSubject.toMenu());
    }

    @Test
    void toMenuItem() {
        assertInstanceOf(MatMenuItem.class, testSubject.toMenuItem());
    }

    @Test
    void toInput() {
        assertInstanceOf(MatInput.class, testSubject.toInput());
    }

    @Test
    void toCard() {
        assertInstanceOf(MatCard.class, testSubject.toCard());
    }

    @Test
    void toProgressBar() {
        assertInstanceOf(MatProgressBar.class, testSubject.toProgressBar());
    }

    @Test
    void toSlider() {
        assertInstanceOf(MatSlider.class, testSubject.toSlider());
    }

    @Test
    void toSlideToggle() {
        assertInstanceOf(MatSlideToggle.class, testSubject.toSlideToggle());
    }

    @Test
    void toSnackbar() {
        assertInstanceOf(MatSnackbar.class, testSubject.toSnackbar());
    }

    @Test
    void toRadioGroup() {
        assertInstanceOf(MatRadioGroup.class, testSubject.toRadioGroup());
    }

    @Test
    void toRadioButton() {
        assertInstanceOf(MatRadioButton.class, testSubject.toRadioButton());
    }

    @Test
    void toSelect() {
        assertInstanceOf(MatSelect.class, testSubject.toSelect());
    }

    @Test
    void toSelectWithOverlayFinder() {
        assertInstanceOf(MatSelect.class, testSubject.toSelect(mock(MatOverlayFinder.class)));
    }

    @Test
    void toTabGroup() {
        assertInstanceOf(MatTabGroup.class, testSubject.toTabGroup());
    }

    @Test
    void toTab() {
        assertInstanceOf(MatTab.class, testSubject.toTab());
    }

    @Test
    void toSidenavContainer() {
        assertInstanceOf(MatSidenavContainer.class, testSubject.toSidenavContainer());
    }

    @Test
    void toSidenav() {
        assertInstanceOf(MatSidenav.class, testSubject.toSidenav());
    }

    @Test
    void toStepper() {
        assertInstanceOf(MatStepper.class, testSubject.toStepper());
    }

    @Test
    void toStep() {
        assertInstanceOf(MatStep.class, testSubject.toStep());
    }

    @Test
    void toTree() {
        assertInstanceOf(MatTree.class, testSubject.toTree());
    }

    @Test
    void toTreeNode() {
        assertInstanceOf(MatTreeNode.class, testSubject.toTreeNode());
    }

    @Test
    void toTable() {
        assertInstanceOf(MatTable.class, testSubject.toTable());
    }

    @Test
    void toPaginator() {
        assertInstanceOf(MatPaginator.class, testSubject.toPaginator());
    }

    @Test
    void toDatepicker() {
        assertInstanceOf(MatDatepicker.class, testSubject.toDatepicker());
    }

    @Test
    void toDatepickerWithOverlayFinder() {
        assertInstanceOf(MatDatepicker.class, testSubject.toDatepicker(mock(MatOverlayFinder.class)));
    }

    @Test
    void toCalendar() {
        assertInstanceOf(MatCalendar.class, testSubject.toCalendar());
    }
}
