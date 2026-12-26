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
package com.github.grossopa.playwright.core;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.BoundingBox;
import com.microsoft.playwright.options.DropPayload;
import com.microsoft.playwright.options.FilePayload;
import com.microsoft.playwright.options.SelectOption;

import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;

import static java.util.Objects.requireNonNull;

/**
 *
 *
 * @author Jack Yin
 * @since 1.12
 */
public abstract class AbstractDelegatedLocator implements Locator {

    protected final Locator locator;

    protected AbstractDelegatedLocator(Locator locator) {
        requireNonNull(locator);
        this.locator = locator;
    }

    @Override
    public List<Locator> all() {
        return locator.all();
    }

    @Override
    public List<String> allInnerTexts() {
        return locator.allInnerTexts();
    }

    @Override
    public List<String> allTextContents() {
        return locator.allTextContents();
    }

    @Override
    public void blur() {
        locator.blur();
    }

    @Override
    public void blur(BlurOptions options) {
        locator.blur(options);
    }

    @Override
    public BoundingBox boundingBox() {
        return locator.boundingBox();
    }

    @Override
    public BoundingBox boundingBox(BoundingBoxOptions options) {
        return locator.boundingBox(options);
    }

    @Override
    public void check() {
        locator.check();
    }

    @Override
    public void check(CheckOptions options) {
        locator.check(options);
    }

    @Override
    public void clear() {
        locator.clear();
    }

    @Override
    public void clear(ClearOptions options) {
        locator.clear(options);
    }

    @Override
    public void click() {
        locator.click();
    }

    @Override
    public void click(ClickOptions options) {
        locator.click(options);
    }

    @Override
    public int count() {
        return locator.count();
    }

    @Override
    public void dblclick() {
        locator.dblclick();
    }

    @Override
    public void dblclick(DblclickOptions options) {
        locator.dblclick(options);
    }

    @Override
    public void dispatchEvent(String type, Object eventInit) {
        locator.dispatchEvent(type, eventInit);
    }

    @Override
    public void dispatchEvent(String type) {
        locator.dispatchEvent(type);
    }

    @Override
    public void dispatchEvent(String type, Object eventInit, DispatchEventOptions options) {
        locator.dispatchEvent(type, eventInit, options);
    }

    @Override
    public void dragTo(Locator target) {
        locator.dragTo(target);
    }

    @Override
    public void dragTo(Locator target, DragToOptions options) {
        locator.dragTo(target, options);
    }

    @Override
    public ElementHandle elementHandle() {
        return locator.elementHandle();
    }

    @Override
    public ElementHandle elementHandle(ElementHandleOptions options) {
        return locator.elementHandle(options);
    }

    @Override
    public List<ElementHandle> elementHandles() {
        return locator.elementHandles();
    }

    @Override
    public Object evaluate(String expression, Object arg) {
        return locator.evaluate(expression, arg);
    }

    @Override
    public Object evaluate(String expression) {
        return locator.evaluate(expression);
    }

    @Override
    public Object evaluate(String expression, Object arg, EvaluateOptions options) {
        return locator.evaluate(expression, arg, options);
    }

    @Override
    public Object evaluateAll(String expression) {
        return locator.evaluateAll(expression);
    }

    @Override
    public Object evaluateAll(String expression, Object arg) {
        return locator.evaluateAll(expression, arg);
    }

    @Override
    public JSHandle evaluateHandle(String expression, Object arg) {
        return locator.evaluateHandle(expression, arg);
    }

    @Override
    public JSHandle evaluateHandle(String expression) {
        return locator.evaluateHandle(expression);
    }

    @Override
    public JSHandle evaluateHandle(String expression, Object arg, EvaluateHandleOptions options) {
        return locator.evaluateHandle(expression, arg, options);
    }

    @Override
    public void fill(String value) {
        locator.fill(value);
    }

    @Override
    public void fill(String value, FillOptions options) {
        locator.fill(value, options);
    }

    @Override
    public Locator filter() {
        return locator.filter();
    }

    @Override
    public Locator filter(FilterOptions options) {
        return locator.filter(options);
    }

    @Override
    public Locator first() {
        return locator.first();
    }

    @Override
    public void focus() {
        locator.focus();
    }

    @Override
    public void focus(FocusOptions options) {
        locator.focus(options);
    }

    @Override
    public FrameLocator frameLocator(String selector) {
        return locator.frameLocator(selector);
    }

    @Override
    public String getAttribute(String name) {
        return locator.getAttribute(name);
    }

    @Override
    public String getAttribute(String name, GetAttributeOptions options) {
        return locator.getAttribute(name, options);
    }

    @Override
    public Locator getByAltText(String text) {
        return locator.getByAltText(text);
    }

    @Override
    public Locator getByAltText(String text, GetByAltTextOptions options) {
        return locator.getByAltText(text, options);
    }

    @Override
    public Locator getByAltText(Pattern text) {
        return locator.getByAltText(text);
    }

    @Override
    public Locator getByAltText(Pattern text, GetByAltTextOptions options) {
        return locator.getByAltText(text, options);
    }

    @Override
    public Locator getByLabel(String text) {
        return locator.getByLabel(text);
    }

    @Override
    public Locator getByLabel(String text, GetByLabelOptions options) {
        return locator.getByLabel(text, options);
    }

    @Override
    public Locator getByLabel(Pattern text) {
        return locator.getByLabel(text);
    }

    @Override
    public Locator getByLabel(Pattern text, GetByLabelOptions options) {
        return locator.getByLabel(text, options);
    }

    @Override
    public Locator getByPlaceholder(String text) {
        return locator.getByPlaceholder(text);
    }

    @Override
    public Locator getByPlaceholder(String text, GetByPlaceholderOptions options) {
        return locator.getByPlaceholder(text, options);
    }

    @Override
    public Locator getByPlaceholder(Pattern text) {
        return locator.getByPlaceholder(text);
    }

    @Override
    public Locator getByPlaceholder(Pattern text, GetByPlaceholderOptions options) {
        return locator.getByPlaceholder(text, options);
    }

    @Override
    public Locator getByRole(AriaRole role) {
        return locator.getByRole(role);
    }

    @Override
    public Locator getByRole(AriaRole role, GetByRoleOptions options) {
        return locator.getByRole(role, options);
    }

    @Override
    public Locator getByTestId(String testId) {
        return locator.getByTestId(testId);
    }

    @Override
    public Locator getByTestId(Pattern testId) {
        return locator.getByTestId(testId);
    }

    @Override
    public Locator getByText(String text) {
        return locator.getByText(text);
    }

    @Override
    public Locator getByText(String text, GetByTextOptions options) {
        return locator.getByText(text, options);
    }

    @Override
    public Locator getByText(Pattern text) {
        return locator.getByText(text);
    }

    @Override
    public Locator getByText(Pattern text, GetByTextOptions options) {
        return locator.getByText(text, options);
    }

    @Override
    public Locator getByTitle(String text) {
        return locator.getByTitle(text);
    }

    @Override
    public Locator getByTitle(String text, GetByTitleOptions options) {
        return locator.getByTitle(text, options);
    }

    @Override
    public Locator getByTitle(Pattern text) {
        return locator.getByTitle(text);
    }

    @Override
    public Locator getByTitle(Pattern text, GetByTitleOptions options) {
        return locator.getByTitle(text, options);
    }

    @Override
    public AutoCloseable highlight() {
        return locator.highlight();
    }

    @Override
    public AutoCloseable highlight(HighlightOptions options) {
        return locator.highlight(options);
    }

    @Override
    public void hover() {
        locator.hover();
    }

    @Override
    public void hover(HoverOptions options) {
        locator.hover(options);
    }

    @Override
    public String innerHTML() {
        return locator.innerHTML();
    }

    @Override
    public String innerHTML(InnerHTMLOptions options) {
        return locator.innerHTML(options);
    }

    @Override
    public String innerText() {
        return locator.innerText();
    }

    @Override
    public String innerText(InnerTextOptions options) {
        return locator.innerText(options);
    }

    @Override
    public String inputValue() {
        return locator.inputValue();
    }

    @Override
    public String inputValue(InputValueOptions options) {
        return locator.inputValue(options);
    }

    @Override
    public boolean isChecked() {
        return locator.isChecked();
    }

    @Override
    public boolean isChecked(IsCheckedOptions options) {
        return locator.isChecked(options);
    }

    @Override
    public boolean isDisabled() {
        return locator.isDisabled();
    }

    @Override
    public boolean isDisabled(IsDisabledOptions options) {
        return locator.isDisabled(options);
    }

    @Override
    public boolean isEditable() {
        return locator.isEditable();
    }

    @Override
    public boolean isEditable(IsEditableOptions options) {
        return locator.isEditable(options);
    }

    @Override
    public boolean isEnabled() {
        return locator.isEnabled();
    }

    @Override
    public boolean isEnabled(IsEnabledOptions options) {
        return locator.isEnabled(options);
    }

    @Override
    public boolean isHidden() {
        return locator.isHidden();
    }

    @Override
    public boolean isHidden(IsHiddenOptions options) {
        return locator.isHidden(options);
    }

    @Override
    public boolean isVisible() {
        return locator.isVisible();
    }

    @Override
    public boolean isVisible(IsVisibleOptions options) {
        return locator.isVisible(options);
    }

    @Override
    public Locator last() {
        return locator.last();
    }

    @Override
    public Locator locator(String selector) {
        return locator.locator(selector);
    }

    @Override
    public Locator locator(String selector, LocatorOptions options) {
        return locator.locator(selector, options);
    }

    @Override
    public Locator nth(int index) {
        return locator.nth(index);
    }

    @Override
    public Page page() {
        return locator.page();
    }

    @Override
    public void press(String key) {
        locator.press(key);
    }

    @Override
    public void press(String key, PressOptions options) {
        locator.press(key, options);
    }

    @Override
    public byte[] screenshot() {
        return locator.screenshot();
    }

    @Override
    public byte[] screenshot(ScreenshotOptions options) {
        return locator.screenshot(options);
    }

    @Override
    public void scrollIntoViewIfNeeded() {
        locator.scrollIntoViewIfNeeded();
    }

    @Override
    public void scrollIntoViewIfNeeded(ScrollIntoViewIfNeededOptions options) {
        locator.scrollIntoViewIfNeeded(options);
    }

    @Override
    public List<String> selectOption(String values) {
        return locator.selectOption(values);
    }

    @Override
    public List<String> selectOption(String values, SelectOptionOptions options) {
        return locator.selectOption(values, options);
    }

    @Override
    public List<String> selectOption(ElementHandle values) {
        return locator.selectOption(values);
    }

    @Override
    public List<String> selectOption(ElementHandle values, SelectOptionOptions options) {
        return locator.selectOption(values, options);
    }

    @Override
    public List<String> selectOption(String[] values) {
        return locator.selectOption(values);
    }

    @Override
    public List<String> selectOption(String[] values, SelectOptionOptions options) {
        return locator.selectOption(values, options);
    }

    @Override
    public List<String> selectOption(SelectOption values) {
        return locator.selectOption(values);
    }

    @Override
    public List<String> selectOption(SelectOption values, SelectOptionOptions options) {
        return locator.selectOption(values, options);
    }

    @Override
    public List<String> selectOption(ElementHandle[] values) {
        return locator.selectOption(values);
    }

    @Override
    public List<String> selectOption(ElementHandle[] values, SelectOptionOptions options) {
        return locator.selectOption(values, options);
    }

    @Override
    public List<String> selectOption(SelectOption[] values) {
        return locator.selectOption(values);
    }

    @Override
    public List<String> selectOption(SelectOption[] values, SelectOptionOptions options) {
        return locator.selectOption(values, options);
    }

    @Override
    public void selectText() {
        locator.selectText();
    }

    @Override
    public void selectText(SelectTextOptions options) {
        locator.selectText(options);
    }

    @Override
    public void setChecked(boolean checked) {
        locator.setChecked(checked);
    }

    @Override
    public void setChecked(boolean checked, SetCheckedOptions options) {
        locator.setChecked(checked, options);
    }

    @Override
    public void setInputFiles(Path files) {
        locator.setInputFiles(files);
    }

    @Override
    public void setInputFiles(Path files, SetInputFilesOptions options) {
        locator.setInputFiles(files, options);
    }

    @Override
    public void setInputFiles(Path[] files) {
        locator.setInputFiles(files);
    }

    @Override
    public void setInputFiles(Path[] files, SetInputFilesOptions options) {
        locator.setInputFiles(files, options);
    }

    @Override
    public void setInputFiles(FilePayload files) {
        locator.setInputFiles(files);
    }

    @Override
    public void setInputFiles(FilePayload files, SetInputFilesOptions options) {
        locator.setInputFiles(files, options);
    }

    @Override
    public void setInputFiles(FilePayload[] files) {
        locator.setInputFiles(files);
    }

    @Override
    public void setInputFiles(FilePayload[] files, SetInputFilesOptions options) {
        locator.setInputFiles(files, options);
    }

    @Override
    public void tap() {
        locator.tap();
    }

    @Override
    public void tap(TapOptions options) {
        locator.tap(options);
    }

    @Override
    public String textContent() {
        return locator.textContent();
    }

    @Override
    public String textContent(TextContentOptions options) {
        return locator.textContent(options);
    }

    @Override
    public void type(String text) {
        locator.type(text);
    }

    @Override
    public void type(String text, TypeOptions options) {
        locator.type(text, options);
    }

    @Override
    public void uncheck() {
        locator.uncheck();
    }

    @Override
    public void uncheck(UncheckOptions options) {
        locator.uncheck(options);
    }

    @Override
    public void waitFor() {
        locator.waitFor();
    }

    @Override
    public void waitFor(WaitForOptions options) {
        locator.waitFor(options);
    }

    @Override
    public Locator and(Locator locator) {
        return this.locator.and(locator);
    }

    @Override
    public String ariaSnapshot() {
        return locator.ariaSnapshot();
    }

    @Override
    public String ariaSnapshot(AriaSnapshotOptions options) {
        return locator.ariaSnapshot(options);
    }

    @Override
    public FrameLocator contentFrame() {
        return locator.contentFrame();
    }

    @Override
    public Locator locator(Locator selectorOrLocator) {
        return locator.locator(selectorOrLocator);
    }

    @Override
    public Locator locator(Locator selectorOrLocator, LocatorOptions options) {
        return locator.locator(selectorOrLocator, options);
    }

    @Override
    public Locator or(Locator locator) {
        return this.locator.or(locator);
    }

    @Override
    public void pressSequentially(String text) {
        locator.pressSequentially(text);
    }

    @Override
    public void pressSequentially(String text, PressSequentiallyOptions options) {
        locator.pressSequentially(text, options);
    }

    @Override
    public Locator within(Locator inner) {
        return locator.within(inner);
    }

    @Override
    public void waitForFunction(String expression, Object arg, WaitForFunctionOptions options) {
        locator.waitForFunction(expression, arg, options);
    }

    @Override
    public void waitForFunction(String expression, Object arg) {
        locator.waitForFunction(expression, arg);
    }

    @Override
    public void waitForFunction(String expression) {
        locator.waitForFunction(expression);
    }

    @Override
    public Locator visible() {
        return locator.visible();
    }

    @Override
    public Locator normalize() {
        return locator.normalize();
    }

    @Override
    public void hideHighlight() {
        locator.hideHighlight();
    }

    @Override
    public void drop(DropPayload payload, DropOptions options) {
        locator.drop(payload, options);
    }

    @Override
    public void drop(DropPayload payload) {
        locator.drop(payload);
    }

    @Override
    public String description() {
        return locator.description();
    }

    @Override
    public Locator describe(String name) {
        return locator.describe(name);
    }
}
