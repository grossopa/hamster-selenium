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

import com.github.grossopa.selenium.recorder.observer.protocol.ObserverCommand;
import com.github.grossopa.selenium.recorder.observer.protocol.ObserverProtocol;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;

import static java.util.Objects.requireNonNull;
import static org.apache.commons.lang3.StringUtils.removeEnd;

/**
 * The recorder-side HTTP client of the observer protocol.
 *
 * @author Jack Yin
 * @since 1.19
 */
final class ObserverClient {

    private static final Duration CONNECT_TIMEOUT = Duration.ofSeconds(3);
    private static final Duration REQUEST_TIMEOUT = Duration.ofSeconds(10);

    private final HttpClient http = HttpClient.newBuilder()
            .connectTimeout(CONNECT_TIMEOUT)
            .build();
    private final String baseUrl;
    private final String token;
    private final Gson gson = new GsonBuilder().serializeNulls().create();

    ObserverClient(String baseUrl, String token) {
        this.baseUrl = removeEnd(requireNonNull(baseUrl, "baseUrl is required").strip(), "/");
        this.token = requireNonNull(token, "token is required");
    }

    void register(String sessionId, String name, String browser, String startUrl, String outputFile,
            boolean paused) throws IOException, InterruptedException {
        JsonObject body = new JsonObject();
        body.addProperty("sessionId", sessionId);
        body.addProperty("name", name);
        body.addProperty("browser", browser);
        body.addProperty("startUrl", startUrl);
        body.addProperty("outputFile", outputFile);
        body.addProperty("paused", paused);
        post(ObserverProtocol.REGISTER_PATH, body, "register");
    }

    void postEvents(String sessionId, List<JsonObject> events) throws IOException, InterruptedException {
        if (events.isEmpty()) {
            return;
        }
        JsonArray array = new JsonArray();
        for (JsonObject event : events) {
            array.add(event);
        }
        JsonObject body = new JsonObject();
        body.addProperty("sessionId", sessionId);
        body.add("events", array);
        post(ObserverProtocol.EVENTS_PATH, body, "event batch");
    }

    ObserverCommand pollCommand(String sessionId, int waitMillis)
            throws IOException, InterruptedException {
        String url = baseUrl + ObserverProtocol.COMMANDS_PATH + "?sessionId="
                + URLEncoder.encode(sessionId, StandardCharsets.UTF_8)
                + "&waitMillis=" + waitMillis;
        HttpRequest request = request(url)
                .timeout(Duration.ofMillis(waitMillis + 10_000L))
                .GET()
                .build();
        HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
        requireSuccess(response, "command poll");
        try {
            JsonElement tree = JsonParser.parseString(response.body());
            if (!tree.isJsonObject()) {
                throw new IOException("observer command response is not a JSON object");
            }
            JsonArray commands = tree.getAsJsonObject().getAsJsonArray("commands");
            if (commands == null || commands.isEmpty()) {
                return null;
            }
            JsonObject command = commands.get(0).getAsJsonObject();
            return ObserverCommand.fromJson(command);
        } catch (RuntimeException e) {
            throw new IOException("observer sent an invalid command response", e);
        }
    }

    void heartbeat(String sessionId, boolean paused, long eventCount)
            throws IOException, InterruptedException {
        JsonObject body = new JsonObject();
        body.addProperty("sessionId", sessionId);
        body.addProperty("paused", paused);
        body.addProperty("eventCount", eventCount);
        post(ObserverProtocol.HEARTBEAT_PATH, body, "heartbeat");
    }

    void detach(String sessionId) throws IOException, InterruptedException {
        JsonObject body = new JsonObject();
        body.addProperty("sessionId", sessionId);
        post(ObserverProtocol.DETACH_PATH, body, "detach");
    }

    private void post(String path, JsonObject body, String description)
            throws IOException, InterruptedException {
        HttpRequest request = request(baseUrl + path)
                .timeout(REQUEST_TIMEOUT)
                .header("Content-Type", "application/json; charset=utf-8")
                .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(body), StandardCharsets.UTF_8))
                .build();
        HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
        requireSuccess(response, description);
    }

    private HttpRequest.Builder request(String url) {
        return HttpRequest.newBuilder(URI.create(url))
                .header(ObserverProtocol.TOKEN_HEADER, token);
    }

    private static void requireSuccess(HttpResponse<String> response, String description)
            throws IOException {
        if (response.statusCode() / 100 != 2) {
            throw new IOException(description + " failed with HTTP " + response.statusCode());
        }
    }
}
