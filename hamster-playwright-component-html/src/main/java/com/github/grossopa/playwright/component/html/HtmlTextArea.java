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
package com.github.grossopa.playwright.component.html;

import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.DefaultWebComponent;
import com.microsoft.playwright.Locator;

import static com.github.grossopa.utils.consts.HtmlConstants.TEXTAREA;

/**
 * The HTML textarea component wrapping {@code <textarea>}.
 *
 * <p>
 * Provides semantic operations for textarea elements including getting/setting values, appending text,
 * clearing content, and querying attributes like rows, cols, placeholder, and max length.
 * </p>
 *
 * <p>
 * Note: Uses {@link Locator#inputValue()} to retrieve the current value (DOM property) rather than
 * {@link Locator#getAttribute(String)} which returns the static HTML attribute.
 * </p>
 *
 * <p>Example usage:
 * <pre>{@code
 * HtmlTextArea textArea = driver.findComponentAs("#description", HtmlComponents.html(driver)::textArea);
 * textArea.setValue("Hello World");
 * textArea.appendText("\nSecond line");
 * String value = textArea.getValue();
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.15
 */
public class HtmlTextArea extends DefaultWebComponent {

    /**
     * Constructs an instance with the given locator and driver.
     *
     * @param locator the locator pointing to the textarea element
     * @param driver the component driver
     */
    public HtmlTextArea(Locator locator, ComponentDriver driver) {
        super(locator, driver);
    }

    @Override
    public String getComponentTagName() {
        return TEXTAREA;
    }

    /**
     * Validates that the current locator points to a {@code <textarea>} element.
     *
     * @return true if the element tag name is "textarea" (case-insensitive)
     */
    public boolean validate() {
        return TEXTAREA.equalsIgnoreCase(locator.evaluate("el => el.tagName").toString());
    }

    /**
     * Gets the current value of the textarea (the DOM property, not the HTML attribute).
     *
     * @return the current textarea value
     */
    public String getValue() {
        return locator.inputValue();
    }

    /**
     * Sets the value of the textarea, replacing any existing content.
     *
     * @param value the value to set
     */
    public void setValue(String value) {
        locator.fill(value);
    }

    /**
     * Appends text to the end of the current textarea value.
     *
     * @param text the text to append
     */
    public void appendText(String text) {
        locator.pressSequentially(text);
    }

    /**
     * Clears the textarea content.
     */
    @Override
    public void clear() {
        locator.clear();
    }

    /**
     * Gets the placeholder text of the textarea.
     *
     * @return the placeholder attribute value, or null if not set
     */
    public String getPlaceholder() {
        return locator.getAttribute("placeholder");
    }

    /**
     * Gets the number of visible text rows of the textarea.
     *
     * @return the rows attribute value as integer, or -1 if not set
     */
    public int getRows() {
        String rows = locator.getAttribute("rows");
        return rows != null ? Integer.parseInt(rows) : -1;
    }

    /**
     * Gets the number of visible text columns of the textarea.
     *
     * @return the cols attribute value as integer, or -1 if not set
     */
    public int getCols() {
        String cols = locator.getAttribute("cols");
        return cols != null ? Integer.parseInt(cols) : -1;
    }

    /**
     * Gets the maximum number of characters allowed in the textarea.
     *
     * @return the maxlength attribute value as integer, or -1 if not set
     */
    public int getMaxLength() {
        String maxLength = locator.getAttribute("maxlength");
        return maxLength != null ? Integer.parseInt(maxLength) : -1;
    }

    /**
     * Checks whether this textarea is read-only.
     *
     * @return true if the textarea has the readonly attribute
     */
    public boolean isReadOnly() {
        return locator.getAttribute("readonly") != null;
    }

    /**
     * Checks whether this textarea is required.
     *
     * @return true if the textarea has the required attribute
     */
    public boolean isRequired() {
        return locator.getAttribute("required") != null;
    }
}
