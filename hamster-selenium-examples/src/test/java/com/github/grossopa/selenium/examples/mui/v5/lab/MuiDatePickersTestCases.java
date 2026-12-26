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
package com.github.grossopa.selenium.examples.mui.v5.lab;

import com.github.grossopa.selenium.component.mui.v5.datetime.MuiCalendarPicker;
import com.github.grossopa.selenium.component.mui.v5.datetime.MuiDatePickerFormField;
import com.github.grossopa.selenium.component.mui.v5.datetime.sub.MuiCalendarView;
import com.github.grossopa.selenium.component.mui.v5.datetime.sub.MuiMonthPicker;
import com.github.grossopa.selenium.component.mui.v5.datetime.sub.MuiPickersDay;
import com.github.grossopa.selenium.component.mui.v5.datetime.sub.MuiYearPicker;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.examples.helper.AbstractBrowserSupport;
import org.openqa.selenium.By;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import static com.github.grossopa.selenium.component.mui.MuiComponents.muiV5;
import static com.github.grossopa.selenium.component.mui.v5.datetime.MuiCalendarPicker.ViewType.*;
import static com.github.grossopa.selenium.core.driver.WebDriverType.EDGE;
import static com.github.grossopa.selenium.core.locator.By2.parent;
import static com.github.grossopa.selenium.core.locator.By2.textExact;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test cases for Mui Pickers.
 *
 * @author Jack Yin
 * @since 1.7
 */
public class MuiDatePickersTestCases extends AbstractBrowserSupport {

    /**
     * Tests the basic date picker.
     *
     * @see <a href="https://mui.com/x/react-date-pickers/date-picker/#basic-usage">
     * https://mui.com/x/react-date-pickers/date-picker/#basic-usage</a>
     */
    public void testBasicDatePicker() {
        MuiDatePickerFormField datePickerFormField = driver.findComponent(By.id("BasicDatePicker.js"))
                .findComponent(parent()).findComponent(By.className("MuiTextField-root")).as(muiV5())
                .toDatePickerFormField();

        MuiCalendarPicker calendarPicker = datePickerFormField.openCalendarPicker(1200L);
        calendarPicker.setDate(LocalDate.of(2020, Month.JANUARY, 13), 500L);
        assertEquals("01/13/2020", datePickerFormField.getInput().getDomAttribute("value"));
    }

    /**
     * Tests the sub-component {@link MuiCalendarPicker}.
     *
     * @see <a href="https://mui.com/x/react-date-pickers/date-picker/#sub-components">
     * https://mui.com/x/react-date-pickers/date-picker/#sub-components</a>
     */
    public void testSubComponentsPickersCalendarPicker() {
        MuiCalendarPicker calendarPicker = driver.findComponent(By.id("SubComponentsPickers.js"))
                .findComponent(parent()).findComponent(By.className("MuiCalendarPicker-root")).as(muiV5())
                .toCalendarPicker(List.of(YEAR, DAY));
        assertTrue(calendarPicker.validate());
        driver.moveTo(calendarPicker);

        while (!"March".equalsIgnoreCase(calendarPicker.getMonthLabel().getText()) || !"2021".equalsIgnoreCase(
                calendarPicker.getYearLabel().getText())) {
            // for animation
            driver.threadSleep(500L);
            calendarPicker.getPreviousMonthButton().click();
        }

        calendarPicker.getPreviousMonthButton().click();
        calendarPicker.getNextMonthButton().click();

        driver.threadSleep(1000L);

        MuiCalendarView calendarView = calendarPicker.getCalendarView();

        List<MuiPickersDay> visibleDayList = calendarView.getDayButtons();
        assertEquals(31, visibleDayList.size());
        for (int i = 0; i < 31; i++) {
            assertEquals(String.valueOf(i + 1), visibleDayList.get(i).getText());
        }

        calendarView.select(15);
        assertTrue(visibleDayList.get(14).isSelected());

        calendarView.select(31);
        assertTrue(visibleDayList.get(30).isSelected());

        // testing year view
        calendarPicker.changeView(YEAR, 500);

        MuiYearPicker yearPicker = calendarPicker.getYearPicker();
        assertTrue(yearPicker.getYearButtons().size() > 100);
        yearPicker.select(2047);
        // back
        calendarPicker.changeView(DAY, 500);

        assertEquals("2047", calendarPicker.getYearLabel().getText());
        driver.threadSleep(500L);

        calendarPicker.setDate(LocalDate.of(2020, Month.JANUARY, 18), 500);
        assertEquals("2020", calendarPicker.getYearLabel().getText());
        assertEquals("January", calendarPicker.getMonthLabel().getText());
        assertEquals("18", calendarPicker.getCalendarView().getFirstSelectedDay().getText());
    }

    /**
     * Tests the sub-component {@link MuiMonthPicker}.
     *
     * @see <a href="https://mui.com/x/react-date-pickers/date-picker/#sub-components">
     * https://mui.com/x/react-date-pickers/date-picker/#sub-components</a>
     */
    public void testSubComponentsPickersMonthPicker() {
        MuiMonthPicker monthPicker = driver.findComponent(By.id("SubComponentsPickers.js")).findComponent(parent())
                .findComponent(By.className("MuiMonthPicker-root")).as(muiV5()).toMonthPicker();
        driver.moveTo(monthPicker);

        assertEquals(12, monthPicker.getMonthButtons().size());
        monthPicker.select(Month.NOVEMBER);
        assertEquals("Nov", monthPicker.getFirstSelectedMonthButton().getText());

        monthPicker.select(Month.JANUARY);
        assertEquals("Jan", monthPicker.getFirstSelectedMonthButton().getText());
    }

    /**
     * Tests the selection views of year, month and date
     *
     * @see <a href="https://mui.com/x/react-date-pickers/date-picker/#views-playground">
     * https://mui.com/x/react-date-pickers/date-picker/#views-playground</a>
     */
    public void testViewsPlayground() {
        WebComponent container = driver.findComponent(By.id("ViewsDatePicker.js")).findComponent(parent());

        // year only
        MuiDatePickerFormField yearOnly = container.findComponent(textExact("Year only")).findComponent(parent())
                .as(muiV5()).toDatePickerFormField(YEAR);
        assertTrue(yearOnly.validate());
        driver.moveTo(yearOnly);

        yearOnly.openCalendarPicker(500L).getYearPicker().select(2047);
        assertEquals("2047", yearOnly.getInput().getDomAttribute("value"));

        driver.threadSleep(500L);

        yearOnly.openCalendarPicker(500L).getYearPicker().select(2099);
        assertEquals("2099", yearOnly.getInput().getDomAttribute("value"));

        driver.threadSleep(500L);

        yearOnly.openCalendarPicker(500L).getYearPicker().select(1900);
        assertEquals("1900", yearOnly.getInput().getDomAttribute("value"));

        driver.threadSleep(500L);

        yearOnly.setDate(LocalDate.of(2030, Month.FEBRUARY, 1), 500L);
        assertEquals("2030", yearOnly.getInput().getDomAttribute("value"));

        yearOnly.setDate(LocalDate.of(2041, Month.FEBRUARY, 1), 500L);
        assertEquals("2041", yearOnly.getInput().getDomAttribute("value"));

        MuiDatePickerFormField yearMonth = container.findComponent(textExact("Year and Month")).findComponent(parent())
                .as(muiV5()).toDatePickerFormField(YEAR, MONTH);
        assertTrue(yearMonth.validate());

        driver.threadSleep(500L);

        MuiCalendarPicker calendarPicker = yearMonth.openCalendarPicker(500L);
        calendarPicker.getYearPicker().select(2018);

        driver.threadSleep(500L);

        calendarPicker = yearMonth.openCalendarPicker(500L);
        calendarPicker.getMonthPicker().select(Month.DECEMBER);
        assertEquals("December 2018", yearMonth.getInput().getDomAttribute("value"));

        driver.threadSleep(500L);

        yearMonth.setDate(LocalDate.of(2021, Month.OCTOBER, 1), 500L);
        assertEquals("October 2021", yearMonth.getInput().getDomAttribute("value"));

        yearMonth.setDate(LocalDate.of(2021, Month.FEBRUARY, 1), 500L);
        assertEquals("February 2021", yearMonth.getInput().getDomAttribute("value"));

        yearMonth.setDate(LocalDate.of(2023, Month.FEBRUARY, 1), 500L);
        assertEquals("February 2023", yearMonth.getInput().getDomAttribute("value"));

        MuiDatePickerFormField yearMonthDate = container.findComponent(textExact("Year, month and date"))
                .findComponent(parent()).as(muiV5()).toDatePickerFormField(YEAR, MONTH, DAY);

        yearMonthDate.setDate(LocalDate.of(2013, Month.OCTOBER, 3), 500L);
        assertEquals("10/03/2013", yearMonthDate.getInput().getDomAttribute("value"));

        MuiDatePickerFormField dayMonthYear = container.findComponent(textExact("Invert the order of views"))
                .findComponent(parent()).as(muiV5()).toDatePickerFormField(DAY, MONTH, YEAR);
        dayMonthYear.setDate(LocalDate.of(2014, Month.JANUARY, 15), 500L);
        assertEquals("01/15/2014", dayMonthYear.getInput().getDomAttribute("value"));

        MuiDatePickerFormField justDate = container.findComponent(textExact("Just date")).findComponent(parent())
                .as(muiV5()).toDatePickerFormField(DAY);
        justDate.setDate(LocalDate.of(2014, Month.JANUARY, 18), 500L);
        assertEquals("01/18/2014", justDate.getInput().getDomAttribute("value"));
    }

    public static void main(String[] args) {
        MuiDatePickersTestCases test = new MuiDatePickersTestCases();
        test.setUpDriver(EDGE);
        driver.navigate().to("https://mui.com/x/react-date-pickers/date-picker/");

        test.testBasicDatePicker();
        test.testSubComponentsPickersCalendarPicker();
        test.testSubComponentsPickersMonthPicker();
        test.testViewsPlayground();
    }
}
