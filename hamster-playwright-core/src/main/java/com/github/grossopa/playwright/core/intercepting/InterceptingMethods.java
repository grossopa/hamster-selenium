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
package com.github.grossopa.playwright.core.intercepting;

import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.WebComponent;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.FrameLocator;

import java.nio.file.Path;

/**
 * Defines all intercepting method names for logging and monitoring purpose.
 *
 * @author Jack Yin
 * @since 1.12
 */
public class InterceptingMethods {

    /**
     * private constructor
     */
    private InterceptingMethods() {
        throw new AssertionError();
    }

    /**
     * Represents the {@link ComponentDriver#findComponents(String)}
     */
    public static final String DRIVER_FIND_COMPONENTS = "driver.findComponents";

    /**
     * Represents the {@link ComponentDriver#findComponentAs(String, java.util.function.Function)}
     */
    public static final String DRIVER_FIND_COMPONENT_AS = "driver.findComponentAs";

    /**
     * Represents the {@link ComponentDriver#findComponentsAs(String, java.util.function.Function)}
     */
    public static final String DRIVER_FIND_COMPONENTS_AS = "driver.findComponentsAs";

    /**
     * Represents the {@link ComponentDriver#findComponent(String)}
     */
    public static final String DRIVER_FIND_COMPONENT = "driver.findComponent";

    /**
     * Represents the {@link ComponentDriver#navigate(String)}
     */
    public static final String DRIVER_NAVIGATE = "driver.navigate";

    /**
     * Represents the {@link WebComponent#findComponents(String)}
     */
    public static final String COMPONENT_FIND_COMPONENTS = "component.findComponents";

    /**
     * Represents the {@link WebComponent#findComponent(String)}
     */
    public static final String COMPONENT_FIND_COMPONENT = "component.findComponent";

    /**
     * Represents the {@link Locator#click()}
     */
    public static final String COMPONENT_CLICK = "component.click";

    /**
     * Represents the {@link Locator#hover()}
     */
    public static final String COMPONENT_HOVER = "component.hover";

    /**
     * Represents the {@link Locator#textContent()}
     */
    public static final String COMPONENT_TEXT_CONTENT = "component.textContent";

    /**
     * Represents the {@link Locator#innerText()}
     */
    public static final String COMPONENT_INNER_TEXT = "component.innerText";

    /**
     * Represents the {@link Locator#innerHTML()}
     */
    public static final String COMPONENT_INNER_HTML = "component.innerHTML";

    /**
     * Represents the {@link Locator#getAttribute(String)}
     */
    public static final String COMPONENT_GET_ATTRIBUTE = "component.getAttribute";

    /**
     * Represents the {@link Locator#isVisible()}
     */
    public static final String COMPONENT_IS_VISIBLE = "component.isVisible";

    /**
     * Represents the {@link Locator#isEnabled()}
     */
    public static final String COMPONENT_IS_ENABLED = "component.isEnabled";

    /**
     * Represents the {@link Locator#isDisabled()}
     */
    public static final String COMPONENT_IS_DISABLED = "component.isDisabled";

    /**
     * Represents the {@link Locator#fill(String)}
     */
    public static final String COMPONENT_FILL = "component.fill";

    /**
     * Represents the {@link Locator#click()}
     */
    public static final String LOCATOR_CLICK = "locator.click";

    /**
     * Represents the {@link Locator#dblclick()}
     */
    public static final String LOCATOR_DBLCLICK = "locator.dblclick";

    /**
     * Represents the {@link Locator#fill(String)}
     */
    public static final String LOCATOR_FILL = "locator.fill";

    /**
     * Represents the {@link Locator#hover()}
     */
    public static final String LOCATOR_HOVER = "locator.hover";

    /**
     * Represents the {@link Locator#innerHTML()}
     */
    public static final String LOCATOR_INNER_HTML = "locator.innerHTML";

    /**
     * Represents the {@link Locator#innerText()}
     */
    public static final String LOCATOR_INNER_TEXT = "locator.innerText";

    /**
     * Represents the {@link Locator#textContent()}
     */
    public static final String LOCATOR_TEXT_CONTENT = "locator.textContent";

    /**
     * Represents the {@link Locator#getAttribute(String)}
     */
    public static final String LOCATOR_GET_ATTRIBUTE = "locator.getAttribute";

    /**
     * Represents the {@link Locator#isDisabled()}
     */
    public static final String LOCATOR_IS_DISABLED = "locator.isDisabled";

    /**
     * Represents the {@link Locator#isEnabled()}
     */
    public static final String LOCATOR_IS_ENABLED = "locator.isEnabled";

    /**
     * Represents the {@link Locator#isVisible()}
     */
    public static final String LOCATOR_IS_VISIBLE = "locator.isVisible";

    /**
     * Represents the {@link Locator#selectOption(String[])}
     */
    public static final String LOCATOR_SELECT_OPTION = "locator.selectOption";

    /**
     * Represents the {@link Locator#dragTo(Locator)}
     */
    public static final String LOCATOR_DRAG_TO = "locator.dragTo";

    /**
     * Represents the {@link Locator#focus()}
     */
    public static final String LOCATOR_FOCUS = "locator.focus";

    /**
     * Represents the {@link Locator#blur()}
     */
    public static final String LOCATOR_BLUR = "locator.blur";

    /**
     * Represents the {@link Locator#boundingBox()}
     */
    public static final String LOCATOR_BOUNDING_BOX = "locator.boundingBox";

    /**
     * Represents the {@link Locator#check()}
     */
    public static final String LOCATOR_CHECK = "locator.check";

    /**
     * Represents the {@link Locator#inputValue()}
     */
    public static final String LOCATOR_INPUT_VALUE = "locator.inputValue";

    /**
     * Represents the {@link Locator#press(String)}
     */
    public static final String LOCATOR_PRESS = "locator.press";

    /**
     * Represents the {@link Locator#pressSequentially(String)}
     */
    public static final String LOCATOR_PRESS_SEQUENTIALLY = "locator.pressSequentially";
    /**
     * Represents the {@link Locator#isChecked()}
     */
    public static final String LOCATOR_IS_CHECKED = "locator.isChecked";

    /**
     * Represents the {@link Locator#isEditable()}
     */
    public static final String LOCATOR_IS_EDITABLE = "locator.isEditable";

    /**
     * Represents the {@link Locator#selectText()}
     */
    public static final String LOCATOR_SELECT_TEXT = "locator.selectText";

    /**
     * Represents the {@link Locator#setChecked(boolean)}
     */
    public static final String LOCATOR_SET_CHECKED = "locator.setChecked";

    /**
     * Represents the {@link Locator#setInputFiles(Path)}
     */
    public static final String LOCATOR_SET_INPUT_FILES = "locator.setInputFiles";

    /**
     * Represents the {@link Locator#tap()}
     */
    public static final String LOCATOR_TAP = "locator.tap";

    /**
     * Represents the {@link Locator#type(String)}
     */
    @SuppressWarnings("deprecation")
    public static final String LOCATOR_TYPE = "locator.type";

    /**
     * Represents the {@link Locator#uncheck()}
     */
    public static final String LOCATOR_UNCHECK = "locator.uncheck";

    /**
     * Represents the {@link Locator#clear()}
     */
    public static final String LOCATOR_CLEAR = "locator.clear";

    /**
     * Represents the {@link Locator#dispatchEvent(String)}
     */
    public static final String LOCATOR_DISPATCH_EVENT = "locator.dispatchEvent";

    /**
     * Represents the {@link Locator#evaluate(String)}
     */
    public static final String LOCATOR_EVALUATE = "locator.evaluate";

    /**
     * Represents the {@link Locator#evaluateAll(String)}
     */
    public static final String LOCATOR_EVALUATE_ALL = "locator.evaluateAll";

    /**
     * Represents the {@link Locator#filter()}
     */
    public static final String LOCATOR_FILTER = "locator.filter";

    /**
     * Represents the {@link Locator#first()}
     */
    public static final String LOCATOR_FIRST = "locator.first";

    /**
     * Represents the {@link Locator#last()}
     */
    public static final String LOCATOR_LAST = "locator.last";

    /**
     * Represents the {@link Locator#or(Locator)}
     */
    public static final String LOCATOR_OR = "locator.or";

    /**
     * Represents the {@link Locator#locator(String)}
     */
    public static final String LOCATOR_LOCATOR = "locator.locator";

    /**
     * Represents the {@link Locator#getByAltText(String)}
     */
    public static final String LOCATOR_GET_BY_ALT_TEXT = "locator.getByAltText";

    /**
     * Represents the {@link Locator#getByLabel(String)}
     */
    public static final String LOCATOR_GET_BY_LABEL = "locator.getByLabel";

    /**
     * Represents the {@link Locator#getByPlaceholder(String)}
     */
    public static final String LOCATOR_GET_BY_PLACEHOLDER = "locator.getByPlaceholder";

    /**
     * Represents the {@link Locator#getByRole(AriaRole)}
     */
    public static final String LOCATOR_GET_BY_ROLE = "locator.getByRole";

    /**
     * Represents the {@link Locator#getByTestId(String)}
     */
    public static final String LOCATOR_GET_BY_TEST_ID = "locator.getByTestId";

    /**
     * Represents the {@link Locator#getByText(String)}
     */
    public static final String LOCATOR_GET_BY_TEXT = "locator.getByText";

    /**
     * Represents the {@link Locator#getByTitle(String)}
     */
    public static final String LOCATOR_GET_BY_TITLE = "locator.getByTitle";

    /**
     * Represents the {@link Locator#all()}
     */
    public static final String LOCATOR_ALL = "locator.all";

    /**
     * Represents the {@link Locator#highlight()}
     */
    public static final String LOCATOR_HIGHLIGHT = "locator.highlight";

    /**
     * Represents the {@link Locator#screenshot()}
     */
    public static final String LOCATOR_SCREENSHOT = "locator.screenshot";

    /**
     * Represents the {@link Locator#allInnerTexts()}
     */
    public static final String LOCATOR_ALL_INNER_TEXTS = "locator.allInnerTexts";

    /**
     * Represents the {@link Locator#allTextContents()}
     */
    public static final String LOCATOR_ALL_TEXT_CONTENTS = "locator.allTextContents";

    /**
     * Represents the {@link Locator#and(Locator)}
     */
    public static final String LOCATOR_AND = "locator.and";

    /**
     * Represents the {@link Locator#ariaSnapshot()}
     */
    public static final String LOCATOR_ARIA_SNAPSHOT = "locator.ariaSnapshot";

    /**
     * Represents the {@link Locator#elementHandle()}
     */
    public static final String LOCATOR_ELEMENT_HANDLE = "locator.elementHandle";

    /**
     * Represents the {@link Locator#elementHandles()}
     */
    public static final String LOCATOR_ELEMENT_HANDLES = "locator.elementHandles";

    /**
     * Represents the {@link Locator#evaluateHandle(String)}
     */
    public static final String LOCATOR_EVALUATE_HANDLE = "locator.evaluateHandle";

    /**
     * Represents the {@link Locator#scrollIntoViewIfNeeded()}
     */
    public static final String LOCATOR_SCROLL_INTO_VIEW_IF_NEEDED = "locator.scrollIntoViewIfNeeded";

    /**
     * Represents the {@link Locator#waitFor()}
     */
    public static final String LOCATOR_WAIT_FOR = "locator.waitFor";

    /**
     * Represents the {@link Locator#isHidden()}
     */
    public static final String LOCATOR_IS_HIDDEN = "locator.isHidden";

    /**
     * Represents the {@link Locator#within(Locator)}
     * @since 1.19
     */
    public static final String LOCATOR_WITHIN = "locator.within";

    /**
     * Represents the {@link Locator#waitForFunction(String)}
     * @since 1.19
     */
    public static final String LOCATOR_WAIT_FOR_FUNCTION = "locator.waitForFunction";

    /**
     * Represents the {@link Locator#visible()}
     * @since 1.19
     */
    public static final String LOCATOR_VISIBLE = "locator.visible";

    /**
     * Represents the {@link Locator#normalize()}
     * @since 1.19
     */
    public static final String LOCATOR_NORMALIZE = "locator.normalize";

    /**
     * Represents the {@link Locator#hideHighlight()}
     * @since 1.19
     */
    public static final String LOCATOR_HIDE_HIGHLIGHT = "locator.hideHighlight";

    /**
     * Represents the {@link Locator#drop(com.microsoft.playwright.options.DropPayload)}
     * @since 1.19
     */
    public static final String LOCATOR_DROP = "locator.drop";

    /**
     * Represents the {@link Locator#description()}
     * @since 1.19
     */
    public static final String LOCATOR_DESCRIPTION = "locator.description";

    /**
     * Represents the {@link Locator#describe(String)}
     * @since 1.19
     */
    public static final String LOCATOR_DESCRIBE = "locator.describe";

    /**
     * Represents the {@link Locator#contentFrame()}
     */
    public static final String LOCATOR_CONTENT_FRAME = "locator.contentFrame";

    /**
     * Represents the {@link Locator#frameLocator(String)}
     */
    public static final String LOCATOR_FRAME_LOCATOR = "locator.frameLocator";
    /**
     * Represents the {@link FrameLocator#locator(String)}
     */
    public static final String FRAME_LOCATOR_LOCATOR = "frameLocator.locator";

    /**
     * Represents the {@link FrameLocator#frameLocator(String)}
     */
    public static final String FRAME_LOCATOR_FRAME_LOCATOR = "frameLocator.frameLocator";

    /**
     * Represents the {@link FrameLocator#getByAltText(String)}
     */
    public static final String FRAME_LOCATOR_GET_BY_ALT_TEXT = "frameLocator.getByAltText";

    /**
     * Represents the {@link FrameLocator#getByLabel(String)}
     */
    public static final String FRAME_LOCATOR_GET_BY_LABEL = "frameLocator.getByLabel";

    /**
     * Represents the {@link FrameLocator#getByPlaceholder(String)}
     */
    public static final String FRAME_LOCATOR_GET_BY_PLACEHOLDER = "frameLocator.getByPlaceholder";

    /**
     * Represents the {@link FrameLocator#getByRole(AriaRole)}
     */
    public static final String FRAME_LOCATOR_GET_BY_ROLE = "frameLocator.getByRole";

    /**
     * Represents the {@link FrameLocator#getByTestId(String)}
     */
    public static final String FRAME_LOCATOR_GET_BY_TEST_ID = "frameLocator.getByTestId";

    /**
     * Represents the {@link FrameLocator#getByText(String)}
     */
    public static final String FRAME_LOCATOR_GET_BY_TEXT = "frameLocator.getByText";

    /**
     * Represents the {@link FrameLocator#getByTitle(String)}
     */
    public static final String FRAME_LOCATOR_GET_BY_TITLE = "frameLocator.getByTitle";

    /**
     * Represents the {@link FrameLocator#first()}
     */
    @SuppressWarnings("deprecation")
    public static final String FRAME_LOCATOR_FIRST = "frameLocator.first";

    /**
     * Represents the {@link FrameLocator#last()}
     */
    @SuppressWarnings("deprecation")
    public static final String FRAME_LOCATOR_LAST = "frameLocator.last";

    /**
     * Represents the {@link FrameLocator#nth(int)}
     */
    @SuppressWarnings("deprecation")
    public static final String FRAME_LOCATOR_NTH = "frameLocator.nth";

    /**
     * Represents the {@link FrameLocator#owner()}
     */
    public static final String FRAME_LOCATOR_OWNER = "frameLocator.owner";
}
