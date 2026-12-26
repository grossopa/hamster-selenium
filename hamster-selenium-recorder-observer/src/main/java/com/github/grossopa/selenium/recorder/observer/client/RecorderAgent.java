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
package com.github.grossopa.selenium.recorder.observer.client;

import com.github.grossopa.selenium.recorder.capture.CaptureLocator;
import com.github.grossopa.selenium.recorder.capture.CaptureSession;
import com.github.grossopa.selenium.recorder.observer.protocol.CommandType;
import com.github.grossopa.selenium.recorder.observer.protocol.ObserverCommand;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Connects one {@link CaptureSession} to the observer hub. It forwards accepted event batches,
 * sends heartbeats, applies pause/resume commands, performs manual snapshots and stops on request.
 * Events are queued so a temporarily unavailable observer does not block the browser; the local
 * JSONL log remains the durable record.
 *
 * @author Jack Yin
 * @since 1.19
 */
final class RecorderAgent {

    private static final int MAX_QUEUED_EVENTS = 10_000;
    private static final int EVENT_BATCH_SIZE = 100;
    private static final int HEARTBEAT_MILLIS = 2_000;
    private static final int COMMAND_WAIT_MILLIS = 10_000;
    private static final int RETRY_MILLIS = 1_000;

    private final CaptureSession session;
    private final ObserverClient client;
    private final String sessionId;
    private final String name;
    private final String browser;
    private final String startUrl;
    private final String outputFile;
    private final BlockingQueue<JsonObject> eventQueue = new ArrayBlockingQueue<>(MAX_QUEUED_EVENTS);
    private final AtomicBoolean running = new AtomicBoolean();
    private final AtomicBoolean registered = new AtomicBoolean();
    private final AtomicBoolean observerWarning = new AtomicBoolean();
    private final AtomicLong forwardedEvents = new AtomicLong();
    private final List<Thread> threads = new ArrayList<>();

    RecorderAgent(CaptureSession session, ObserverClient client, String sessionId, String name,
            String browser, String startUrl, String outputFile) {
        this.session = session;
        this.client = client;
        this.sessionId = sessionId;
        this.name = name;
        this.browser = browser;
        this.startUrl = startUrl;
        this.outputFile = outputFile;
    }

    void start() {
        if (!running.compareAndSet(false, true)) {
            return;
        }
        session.addEventListener(this::enqueue);
        ensureRegistered();
        startThread("hamster-recorder-events", this::sendLoop);
        startThread("hamster-recorder-heartbeat", this::heartbeatLoop);
        startThread("hamster-recorder-commands", this::commandLoop);
    }

    void await() throws InterruptedException {
        while (running.get()) {
            Thread.sleep(500);
        }
        for (Thread thread : threads) {
            thread.join(2_000);
        }
    }

    void stop() {
        if (!running.compareAndSet(true, false)) {
            return;
        }
        for (Thread thread : threads) {
            if (thread != Thread.currentThread()) {
                thread.interrupt();
            }
        }
    }

    private void startThread(String name, Runnable runnable) {
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(true);
        threads.add(thread);
        thread.start();
    }

    private void enqueue(List<JsonObject> events) {
        for (JsonObject event : events) {
            if (!eventQueue.offer(event)) {
                eventQueue.poll();
                if (!eventQueue.offer(event)) {
                    System.err.println("[agent] event queue is full; dropped event: " + event.get("type"));
                }
            }
        }
    }

    private void sendLoop() {
        while (running.get()) {
            try {
                JsonObject first = eventQueue.poll(250, TimeUnit.MILLISECONDS);
                if (first == null) {
                    continue;
                }
                List<JsonObject> batch = new ArrayList<>(EVENT_BATCH_SIZE);
                batch.add(first);
                eventQueue.drainTo(batch, EVENT_BATCH_SIZE - 1);
                sendBatch(batch);
            } catch (InterruptedException e) {
                if (!running.get()) {
                    return;
                }
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    private void sendBatch(List<JsonObject> batch) {
        List<JsonObject> pending = batch;
        while (running.get() && !pending.isEmpty()) {
            if (!ensureRegistered()) {
                sleepRetry();
                continue;
            }
            try {
                client.postEvents(sessionId, pending);
                forwardedEvents.addAndGet(pending.size());
                pending = List.of();
            } catch (IOException e) {
                markDisconnected("event forwarding", e);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    private void heartbeatLoop() {
        while (running.get()) {
            try {
                Thread.sleep(HEARTBEAT_MILLIS);
            } catch (InterruptedException e) {
                if (!running.get()) {
                    return;
                }
                Thread.currentThread().interrupt();
                return;
            }
            if (!ensureRegistered()) {
                continue;
            }
            try {
                client.heartbeat(sessionId, session.isPaused(), forwardedEvents.get());
            } catch (IOException e) {
                markDisconnected("heartbeat", e);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    private void commandLoop() {
        while (running.get()) {
            if (!ensureRegistered()) {
                sleepRetry();
                continue;
            }
            try {
                ObserverCommand command = client.pollCommand(sessionId, COMMAND_WAIT_MILLIS);
                if (command != null) {
                    execute(command);
                }
            } catch (IOException e) {
                markDisconnected("command poll", e);
                sleepRetry();
            } catch (InterruptedException e) {
                if (!running.get()) {
                    return;
                }
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    private void execute(ObserverCommand command) {
        CommandType type = command.getType();
        System.out.println("[agent] command " + command.getId() + ": " + type);
        switch (type) {
            case PAUSE -> session.setPaused(true);
            case RESUME -> session.setPaused(false);
            case CAPTURE -> captureNow();
            case INVENTORY -> captureInventoryNow(command.getScope());
            case STOP -> stop();
        }
    }

    private void captureNow() {
        try {
            JsonObject snapshot = session.captureSnapshot();
            System.out.println("[agent] snapshot captured for " + snapshot.get("url"));
        } catch (IOException | RuntimeException e) {
            System.err.println("[agent] manual snapshot failed: " + e.getMessage());
        }
    }

    private void captureInventoryNow(CaptureLocator scope) {
        try {
            List<JsonObject> events = scope == null
                    ? session.captureInventory() : session.captureInventory(scope);
            String target = scope == null ? "page inventory" : "scoped inventory (" + scope + ")";
            System.out.println("[agent] " + target + " captured: " + events.size() + " event(s)");
        } catch (IOException | RuntimeException e) {
            String target = scope == null ? "page inventory" : "scoped inventory (" + scope + ")";
            System.err.println("[agent] " + target + " failed: " + e.getMessage());
        }
    }

    private synchronized boolean ensureRegistered() {
        if (registered.get()) {
            return true;
        }
        try {
            client.register(sessionId, name, browser, startUrl, outputFile, session.isPaused());
            registered.set(true);
            if (observerWarning.compareAndSet(true, false)) {
                System.out.println("[agent] observer connection restored");
            }
            return true;
        } catch (IOException e) {
            warnObserver("registration", e);
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    private void markDisconnected(String action, IOException exception) {
        registered.set(false);
        warnObserver(action, exception);
    }

    private void warnObserver(String action, IOException exception) {
        if (observerWarning.compareAndSet(false, true)) {
            System.err.println("[agent] observer unavailable during " + action + ": "
                    + exception.getMessage() + "; capturing locally and retrying");
        }
    }

    private void sleepRetry() {
        try {
            Thread.sleep(RETRY_MILLIS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
