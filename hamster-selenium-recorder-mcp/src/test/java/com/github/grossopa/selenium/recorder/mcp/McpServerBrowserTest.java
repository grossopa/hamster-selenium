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
package com.github.grossopa.selenium.recorder.mcp;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.api.io.TempDir;

import java.io.OutputStream;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * End-to-end test of the MCP server: it starts a real headless Chrome through the tools, captures whole-page and
 * element-scoped inventories, stops the session and generates page objects. It only runs when
 * {@code HAMSTER_RECORDER_BROWSER_TESTS} is set to {@code true}.
 *
 * @author Jack Yin
 * @since 1.19
 */
@EnabledIfEnvironmentVariable(named = "HAMSTER_RECORDER_BROWSER_TESTS", matches = "true")
class McpServerBrowserTest {

    private static final String PAGE = """
            <!doctype html>
            <html lang="en">
            <head><meta charset="utf-8"><title>MCP Capture</title></head>
            <body>
            <label for="name">Name</label>
            <input id="name" name="name" type="text">
            <select id="color" name="color">
              <option value="red">Red</option>
              <option value="blue">Blue</option>
            </select>
            <button id="save">Save</button>
            <div id="checkout">
              <input id="card-number" name="card" type="text">
              <button id="pay">Pay</button>
            </div>
            <button id="open-dialog">Open</button>
            <div id="smoke-dialog" role="dialog" aria-label="Smoke Dialog" style="display: none">
              <input id="dialog-note" name="note" type="text">
              <button id="dialog-ok">OK</button>
            </div>
            <script>
              document.getElementById('open-dialog').addEventListener('click', function () {
                document.getElementById('smoke-dialog').style.display = 'block';
              });
              document.getElementById('dialog-ok').addEventListener('click', function () {
                document.getElementById('smoke-dialog').style.display = 'none';
              });
            </script>
            </body>
            </html>
            """;

    private static final String SECOND_PAGE = """
            <!doctype html>
            <html lang="en">
            <head><meta charset="utf-8"><title>MCP Second</title></head>
            <body>
            <input id="second-input" name="query" type="text">
            <button id="second-button">Go</button>
            </body>
            </html>
            """;

    @TempDir
    Path tempDir;

    private HttpServer pageServer;
    private McpServer server;

    @AfterEach
    void tearDown() {
        if (server != null) {
            server.close();
        }
        if (pageServer != null) {
            pageServer.stop(0);
        }
    }

    @Test
    void drivesCaptureSessionsThroughMcpTools() throws Exception {
        pageServer = HttpServer.create(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), 0), 0);
        pageServer.createContext("/", exchange -> {
            String page = "/second".equals(exchange.getRequestURI().getPath()) ? SECOND_PAGE : PAGE;
            byte[] body = page.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        pageServer.start();
        String pageUrl = "http://127.0.0.1:" + pageServer.getAddress().getPort() + "/";
        Path captureLog = tempDir.resolve("capture.jsonl");

        server = new McpServer(true, new PrintStream(OutputStream.nullOutputStream()));

        JsonObject startArgs = new JsonObject();
        startArgs.addProperty("startUrl", pageUrl);
        startArgs.addProperty("browser", "chrome");
        startArgs.addProperty("headless", true);
        startArgs.addProperty("outputFile", captureLog.toString());
        JsonObject started = payload(call("recorder_start_session", startArgs));
        String sessionId = started.get("sessionId").getAsString();
        assertEquals(captureLog.toAbsolutePath().toString(), started.get("outputFile").getAsString());
        JsonObject sessions = payload(call("recorder_list_sessions", new JsonObject()));
        assertEquals(1, sessions.getAsJsonArray("sessions").size(), sessions.toString());
        assertEquals(sessionId, sessions.getAsJsonArray("sessions").get(0).getAsJsonObject()
                .get("sessionId").getAsString());
        Thread.sleep(300);

        JsonObject wholePlan = payload(call("recorder_plan_inventory", sessionIdArgs(sessionId)));
        assertFalse(wholePlan.get("requiresConfirmation").getAsBoolean(),
                "the auto-confirm server must mark plans as not requiring confirmation");
        assertEquals("whole page", wholePlan.get("description").getAsString());
        JsonObject whole = payload(call("recorder_capture_inventory",
                planArgs(wholePlan.get("planId").getAsString())));
        assertTrue(whole.get("count").getAsInt() >= 4, whole.toString());
        assertFalse(whole.get("truncated").getAsBoolean(), whole.toString());
        assertTrue(whole.getAsJsonObject("summary").get("controls").getAsInt() >= 4, whole.toString());
        String wholeEvents = whole.getAsJsonArray("events").toString();
        assertTrue(wholeEvents.contains("#name"), wholeEvents);
        assertTrue(wholeEvents.contains("#card-number"), wholeEvents);

        JsonObject scope = new JsonObject();
        scope.addProperty("type", "css");
        scope.addProperty("value", "#checkout");
        JsonObject scopeArgs = sessionIdArgs(sessionId);
        scopeArgs.add("scope", scope);
        JsonObject scopePlan = payload(call("recorder_plan_inventory", scopeArgs));
        JsonObject scoped = payload(call("recorder_capture_inventory",
                planArgs(scopePlan.get("planId").getAsString())));
        assertEquals(2, scoped.get("count").getAsInt(), scoped.toString());
        String scopedEvents = scoped.getAsJsonArray("events").toString();
        assertTrue(scopedEvents.contains("#card-number"), scopedEvents);
        assertTrue(scopedEvents.contains("#pay"), scopedEvents);
        assertFalse(scopedEvents.contains("#save"), scopedEvents);
        assertFalse(scopedEvents.contains("#name"), scopedEvents);

        JsonObject directArgs = sessionIdArgs(sessionId);
        directArgs.add("scope", scope);
        directArgs.addProperty("limit", 1);
        JsonObject direct = payload(call("recorder_capture_inventory", directArgs));
        assertEquals(2, direct.get("count").getAsInt(), direct.toString());
        assertEquals(1, direct.get("returned").getAsInt());
        assertTrue(direct.get("truncated").getAsBoolean());
        assertEquals(2, direct.getAsJsonObject("summary").get("controls").getAsInt());

        JsonObject ambiguousScope = new JsonObject();
        ambiguousScope.addProperty("type", "tagName");
        ambiguousScope.addProperty("value", "button");
        JsonObject ambiguousArgs = sessionIdArgs(sessionId);
        ambiguousArgs.add("scope", ambiguousScope);
        JsonObject ambiguousPlan = call("recorder_plan_inventory", ambiguousArgs);
        assertTrue(toolFailed(ambiguousPlan));
        assertTrue(toolText(ambiguousPlan).contains("must match exactly one element"), toolText(ambiguousPlan));
        assertTrue(toolText(ambiguousPlan).contains("elements match tagName=button"), toolText(ambiguousPlan));

        JsonObject missingScopeArgs = sessionIdArgs(sessionId);
        missingScopeArgs.add("scope", locator("css", "#never-rendered"));
        JsonObject missingScopePlan = call("recorder_plan_inventory", missingScopeArgs);
        assertTrue(toolFailed(missingScopePlan));
        assertTrue(toolText(missingScopePlan).contains("no element matches"), toolText(missingScopePlan));

        JsonObject replay = call("recorder_capture_inventory", planArgs(wholePlan.get("planId").getAsString()));
        assertTrue(toolFailed(replay), "a consumed plan must not be reusable");

        JsonObject typeArgs = sessionIdArgs(sessionId);
        typeArgs.add("locator", locator("css", "#name"));
        typeArgs.addProperty("text", "Jack");
        JsonObject typed = payload(call("recorder_type", typeArgs));
        assertEquals("Jack", typed.get("value").getAsString(), typed.toString());
        assertTrue(typed.get("cleared").getAsBoolean());

        JsonObject selectArgs = sessionIdArgs(sessionId);
        selectArgs.add("locator", locator("css", "#color"));
        selectArgs.addProperty("value", "blue");
        JsonObject selected = payload(call("recorder_select", selectArgs));
        assertEquals("blue", selected.get("selectedValue").getAsString(), selected.toString());
        assertEquals("Blue", selected.get("selectedText").getAsString());

        JsonObject clickArgs = sessionIdArgs(sessionId);
        clickArgs.add("locator", locator("css", "#open-dialog"));
        assertTrue(payload(call("recorder_click", clickArgs)).get("clicked").getAsBoolean());

        JsonObject waitArgs = sessionIdArgs(sessionId);
        waitArgs.add("locator", locator("css", "#smoke-dialog"));
        waitArgs.addProperty("state", "visible");
        waitArgs.addProperty("timeoutMillis", 5000);
        assertEquals(1, payload(call("recorder_wait_for", waitArgs)).get("matched").getAsInt());

        JsonObject ambiguousClickArgs = sessionIdArgs(sessionId);
        ambiguousClickArgs.add("locator", locator("tagName", "button"));
        JsonObject ambiguousClick = call("recorder_click", ambiguousClickArgs);
        assertTrue(toolFailed(ambiguousClick));
        assertTrue(toolText(ambiguousClick).contains("must match exactly one element"), toolText(ambiguousClick));

        JsonObject dialogScope = new JsonObject();
        dialogScope.addProperty("type", "css");
        dialogScope.addProperty("value", "#smoke-dialog");
        JsonObject dialogPlanArgs = sessionIdArgs(sessionId);
        dialogPlanArgs.add("scope", dialogScope);
        JsonObject dialogPlan = payload(call("recorder_plan_inventory", dialogPlanArgs));
        JsonObject dialog = payload(call("recorder_capture_inventory",
                planArgs(dialogPlan.get("planId").getAsString())));
        assertTrue(dialog.get("count").getAsInt() >= 3, dialog.toString());
        String dialogEvents = dialog.getAsJsonArray("events").toString();
        assertTrue(dialogEvents.contains("#smoke-dialog"), dialogEvents);
        assertTrue(dialogEvents.contains("#dialog-note"), dialogEvents);
        assertTrue(dialogEvents.contains("#dialog-ok"), dialogEvents);
        assertFalse(dialogEvents.contains("#save"), dialogEvents);
        assertFalse(dialogEvents.contains("#name"), dialogEvents);

        JsonObject timeoutArgs = sessionIdArgs(sessionId);
        timeoutArgs.add("locator", locator("css", "#never-rendered"));
        timeoutArgs.addProperty("timeoutMillis", 300);
        JsonObject timedOut = call("recorder_wait_for", timeoutArgs);
        assertTrue(toolFailed(timedOut));
        assertTrue(toolText(timedOut).contains("Timed out after 300ms"), toolText(timedOut));

        JsonObject snapshot = payload(call("recorder_capture_snapshot", sessionIdArgs(sessionId)));
        assertEquals("snapshot", snapshot.getAsJsonObject("event").get("type").getAsString());
        assertTrue(payload(call("recorder_pause", sessionIdArgs(sessionId))).get("paused").getAsBoolean());
        assertFalse(payload(call("recorder_resume", sessionIdArgs(sessionId))).get("paused").getAsBoolean());

        JsonObject staleScopeArgs = sessionIdArgs(sessionId);
        staleScopeArgs.add("scope", locator("css", "#checkout"));
        JsonObject stalePlan = payload(call("recorder_plan_inventory", staleScopeArgs));

        JsonObject navigateArgs = sessionIdArgs(sessionId);
        navigateArgs.addProperty("url", pageUrl + "second");
        JsonObject navigated = payload(call("recorder_navigate", navigateArgs));
        assertEquals("MCP Second", navigated.get("title").getAsString(), navigated.toString());
        assertTrue(navigated.get("currentUrl").getAsString().endsWith("/second"));

        JsonObject staleCapture = payload(call("recorder_capture_inventory",
                planArgs(stalePlan.get("planId").getAsString())));
        assertEquals(0, staleCapture.get("count").getAsInt(), staleCapture.toString());
        assertTrue(staleCapture.get("note").getAsString().contains("matched no element at capture time"),
                staleCapture.toString());

        JsonObject secondWaitArgs = sessionIdArgs(sessionId);
        secondWaitArgs.add("locator", locator("css", "#second-button"));
        secondWaitArgs.addProperty("state", "clickable");
        secondWaitArgs.addProperty("timeoutMillis", 5000);
        assertEquals(1, payload(call("recorder_wait_for", secondWaitArgs)).get("matched").getAsInt());

        JsonObject secondPlan = payload(call("recorder_plan_inventory", sessionIdArgs(sessionId)));
        JsonObject second = payload(call("recorder_capture_inventory",
                planArgs(secondPlan.get("planId").getAsString())));
        String secondEvents = second.getAsJsonArray("events").toString();
        assertTrue(secondEvents.contains("#second-button"), secondEvents);
        assertTrue(secondEvents.contains("#second-input"), secondEvents);
        assertFalse(secondEvents.contains("#name"), secondEvents);

        JsonObject stopped = payload(call("recorder_stop_session", sessionIdArgs(sessionId)));
        assertTrue(stopped.get("stopped").getAsBoolean());
        assertTrue(Files.isRegularFile(captureLog), "the capture log must exist after stopping");

        JsonObject readArgs = new JsonObject();
        readArgs.addProperty("logFile", captureLog.toString());
        readArgs.addProperty("limit", 500);
        JsonObject recorded = payload(call("recorder_read_events", readArgs));
        assertTrue(recorded.get("total").getAsInt() > 0, recorded.toString());
        assertTrue(recorded.getAsJsonObject("counts").has("inventory"), recorded.toString());
        assertTrue(recorded.getAsJsonObject("counts").has("click"), recorded.toString());
        assertEquals(recorded.get("total").getAsInt(),
                recorded.getAsJsonArray("events").size());

        JsonObject clickReadArgs = new JsonObject();
        clickReadArgs.addProperty("logFile", captureLog.toString());
        clickReadArgs.add("types", JsonParser.parseString("[\"click\"]").getAsJsonArray());
        clickReadArgs.addProperty("limit", 1);
        JsonObject clickEvents = payload(call("recorder_read_events", clickReadArgs));
        assertTrue(clickEvents.get("matched").getAsInt() >= 1, clickEvents.toString());
        assertEquals(1, clickEvents.get("returned").getAsInt());
        assertEquals("click", clickEvents.getAsJsonArray("events").get(0).getAsJsonObject()
                .get("type").getAsString());

        JsonObject generateArgs = new JsonObject();
        generateArgs.addProperty("logFile", captureLog.toString());
        generateArgs.addProperty("framework", "HTML");
        generateArgs.addProperty("basePackage", "com.example.mcp");
        generateArgs.addProperty("outputDir", tempDir.resolve("pageobjects").toString());
        JsonObject generated = payload(call("recorder_generate_page_object", generateArgs));
        assertFalse(generated.getAsJsonArray("files").isEmpty(), generated.toString());
        StringBuilder sources = new StringBuilder();
        for (var source : generated.getAsJsonArray("sources")) {
            sources.append(source.getAsJsonObject().get("content").getAsString());
        }
        String source = sources.toString();
        assertTrue(source.contains("WebComponent"), source);
        assertTrue(source.contains("cardNumber"), source);
        assertTrue(source.contains("secondButton"), source);

        JsonObject muiArgs = new JsonObject();
        muiArgs.addProperty("logFile", captureLog.toString());
        muiArgs.addProperty("framework", "MUI");
        muiArgs.addProperty("muiVersion", "V5");
        muiArgs.addProperty("basePackage", "com.example.mui");
        muiArgs.addProperty("outputDir", tempDir.resolve("mui-pageobjects").toString());
        JsonObject muiGenerated = payload(call("recorder_generate_page_object", muiArgs));
        assertEquals("MUI", muiGenerated.get("framework").getAsString());
        assertEquals("V5", muiGenerated.get("muiVersion").getAsString());
        StringBuilder muiSources = new StringBuilder();
        for (var muiSource : muiGenerated.getAsJsonArray("sources")) {
            muiSources.append(muiSource.getAsJsonObject().get("content").getAsString());
        }
        assertTrue(muiSources.toString().contains("MuiComponents.muiV5()"), muiSources.toString());

        JsonObject afterStop = call("recorder_pause", sessionIdArgs(sessionId));
        assertTrue(toolFailed(afterStop), "a stopped session must not accept commands");
        JsonObject readAfterStop = call("recorder_read_events", sessionIdArgs(sessionId));
        assertTrue(toolFailed(readAfterStop), "a stopped session log must be read via logFile");
    }

    private JsonObject call(String name, JsonObject arguments) {
        JsonObject params = new JsonObject();
        params.addProperty("name", name);
        params.add("arguments", arguments);
        JsonObject request = new JsonObject();
        request.addProperty("jsonrpc", "2.0");
        request.addProperty("id", 1);
        request.addProperty("method", "tools/call");
        request.add("params", params);
        return server.handle(request);
    }

    private static JsonObject sessionIdArgs(String sessionId) {
        JsonObject arguments = new JsonObject();
        arguments.addProperty("sessionId", sessionId);
        return arguments;
    }

    private static JsonObject planArgs(String planId) {
        JsonObject arguments = new JsonObject();
        arguments.addProperty("planId", planId);
        return arguments;
    }

    private static JsonObject locator(String type, String value) {
        JsonObject locator = new JsonObject();
        locator.addProperty("type", type);
        locator.addProperty("value", value);
        return locator;
    }

    private static JsonObject payload(JsonObject response) {
        JsonObject result = response.getAsJsonObject("result");
        String text = result.getAsJsonArray("content").get(0).getAsJsonObject().get("text").getAsString();
        assertFalse(result.get("isError").getAsBoolean(), "tool failed: " + text);
        return JsonParser.parseString(text).getAsJsonObject();
    }

    private static boolean toolFailed(JsonObject response) {
        return response.getAsJsonObject("result").get("isError").getAsBoolean();
    }

    private static String toolText(JsonObject response) {
        return response.getAsJsonObject("result").getAsJsonArray("content").get(0)
                .getAsJsonObject().get("text").getAsString();
    }
}
