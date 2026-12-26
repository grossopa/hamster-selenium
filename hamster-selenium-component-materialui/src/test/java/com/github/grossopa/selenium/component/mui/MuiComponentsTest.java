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
package com.github.grossopa.selenium.component.mui;

import com.github.grossopa.selenium.component.mui.action.CloseOptionsAction;
import com.github.grossopa.selenium.component.mui.action.OpenOptionsAction;
import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.component.mui.exception.InvalidVersionException;
import com.github.grossopa.selenium.component.mui.v4.datadisplay.*;
import com.github.grossopa.selenium.component.mui.v4.feedback.*;
import com.github.grossopa.selenium.component.mui.v4.inputs.*;
import com.github.grossopa.selenium.component.mui.v4.lab.MuiAutocomplete;
import com.github.grossopa.selenium.component.mui.v4.lab.MuiAutocompleteTagLocators;
import com.github.grossopa.selenium.component.mui.v4.lab.MuiPagination;
import com.github.grossopa.selenium.component.mui.v4.lab.MuiPaginationLocators;
import com.github.grossopa.selenium.component.mui.v4.navigation.*;
import com.github.grossopa.selenium.component.mui.v4.surfaces.MuiAppBar;
import com.github.grossopa.selenium.component.mui.v5.datetime.MuiCalendarPicker;
import com.github.grossopa.selenium.component.mui.v5.datetime.MuiDatePickerFormField;
import com.github.grossopa.selenium.component.mui.v5.datetime.sub.MuiMonthPicker;
import com.github.grossopa.selenium.component.mui.v5.inputs.MuiCheckboxV5;
import com.github.grossopa.selenium.component.mui.v5.inputs.MuiSliderV5;
import com.github.grossopa.selenium.component.mui.v5.inputs.MuiSwitchV5;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.WebComponent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.function.UnaryOperator;

import static com.github.grossopa.selenium.component.mui.MuiVersion.V4;
import static com.github.grossopa.selenium.component.mui.MuiVersion.V5;
import static com.github.grossopa.selenium.component.mui.v5.datetime.MuiCalendarPicker.ViewType.MONTH;
import static com.github.grossopa.selenium.component.mui.v5.datetime.MuiCalendarPicker.ViewType.YEAR;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Tests for {@link MuiComponents}
 *
 * @author Jack Yin
 * @since 1.0
 */
class MuiComponentsTest {

    MuiComponents testSubject;
    WebElement element = mock(WebElement.class);
    WebComponent component = mock(WebComponent.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    MuiConfig config = mock(MuiConfig.class);

    @BeforeEach
    void setUp() {
        when(component.getWrappedElement()).thenReturn(element);
        testSubject = new MuiComponents(config);
        testSubject.setContext(component, driver);
    }

    @Test
    void mui() {
        assertNotNull(MuiComponents.mui().getConfig());
        assertEquals(V4, MuiComponents.mui().getConfig().getVersion());
    }

    @Test
    void muiV5() {
        assertNotNull(MuiComponents.muiV5().getConfig());
        assertEquals(V5, MuiComponents.muiV5().getConfig().getVersion());
    }

    @Test
    void muiWithConfig() {
        MuiConfig c = mock(MuiConfig.class);
        assertEquals(c, MuiComponents.mui(c).getConfig());
    }

    @Test
    void toButtonV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toButton().getWrappedElement());
        assertEquals(MuiButton.class, testSubject.toButton().getClass());
    }

    @Test
    void toButtonV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toButton().getWrappedElement());
        assertEquals(MuiButton.class, testSubject.toButton().getClass());
    }

    @Test
    void toButtonGroupV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toButtonGroup().getWrappedElement());
        assertEquals(MuiButtonGroup.class, testSubject.toButtonGroup().getClass());
    }

    @Test
    void toButtonGroupV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toButtonGroup().getWrappedElement());
        assertEquals(MuiButtonGroup.class, testSubject.toButtonGroup().getClass());
    }

    @Test
    void toCheckboxV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toCheckbox().getWrappedElement());
        assertEquals(MuiCheckbox.class, testSubject.toCheckbox().getClass());
    }

    @Test
    void toCheckboxV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toCheckbox().getWrappedElement());
        assertEquals(MuiCheckboxV5.class, testSubject.toCheckbox().getClass());
    }

    @Test
    void toFabV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toFab().getWrappedElement());
        assertEquals(MuiFab.class, testSubject.toFab().getClass());
    }

    @Test
    void toFabV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toFab().getWrappedElement());
        assertEquals(MuiFab.class, testSubject.toFab().getClass());
    }

    @Test
    void toRadioV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toRadio().getWrappedElement());
        assertEquals(MuiRadio.class, testSubject.toRadio().getClass());
    }

    @Test
    void toRadioV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toRadio().getWrappedElement());
        assertEquals(MuiRadio.class, testSubject.toRadio().getClass());
    }

    @Test
    void toRadioGroupV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toRadioGroup().getWrappedElement());
        assertEquals(MuiRadioGroup.class, testSubject.toRadioGroup().getClass());
    }

    @Test
    void toRadioGroupV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toRadioGroup().getWrappedElement());
        assertEquals(MuiRadioGroup.class, testSubject.toRadioGroup().getClass());
    }

    @Test
    void toSelectV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toSelect(By.id("abc")).getWrappedElement());
        assertEquals(MuiSelect.class, testSubject.toSelect(By.id("abc")).getClass());
    }

    @Test
    void toSelectV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toSelect(By.id("abc")).getWrappedElement());
        assertEquals(MuiSelect.class, testSubject.toSelect(By.id("abc")).getClass());
    }

    @Test
    void testToSelectV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toSelect(By.id("abc"), "attribute-value-name").getWrappedElement());
        assertEquals(MuiSelect.class, testSubject.toSelect(By.id("abc"), "attribute-value-name").getClass());
    }

    @Test
    void testToSelectV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toSelect(By.id("abc"), "attribute-value-name").getWrappedElement());
        assertEquals(MuiSelect.class, testSubject.toSelect(By.id("abc"), "attribute-value-name").getClass());
    }

    @Test
    void testToSelect2V4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element,
                testSubject.toSelect(By.id("abc"), builder -> builder.multiple(true)).getWrappedElement());
        assertEquals(MuiSelect.class, testSubject.toSelect(By.id("abc"), "attribute-value-name").getClass());
    }

    @Test
    void testToSelect2V5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element,
                testSubject.toSelect(By.id("abc"), builder -> builder.multiple(true)).getWrappedElement());
        assertEquals(MuiSelect.class, testSubject.toSelect(By.id("abc"), "attribute-value-name").getClass());
    }

    @Test
    void toSliderV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toSlider().getWrappedElement());
        assertEquals(MuiSlider.class, testSubject.toSlider().getClass());
    }

    @Test
    void toSliderV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toSlider().getWrappedElement());
        assertEquals(MuiSliderV5.class, testSubject.toSlider().getClass());
    }

    @Test
    void toSliderWithInverseScaleFunctionV4() {
        when(config.getVersion()).thenReturn(V4);
        UnaryOperator<Double> inverseScaleFunction = x -> x * 3d;
        assertEquals(inverseScaleFunction, testSubject.toSlider(inverseScaleFunction).getInverseScaleFunction());
    }

    @Test
    void toSliderWithInverseScaleFunctionV5() {
        when(config.getVersion()).thenReturn(V5);
        UnaryOperator<Double> inverseScaleFunction = x -> x * 3d;
        assertEquals(inverseScaleFunction, testSubject.toSlider(inverseScaleFunction).getInverseScaleFunction());
    }

    @Test
    void toSwitchV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toSwitch().getWrappedElement());
        assertEquals(MuiSwitch.class, testSubject.toSwitch().getClass());
    }

    @Test
    void toSwitchV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toSwitch().getWrappedElement());
        assertEquals(MuiSwitchV5.class, testSubject.toSwitch().getClass());
    }

    @Test
    void toTextFieldV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toTextField().getWrappedElement());
        assertEquals(MuiTextField.class, testSubject.toTextField().getClass());
    }

    @Test
    void toTextFieldV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toTextField().getWrappedElement());
        assertEquals(MuiTextField.class, testSubject.toTextField().getClass());
    }

    @Test
    void toAvatarV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toAvatar().getWrappedElement());
        assertEquals(MuiAvatar.class, testSubject.toAvatar().getClass());
    }

    @Test
    void toAvatarV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toAvatar().getWrappedElement());
        assertEquals(MuiAvatar.class, testSubject.toAvatar().getClass());
    }

    @Test
    void toBadgeV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toBadge().getWrappedElement());
        assertEquals(MuiBadge.class, testSubject.toBadge().getClass());
    }

    @Test
    void toBadgeV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toBadge().getWrappedElement());
        assertEquals(MuiBadge.class, testSubject.toBadge().getClass());
    }

    @Test
    void toChipV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toChip().getWrappedElement());
        assertEquals(MuiChip.class, testSubject.toChip().getClass());
    }

    @Test
    void toChipV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toChip().getWrappedElement());
        assertEquals(MuiChip.class, testSubject.toChip().getClass());
    }

    @Test
    void toDividerV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toDivider().getWrappedElement());
        assertEquals(MuiDivider.class, testSubject.toDivider().getClass());
    }

    @Test
    void toDividerV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toDivider().getWrappedElement());
        assertEquals(MuiDivider.class, testSubject.toDivider().getClass());
    }

    @Test
    void toListV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toList().getWrappedElement());
        assertEquals(MuiList.class, testSubject.toList().getClass());
    }

    @Test
    void toListV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toList().getWrappedElement());
        assertEquals(MuiList.class, testSubject.toList().getClass());
    }

    @Test
    void toListItemV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toListItem().getWrappedElement());
        assertEquals(MuiListItem.class, testSubject.toListItem().getClass());
    }

    @Test
    void toListItemV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toListItem().getWrappedElement());
        assertEquals(MuiListItem.class, testSubject.toListItem().getClass());
    }

    @Test
    void toBackdropV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toBackdrop().getWrappedElement());
        assertEquals(MuiBackdrop.class, testSubject.toBackdrop().getClass());
    }

    @Test
    void toBackdropV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toBackdrop().getWrappedElement());
        assertEquals(MuiBackdrop.class, testSubject.toBackdrop().getClass());
    }

    @Test
    void toDialogV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toDialog().getWrappedElement());
        assertEquals(MuiDialog.class, testSubject.toDialog().getClass());
    }

    @Test
    void toDialogV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toDialog().getWrappedElement());
        assertEquals(MuiDialog.class, testSubject.toDialog().getClass());
    }

    @Test
    void toSnackbarV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toSnackbar().getWrappedElement());
        assertEquals(MuiSnackbar.class, testSubject.toSnackbar().getClass());
    }

    @Test
    void toSnackbarV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toSnackbar().getWrappedElement());
        assertEquals(MuiSnackbar.class, testSubject.toSnackbar().getClass());
    }

    @Test
    void toSnackbarV4WithDuration() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toSnackbar(1000L).getWrappedElement());
        assertEquals(1000L, testSubject.toSnackbar(1000L).getAutoHideDuration());
        assertEquals(MuiSnackbar.class, testSubject.toSnackbar(1000L).getClass());
    }

    @Test
    void toSnackbarV5WithDuration() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toSnackbar(1000L).getWrappedElement());
        assertEquals(1000L, testSubject.toSnackbar(1000L).getAutoHideDuration());
        assertEquals(MuiSnackbar.class, testSubject.toSnackbar(1000L).getClass());
    }

    @Test
    void toCircularProgressV4() {
        when(config.getVersion()).thenReturn(V4);
        assertNotNull(testSubject.toCircularProgress());
        assertEquals(MuiCircularProgress.class, testSubject.toCircularProgress().getClass());
    }

    @Test
    void toCircularProgressV5() {
        when(config.getVersion()).thenReturn(V5);
        assertNotNull(testSubject.toCircularProgress());
        assertEquals(MuiCircularProgress.class, testSubject.toCircularProgress().getClass());
    }

    @Test
    void toLinearProgressV4() {
        when(config.getVersion()).thenReturn(V4);
        assertNotNull(testSubject.toLinearProgress());
        assertEquals(MuiLinearProgress.class, testSubject.toLinearProgress().getClass());
    }

    @Test
    void toLinearProgressV5() {
        when(config.getVersion()).thenReturn(V5);
        assertNotNull(testSubject.toLinearProgress());
        assertEquals(MuiLinearProgress.class, testSubject.toLinearProgress().getClass());
    }

    @Test
    void toAccordionV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toAccordion().getWrappedElement());
        assertEquals(MuiAccordion.class, testSubject.toAccordion().getClass());
    }

    @Test
    void toAccordionV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toAccordion().getWrappedElement());
        assertEquals(MuiAccordion.class, testSubject.toAccordion().getClass());
    }

    @Test
    void toAppBarV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toAppBar().getWrappedElement());
        assertEquals(MuiAppBar.class, testSubject.toAppBar().getClass());
    }

    @Test
    void toAppBarV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toAppBar().getWrappedElement());
        assertEquals(MuiAppBar.class, testSubject.toAppBar().getClass());
    }

    @Test
    void toBottomNavigationV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toBottomNavigation().getWrappedElement());
        assertEquals(MuiBottomNavigation.class, testSubject.toBottomNavigation().getClass());
    }

    @Test
    void toBottomNavigationV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toBottomNavigation().getWrappedElement());
        assertEquals(MuiBottomNavigation.class, testSubject.toBottomNavigation().getClass());
    }

    @Test
    void toBreadcrumbsV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toBreadcrumbs().getWrappedElement());
        assertEquals(MuiBreadcrumbs.class, testSubject.toBreadcrumbs().getClass());
    }

    @Test
    void toBreadcrumbsV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toBreadcrumbs().getWrappedElement());
        assertEquals(MuiBreadcrumbs.class, testSubject.toBreadcrumbs().getClass());
    }

    @Test
    void toLinkV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toLink().getWrappedElement());
        assertEquals(MuiLink.class, testSubject.toLink().getClass());
    }

    @Test
    void toLinkV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toLink().getWrappedElement());
        assertEquals(MuiLink.class, testSubject.toLink().getClass());
    }

    @Test
    void toMenuV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toMenu().getWrappedElement());
        assertEquals(MuiMenu.class, testSubject.toMenu().getClass());
    }

    @Test
    void toMenuV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toMenu().getWrappedElement());
        assertEquals(MuiMenu.class, testSubject.toMenu().getClass());
    }

    @Test
    void toPaginationV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toPagination().getWrappedElement());
        assertEquals(MuiPagination.class, testSubject.toPagination().getClass());
    }

    @Test
    void toPaginationV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toPagination().getWrappedElement());
        assertEquals(MuiPagination.class, testSubject.toPagination().getClass());
    }

    @Test
    void toPagination2V4() {
        MuiPaginationLocators locators = mock(MuiPaginationLocators.class);
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toPagination(locators).getWrappedElement());
        assertEquals(MuiPagination.class, testSubject.toPagination(locators).getClass());
        assertEquals(locators, testSubject.toPagination(locators).getLocators());
    }

    @Test
    void toPagination2V5() {
        MuiPaginationLocators locators = mock(MuiPaginationLocators.class);
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toPagination(locators).getWrappedElement());
        assertEquals(MuiPagination.class, testSubject.toPagination(locators).getClass());
        assertEquals(locators, testSubject.toPagination(locators).getLocators());
    }

    @Test
    void toTabsV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toTabs().getWrappedElement());
        assertEquals(MuiTabs.class, testSubject.toTabs().getClass());
    }

    @Test
    void toTabsV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toTabs().getWrappedElement());
        assertEquals(MuiTabs.class, testSubject.toTabs().getClass());
    }


    @Test
    void toPager() {
        assertEquals(element, testSubject.toPager().getWrappedElement());
    }

    @Test
    void toGrid() {
        assertEquals(element, testSubject.toGrid().getWrappedElement());
    }

    @Test
    void toPickersDialog() {
        assertEquals(element, testSubject.toPickersDialog().getWrappedElement());
    }

    @Test
    void testNoVersions() {
        when(config.getVersion()).thenReturn(null);
        assertThrows(InvalidVersionException.class, () -> testSubject.toAutocomplete());
    }

    @Test
    void toAutocompleteV4() {
        when(config.getVersion()).thenReturn(V4);
        assertEquals(element, testSubject.toAutocomplete().getWrappedElement());
        assertEquals(MuiAutocomplete.class, testSubject.toAutocomplete().getClass());
    }

    @Test
    void toAutocompleteV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toAutocomplete().getWrappedElement());
        assertEquals(MuiAutocomplete.class, testSubject.toAutocomplete().getClass());
    }

    @Test
    void toAutocomplete1V4() {
        when(config.getVersion()).thenReturn(V4);
        MuiAutocomplete autocomplete = testSubject.toAutocomplete(By.className("options"));
        assertEquals(element, autocomplete.getWrappedElement());
        assertEquals(By.className("options"), autocomplete.getOptionLocator());
    }

    @Test
    void toAutocomplete1V5() {
        when(config.getVersion()).thenReturn(V5);
        MuiAutocomplete autocomplete = testSubject.toAutocomplete(By.className("options"));
        assertEquals(element, autocomplete.getWrappedElement());
        assertEquals(By.className("options"), autocomplete.getOptionLocator());
    }

    @Test
    void toAutocomplete2V4() {
        when(config.getVersion()).thenReturn(V4);
        MuiAutocompleteTagLocators tagLocators = mock(MuiAutocompleteTagLocators.class);
        MuiAutocomplete autocomplete = testSubject.toAutocomplete(By.className("options"), tagLocators);
        assertEquals(element, autocomplete.getWrappedElement());
        assertEquals(By.className("options"), autocomplete.getOptionLocator());
        assertEquals(tagLocators, autocomplete.getTagLocators());
    }

    @Test
    void toAutocomplete2V5() {
        when(config.getVersion()).thenReturn(V5);
        MuiAutocompleteTagLocators tagLocators = mock(MuiAutocompleteTagLocators.class);
        MuiAutocomplete autocomplete = testSubject.toAutocomplete(By.className("options"), tagLocators);
        assertEquals(element, autocomplete.getWrappedElement());
        assertEquals(By.className("options"), autocomplete.getOptionLocator());
        assertEquals(tagLocators, autocomplete.getTagLocators());
    }

    @Test
    void toAutocomplete3V4() {
        when(config.getVersion()).thenReturn(V4);
        MuiAutocompleteTagLocators tagLocators = mock(MuiAutocompleteTagLocators.class);
        OpenOptionsAction openOptionsAction = mock(OpenOptionsAction.class);
        CloseOptionsAction closeOptionsAction = mock(CloseOptionsAction.class);
        MuiAutocomplete autocomplete = testSubject.toAutocomplete(By.className("options"), tagLocators,
                openOptionsAction, closeOptionsAction);
        assertEquals(element, autocomplete.getWrappedElement());
        assertEquals(By.className("options"), autocomplete.getOptionLocator());
        assertEquals(tagLocators, autocomplete.getTagLocators());
        assertEquals(openOptionsAction, autocomplete.getOpenOptionsAction());
        assertEquals(closeOptionsAction, autocomplete.getCloseOptionsAction());
    }

    @Test
    void toAutocomplete3V5() {
        when(config.getVersion()).thenReturn(V5);
        MuiAutocompleteTagLocators tagLocators = mock(MuiAutocompleteTagLocators.class);
        OpenOptionsAction openOptionsAction = mock(OpenOptionsAction.class);
        CloseOptionsAction closeOptionsAction = mock(CloseOptionsAction.class);
        MuiAutocomplete autocomplete = testSubject.toAutocomplete(By.className("options"), tagLocators,
                openOptionsAction, closeOptionsAction);
        assertEquals(element, autocomplete.getWrappedElement());
        assertEquals(By.className("options"), autocomplete.getOptionLocator());
        assertEquals(tagLocators, autocomplete.getTagLocators());
        assertEquals(openOptionsAction, autocomplete.getOpenOptionsAction());
        assertEquals(closeOptionsAction, autocomplete.getCloseOptionsAction());
    }

    @Test
    void toCalendarPickerV4() {
        when(config.getVersion()).thenReturn(V4);
        assertThrows(VersionNotSupportedException.class, () -> testSubject.toCalendarPicker());
    }

    @Test
    void toCalendarPickerV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toCalendarPicker().getWrappedElement());
        assertEquals(MuiCalendarPicker.class, testSubject.toCalendarPicker().getClass());
    }

    @Test
    void toDatePickerFormFieldV4() {
        when(config.getVersion()).thenReturn(V4);
        assertThrows(VersionNotSupportedException.class, () -> testSubject.toDatePickerFormField());
    }

    @Test
    void toDatePickerFormFieldV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toDatePickerFormField().getWrappedElement());
        assertEquals(MuiDatePickerFormField.class, testSubject.toDatePickerFormField().getClass());
    }

    @Test
    void toDatePickerFormFieldWithViewsV4() {
        when(config.getVersion()).thenReturn(V4);
        assertThrows(VersionNotSupportedException.class, () -> testSubject.toDatePickerFormField(MONTH));
    }

    @Test
    void toDatePickerFormFieldWithViewsV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toDatePickerFormField().getWrappedElement());
        assertEquals(MuiDatePickerFormField.class, testSubject.toDatePickerFormField(YEAR).getClass());
    }

    @Test
    void toMonthPickerV4() {
        when(config.getVersion()).thenReturn(V4);
        assertThrows(VersionNotSupportedException.class, () -> testSubject.toMonthPicker());
    }

    @Test
    void toMonthPickerV5() {
        when(config.getVersion()).thenReturn(V5);
        assertEquals(element, testSubject.toMonthPicker().getWrappedElement());
        assertEquals(MuiMonthPicker.class, testSubject.toMonthPicker().getClass());
    }

    @Test
    void toTable() {
        assertEquals(element, testSubject.toTable().getWrappedElement());
        assertEquals(MuiTable.class, testSubject.toTable().getClass());
    }

    @Test
    void toNumberField() {
        assertEquals(element, testSubject.toNumberField().getWrappedElement());
        assertEquals(MuiNumberField.class, testSubject.toNumberField().getClass());
    }

    @Test
    void toMenubar() {
        assertEquals(element, testSubject.toMenubar().getWrappedElement());
        assertEquals(MuiMenubar.class, testSubject.toMenubar().getClass());
    }

}
