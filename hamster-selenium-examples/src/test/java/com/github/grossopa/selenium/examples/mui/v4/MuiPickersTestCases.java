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
package com.github.grossopa.selenium.examples.mui.v4;

import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.component.mui.v4.inputs.MuiTextField;
import com.github.grossopa.selenium.component.mui.v4.locator.MuiDialogLocator;
import com.github.grossopa.selenium.component.mui.v4.pickers.MuiPickersBasicPickerViewComponents;
import com.github.grossopa.selenium.component.mui.v4.pickers.MuiPickersDialog;
import com.github.grossopa.selenium.component.mui.v4.pickers.MuiPickersYearSelectionContainer;
import com.github.grossopa.selenium.core.locator.By2;
import com.github.grossopa.selenium.examples.helper.AbstractBrowserSupport;
import org.openqa.selenium.By;

import java.util.Calendar;
import java.util.Locale;

import static com.github.grossopa.selenium.component.mui.MuiComponents.mui;
import static com.github.grossopa.selenium.core.driver.WebDriverType.EDGE;
import static java.util.Objects.requireNonNull;
import static org.junit.jupiter.api.Assertions.*;

/**
 * The Mui Date and Date time pickers test cases
 *
 * @author Jack Yin
 * @since 1.2
 */
public class MuiPickersTestCases extends AbstractBrowserSupport {

    public void testYearSelectionPopup() {
        driver.navigate().to("https://material-ui-pickers.dev/demo/datepicker");

        MuiTextField inputField = driver.findComponent(By2.xpath("//label[text()='Year only']"))
                .findComponent(By2.parent()).findComponent(By.className("MuiInput-root")).as(mui()).toTextField();

        assertEquals("2022", inputField.getInput().getDomAttribute("value"));
        inputField.click();

        MuiDialogLocator locator = new MuiDialogLocator(driver, new MuiConfig());
        MuiPickersDialog dialog = locator.findVisibleDialogs().get(0).as(mui()).toPickersDialog();

        MuiPickersYearSelectionContainer yearSelectionContainer = dialog.getPickersContainer().getAsYearSelection();
        assertEquals("2022", requireNonNull(yearSelectionContainer.getSelectedYear()).getText());
        yearSelectionContainer.select("1905");

        assertEquals("1905", requireNonNull(yearSelectionContainer.getSelectedYear()).getText());

        dialog.getOkButton().click();

        assertEquals("1905", inputField.getInput().getDomAttribute("value"));
    }

    public void testBasicExample() {
        driver.navigate().to("https://material-ui-pickers.dev/demo/datepicker");

        MuiTextField inputField = driver.findComponent(By2.xpath("//label[text()='Basic example']"))
                .findComponent(By2.parent()).findComponent(By.className("MuiInput-root")).as(mui()).toTextField();

        assertEquals(getCurrentDayInString(), inputField.getInput().getDomAttribute("value"));

        driver.moveTo(inputField);
        inputField.click();

        MuiDialogLocator locator = new MuiDialogLocator(driver, new MuiConfig());
        MuiPickersDialog dialog = locator.findVisibleDialogs().get(0).as(mui()).toPickersDialog();
        MuiPickersBasicPickerViewComponents basicPickerViewComponents = dialog.getPickersContainer().getAsBasic();

        assertNotNull(basicPickerViewComponents.getDaysHeader());
        assertNotNull(basicPickerViewComponents.getTransitionContainer());
        assertNotNull(basicPickerViewComponents.getSwitchHeader());

        Calendar calendar = Calendar.getInstance();

        assertTrue(basicPickerViewComponents.getTransitionContainer().getDayList().size() >= 28);
        assertEquals(String.valueOf(calendar.get(Calendar.DAY_OF_MONTH)),
                requireNonNull(basicPickerViewComponents.getTransitionContainer().getSelectedDay()).getText());

        basicPickerViewComponents.getSwitchHeader().clickLeftButton(1000);

        basicPickerViewComponents.getTransitionContainer().select("14");

        assertEquals("14", basicPickerViewComponents.getTransitionContainer().getSelectedDay().getText());
        dialog.getOkButton().click();

        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(Calendar.MONTH, calendar2.get(Calendar.MONTH) - 1);
        calendar2.set(Calendar.DAY_OF_MONTH, 14);
        assertEquals(getDayInString(calendar2), inputField.getInput().getDomAttribute("value"));
    }

    private String getCurrentDayInString() {
        return getDayInString(Calendar.getInstance());
    }

    private String getDayInString(Calendar calendar) {
        String month = calendar.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.ENGLISH);
        String day = getDisplayDay(calendar.get(Calendar.DAY_OF_MONTH));
        return month + " " + day;
    }

    private String getDisplayDay(int day) {
        String suffix = "th";
        if (day % 20 == 1 || day == 31) {
            suffix = "st";
        } else if (day % 20 == 2) {
            suffix = "nd";
        } else if (day % 20 == 3) {
            suffix = "rd";
        }
        return day + suffix;
    }

    public static void main(String[] args) {
        MuiPickersTestCases test = new MuiPickersTestCases();
        test.setUpDriver(EDGE);
        test.testYearSelectionPopup();
        test.testBasicExample();
    }
}
