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
import com.github.grossopa.selenium.recorder.observer.protocol.ObserverCommand;
import com.github.grossopa.selenium.recorder.observer.protocol.ObserverProtocol;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;

import static com.github.grossopa.selenium.recorder.observer.protocol.ObserverProtocol.COMMANDS_PATH;
import static com.github.grossopa.selenium.recorder.observer.protocol.ObserverProtocol.DETACH_PATH;
import static com.github.grossopa.selenium.recorder.observer.protocol.ObserverProtocol.EVENTS_PATH;
import static com.github.grossopa.selenium.recorder.observer.protocol.ObserverProtocol.HEARTBEAT_PATH;
import static com.github.grossopa.selenium.recorder.observer.protocol.ObserverProtocol.REGISTER_PATH;
import static com.github.grossopa.selenium.recorder.observer.protocol.ObserverProtocol.TOKEN_HEADER;
import static java.util.Objects.requireNonNull;
import static org.apache.commons.lang3.StringUtils.isBlank;

/**
 * A loopback-only HTTP hub that accepts registrations and event batches from multiple independent
 * recorder processes and hands out observer commands through long polling. The hub is embedded in
 * the Swing observer process; it never opens the JSONL files itself, so recorders may run in
 * separate JVMs on the same machine.
 *
 * <p>Security: the server binds to {@code 127.0.0.1} and every request must carry the shared token
 * in the {@value ObserverProtocol#TOKEN_HEADER} header. Browser cross-origin requests cannot set
 * that header without a CORS preflight, which is not granted.
 *
 * @author Jack Yin
 * @since 1.19
 */
public final class ObserverHub implements AutoCloseable {

    private static final int MAX_BODY_BYTES = 4 * 1024 * 1024;
    private static final int MAX_PENDING_COMMANDS = 100;
    private static final int MAX_COMMAND_WAIT_MILLIS = 20_000;
    private static final long STALE_TIMEOUT_MILLIS = 8_000;
    private static final String LOOPBACK_HOST = "127.0.0.1";

    private final HttpServer server;
    private final ExecutorService executor;
    private final String token;
    private final Gson gson = new GsonBuilder().serializeNulls().create();
    private final Map<String, ObserverSession> sessions = new ConcurrentHashMap<>();
    private final Map<String, Deque<ObserverCommand>> pendingCommands = new ConcurrentHashMap<>();
    private final Object commandLock = new Object();
    private final AtomicLong commandSequence = new AtomicLong();
    private final List<ObserverHubListener> listeners = new CopyOnWriteArrayList<>();

    private volatile boolean closed;

    private ObserverHub(HttpServer server, ExecutorService executor, String token) {
        this.server = server;
        this.executor = executor;
        this.token = token;
    }

    /**
     * Starts the hub on the loopback interface.
     *
     * @param port  the TCP port, {@code 0} selects an ephemeral port
     * @param token the shared token required by all endpoints
     * @return the running hub
     * @throws IOException when the port cannot be bound
     */
    public static ObserverHub start(int port, String token) throws IOException {
        if (isBlank(token)) {
            throw new IllegalArgumentException("token is required");
        }
        HttpServer server = HttpServer.create(
                new InetSocketAddress(InetAddress.getByName(LOOPBACK_HOST), port), 0);
        ExecutorService executor = Executors.newCachedThreadPool(runnable -> {
            Thread thread = new Thread(runnable, "hamster-observer-hub");
            thread.setDaemon(true);
            return thread;
        });
        server.setExecutor(executor);
        ObserverHub hub = new ObserverHub(server, executor, token);
        server.createContext(REGISTER_PATH, hub::handleRegister);
        server.createContext(EVENTS_PATH, hub::handleEvents);
        server.createContext(COMMANDS_PATH, hub::handleCommands);
        server.createContext(HEARTBEAT_PATH, hub::handleHeartbeat);
        server.createContext(DETACH_PATH, hub::handleDetach);
        server.start();
        return hub;
    }

    /**
     * Returns the actual listening port.
     *
     * @return the port
     */
    public int getPort() {
        return server.getAddress().getPort();
    }

    /**
     * Returns the hub endpoint such as {@code http://127.0.0.1:8765}.
     *
     * @return the endpoint
     */
    public String getEndpoint() {
        return ObserverProtocol.baseUrl(getPort());
    }

    /**
     * Returns the shared token that recorder agents must send.
     *
     * @return the token
     */
    public String getToken() {
        return token;
    }

    /**
     * Registers a listener for session and event changes.
     *
     * @param listener the listener
     */
    public void addListener(ObserverHubListener listener) {
        listeners.add(requireNonNull(listener, "listener is required"));
    }

    /**
     * Removes a listener.
     *
     * @param listener the listener
     */
    public void removeListener(ObserverHubListener listener) {
        listeners.remove(listener);
    }

    /**
     * Returns all known sessions ordered by registration time.
     *
     * @return the session list
     */
    public List<ObserverSession> getSessions() {
        return sessions.values().stream()
                .sorted(Comparator.comparingLong(ObserverSession::getRegisteredAt))
                .toList();
    }

    /**
     * Returns a session by identifier.
     *
     * @param sessionId the identifier
     * @return the session or {@code null}
     */
    public ObserverSession getSession(String sessionId) {
        return sessions.get(sessionId);
    }

    /**
     * Queues a command for the given session. Commands are delivered by the agent's next long
     * poll. Pause and resume also update the viewer status optimistically; the next heartbeat
     * confirms or reverts it.
     *
     * @param sessionId the session identifier
     * @param type      the command type
     */
    public void enqueueCommand(String sessionId, CommandType type) {
        enqueueCommand(sessionId, type, null);
    }

    /**
     * Queues a command with an optional inventory scope for the given session. Commands are delivered by the
     * agent's next long poll.
     *
     * @param sessionId the session identifier
     * @param type      the command type
     * @param scope     the optional element locator for a scoped inventory
     */
    public void enqueueCommand(String sessionId, CommandType type, CaptureLocator scope) {
        requireNonNull(type, "type is required");
        ObserverSession session = sessions.get(sessionId);
        if (session == null) {
            return;
        }
        ObserverCommand command = new ObserverCommand(commandSequence.incrementAndGet(), type, scope);
        synchronized (commandLock) {
            Deque<ObserverCommand> queue = pendingCommands.computeIfAbsent(sessionId,
                    key -> new ArrayDeque<>());
            while (queue.size() >= MAX_PENDING_COMMANDS) {
                queue.pollFirst();
            }
            queue.addLast(command);
            commandLock.notifyAll();
        }
        if (type == CommandType.PAUSE) {
            session.setStatus(SessionStatus.PAUSED);
        } else if (type == CommandType.RESUME) {
            session.setStatus(SessionStatus.LIVE);
        }
        notifyListeners();
    }

    /**
     * Marks sessions without a heartbeat for longer than the default timeout as offline.
     */
    public void expireStaleSessions() {
        expireStaleSessions(STALE_TIMEOUT_MILLIS);
    }

    /**
     * Marks sessions without a heartbeat for longer than the given timeout as offline.
     *
     * @param timeoutMillis the silence timeout
     */
    public void expireStaleSessions(long timeoutMillis) {
        boolean changed = false;
        for (ObserverSession session : sessions.values()) {
            if (session.getStatus() != SessionStatus.OFFLINE && session.isStale(timeoutMillis)) {
                session.setStatus(SessionStatus.OFFLINE);
                changed = true;
            }
        }
        if (changed) {
            notifyListeners();
        }
    }

    @Override
    public void close() {
        if (closed) {
            return;
        }
        closed = true;
        server.stop(0);
        executor.shutdownNow();
        synchronized (commandLock) {
            pendingCommands.clear();
            commandLock.notifyAll();
        }
        listeners.clear();
    }

    private void handleRegister(HttpExchange exchange) throws IOException {
        try {
            if (!authorized(exchange) || !requirePost(exchange)) {
                return;
            }
            JsonObject body = readJson(exchange);
            if (body == null) {
                return;
            }
            String sessionId = requiredString(body, "sessionId");
            ObserverSession session = sessions.computeIfAbsent(sessionId, ObserverSession::new);
            session.updateInfo(string(body, "name"), string(body, "browser"),
                    string(body, "startUrl"), string(body, "outputFile"));
            session.setStatus(bool(body, "paused") ? SessionStatus.PAUSED : SessionStatus.LIVE);
            notifyListeners();
            respond(exchange, 204);
        } catch (JsonSyntaxException | IllegalArgumentException | IllegalStateException e) {
            respond(exchange, 400);
        }
    }

    private void handleEvents(HttpExchange exchange) throws IOException {
        try {
            if (!authorized(exchange) || !requirePost(exchange)) {
                return;
            }
            JsonObject body = readJson(exchange);
            if (body == null) {
                return;
            }
            String sessionId = requiredString(body, "sessionId");
            ObserverSession session = sessions.get(sessionId);
            if (session == null) {
                respond(exchange, 404);
                return;
            }
            JsonElement eventsElement = body.get("events");
            if (eventsElement == null || !eventsElement.isJsonArray()) {
                throw new IllegalArgumentException("events must be an array");
            }
            List<JsonObject> events = new java.util.ArrayList<>();
            for (JsonElement element : eventsElement.getAsJsonArray()) {
                if (!element.isJsonObject()) {
                    throw new IllegalArgumentException("every event must be an object");
                }
                events.add(element.getAsJsonObject());
            }
            session.addEvents(events);
            if (session.getStatus() == SessionStatus.OFFLINE) {
                session.setStatus(SessionStatus.LIVE);
            }
            notifyListeners();
            respond(exchange, 204);
        } catch (JsonSyntaxException | IllegalArgumentException | IllegalStateException e) {
            respond(exchange, 400);
        }
    }

    private void handleCommands(HttpExchange exchange) throws IOException {
        try {
            if (!authorized(exchange)) {
                return;
            }
            if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
                respond(exchange, 405);
                return;
            }
            String sessionId = queryParameter(exchange.getRequestURI(), "sessionId");
            if (isBlank(sessionId)) {
                respond(exchange, 400);
                return;
            }
            ObserverSession session = sessions.get(sessionId);
            if (session == null) {
                respond(exchange, 404);
                return;
            }
            session.touch();
            int waitMillis = parseWaitMillis(queryParameter(exchange.getRequestURI(), "waitMillis"));
            ObserverCommand command = pollCommand(sessionId, waitMillis);
            JsonArray commands = new JsonArray();
            if (command != null) {
                commands.add(command.toJson());
            }
            JsonObject response = new JsonObject();
            response.add("commands", commands);
            sendJson(exchange, 200, response);
        } catch (IllegalArgumentException e) {
            respond(exchange, 400);
        }
    }

    private void handleHeartbeat(HttpExchange exchange) throws IOException {
        try {
            if (!authorized(exchange) || !requirePost(exchange)) {
                return;
            }
            JsonObject body = readJson(exchange);
            if (body == null) {
                return;
            }
            String sessionId = requiredString(body, "sessionId");
            ObserverSession session = sessions.get(sessionId);
            if (session == null) {
                respond(exchange, 404);
                return;
            }
            SessionStatus previous = session.getStatus();
            session.touch();
            session.setStatus(bool(body, "paused") ? SessionStatus.PAUSED : SessionStatus.LIVE);
            if (previous != session.getStatus()) {
                notifyListeners();
            }
            respond(exchange, 204);
        } catch (JsonSyntaxException | IllegalArgumentException | IllegalStateException e) {
            respond(exchange, 400);
        }
    }

    private void handleDetach(HttpExchange exchange) throws IOException {
        try {
            if (!authorized(exchange) || !requirePost(exchange)) {
                return;
            }
            JsonObject body = readJson(exchange);
            if (body == null) {
                return;
            }
            String sessionId = requiredString(body, "sessionId");
            ObserverSession session = sessions.get(sessionId);
            if (session != null) {
                session.setStatus(SessionStatus.OFFLINE);
                session.touch();
            }
            synchronized (commandLock) {
                pendingCommands.remove(sessionId);
            }
            notifyListeners();
            respond(exchange, 204);
        } catch (JsonSyntaxException | IllegalArgumentException | IllegalStateException e) {
            respond(exchange, 400);
        }
    }

    private ObserverCommand pollCommand(String sessionId, int waitMillis) {
        long deadline = System.currentTimeMillis() + waitMillis;
        synchronized (commandLock) {
            while (true) {
                Deque<ObserverCommand> queue = pendingCommands.get(sessionId);
                ObserverCommand command = queue == null ? null : queue.pollFirst();
                if (command != null) {
                    return command;
                }
                long remaining = deadline - System.currentTimeMillis();
                if (remaining <= 0) {
                    return null;
                }
                try {
                    commandLock.wait(remaining);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return null;
                }
            }
        }
    }

    private boolean authorized(HttpExchange exchange) throws IOException {
        String candidate = exchange.getRequestHeaders().getFirst(TOKEN_HEADER);
        boolean authorized = candidate != null && MessageDigest.isEqual(
                token.getBytes(StandardCharsets.UTF_8), candidate.getBytes(StandardCharsets.UTF_8));
        if (!authorized) {
            respond(exchange, 401);
        }
        return authorized;
    }

    private static boolean requirePost(HttpExchange exchange) throws IOException {
        if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
            respond(exchange, 405);
            return false;
        }
        return true;
    }

    private JsonObject readJson(HttpExchange exchange) throws IOException {
        byte[] body = exchange.getRequestBody().readNBytes(MAX_BODY_BYTES + 1);
        if (body.length > MAX_BODY_BYTES) {
            respond(exchange, 413);
            return null;
        }
        JsonElement tree = JsonParser.parseString(new String(body, StandardCharsets.UTF_8));
        if (!tree.isJsonObject()) {
            respond(exchange, 400);
            return null;
        }
        return tree.getAsJsonObject();
    }

    private void sendJson(HttpExchange exchange, int status, JsonObject body) throws IOException {
        byte[] bytes = gson.toJson(body).getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        exchange.sendResponseHeaders(status, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }

    private static void respond(HttpExchange exchange, int status) throws IOException {
        exchange.sendResponseHeaders(status, -1);
        exchange.close();
    }

    private void notifyListeners() {
        for (ObserverHubListener listener : listeners) {
            try {
                listener.onSessionsChanged();
            } catch (RuntimeException ignored) {
                // a broken viewer must not fail the hub
            }
        }
    }

    private static int parseWaitMillis(String value) {
        if (isBlank(value)) {
            return 10_000;
        }
        int parsed;
        try {
            parsed = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 10_000;
        }
        return Math.min(Math.max(parsed, 0), MAX_COMMAND_WAIT_MILLIS);
    }

    private static String queryParameter(URI uri, String name) {
        String query = uri.getRawQuery();
        if (query == null) {
            return null;
        }
        for (String pair : query.split("&")) {
            int separator = pair.indexOf('=');
            String key = separator < 0 ? pair : pair.substring(0, separator);
            if (name.equals(URLDecoder.decode(key, StandardCharsets.UTF_8))) {
                return separator < 0 ? ""
                        : URLDecoder.decode(pair.substring(separator + 1), StandardCharsets.UTF_8);
            }
        }
        return null;
    }

    private static String requiredString(JsonObject json, String property) {
        String value = string(json, property);
        if (isBlank(value)) {
            throw new IllegalArgumentException(property + " is required");
        }
        return value;
    }

    private static String string(JsonObject json, String property) {
        JsonElement value = json.get(property);
        return value != null && value.isJsonPrimitive() ? value.getAsString() : null;
    }

    private static boolean bool(JsonObject json, String property) {
        JsonElement value = json.get(property);
        return value != null && value.isJsonPrimitive() && value.getAsBoolean();
    }
}
