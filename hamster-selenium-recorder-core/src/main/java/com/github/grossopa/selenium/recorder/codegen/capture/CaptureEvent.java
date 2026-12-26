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
package com.github.grossopa.selenium.recorder.codegen.capture;

import jakarta.annotation.Nullable;

/**
 * One event of the in-page capture agent, e.g. a click, input, change or submit interaction.
 *
 * <p>Since schema version 2 an event carries the recorded {@code value} (masked password inputs are recorded as
 * {@code "[MASKED]"}) and checkbox or radio changes the {@code checked} state, which the replay engine uses to
 * re-execute the interaction. Page object generation only consumes the locators and ignores these members.</p>
 *
 * <p>Since capture log schema version 2 an event may also carry the {@code stateHint}: the overlay state (e.g. an
 * open dialog) the event target belongs to. A {@code state} event marks a change of the topmost overlay state and
 * holds the new state anchor in {@link #getState()}, or {@code null} when all overlays are closed.</p>
 *
 * <p>Since schema version 5 an {@code inventory} event records a page control that was not interacted with. It
 * carries the element and, when inside an overlay, the state hint like an interaction event. An inventory event
 * without an element carries only a state anchor and represents an empty overlay state.</p>
 *
 * @author Jack Yin
 * @since 1.19
 * @see CaptureLog
 */
public class CaptureEvent {

    /**
     * The event type of a page inventory entry.
     */
    public static final String TYPE_INVENTORY = "inventory";

    private final String type;
    private final long timestamp;
    private final String url;
    private final String frameUrl;
    private final CaptureElement element;
    private final CaptureState state;
    private final CaptureState stateHint;
    private final String value;
    private final Boolean checked;
    private final Integer button;

    /**
     * Constructs an instance with the captured event attributes without state anchors.
     *
     * @param type the event type, e.g. {@code click}, {@code input}, {@code change} or {@code submit}, must not be
     * null
     * @param timestamp the epoch milliseconds when the event happened in the browser
     * @param url the url of the document when the event happened, may be null
     * @param frameUrl the frame url assigned by the collector, may be null
     * @param element the target element of the event, null for events without an element such as navigation
     */
    public CaptureEvent(String type, long timestamp, @Nullable String url, @Nullable String frameUrl,
            @Nullable CaptureElement element) {
        this(type, timestamp, url, frameUrl, element, null, null);
    }

    /**
     * Constructs an instance with the captured event attributes and state anchors.
     *
     * @param type the event type, e.g. {@code click}, {@code input}, {@code change}, {@code submit} or {@code state},
     * must not be null
     * @param timestamp the epoch milliseconds when the event happened in the browser
     * @param url the url of the document when the event happened, may be null
     * @param frameUrl the frame url assigned by the collector, may be null
     * @param element the target element of the event, null for events without an element such as navigation
     * @param state the anchor carried by a {@code state} event, null when the event is not a state change or all
     * overlays are closed
     * @param stateHint the overlay state the event target belongs to, null if the event happened outside any state
     * @since 1.19
     */
    public CaptureEvent(String type, long timestamp, @Nullable String url, @Nullable String frameUrl,
            @Nullable CaptureElement element, @Nullable CaptureState state, @Nullable CaptureState stateHint) {
        this(type, timestamp, url, frameUrl, element, state, stateHint, null, null);
    }

    /**
     * Constructs an instance with the captured event attributes, state anchors and recorded input value.
     *
     * @param type the event type, e.g. {@code click}, {@code input}, {@code change}, {@code submit} or {@code state},
     * must not be null
     * @param timestamp the epoch milliseconds when the event happened in the browser
     * @param url the url of the document when the event happened, may be null
     * @param frameUrl the frame url assigned by the collector, may be null
     * @param element the target element of the event, null for events without an element such as navigation
     * @param state the anchor carried by a {@code state} event, null when the event is not a state change or all
     * overlays are closed
     * @param stateHint the overlay state the event target belongs to, null if the event happened outside any state
     * @param value the recorded value of the event, {@code "[MASKED]"} for sensitive inputs, null if absent
     * @param checked the recorded checked state of a checkbox or radio change, null if not applicable
     * @since 1.19
     */
    public CaptureEvent(String type, long timestamp, @Nullable String url, @Nullable String frameUrl,
            @Nullable CaptureElement element, @Nullable CaptureState state, @Nullable CaptureState stateHint,
            @Nullable String value, @Nullable Boolean checked) {
        this(type, timestamp, url, frameUrl, element, state, stateHint, value, checked, null);
    }

    /**
     * Constructs an instance with the captured event attributes, state anchors, recorded input value and mouse
     * button.
     *
     * @param type the event type, e.g. {@code click}, {@code input}, {@code change}, {@code submit} or {@code state},
     * must not be null
     * @param timestamp the epoch milliseconds when the event happened in the browser
     * @param url the url of the document when the event happened, may be null
     * @param frameUrl the frame url assigned by the collector, may be null
     * @param element the target element of the event, null for events without an element such as navigation
     * @param state the anchor carried by a {@code state} event, null when the event is not a state change or all
     * overlays are closed
     * @param stateHint the overlay state the event target belongs to, null if the event happened outside any state
     * @param value the recorded value of the event, {@code "[MASKED]"} for sensitive inputs, null if absent
     * @param checked the recorded checked state of a checkbox or radio change, null if not applicable
     * @param button the mouse button of a click, 0 for the primary button, null if not recorded
     * @since 1.19
     */
    public CaptureEvent(String type, long timestamp, @Nullable String url, @Nullable String frameUrl,
            @Nullable CaptureElement element, @Nullable CaptureState state, @Nullable CaptureState stateHint,
            @Nullable String value, @Nullable Boolean checked, @Nullable Integer button) {
        this.type = type;
        this.timestamp = timestamp;
        this.url = url;
        this.frameUrl = frameUrl;
        this.element = element;
        this.state = state;
        this.stateHint = stateHint;
        this.value = value;
        this.checked = checked;
        this.button = button;
    }

    /**
     * Gets the event type.
     *
     * @return the event type
     */
    public String getType() {
        return type;
    }

    /**
     * Gets the epoch milliseconds of the event.
     *
     * @return the event timestamp
     */
    public long getTimestamp() {
        return timestamp;
    }

    /**
     * Gets the document url of the event.
     *
     * @return the document url, null if absent
     */
    @Nullable
    public String getUrl() {
        return url;
    }

    /**
     * Gets the frame url assigned by the collector.
     *
     * @return the frame url, null if absent
     */
    @Nullable
    public String getFrameUrl() {
        return frameUrl;
    }

    /**
     * Gets the target element of the event.
     *
     * @return the target element, null for events without an element
     */
    @Nullable
    public CaptureElement getElement() {
        return element;
    }

    /**
     * Gets the state anchor carried by a {@code state} event or by an empty {@code inventory} state shell.
     *
     * @return the new top state anchor, null when the event is not a state change or all overlays are closed
     */
    @Nullable
    public CaptureState getState() {
        return state;
    }

    /**
     * Gets the overlay state the event target belongs to.
     *
     * @return the state anchor of the containing overlay, null if the event happened outside any state
     */
    @Nullable
    public CaptureState getStateHint() {
        return stateHint;
    }

    /**
     * Gets the recorded value of the event.
     *
     * @return the recorded value, {@code "[MASKED]"} for sensitive inputs, null if absent
     */
    @Nullable
    public String getValue() {
        return value;
    }

    /**
     * Gets the recorded checked state of a checkbox or radio change.
     *
     * @return the recorded checked state, null if the event is not a checkbox or radio change
     */
    @Nullable
    public Boolean getChecked() {
        return checked;
    }

    /**
     * Gets the mouse button of a click.
     *
     * @return 0 for the primary button, 1 for the middle button, 2 for the secondary button, null if not recorded
     */
    @Nullable
    public Integer getButton() {
        return button;
    }
}
