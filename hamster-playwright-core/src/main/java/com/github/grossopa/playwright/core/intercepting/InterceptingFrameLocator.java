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

import com.github.grossopa.utils.intercepting.InterceptingHandler;
import com.github.grossopa.utils.intercepting.MethodInfo;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;

import java.util.regex.Pattern;

import static com.github.grossopa.playwright.core.intercepting.InterceptingMethods.*;
import static java.util.Objects.requireNonNull;

/**
 * Intercepting the FrameLocator actions with customized handlers.
 *
 * @author Jack Yin
 * @since 1.12
 */
public class InterceptingFrameLocator implements FrameLocator {

    private final FrameLocator frameLocator;
    private final InterceptingHandler handler;

    /**
     * Constructs an instance with target delegated {@link FrameLocator} instance.
     *
     * @param frameLocator the frame locator to delegate
     * @param handler the handler for before, after and on exception actions.
     */
    public InterceptingFrameLocator(FrameLocator frameLocator, InterceptingHandler handler) {
        requireNonNull(frameLocator);
        requireNonNull(handler);
        this.frameLocator = frameLocator;
        this.handler = handler;
    }

    @Override
    public Locator locator(String selector) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.locator(selector), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_LOCATOR, selector));
    }

    @Override
    public Locator locator(String selector, LocatorOptions options) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.locator(selector, options), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_LOCATOR, selector, options));
    }

    @Override
    public Locator locator(Locator selector, LocatorOptions options) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.locator(selector, options), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_LOCATOR, selector, options));
    }

    @Override
    public FrameLocator frameLocator(String selector) {
        return handler.execute(() -> new InterceptingFrameLocator(frameLocator.frameLocator(selector), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_FRAME_LOCATOR, selector));
    }

    @Override
    public Locator getByAltText(String text) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByAltText(text), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_ALT_TEXT, text));
    }

    @Override
    public Locator getByAltText(String text, GetByAltTextOptions options) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByAltText(text, options), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_ALT_TEXT, text, options));
    }

    @Override
    public Locator getByAltText(Pattern text) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByAltText(text), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_ALT_TEXT, text));
    }

    @Override
    public Locator getByAltText(Pattern text, GetByAltTextOptions options) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByAltText(text, options), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_ALT_TEXT, text, options));
    }

    @Override
    public Locator getByLabel(String text) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByLabel(text), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_LABEL, text));
    }

    @Override
    public Locator getByLabel(String text, GetByLabelOptions options) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByLabel(text, options), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_LABEL, text, options));
    }

    @Override
    public Locator getByLabel(Pattern text) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByLabel(text), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_LABEL, text));
    }

    @Override
    public Locator getByLabel(Pattern text, GetByLabelOptions options) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByLabel(text, options), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_LABEL, text, options));
    }

    @Override
    public Locator getByPlaceholder(String text) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByPlaceholder(text), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_PLACEHOLDER, text));
    }

    @Override
    public Locator getByPlaceholder(String text, GetByPlaceholderOptions options) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByPlaceholder(text, options), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_PLACEHOLDER, text, options));
    }

    @Override
    public Locator getByPlaceholder(Pattern text) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByPlaceholder(text), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_PLACEHOLDER, text));
    }

    @Override
    public Locator getByPlaceholder(Pattern text, GetByPlaceholderOptions options) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByPlaceholder(text, options), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_PLACEHOLDER, text, options));
    }

    @Override
    public Locator getByRole(AriaRole role) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByRole(role), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_ROLE, role));
    }

    @Override
    public Locator getByRole(AriaRole role, GetByRoleOptions options) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByRole(role, options), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_ROLE, role, options));
    }

    @Override
    public Locator getByTestId(String testId) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByTestId(testId), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_TEST_ID, testId));
    }

    @Override
    public Locator getByTestId(Pattern testId) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByTestId(testId), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_TEST_ID, testId));
    }

    @Override
    public Locator getByText(String text) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByText(text), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_TEXT, text));
    }

    @Override
    public Locator getByText(String text, GetByTextOptions options) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByText(text, options), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_TEXT, text, options));
    }

    @Override
    public Locator getByText(Pattern text) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByText(text), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_TEXT, text));
    }

    @Override
    public Locator getByText(Pattern text, GetByTextOptions options) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByText(text, options), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_TEXT, text, options));
    }

    @Override
    public Locator getByTitle(String text) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByTitle(text), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_TITLE, text));
    }

    @Override
    public Locator getByTitle(String text, GetByTitleOptions options) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByTitle(text, options), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_TITLE, text, options));
    }

    @Override
    public Locator getByTitle(Pattern text) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByTitle(text), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_TITLE, text));
    }

    @Override
    public Locator getByTitle(Pattern text, GetByTitleOptions options) {
        return handler.execute(() -> new InterceptingLocator(frameLocator.getByTitle(text, options), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_GET_BY_TITLE, text, options));
    }


    /**
     * @deprecated use {@link #owner()} instead.
     */
    @Deprecated(since="1.12.0")
    @Override
    public FrameLocator first() {
        return handler.execute(() -> new InterceptingFrameLocator(frameLocator.first(), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_FIRST));
    }

    /**
     * @deprecated use {@link #owner()} instead.
     */
    @Deprecated(since="1.12.0")
    @Override
    public FrameLocator last() {
        return handler.execute(() -> new InterceptingFrameLocator(frameLocator.last(), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_LAST));
    }

    /**
     * @deprecated use {@link #owner()} instead.
     */
    @Deprecated(since="1.12.0")
    @Override
    public FrameLocator nth(int index) {
        return handler.execute(() -> new InterceptingFrameLocator(frameLocator.nth(index), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_NTH, index));
    }

    @Override
    public Locator owner() {
        return handler.execute(() -> new InterceptingLocator(frameLocator.owner(), handler),
                MethodInfo.create(frameLocator, FRAME_LOCATOR_OWNER));
    }
}
