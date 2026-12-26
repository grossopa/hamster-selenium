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
package com.github.grossopa.selenium.recorder.capture.collector;

import com.github.grossopa.selenium.recorder.capture.event.SessionHeader;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests {@link EventCollector}.
 *
 * @author Jack Yin
 * @since 1.19
 */
class EventCollectorTest {

    @TempDir
    Path tempDir;

    private final HttpClient client = HttpClient.newHttpClient();
    private EventCollector collector;

    @AfterEach
    void tearDown() {
        if (collector != null) {
            collector.close();
        }
    }

    @Test
    void writesHeaderThenEvents() throws Exception {
        Path output = tempDir.resolve("events.jsonl");
        collector = EventCollector.start(output, "secret-token");
        collector.writeHeader(new SessionHeader("chrome", false, "test-agent", "https://example.com"));

        String batch = "{\"token\":\"secret-token\",\"frameUrl\":\"https://example.com/a\","
                + "\"events\":[{\"type\":\"click\"},{\"type\":\"input\",\"value\":\"Jack\"}]}";
        assertEquals(204, post(batch).statusCode());

        List<String> lines = Files.readAllLines(output);
        assertEquals(3, lines.size());

        JsonObject header = JsonParser.parseString(lines.get(0)).getAsJsonObject();
        assertEquals("session", header.get("type").getAsString());
        assertEquals(5, header.get("schemaVersion").getAsInt());

        JsonObject click = JsonParser.parseString(lines.get(1)).getAsJsonObject();
        assertEquals(1, click.get("seq").getAsInt());
        assertEquals("click", click.get("type").getAsString());
        assertEquals("https://example.com/a", click.get("frameUrl").getAsString());
        assertTrue(click.get("receivedAt").getAsLong() > 0);

        JsonObject input = JsonParser.parseString(lines.get(2)).getAsJsonObject();
        assertEquals(2, input.get("seq").getAsInt());
        assertEquals("Jack", input.get("value").getAsString());
    }

    @Test
    void pauseDropsAutomaticEventsButKeepsManualOnes() throws Exception {
        Path output = tempDir.resolve("events.jsonl");
        collector = EventCollector.start(output, "secret-token");
        collector.writeHeader(new SessionHeader("chrome", false, "test-agent", null));
        List<JsonObject> forwarded = new CopyOnWriteArrayList<>();
        collector.addListener(forwarded::addAll);

        collector.setPaused(true);
        assertTrue(collector.isPaused());
        assertEquals(204, post("{\"token\":\"secret-token\",\"events\":[{\"type\":\"click\"}]}")
                .statusCode());

        JsonObject snapshot = new JsonObject();
        snapshot.addProperty("type", "snapshot");
        snapshot.addProperty("title", "Manual");
        collector.appendManualEvent(snapshot);

        collector.setPaused(false);
        assertEquals(204, post("{\"token\":\"secret-token\",\"events\":[{\"type\":\"input\"}]}")
                .statusCode());

        List<String> lines = Files.readAllLines(output);
        assertEquals(3, lines.size());
        assertEquals("session", typeOf(lines.get(0)));
        assertEquals("snapshot", typeOf(lines.get(1)));
        assertEquals("input", typeOf(lines.get(2)));
        assertEquals(List.of("snapshot", "input"),
                forwarded.stream().map(EventCollectorTest::typeOf).toList());
    }

    @Test
    void rejectsWrongToken() throws Exception {
        collector = EventCollector.start(tempDir.resolve("events.jsonl"), "secret-token");
        HttpResponse<String> response = post("{\"token\":\"other\",\"events\":[{\"type\":\"click\"}]}");
        assertEquals(401, response.statusCode());
    }

    @Test
    void rejectsMalformedBody() throws Exception {
        collector = EventCollector.start(tempDir.resolve("events.jsonl"), "secret-token");
        assertEquals(400, post("not-json").statusCode());
    }

    @Test
    void answersPrivateNetworkPreflight() throws Exception {
        collector = EventCollector.start(tempDir.resolve("events.jsonl"), "secret-token");
        HttpResponse<String> response = client.send(
                HttpRequest.newBuilder(URI.create(collector.getEndpoint()))
                        .method("OPTIONS", HttpRequest.BodyPublishers.noBody())
                        .build(),
                HttpResponse.BodyHandlers.ofString());
        assertEquals(204, response.statusCode());
        assertEquals("*", response.headers().firstValue("Access-Control-Allow-Origin").orElse(null));
        assertEquals("true",
                response.headers().firstValue("Access-Control-Allow-Private-Network").orElse(null));
    }

    @Test
    void rejectsNonPostMethod() throws Exception {
        collector = EventCollector.start(tempDir.resolve("events.jsonl"), "secret-token");
        HttpResponse<String> response = client.send(
                HttpRequest.newBuilder(URI.create(collector.getEndpoint())).GET().build(),
                HttpResponse.BodyHandlers.ofString());
        assertEquals(405, response.statusCode());
    }

    private HttpResponse<String> post(String body) throws Exception {
        return client.send(HttpRequest.newBuilder(URI.create(collector.getEndpoint()))
                .header("Content-Type", "text/plain;charset=UTF-8")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build(), HttpResponse.BodyHandlers.ofString());
    }

    private static String typeOf(String line) {
        return typeOf(JsonParser.parseString(line).getAsJsonObject());
    }

    private static String typeOf(JsonObject event) {
        return event.get("type").getAsString();
    }
}