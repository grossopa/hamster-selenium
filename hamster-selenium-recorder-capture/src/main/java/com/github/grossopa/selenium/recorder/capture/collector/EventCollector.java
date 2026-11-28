/*
 * Copyright © 2021 the original author or authors.
 *
 * Licensed under the The MIT License (MIT) (the "License");
 *  You may obtain a copy of the License at
 *
 *         https://mit-license.org/
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software
 * and associated documentation files (the "Software"), to deal in the Software without
 * restriction, including without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the
 * Software is furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or
 * substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING
 * BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
 * FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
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
import java.util.concurrent.atomic.AtomicLong;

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
        BufferedWriter writer = Files.newBufferedWriter(outputFile, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
        HttpServer server = HttpServer.create(
                new InetSocketAddress(InetAddress.getByName(LOOPBACK_HOST), 0), 0);
        EventCollector collector = new EventCollector(server, outputFile, token, writer);
        server.createContext(EVENTS_PATH, collector::handle);
        server.start();
        return collector;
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
        long receivedAt = System.currentTimeMillis();
        synchronized (writeLock) {
            for (JsonElement element : events) {
                JsonObject event = element.getAsJsonObject();
                event.addProperty("seq", sequence.incrementAndGet());
                event.addProperty("receivedAt", receivedAt);
                if (frameUrl != null && !event.has("frameUrl")) {
                    event.addProperty("frameUrl", frameUrl);
                }
                writer.write(gson.toJson(event));
                writer.newLine();
            }
            writer.flush();
        }
    }

    private static void respond(HttpExchange exchange, int status) throws IOException {
        exchange.sendResponseHeaders(status, -1);
        exchange.close();
    }
}
