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
package com.github.grossopa.selenium.component.mui.v5.datetime;

import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.component.mui.exception.DatePickerNotClosedException;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.util.SimpleEqualsTester;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;

import static com.github.grossopa.selenium.component.mui.MuiVersion.V5;
import static com.github.grossopa.selenium.component.mui.v5.datetime.MuiCalendarPicker.ViewType.*;
import static com.google.common.collect.Lists.newArrayList;
import static java.time.Month.DECEMBER;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link MuiDatePickerFormField}
 *
 * @author Jack Yin
 * @since 1.0
 */
class MuiDatePickerFormFieldTest {

    MuiDatePickerFormField testSubject;

    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    MuiConfig config = mock(MuiConfig.class);

    WebElement dateButtonElement = mock(WebElement.class);
    WebElement pickersDialogElement = mock(WebElement.class);

    WebDriverWait webDriverWait = mock(WebDriverWait.class);

    MuiCalendarPickerTest calendarPickerTest;

    @BeforeEach
    @SuppressWarnings({"unchecked", "rawtypes"})
    void setUp() {
        when(config.getCssPrefix()).thenReturn("Mui");
        when(config.getOverlayAbsolutePath()).thenReturn("/html/body");

        when(pickersDialogElement.isDisplayed()).thenReturn(true);

        when(driver.createWait(500L)).thenReturn(webDriverWait);
        when(webDriverWait.until(any())).then(a -> {
            Function function = a.getArgument(0);
            return function.apply(driver);
        });

        when(element.findElement(
                By.xpath(".//div[contains(@class,\"MuiInputAdornment-root\")]/child::button"))).thenReturn(
                dateButtonElement);

        mockNoPickersDialog();

        calendarPickerTest = new MuiCalendarPickerTest();
        calendarPickerTest.element = pickersDialogElement;
        calendarPickerTest.setUp();
        when(calendarPickerTest.monthLabelElement.getText()).thenReturn("October");

        testSubject = new MuiDatePickerFormField(element, driver, config);
    }

    private void mockHasPickersDialog() {
        when(element.findElements(
                By.xpath("/html/body/div[@role='dialog']//div[contains(@class,'MuiCalendarPicker-root')]"))).thenReturn(
                List.of(pickersDialogElement));
    }

    private void mockNoPickersDialog() {
        when(element.findElements(
                By.xpath("/html/body/div[@role='dialog']//div[contains(@class,'MuiCalendarPicker-root')]"))).thenReturn(
                newArrayList());
    }


    @Test
    void version() {
        assertArrayEquals(new Object[]{V5}, testSubject.versions().toArray());
    }

    @Test
    void getDateButton() {
        assertEquals(dateButtonElement, testSubject.getDateButton().getWrappedElement());
    }

    @Test
    void openCalendarPicker1() {
        mockNoPickersDialog();
        doAnswer(a -> {
            mockHasPickersDialog();
            return null;
        }).when(dateButtonElement).click();

        assertEquals(pickersDialogElement, testSubject.openCalendarPicker().getWrappedElement());
    }

    @Test
    void openCalendarPicker2() {
        mockNoPickersDialog();
        doAnswer(a -> {
            mockHasPickersDialog();
            return null;
        }).when(dateButtonElement).click();

        assertEquals(pickersDialogElement, testSubject.openCalendarPicker(500L).getWrappedElement());
    }

    @Test
    void openCalendarPicker3() {
        mockHasPickersDialog();

        assertEquals(pickersDialogElement, testSubject.openCalendarPicker(500L).getWrappedElement());
        verify(dateButtonElement, never()).click();
    }

    @Test
    void closePicker1() {
        mockHasPickersDialog();

        doAnswer(a -> {
            mockNoPickersDialog();
            return null;
        }).when(pickersDialogElement).sendKeys(Keys.ESCAPE);

        testSubject.closePicker();
        verify(pickersDialogElement, times(1)).sendKeys(Keys.ESCAPE);
    }

    @Test
    void closePicker2() {
        mockHasPickersDialog();

        doAnswer(a -> {
            mockNoPickersDialog();
            return null;
        }).when(pickersDialogElement).sendKeys(Keys.ESCAPE);

        testSubject.closePicker(500L);
        verify(pickersDialogElement, times(1)).sendKeys(Keys.ESCAPE);
    }

    @Test
    void closePicker3() {
        mockHasPickersDialog();

        doAnswer(a -> {
            when(pickersDialogElement.isDisplayed()).thenReturn(false);
            return null;
        }).when(pickersDialogElement).sendKeys(Keys.ESCAPE);

        testSubject.closePicker(500L);
        verify(pickersDialogElement, times(1)).sendKeys(Keys.ESCAPE);
    }

    @Test
    void closePicker4() {
        mockNoPickersDialog();

        testSubject.closePicker(500L);
        verify(pickersDialogElement, never()).sendKeys(Keys.ESCAPE);
    }

    @Test
    void closePicker5() {
        mockHasPickersDialog();
        when(pickersDialogElement.isDisplayed()).thenReturn(false);

        testSubject.closePicker(500L);
        verify(pickersDialogElement, never()).sendKeys(Keys.ESCAPE);
    }

    @Test
    void closePicker6() {
        mockHasPickersDialog();

        assertThrows(DatePickerNotClosedException.class, () -> testSubject.closePicker());
    }

    @Test
    @SuppressWarnings("all")
    void constructor() {
        assertThrows(IllegalArgumentException.class,
                () -> new MuiDatePickerFormField(element, driver, config, newArrayList()));
    }

    @Test
    void testEquals() {
        WebElement element1 = mock(WebElement.class);
        WebElement element2 = mock(WebElement.class);
        List<MuiCalendarPicker.ViewType> views1 = newArrayList(YEAR, MONTH);
        List<MuiCalendarPicker.ViewType> views2 = newArrayList(MONTH, YEAR);
        SimpleEqualsTester tester = new SimpleEqualsTester();
        tester.addEqualityGroup(new MuiDatePickerFormField(element1, driver, config, views1),
                new MuiDatePickerFormField(element1, driver, config, newArrayList(YEAR, MONTH)));
        tester.addEqualityGroup(new MuiDatePickerFormField(element1, driver, config, views2));
        tester.addEqualityGroup(new MuiDatePickerFormField(element2, driver, config, views1));
        tester.addEqualityGroup(new MuiDatePickerFormField(element2, driver, config, views2));

        tester.testEquals();
    }


    @Test
    void setDateNoDelays() {
        mockNoPickersDialog();
        doAnswer(a -> {
            mockHasPickersDialog();
            return null;
        }).when(dateButtonElement).click();

        testSubject.setDate(LocalDate.of(2012, DECEMBER, 1));

        verify(calendarPickerTest.nextMonthButtonElement, times(2)).click();
        verify(calendarPickerTest.previousMonthButtonElement, never()).click();
        assertEquals("2012", calendarPickerTest.currentYear);
        verify(calendarPickerTest.dayButtons.get(0), times(1)).click();
        verify(driver, times(4)).threadSleep(0L);
    }

    @Test
    void testSetDate() {
        mockNoPickersDialog();
        doAnswer(a -> {
            mockHasPickersDialog();
            return null;
        }).when(dateButtonElement).click();

        when(driver.createWait(876L)).thenReturn(webDriverWait);

        testSubject.setDate(LocalDate.of(2012, DECEMBER, 1), 876L);

        verify(calendarPickerTest.nextMonthButtonElement, times(2)).click();
        verify(calendarPickerTest.previousMonthButtonElement, never()).click();
        assertEquals("2012", calendarPickerTest.currentYear);
        verify(calendarPickerTest.dayButtons.get(0), times(1)).click();
        verify(driver, times(4)).threadSleep(876L);
    }

    @Test
    void testToString() {
        when(element.toString()).thenReturn("element");
        assertEquals("MuiDatePickerFormField{views=YEAR,DAY, element=element}", testSubject.toString());
    }

    @Test
    void getViews() {
        assertArrayEquals(new Object[]{YEAR, DAY}, testSubject.getViews().toArray());
    }
}
