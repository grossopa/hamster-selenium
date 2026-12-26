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
import com.github.grossopa.selenium.recorder.capture.collector.CaptureEventListener;
import com.github.grossopa.selenium.recorder.observer.hub.ObserverHub;
import com.github.grossopa.selenium.recorder.observer.model.ObserverSession;
import com.github.grossopa.selenium.recorder.observer.model.SessionStatus;
import com.github.grossopa.selenium.recorder.observer.protocol.CommandType;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BooleanSupplier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * End-to-end test of the recorder agent against a real loopback hub, with the capture session
 * mocked so no browser is required.
 *
 * @author Jack Yin
 * @since 1.19
 */
class RecorderAgentTest {

    private static final String TOKEN = "test-token";

    private ObserverHub hub;
    private RecorderAgent agent;
    private CaptureSession session;

    @AfterEach
    void tearDown() {
        if (agent != null) {
            agent.stop();
        }
        if (hub != null) {
            hub.close();
        }
    }

    @Test
    void registersForwardsEventsAndExecutesCommands() throws Exception {
        hub = ObserverHub.start(0, TOKEN);
        session = mock(CaptureSession.class);
        AtomicReference<CaptureEventListener> listener = new AtomicReference<>();
        AtomicBoolean paused = new AtomicBoolean();

        doAnswer(invocation -> {
            listener.set(invocation.getArgument(0));
            return null;
        }).when(session).addEventListener(any(CaptureEventListener.class));
        when(session.isPaused()).thenAnswer(invocation -> paused.get());
        doAnswer(invocation -> {
            paused.set(invocation.getArgument(0));
            return null;
        }).when(session).setPaused(anyBoolean());
        when(session.captureSnapshot()).thenAnswer(invocation -> {
            JsonObject snapshot = JsonParser.parseString("""
                    {"type":"snapshot","url":"https://example.com","title":"Example",
                     "state":{"tag":"div","role":"dialog","id":"manual-dialog"}}
                    """).getAsJsonObject();
            listener.get().onEvents(List.of(snapshot));
            return snapshot;
        });
        when(session.captureInventory()).thenAnswer(invocation -> {
            JsonObject inventory = JsonParser.parseString("""
                    {"type":"inventory","url":"https://example.com",
                     "element":{"tag":"button","id":"save"}}
                    """).getAsJsonObject();
            listener.get().onEvents(List.of(inventory));
            return List.of(inventory);
        });
        when(session.captureInventory(any(CaptureLocator.class))).thenAnswer(invocation -> {
            JsonObject inventory = JsonParser.parseString("""
                    {"type":"inventory","url":"https://example.com",
                     "element":{"tag":"button","id":"dialog-ok"}}
                    """).getAsJsonObject();
            listener.get().onEvents(List.of(inventory));
            return List.of(inventory);
        });

        agent = new RecorderAgent(session, new ObserverClient(hub.getEndpoint(), TOKEN),
                "agent-1", "Agent one", "chrome", "https://example.com", "/tmp/agent-1.jsonl");
        agent.start();

        waitUntil(() -> hub.getSession("agent-1") != null
                && hub.getSession("agent-1").getStatus() == SessionStatus.LIVE, "registration");
        assertNotNull(listener.get(), "the agent must subscribe to capture events");

        JsonObject click = JsonParser.parseString("""
                {"type":"click","url":"https://example.com","element":{"tag":"button","id":"save"}}
                """).getAsJsonObject();
        listener.get().onEvents(List.of(click));
        waitUntil(() -> eventCount("agent-1") == 1, "event forwarding");

        hub.enqueueCommand("agent-1", CommandType.PAUSE);
        waitUntil(paused::get, "pause command");
        waitUntil(() -> hub.getSession("agent-1").getStatus() == SessionStatus.PAUSED,
                "paused status");

        hub.enqueueCommand("agent-1", CommandType.CAPTURE);
        waitUntil(() -> eventCount("agent-1") == 2, "manual snapshot forwarding");
        ObserverSession observed = hub.getSession("agent-1");
        assertEquals("snapshot", observed.getLastEvent().get("type").getAsString());
        assertNotNull(observed.getLatestState(), "the snapshot state must become the current state");

        hub.enqueueCommand("agent-1", CommandType.INVENTORY);
        waitUntil(() -> eventCount("agent-1") == 3, "page inventory forwarding");
        assertEquals("inventory", hub.getSession("agent-1").getLastEvent().get("type").getAsString());

        CaptureLocator scope = CaptureLocator.css("#dialog");
        hub.enqueueCommand("agent-1", CommandType.INVENTORY, scope);
        waitUntil(() -> eventCount("agent-1") == 4, "scoped inventory forwarding");
        assertEquals("inventory", hub.getSession("agent-1").getLastEvent().get("type").getAsString());
        verify(session).captureInventory(scope);

        hub.enqueueCommand("agent-1", CommandType.STOP);
        assertTimeoutPreemptively(Duration.ofSeconds(5), agent::await);
    }

    private long eventCount(String sessionId) {
        ObserverSession observed = hub.getSession(sessionId);
        return observed == null ? -1 : observed.getEventCount();
    }

    private static void waitUntil(BooleanSupplier condition, String description)
            throws InterruptedException {
        long deadline = System.currentTimeMillis() + 5_000;
        while (!condition.getAsBoolean()) {
            if (System.currentTimeMillis() > deadline) {
                fail("timed out waiting for " + description);
            }
            Thread.sleep(50);
        }
    }
}
