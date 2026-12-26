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

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterceptingMethodsTest {

    @Test
    void testPrivateConstructor() {
        java.lang.reflect.InvocationTargetException ex = assertThrows(
                java.lang.reflect.InvocationTargetException.class, () -> {
            java.lang.reflect.Constructor<InterceptingMethods> constructor = InterceptingMethods.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        });
        assertInstanceOf(AssertionError.class, ex.getCause());
    }

    @Test
    void testDriverConstants() {
        assertEquals("driver.findComponents", InterceptingMethods.DRIVER_FIND_COMPONENTS);
        assertEquals("driver.findComponentAs", InterceptingMethods.DRIVER_FIND_COMPONENT_AS);
        assertEquals("driver.findComponentsAs", InterceptingMethods.DRIVER_FIND_COMPONENTS_AS);
        assertEquals("driver.findComponent", InterceptingMethods.DRIVER_FIND_COMPONENT);
        assertEquals("driver.navigate", InterceptingMethods.DRIVER_NAVIGATE);
    }

    @Test
    void testComponentConstants() {
        assertEquals("component.findComponents", InterceptingMethods.COMPONENT_FIND_COMPONENTS);
        assertEquals("component.findComponent", InterceptingMethods.COMPONENT_FIND_COMPONENT);
        assertEquals("component.click", InterceptingMethods.COMPONENT_CLICK);
        assertEquals("component.hover", InterceptingMethods.COMPONENT_HOVER);
        assertEquals("component.textContent", InterceptingMethods.COMPONENT_TEXT_CONTENT);
        assertEquals("component.innerText", InterceptingMethods.COMPONENT_INNER_TEXT);
        assertEquals("component.innerHTML", InterceptingMethods.COMPONENT_INNER_HTML);
        assertEquals("component.getAttribute", InterceptingMethods.COMPONENT_GET_ATTRIBUTE);
        assertEquals("component.isVisible", InterceptingMethods.COMPONENT_IS_VISIBLE);
        assertEquals("component.isEnabled", InterceptingMethods.COMPONENT_IS_ENABLED);
        assertEquals("component.isDisabled", InterceptingMethods.COMPONENT_IS_DISABLED);
        assertEquals("component.fill", InterceptingMethods.COMPONENT_FILL);
    }

    @Test
    void testLocatorActionConstants() {
        assertEquals("locator.click", InterceptingMethods.LOCATOR_CLICK);
        assertEquals("locator.dblclick", InterceptingMethods.LOCATOR_DBLCLICK);
        assertEquals("locator.fill", InterceptingMethods.LOCATOR_FILL);
        assertEquals("locator.hover", InterceptingMethods.LOCATOR_HOVER);
        assertEquals("locator.innerHTML", InterceptingMethods.LOCATOR_INNER_HTML);
        assertEquals("locator.innerText", InterceptingMethods.LOCATOR_INNER_TEXT);
        assertEquals("locator.textContent", InterceptingMethods.LOCATOR_TEXT_CONTENT);
        assertEquals("locator.getAttribute", InterceptingMethods.LOCATOR_GET_ATTRIBUTE);
        assertEquals("locator.isDisabled", InterceptingMethods.LOCATOR_IS_DISABLED);
        assertEquals("locator.isEnabled", InterceptingMethods.LOCATOR_IS_ENABLED);
        assertEquals("locator.isVisible", InterceptingMethods.LOCATOR_IS_VISIBLE);
        assertEquals("locator.selectOption", InterceptingMethods.LOCATOR_SELECT_OPTION);
    }

    @Test
    void testLocatorNavigationConstants() {
        assertEquals("locator.dragTo", InterceptingMethods.LOCATOR_DRAG_TO);
        assertEquals("locator.focus", InterceptingMethods.LOCATOR_FOCUS);
        assertEquals("locator.blur", InterceptingMethods.LOCATOR_BLUR);
        assertEquals("locator.boundingBox", InterceptingMethods.LOCATOR_BOUNDING_BOX);
        assertEquals("locator.check", InterceptingMethods.LOCATOR_CHECK);
        assertEquals("locator.inputValue", InterceptingMethods.LOCATOR_INPUT_VALUE);
        assertEquals("locator.press", InterceptingMethods.LOCATOR_PRESS);
        assertEquals("locator.isChecked", InterceptingMethods.LOCATOR_IS_CHECKED);
        assertEquals("locator.isEditable", InterceptingMethods.LOCATOR_IS_EDITABLE);
        assertEquals("locator.selectText", InterceptingMethods.LOCATOR_SELECT_TEXT);
        assertEquals("locator.setChecked", InterceptingMethods.LOCATOR_SET_CHECKED);
        assertEquals("locator.setInputFiles", InterceptingMethods.LOCATOR_SET_INPUT_FILES);
        assertEquals("locator.tap", InterceptingMethods.LOCATOR_TAP);
        assertEquals("locator.type", InterceptingMethods.LOCATOR_TYPE);
        assertEquals("locator.uncheck", InterceptingMethods.LOCATOR_UNCHECK);
        assertEquals("locator.clear", InterceptingMethods.LOCATOR_CLEAR);
        assertEquals("locator.dispatchEvent", InterceptingMethods.LOCATOR_DISPATCH_EVENT);
        assertEquals("locator.evaluate", InterceptingMethods.LOCATOR_EVALUATE);
        assertEquals("locator.evaluateAll", InterceptingMethods.LOCATOR_EVALUATE_ALL);
        assertEquals("locator.filter", InterceptingMethods.LOCATOR_FILTER);
        assertEquals("locator.first", InterceptingMethods.LOCATOR_FIRST);
        assertEquals("locator.last", InterceptingMethods.LOCATOR_LAST);
        assertEquals("locator.or", InterceptingMethods.LOCATOR_OR);
    }

    @Test
    void testLocatorQueryConstants() {
        assertEquals("locator.locator", InterceptingMethods.LOCATOR_LOCATOR);
        assertEquals("locator.getByAltText", InterceptingMethods.LOCATOR_GET_BY_ALT_TEXT);
        assertEquals("locator.getByLabel", InterceptingMethods.LOCATOR_GET_BY_LABEL);
        assertEquals("locator.getByPlaceholder", InterceptingMethods.LOCATOR_GET_BY_PLACEHOLDER);
        assertEquals("locator.getByRole", InterceptingMethods.LOCATOR_GET_BY_ROLE);
        assertEquals("locator.getByTestId", InterceptingMethods.LOCATOR_GET_BY_TEST_ID);
        assertEquals("locator.getByText", InterceptingMethods.LOCATOR_GET_BY_TEXT);
        assertEquals("locator.getByTitle", InterceptingMethods.LOCATOR_GET_BY_TITLE);
        assertEquals("locator.all", InterceptingMethods.LOCATOR_ALL);
        assertEquals("locator.highlight", InterceptingMethods.LOCATOR_HIGHLIGHT);
        assertEquals("locator.screenshot", InterceptingMethods.LOCATOR_SCREENSHOT);
        assertEquals("locator.allInnerTexts", InterceptingMethods.LOCATOR_ALL_INNER_TEXTS);
        assertEquals("locator.allTextContents", InterceptingMethods.LOCATOR_ALL_TEXT_CONTENTS);
        assertEquals("locator.and", InterceptingMethods.LOCATOR_AND);
        assertEquals("locator.ariaSnapshot", InterceptingMethods.LOCATOR_ARIA_SNAPSHOT);
        assertEquals("locator.elementHandle", InterceptingMethods.LOCATOR_ELEMENT_HANDLE);
        assertEquals("locator.elementHandles", InterceptingMethods.LOCATOR_ELEMENT_HANDLES);
        assertEquals("locator.evaluateHandle", InterceptingMethods.LOCATOR_EVALUATE_HANDLE);
        assertEquals("locator.scrollIntoViewIfNeeded", InterceptingMethods.LOCATOR_SCROLL_INTO_VIEW_IF_NEEDED);
        assertEquals("locator.waitFor", InterceptingMethods.LOCATOR_WAIT_FOR);
        assertEquals("locator.isHidden", InterceptingMethods.LOCATOR_IS_HIDDEN);
        assertEquals("locator.contentFrame", InterceptingMethods.LOCATOR_CONTENT_FRAME);
        assertEquals("locator.frameLocator", InterceptingMethods.LOCATOR_FRAME_LOCATOR);
    }

    @Test
    void testFrameLocatorConstants() {
        assertEquals("frameLocator.locator", InterceptingMethods.FRAME_LOCATOR_LOCATOR);
        assertEquals("frameLocator.frameLocator", InterceptingMethods.FRAME_LOCATOR_FRAME_LOCATOR);
        assertEquals("frameLocator.getByAltText", InterceptingMethods.FRAME_LOCATOR_GET_BY_ALT_TEXT);
        assertEquals("frameLocator.getByLabel", InterceptingMethods.FRAME_LOCATOR_GET_BY_LABEL);
        assertEquals("frameLocator.getByPlaceholder", InterceptingMethods.FRAME_LOCATOR_GET_BY_PLACEHOLDER);
        assertEquals("frameLocator.getByRole", InterceptingMethods.FRAME_LOCATOR_GET_BY_ROLE);
        assertEquals("frameLocator.getByTestId", InterceptingMethods.FRAME_LOCATOR_GET_BY_TEST_ID);
        assertEquals("frameLocator.getByText", InterceptingMethods.FRAME_LOCATOR_GET_BY_TEXT);
        assertEquals("frameLocator.getByTitle", InterceptingMethods.FRAME_LOCATOR_GET_BY_TITLE);
        assertEquals("frameLocator.first", InterceptingMethods.FRAME_LOCATOR_FIRST);
        assertEquals("frameLocator.last", InterceptingMethods.FRAME_LOCATOR_LAST);
        assertEquals("frameLocator.nth", InterceptingMethods.FRAME_LOCATOR_NTH);
        assertEquals("frameLocator.owner", InterceptingMethods.FRAME_LOCATOR_OWNER);
    }
}
