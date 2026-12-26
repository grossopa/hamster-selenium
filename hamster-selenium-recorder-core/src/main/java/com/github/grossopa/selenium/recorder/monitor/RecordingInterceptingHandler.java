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
package com.github.grossopa.selenium.recorder.monitor;

import com.github.grossopa.utils.intercepting.InterceptingHandler;
import com.github.grossopa.utils.intercepting.MethodInfo;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Supplier;

import static com.github.grossopa.selenium.core.intercepting.InterceptingMethods.DRIVER_GET;
import static com.github.grossopa.selenium.core.intercepting.InterceptingMethods.ELEMENT_CLICK;
import static com.github.grossopa.selenium.core.intercepting.InterceptingMethods.ELEMENT_SEND_KEYS;
import static com.github.grossopa.selenium.core.intercepting.InterceptingMethods.ELEMENT_SUBMIT;
import static com.github.grossopa.selenium.core.intercepting.InterceptingMethods.NAVIGATION_BACK;
import static com.github.grossopa.selenium.core.intercepting.InterceptingMethods.NAVIGATION_FORWARD;
import static com.github.grossopa.selenium.core.intercepting.InterceptingMethods.NAVIGATION_TO;
import static java.util.Objects.requireNonNull;

/**
 * An {@link InterceptingHandler} implementation for the runtime real-time monitoring. It watches the intercepted
 * driver and element actions, emits interaction and navigation events to the registered listeners and detects url
 * changes so that the page could be re-classified.
 *
 * @author Jack Yin
 * @since 1.15
 * @see RecorderEventListener
 * @see RecorderEvent
 */
public class RecordingInterceptingHandler implements InterceptingHandler {

    private static final Set<String> INTERACTION_METHODS = Set.of(ELEMENT_CLICK, ELEMENT_SEND_KEYS, ELEMENT_SUBMIT);

    private static final Set<String> NAVIGATION_METHODS = Set.of(DRIVER_GET, NAVIGATION_TO, NAVIGATION_BACK,
            NAVIGATION_FORWARD);

    private final List<RecorderEventListener> listeners = new CopyOnWriteArrayList<>();
    private final Supplier<String> currentUrlSupplier;
    private String lastUrl;

    /**
     * Constructs an instance with the supplier providing the current url for change detection.
     *
     * @param currentUrlSupplier the supplier of the current url, must not be null
     */
    public RecordingInterceptingHandler(Supplier<String> currentUrlSupplier) {
        this.currentUrlSupplier = requireNonNull(currentUrlSupplier);
    }

    /**
     * Registers a listener to receive the recorder events.
     *
     * @param listener the listener to add
     */
    public void addListener(RecorderEventListener listener) {
        listeners.add(requireNonNull(listener));
    }

    /**
     * Removes a registered listener.
     *
     * @param listener the listener to remove
     */
    public void removeListener(RecorderEventListener listener) {
        listeners.remove(listener);
    }

    @Override
    public void onBefore(MethodInfo<?> methodInfo) {
        // nothing to do before the action
    }

    @Override
    public void onAfter(MethodInfo<?> methodInfo, Object resultValue) {
        String methodName = methodInfo.getName();
        if (INTERACTION_METHODS.contains(methodName)) {
            fireEvent(new RecorderEvent(RecorderEventType.INTERACTION, methodName, lastUrl, null));
            checkUrlChange(methodName);
        } else if (NAVIGATION_METHODS.contains(methodName)) {
            fireEvent(new RecorderEvent(RecorderEventType.NAVIGATION, methodName, lastUrl, null));
            checkUrlChange(methodName);
        }
    }

    @Override
    public void onException(MethodInfo<?> methodInfo, Exception exception) {
        fireEvent(new RecorderEvent(RecorderEventType.EXCEPTION, methodInfo.getName(), lastUrl, exception));
    }

    /**
     * Initializes the remembered url so that only real url changes trigger page changed events afterwards.
     *
     * @param url the initial url
     */
    public void initializeUrl(String url) {
        this.lastUrl = url;
    }

    /**
     * Gets the last known url.
     *
     * @return the last known url
     */
    public String getLastUrl() {
        return lastUrl;
    }

    private void checkUrlChange(String methodName) {
        String newUrl = null;
        try {
            newUrl = currentUrlSupplier.get();
        } catch (RuntimeException exception) {
            // the driver may be in a transient state, ignore and keep the last url
        }
        if (newUrl != null && !newUrl.equals(lastUrl)) {
            lastUrl = newUrl;
            fireEvent(new RecorderEvent(RecorderEventType.PAGE_CHANGED, methodName, newUrl, null));
        }
    }

    private void fireEvent(RecorderEvent event) {
        for (RecorderEventListener listener : listeners) {
            listener.onEvent(event);
        }
    }
}
