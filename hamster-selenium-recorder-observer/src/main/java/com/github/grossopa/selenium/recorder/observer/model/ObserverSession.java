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
package com.github.grossopa.selenium.recorder.observer.model;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import static java.util.Objects.requireNonNull;
import static org.apache.commons.lang3.StringUtils.isBlank;

/**
 * One recorder agent known to the observer hub. It keeps the session metadata, the most recent
 * overlay state and a bounded in-memory event history for the viewer; the full log remains the
 * recorder-side JSONL file.
 *
 * <p>All mutable state is guarded by the instance monitor. Callers never receive the internal
 * deque and can safely iterate over {@link #getEvents()} while new events arrive.
 *
 * @author Jack Yin
 * @since 1.19
 */
public final class ObserverSession {

    private static final int MAX_EVENTS = 2000;
    private static final String TYPE_STATE = "state";
    private static final String TYPE_SNAPSHOT = "snapshot";

    private final String id;
    private final long registeredAt = System.currentTimeMillis();
    private final Deque<JsonObject> events = new ArrayDeque<>();

    private String name;
    private String browser;
    private String startUrl;
    private String outputFile;
    private SessionStatus status = SessionStatus.OFFLINE;
    private long lastSeenAt = System.currentTimeMillis();
    private long eventCount;
    private JsonObject latestState;
    private JsonObject lastEvent;

    /**
     * Creates a session with the mandatory identifier.
     *
     * @param id the agent-generated session identifier
     */
    public ObserverSession(String id) {
        this.id = requireNonNull(id, "id is required");
        this.name = id;
    }

    /**
     * Updates the registration metadata.
     *
     * @param name       the display name
     * @param browser    the browser name
     * @param startUrl   the initial URL, may be {@code null}
     * @param outputFile the recorder-side JSONL file, may be {@code null}
     */
    public synchronized void updateInfo(String name, String browser, String startUrl, String outputFile) {
        this.name = isBlank(name) ? id : name;
        this.browser = browser;
        this.startUrl = startUrl;
        this.outputFile = outputFile;
        touch();
    }

    /**
     * Marks the agent as seen now.
     */
    public synchronized void touch() {
        lastSeenAt = System.currentTimeMillis();
    }

    /**
     * Appends an event batch and updates the latest overlay state.
     *
     * @param batch the events in capture order
     */
    public synchronized void addEvents(List<JsonObject> batch) {
        requireNonNull(batch, "batch is required");
        for (JsonObject event : batch) {
            events.addLast(event);
            eventCount++;
            lastEvent = event;
            String type = stringProperty(event, "type");
            if (TYPE_STATE.equals(type) || TYPE_SNAPSHOT.equals(type)) {
                JsonElement state = event.get("state");
                latestState = state != null && !state.isJsonNull() ? state.getAsJsonObject() : null;
            }
        }
        while (events.size() > MAX_EVENTS) {
            events.removeFirst();
        }
        touch();
    }

    /**
     * Returns the session identifier.
     *
     * @return the identifier
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the display name.
     *
     * @return the display name
     */
    public synchronized String getName() {
        return name;
    }

    /**
     * Returns the browser name.
     *
     * @return the browser
     */
    public synchronized String getBrowser() {
        return browser;
    }

    /**
     * Returns the initial URL.
     *
     * @return the start URL
     */
    public synchronized String getStartUrl() {
        return startUrl;
    }

    /**
     * Returns the recorder-side JSONL file.
     *
     * @return the output file
     */
    public synchronized String getOutputFile() {
        return outputFile;
    }

    /**
     * Returns the current status.
     *
     * @return the status
     */
    public synchronized SessionStatus getStatus() {
        return status;
    }

    /**
     * Updates the current status.
     *
     * @param status the status
     */
    public synchronized void setStatus(SessionStatus status) {
        this.status = requireNonNull(status, "status is required");
    }

    /**
     * Returns the registration time.
     *
     * @return the epoch millis of registration
     */
    public long getRegisteredAt() {
        return registeredAt;
    }

    /**
     * Returns the time of the last event, heartbeat or command poll.
     *
     * @return the epoch millis of the last contact
     */
    public synchronized long getLastSeenAt() {
        return lastSeenAt;
    }

    /**
     * Returns the number of accepted events.
     *
     * @return the event count
     */
    public synchronized long getEventCount() {
        return eventCount;
    }

    /**
     * Returns the latest semantic overlay state, or {@code null} when no overlay is open.
     *
     * @return the latest state
     */
    public synchronized JsonObject getLatestState() {
        return latestState;
    }

    /**
     * Returns the latest event.
     *
     * @return the latest event or {@code null} before the first event
     */
    public synchronized JsonObject getLastEvent() {
        return lastEvent;
    }

    /**
     * Returns a snapshot of the retained events, oldest first.
     *
     * @return the event snapshot
     */
    public synchronized List<JsonObject> getEvents() {
        return new ArrayList<>(events);
    }

    /**
     * Returns whether the agent has been silent longer than the given timeout.
     *
     * @param timeoutMillis the silence timeout
     * @return {@code true} when stale
     */
    public synchronized boolean isStale(long timeoutMillis) {
        return System.currentTimeMillis() - lastSeenAt > timeoutMillis;
    }

    private static String stringProperty(JsonObject event, String property) {
        JsonElement value = event.get(property);
        return value != null && value.isJsonPrimitive() ? value.getAsString() : null;
    }
}
