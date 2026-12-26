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
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.BufferedWriter;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

import static java.util.Objects.requireNonNull;

/**
 * A loopback-only HTTP endpoint that accepts event batches from the injected agent and appends
 * them, one JSON object per line, to a JSONL file. The session header is always the first line.
 *
 * <p>Every batch must carry the shared token in its JSON body; batches from other pages or
 * processes are rejected.
 *
 * @author Jack Yin
 * @since 1.19
 */
public final class EventCollector implements AutoCloseable {

    private static final int MAX_BODY_BYTES = 1024 * 1024;
    private static final String EVENTS_PATH = "/events";
    private static final String LOOPBACK_HOST = "127.0.0.1";

    private final HttpServer server;
    private final Path outputFile;
    private final String token;
    private final BufferedWriter writer;
    // Null members are meaningful, e.g. a state close event carries "state": null.
    private final Gson gson = new GsonBuilder().serializeNulls().create();
    private final AtomicLong sequence = new AtomicLong();
    private final Object writeLock = new Object();
    private final List<CaptureEventListener> listeners = new CopyOnWriteArrayList<>();

    private volatile boolean paused;
    private volatile boolean closed;

    private EventCollector(HttpServer server, Path outputFile, String token, BufferedWriter writer) {
        this.server = server;
        this.outputFile = outputFile;
        this.token = token;
        this.writer = writer;
    }

    /**
     * Starts the collector and creates (or truncates) the output file.
     *
     * @param outputFile the JSONL output file
     * @param token      the shared token required in every event batch
     * @return the running collector
     * @throws IOException when the file or the loopback server cannot be created
     */
    public static EventCollector start(Path outputFile, String token) throws IOException {
        Path parent = outputFile.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        BufferedWriter writer = openWriter(outputFile);
        EventCollector collector = null;
        try {
            HttpServer server = HttpServer.create(
                    new InetSocketAddress(InetAddress.getByName(LOOPBACK_HOST), 0), 0);
            collector = new EventCollector(server, outputFile, token, writer);
            server.createContext(EVENTS_PATH, collector::handle);
            server.start();
            return collector;
        } catch (IOException | RuntimeException e) {
            if (collector != null) {
                collector.close();
            } else {
                closeQuietly(writer);
            }
            throw e;
        }
    }

    private static BufferedWriter openWriter(Path outputFile) throws IOException {
        // Ownership of the writer transfers to the collector, which closes it in close().
        return Files.newBufferedWriter(outputFile, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
    }

    private static void closeQuietly(BufferedWriter writer) {
        try {
            writer.close();
        } catch (IOException ignored) {
            // the original failure is more relevant
        }
    }

    /**
     * Returns the ephemeral loopback port the collector listens on.
     *
     * @return the port
     */
    public int getPort() {
        return server.getAddress().getPort();
    }

    /**
     * Returns the agent endpoint URL.
     *
     * @return the endpoint URL
     */
    public String getEndpoint() {
        return "http://" + LOOPBACK_HOST + ":" + getPort() + EVENTS_PATH;
    }

    /**
     * Returns the JSONL output file.
     *
     * @return the output file
     */
    public Path getOutputFile() {
        return outputFile;
    }

    /**
     * Registers a listener that receives accepted event batches after they are written.
     *
     * @param listener the listener
     */
    public void addListener(CaptureEventListener listener) {
        listeners.add(requireNonNull(listener, "listener is required"));
    }

    /**
     * Removes a previously registered listener.
     *
     * @param listener the listener
     */
    public void removeListener(CaptureEventListener listener) {
        listeners.remove(listener);
    }

    /**
     * Returns whether automatic event capture is currently paused. Manual events appended through
     * {@link #appendManualEvent(JsonObject)} are still written while paused.
     *
     * @return {@code true} when automatic events are dropped
     */
    public boolean isPaused() {
        return paused;
    }

    /**
     * Pauses or resumes automatic event capture. Events already buffered by the page agent are
     * dropped when they arrive during a pause; pausing does not clear the page buffer.
     *
     * @param paused {@code true} to drop automatic events
     */
    public void setPaused(boolean paused) {
        this.paused = paused;
    }

    /**
     * Appends an event created by the recorder itself, for example a manual snapshot. Manual events
     * bypass the pause flag and are always written and forwarded to listeners.
     *
     * @param event the event to append
     * @throws IOException when the file cannot be written
     */
    public void appendManualEvent(JsonObject event) throws IOException {
        requireNonNull(event, "event is required");
        List<JsonObject> accepted = new ArrayList<>(1);
        synchronized (writeLock) {
            accepted.add(write(event, null, System.currentTimeMillis()));
            writer.flush();
        }
        notifyListeners(accepted);
    }

    /**
     * Writes the session header as the first line of the log.
     *
     * @param header the session header
     * @throws IOException when the file cannot be written
     */
    public void writeHeader(SessionHeader header) throws IOException {
        synchronized (writeLock) {
            writer.write(gson.toJson(header));
            writer.newLine();
            writer.flush();
        }
    }

    @Override
    public void close() {
        if (closed) {
            return;
        }
        closed = true;
        server.stop(0);
        synchronized (writeLock) {
            try {
                writer.close();
            } catch (IOException ignored) {
                // closing the log must not fail the session shutdown
            }
        }
    }

    private void handle(HttpExchange exchange) throws IOException {
        try {
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            String method = exchange.getRequestMethod();
            if ("OPTIONS".equalsIgnoreCase(method)) {
                // Chrome sends a Private Network Access preflight when a public HTTPS page posts to loopback.
                exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "POST, OPTIONS");
                exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
                exchange.getResponseHeaders().set("Access-Control-Allow-Private-Network", "true");
                respond(exchange, 204);
                return;
            }
            if (!"POST".equalsIgnoreCase(method)) {
                respond(exchange, 405);
                return;
            }
            byte[] body = exchange.getRequestBody().readNBytes(MAX_BODY_BYTES + 1);
            if (body.length > MAX_BODY_BYTES) {
                respond(exchange, 413);
                return;
            }
            JsonObject payload = JsonParser.parseString(new String(body, StandardCharsets.UTF_8)).getAsJsonObject();
            if (!tokenMatches(payload)) {
                respond(exchange, 401);
                return;
            }
            JsonArray events = payload.getAsJsonArray("events");
            String frameUrl = payload.has("frameUrl") && !payload.get("frameUrl").isJsonNull()
                    ? payload.get("frameUrl").getAsString() : null;
            append(events, frameUrl);
            respond(exchange, 204);
        } catch (JsonSyntaxException | IllegalStateException | UnsupportedOperationException e) {
            respond(exchange, 400);
        }
    }

    private boolean tokenMatches(JsonObject payload) {
        JsonElement candidate = payload.get("token");
        if (candidate == null || candidate.isJsonNull()) {
            return false;
        }
        return MessageDigest.isEqual(token.getBytes(StandardCharsets.UTF_8),
                candidate.getAsString().getBytes(StandardCharsets.UTF_8));
    }

    private void append(JsonArray events, String frameUrl) throws IOException {
        List<JsonObject> accepted = new ArrayList<>(events.size());
        if (paused) {
            return;
        }
        long receivedAt = System.currentTimeMillis();
        synchronized (writeLock) {
            for (JsonElement element : events) {
                accepted.add(write(element.getAsJsonObject(), frameUrl, receivedAt));
            }
            writer.flush();
        }
        notifyListeners(accepted);
    }

    private JsonObject write(JsonObject event, String frameUrl, long receivedAt) throws IOException {
        event.addProperty("seq", sequence.incrementAndGet());
        event.addProperty("receivedAt", receivedAt);
        if (frameUrl != null && !event.has("frameUrl")) {
            event.addProperty("frameUrl", frameUrl);
        }
        writer.write(gson.toJson(event));
        writer.newLine();
        return event;
    }

    private void notifyListeners(List<JsonObject> events) {
        if (events.isEmpty()) {
            return;
        }
        List<JsonObject> batch = List.copyOf(events);
        for (CaptureEventListener listener : listeners) {
            try {
                listener.onEvents(batch);
            } catch (RuntimeException ignored) {
                // a broken listener must not fail the capture or the other listeners
            }
        }
    }

    private static void respond(HttpExchange exchange, int status) throws IOException {
        exchange.sendResponseHeaders(status, -1);
        exchange.close();
    }
}
