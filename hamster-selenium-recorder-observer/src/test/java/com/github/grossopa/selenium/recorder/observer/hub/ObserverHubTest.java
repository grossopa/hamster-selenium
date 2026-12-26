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
package com.github.grossopa.selenium.recorder.observer.hub;

import com.github.grossopa.selenium.recorder.capture.CaptureLocator;
import com.github.grossopa.selenium.recorder.observer.model.ObserverSession;
import com.github.grossopa.selenium.recorder.observer.model.SessionStatus;
import com.github.grossopa.selenium.recorder.observer.protocol.CommandType;
import com.github.grossopa.selenium.recorder.observer.protocol.ObserverProtocol;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the observer hub HTTP protocol and command queue.
 *
 * @author Jack Yin
 * @since 1.19
 */
class ObserverHubTest {

    private final HttpClient client = HttpClient.newHttpClient();
    private ObserverHub hub;

    @AfterEach
    void tearDown() {
        if (hub != null) {
            hub.close();
        }
    }

    @Test
    void registersForwardsEventsAndDeliversCommands() throws Exception {
        startHub();
        AtomicInteger notifications = new AtomicInteger();
        hub.addListener(notifications::incrementAndGet);

        assertEquals(204, register("s1", "Login flow").statusCode());
        ObserverSession session = hub.getSession("s1");
        assertNotNull(session);
        assertEquals("Login flow", session.getName());
        assertEquals("chrome", session.getBrowser());
        assertEquals(SessionStatus.LIVE, session.getStatus());
        assertTrue(notifications.get() > 0);

        JsonObject events = JsonParser.parseString("""
                {"sessionId":"s1","events":[
                  {"type":"navigate","url":"https://example.com/login","value":"https://example.com/login"},
                  {"type":"state","state":{"tag":"div","role":"dialog","id":"login-dialog",
                    "locators":[{"kind":"css","value":"#login-dialog"}]}},
                  {"type":"snapshot","url":"https://example.com/login","state":null}
                ]}
                """).getAsJsonObject();
        assertEquals(204, post(ObserverProtocol.EVENTS_PATH, events).statusCode());
        assertEquals(3, session.getEventCount());
        assertEquals(3, session.getEvents().size());
        assertNull(session.getLatestState(), "the snapshot closes the previously open dialog");

        hub.enqueueCommand("s1", CommandType.PAUSE);
        assertEquals(SessionStatus.PAUSED, session.getStatus());
        JsonObject command = nextCommand("s1");
        assertEquals("PAUSE", command.get("type").getAsString());

        hub.enqueueCommand("s1", CommandType.CAPTURE);
        assertEquals("CAPTURE", nextCommand("s1").get("type").getAsString());

        hub.enqueueCommand("s1", CommandType.INVENTORY, CaptureLocator.css("#checkout"));
        JsonObject scoped = nextCommand("s1");
        assertEquals("INVENTORY", scoped.get("type").getAsString());
        assertEquals("css", scoped.getAsJsonObject("scope").get("type").getAsString());
        assertEquals("#checkout", scoped.getAsJsonObject("scope").get("value").getAsString());
    }

    @Test
    void heartbeatConfirmsPauseAndDetachMarksOffline() throws Exception {
        startHub();
        assertEquals(204, register("s2", "Checkout").statusCode());

        hub.enqueueCommand("s2", CommandType.PAUSE);
        assertEquals(SessionStatus.PAUSED, hub.getSession("s2").getStatus());

        JsonObject heartbeat = new JsonObject();
        heartbeat.addProperty("sessionId", "s2");
        heartbeat.addProperty("paused", false);
        heartbeat.addProperty("eventCount", 5);
        assertEquals(204, post(ObserverProtocol.HEARTBEAT_PATH, heartbeat).statusCode());
        assertEquals(SessionStatus.LIVE, hub.getSession("s2").getStatus());

        JsonObject detach = new JsonObject();
        detach.addProperty("sessionId", "s2");
        assertEquals(204, post(ObserverProtocol.DETACH_PATH, detach).statusCode());
        assertEquals(SessionStatus.OFFLINE, hub.getSession("s2").getStatus());
    }

    @Test
    void rejectsMissingOrWrongToken() throws Exception {
        startHub();
        JsonObject body = registration("s3", "No auth");
        assertEquals(401, client.send(HttpRequest.newBuilder(
                        URI.create(hub.getEndpoint() + ObserverProtocol.REGISTER_PATH))
                .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                .build(), HttpResponse.BodyHandlers.ofString()).statusCode());

        HttpRequest wrong = HttpRequest.newBuilder(
                        URI.create(hub.getEndpoint() + ObserverProtocol.REGISTER_PATH))
                .header(ObserverProtocol.TOKEN_HEADER, "wrong")
                .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                .build();
        assertEquals(401, client.send(wrong, HttpResponse.BodyHandlers.ofString()).statusCode());
    }

    @Test
    void returnsNotFoundForUnknownSessions() throws Exception {
        startHub();
        JsonObject events = new JsonObject();
        events.addProperty("sessionId", "missing");
        events.add("events", new JsonArray());
        assertEquals(404, post(ObserverProtocol.EVENTS_PATH, events).statusCode());

        HttpRequest commands = request(ObserverProtocol.COMMANDS_PATH
                + "?sessionId=" + URLEncoder.encode("missing", StandardCharsets.UTF_8)
                + "&waitMillis=0").GET().build();
        assertEquals(404, client.send(commands, HttpResponse.BodyHandlers.ofString()).statusCode());
    }

    @Test
    void expiresSilentSessions() throws Exception {
        startHub();
        assertEquals(204, register("s4", "Silent").statusCode());
        assertEquals(SessionStatus.LIVE, hub.getSession("s4").getStatus());
        hub.expireStaleSessions(-1);
        assertEquals(SessionStatus.OFFLINE, hub.getSession("s4").getStatus());
    }

    private void startHub() throws Exception {
        hub = ObserverHub.start(0, "secret-token");
    }

    private HttpResponse<String> register(String sessionId, String name) throws Exception {
        return post(ObserverProtocol.REGISTER_PATH, registration(sessionId, name));
    }

    private static JsonObject registration(String sessionId, String name) {
        JsonObject body = new JsonObject();
        body.addProperty("sessionId", sessionId);
        body.addProperty("name", name);
        body.addProperty("browser", "chrome");
        body.addProperty("startUrl", "https://example.com");
        body.addProperty("outputFile", "/tmp/recording.jsonl");
        body.addProperty("paused", false);
        return body;
    }

    private HttpResponse<String> post(String path, JsonObject body) throws Exception {
        HttpRequest request = request(path)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                .build();
        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private JsonObject nextCommand(String sessionId) throws Exception {
        HttpRequest request = request(ObserverProtocol.COMMANDS_PATH
                + "?sessionId=" + URLEncoder.encode(sessionId, StandardCharsets.UTF_8)
                + "&waitMillis=100").GET().build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        assertEquals(200, response.statusCode());
        JsonArray commands = JsonParser.parseString(response.body()).getAsJsonObject()
                .getAsJsonArray("commands");
        assertEquals(1, commands.size());
        return commands.get(0).getAsJsonObject();
    }

    private HttpRequest.Builder request(String path) {
        return HttpRequest.newBuilder(URI.create(hub.getEndpoint() + path))
                .header(ObserverProtocol.TOKEN_HEADER, "secret-token");
    }
}
