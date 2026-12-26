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

import static com.github.grossopa.utils.consts.HtmlConstants.BUTTON;

import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.component.mui.exception.DatePickerNotClosedException;
import com.github.grossopa.selenium.component.mui.v4.inputs.MuiTextField;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.WebComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.time.LocalDate;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import static com.github.grossopa.selenium.component.mui.MuiVersion.V5;
import static com.github.grossopa.selenium.component.mui.v5.datetime.MuiCalendarPicker.ViewType.DAY;
import static com.github.grossopa.selenium.component.mui.v5.datetime.MuiCalendarPicker.ViewType.YEAR;
import static com.github.grossopa.utils.consts.HtmlConstants.CLASS;
import static com.github.grossopa.selenium.core.locator.By2.xpathBuilder;
import static com.github.grossopa.selenium.core.util.SeleniumUtils.executeIgnoringStaleElementReference;
import static com.github.grossopa.selenium.core.util.SeleniumUtils.isNotDisplayed;
import static java.util.Objects.requireNonNull;
import static org.apache.commons.lang3.StringUtils.join;

/**
 * The date picker text box with a popup on desktop.
 *
 * @author Jack Yin
 * @see <a href="https://mui.com/components/date-picker/#basic-usage">
 * https://mui.com/components/date-picker/#basic-usage</a>
 * @since 1.8
 */
public class MuiDatePickerFormField extends MuiTextField {

    private final List<MuiCalendarPicker.ViewType> views;

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI configuration
     */
    public MuiDatePickerFormField(WebElement element, ComponentWebDriver driver, MuiConfig config) {
        this(element, driver, config, List.of(YEAR, DAY));
    }

    public MuiDatePickerFormField(WebElement element, ComponentWebDriver driver, MuiConfig config,
            List<MuiCalendarPicker.ViewType> views) {
        super(element, driver, config);
        requireNonNull(views);
        if (views.isEmpty()) {
            throw new IllegalArgumentException("view type is mandatory");
        }

        this.views = List.copyOf(views.stream().distinct().toList());
    }

    @Override
    public Set<MuiVersion> versions() {
        return EnumSet.of(V5);
    }

    /**
     * Gets the date selection icon button
     *
     * @return the date selection icon button
     */
    public WebComponent getDateButton() {
        return this.findComponent(xpathBuilder().anywhereRelative("div").attr(CLASS)
                .contains(config.getCssPrefix() + "InputAdornment-root").child(BUTTON).build());
    }

    /**
     * Expands the calendar picker
     *
     * @return the popup calendar picker
     */
    public MuiCalendarPicker openCalendarPicker() {
        return openCalendarPicker(0L);
    }

    /**
     * Expands the calendar picker, with the delays for animation.
     *
     * @param delayInMillis the delays in milliseconds
     * @return the popup calendar picker
     */
    public MuiCalendarPicker openCalendarPicker(long delayInMillis) {
        WebComponent componentDialog = tryLocatePickerDialog();
        if (componentDialog == null) {
            getDateButton().click();
            if (delayInMillis > 0L) {
                componentDialog = driver.createWait(delayInMillis)
                        .until(d -> executeIgnoringStaleElementReference(this::tryLocatePickerDialog, null));
            } else {
                componentDialog = tryLocatePickerDialog();
            }
        }

        return new MuiCalendarPicker(componentDialog, driver, config, this.views);
    }

    /**
     * Closes the displayed picker.
     */
    public void closePicker() {
        closePicker(0L);
    }

    /**
     * Closes the displayed picker with delay for animation.
     *
     * @param delayInMillis the delay in milliseconds
     */
    public void closePicker(long delayInMillis) {
        WebComponent componentDialog = tryLocatePickerDialog();
        if (isNotDisplayed(componentDialog)) {
            return;
        }

        // mute sonar null alert: https://jira.sonarsource.com/browse/SONARJAVA-3502
        requireNonNull(componentDialog);
        componentDialog.sendKeys(Keys.ESCAPE);

        if (delayInMillis > 0L) {
            driver.createWait(delayInMillis).until(d -> isNotDisplayed(tryLocatePickerDialog()));
            componentDialog = null;
        } else {
            componentDialog = tryLocatePickerDialog();
        }

        if (!isNotDisplayed(componentDialog)) {
            throw new DatePickerNotClosedException("Date picker popup is not properly closed.");
        }
    }

    /**
     * Sets the date by operating the component to expand the date picker and do the actions to select the date. If the
     * year does not include the corresponding value such as Year, so the year part of the date will be ignored.
     *
     * @param date the new date to set.
     */
    public void setDate(LocalDate date) {
        this.setDate(date, 0L);
    }

    /**
     * Sets the date by operating the component to expand the date picker and do the actions to select the date. If the
     * year does not include the corresponding value such as Year, so the year part of the date will be ignored.
     *
     * @param date the new date to set.
     * @param delayInMillis to delay the actions following animations by milliseconds. recommended value is 500.
     */
    public void setDate(LocalDate date, long delayInMillis) {
        this.openCalendarPicker(delayInMillis).setDate(date, delayInMillis);
    }

    /**
     * Gets the current specified views of the date picker.
     *
     * @return the current specified views of the date picker.
     */
    public List<MuiCalendarPicker.ViewType> getViews() {
        return views;
    }

    /**
     * Tries to locate the picker dialog
     */
    private WebComponent tryLocatePickerDialog() {
        List<WebComponent> componentList = this.findComponents(By.xpath(
                String.format("%s/div[@role='dialog']//div[contains(@class,'%s')]", config.getOverlayAbsolutePath(),
                        config.getCssPrefix() + "CalendarPicker-root")));

        if (componentList.isEmpty()) {
            return null;
        } else {
            return componentList.get(componentList.size() - 1);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MuiDatePickerFormField)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        MuiDatePickerFormField that = (MuiDatePickerFormField) o;
        return Objects.equals(views, that.views);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), views);
    }

    @Override
    public String toString() {
        return "MuiDatePickerFormField{" + "views=" + join(views, ",") + ", element=" + element + '}';
    }
}
