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

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Verifies the MCP protocol handshake, tool catalog and the inventory plan gate without opening a browser.
 *
 * @author Jack Yin
 * @since 1.19
 */
class McpServerTest {

    private final McpServer server = new McpServer(false, new PrintStream(OutputStream.nullOutputStream()));

    @TempDir
    Path tempDir;

    @Test
    void initializeNegotiatesProtocolVersion() {
        JsonObject result = server.handle(request(1, "initialize",
                arguments("{\"protocolVersion\":\"2024-11-05\"}"))).getAsJsonObject("result");
        assertEquals("2024-11-05", result.get("protocolVersion").getAsString());
        assertTrue(result.getAsJsonObject("capabilities").has("tools"));
        assertTrue(result.getAsJsonObject("capabilities").has("prompts"));
        assertEquals("hamster-selenium-recorder",
                result.getAsJsonObject("serverInfo").get("name").getAsString());
        assertFalse(result.getAsJsonObject("serverInfo").get("version").getAsString().isBlank());
    }

    @Test
    void initializeFallsBackToLatestVersionForUnknownClients() {
        JsonObject result = server.handle(request(1, "initialize",
                arguments("{\"protocolVersion\":\"1999-01-01\"}"))).getAsJsonObject("result");
        assertEquals("2025-06-18", result.get("protocolVersion").getAsString());
    }

    @Test
    void toolsListExposesRecorderTools() {
        JsonArray tools = server.handle(request(1, "tools/list", null))
                .getAsJsonObject("result").getAsJsonArray("tools");
        Set<String> names = new HashSet<>();
        for (int index = 0; index < tools.size(); index++) {
            JsonObject tool = tools.get(index).getAsJsonObject();
            names.add(tool.get("name").getAsString());
            assertFalse(tool.get("title").getAsString().isBlank(), tool.toString());
            assertTrue(tool.getAsJsonObject("annotations").has("readOnlyHint"), tool.toString());
            assertTrue(tool.getAsJsonObject("annotations").has("destructiveHint"), tool.toString());
            assertTrue(tool.getAsJsonObject("annotations").has("idempotentHint"), tool.toString());
            assertTrue(tool.getAsJsonObject("annotations").has("openWorldHint"), tool.toString());
        }
        assertEquals(Set.of("recorder_start_session", "recorder_list_sessions", "recorder_navigate",
                "recorder_click", "recorder_type", "recorder_select", "recorder_wait_for",
                "recorder_plan_inventory", "recorder_capture_inventory", "recorder_capture_snapshot",
                "recorder_read_events", "recorder_pause", "recorder_resume", "recorder_stop_session",
                "recorder_generate_page_object"), names);
        JsonObject generate = findTool(tools, "recorder_generate_page_object");
        JsonObject properties = generate.getAsJsonObject("inputSchema").getAsJsonObject("properties");
        assertTrue(properties.has("muiVersion"), generate.toString());
        assertFalse(properties.getAsJsonObject("framework").getAsJsonArray("enum").toString().contains("ANTD"));
        assertTrue(findTool(tools, "recorder_capture_inventory").getAsJsonObject("inputSchema")
                .getAsJsonObject("properties").has("limit"));
    }

    private static JsonObject findTool(JsonArray tools, String name) {
        for (int index = 0; index < tools.size(); index++) {
            JsonObject tool = tools.get(index).getAsJsonObject();
            if (name.equals(tool.get("name").getAsString())) {
                return tool;
            }
        }
        throw new AssertionError("Missing tool " + name);
    }

    @Test
    void promptsListExposesCaptureWorkflow() {
        JsonArray prompts = server.handle(request(1, "prompts/list", null))
                .getAsJsonObject("result").getAsJsonArray("prompts");
        assertEquals(1, prompts.size());
        JsonObject prompt = prompts.get(0).getAsJsonObject();
        assertEquals("capture_page_object_workflow", prompt.get("name").getAsString());
        assertFalse(prompt.toString().contains("ANTD"), prompt.toString());
        JsonArray arguments = prompt.getAsJsonArray("arguments");
        assertEquals(4, arguments.size());
        assertEquals("startUrl", arguments.get(0).getAsJsonObject().get("name").getAsString());
        assertTrue(arguments.get(0).getAsJsonObject().get("required").getAsBoolean());
        assertFalse(arguments.get(1).getAsJsonObject().get("required").getAsBoolean());
    }

    @Test
    void promptGetRendersConfirmationWorkflow() {
        JsonObject result = server.handle(request(1, "prompts/get", arguments(
                "{\"name\":\"capture_page_object_workflow\",\"arguments\":{\"startUrl\":\"https://example.com\","
                        + "\"framework\":\"MUI\",\"muiVersion\":\"V5\",\"scope\":\"css=#checkout\"}}")))
                .getAsJsonObject("result");
        JsonObject message = result.getAsJsonArray("messages").get(0).getAsJsonObject();
        assertEquals("user", message.get("role").getAsString());
        String text = message.getAsJsonObject("content").get("text").getAsString();
        assertTrue(text.contains("https://example.com"), text);
        assertTrue(text.contains("MUI"), text);
        assertTrue(text.contains("MUI 版本: V5"), text);
        assertTrue(text.contains("css=#checkout"), text);
        assertTrue(text.contains("recorder_plan_inventory"), text);
        assertTrue(text.contains("等待用户明确确认"), text);
        assertTrue(text.contains("recorder_read_events"), text);
        assertTrue(text.contains("recorder_generate_page_object"), text);
    }

    @Test
    void promptGetRejectsUnknownPrompt() {
        JsonObject error = server.handle(request(1, "prompts/get",
                arguments("{\"name\":\"missing\"}"))).getAsJsonObject("error");
        assertEquals(-32602, error.get("code").getAsInt());
    }

    @Test
    void interactionToolsValidateArgumentsBeforeTouchingTheBrowser() {
        JsonObject click = callTool("recorder_click",
                arguments("{\"sessionId\":\"missing\",\"locator\":{\"type\":\"css\",\"value\":\"#save\"}}"));
        assertTrue(toolFailed(click));
        assertTrue(toolText(click).contains("Unknown sessionId"), toolText(click));

        JsonObject select = callTool("recorder_select",
                arguments("{\"sessionId\":\"missing\",\"locator\":{\"type\":\"css\",\"value\":\"#color\"},"
                        + "\"value\":\"blue\",\"text\":\"Blue\"}"));
        assertTrue(toolFailed(select));
        assertTrue(toolText(select).contains("exactly one of value, text or index"), toolText(select));

        JsonObject type = callTool("recorder_type",
                arguments("{\"sessionId\":\"missing\",\"locator\":{\"type\":\"css\",\"value\":\"#name\"}}"));
        assertTrue(toolFailed(type));
        assertTrue(toolText(type).contains("text is required"), toolText(type));

        JsonObject wait = callTool("recorder_wait_for",
                arguments("{\"sessionId\":\"missing\",\"locator\":{\"type\":\"css\",\"value\":\"#name\"},"
                        + "\"state\":\"bogus\"}"));
        assertTrue(toolFailed(wait));
        assertTrue(toolText(wait).contains("state must be present, visible or clickable"), toolText(wait));

        JsonObject navigate = callTool("recorder_navigate",
                arguments("{\"sessionId\":\"missing\",\"url\":\"javascript:alert(1)\"}"));
        assertTrue(toolFailed(navigate));
        assertTrue(toolText(navigate).contains("http(s)"), toolText(navigate));
    }

    @Test
    void listSessionsStartsEmpty() {
        JsonObject payload = JsonParser.parseString(toolText(callTool("recorder_list_sessions",
                new JsonObject()))).getAsJsonObject();
        assertTrue(payload.getAsJsonArray("sessions").isEmpty());
    }

    @Test
    void unknownToolReturnsInvalidParamsError() {
        JsonObject error = server.handle(request(1, "tools/call",
                toolParams("recorder_missing", new JsonObject()))).getAsJsonObject("error");
        assertEquals(-32602, error.get("code").getAsInt());
        assertTrue(error.get("message").getAsString().contains("Unknown tool"), error.toString());
    }

    @Test
    void nonObjectParamsReturnInvalidParamsError() {
        JsonObject request = request(1, "tools/call", null);
        request.addProperty("params", "not-an-object");
        JsonObject error = server.handle(request).getAsJsonObject("error");
        assertEquals(-32602, error.get("code").getAsInt());
        assertTrue(error.get("message").getAsString().contains("params must be an object"), error.toString());
    }

    @Test
    void validationRejectsBadToolArgumentsWithoutOpeningABrowser() {
        JsonObject browser = callTool("recorder_start_session",
                arguments("{\"startUrl\":\"https://example.com\",\"browser\":\"firefox\"}"));
        assertTrue(toolFailed(browser));
        assertTrue(toolText(browser).contains("browser must be chrome or edge"), toolText(browser));

        JsonObject scope = callTool("recorder_plan_inventory",
                arguments("{\"sessionId\":\"missing\",\"scope\":{\"type\":\"css\"}}"));
        assertTrue(toolFailed(scope));
        assertTrue(toolText(scope).contains("value is required"), toolText(scope));

        JsonObject readEvents = callTool("recorder_read_events", new JsonObject());
        assertTrue(toolFailed(readEvents));
        assertTrue(toolText(readEvents).contains("sessionId or logFile is required"), toolText(readEvents));
    }

    @Test
    void readEventsFiltersPaginatesAndCounts() throws Exception {
        Path logFile = tempDir.resolve("capture.jsonl");
        Files.writeString(logFile, String.join("\n",
                "{\"type\":\"session\",\"schemaVersion\":5}",
                "{\"type\":\"click\",\"element\":{\"tagName\":\"button\"}}",
                "{\"type\":\"input\",\"element\":{\"tagName\":\"input\"}}",
                "{\"type\":\"click\",\"element\":{\"tagName\":\"a\"}}",
                "not-json",
                ""), StandardCharsets.UTF_8);
        JsonObject firstPage = JsonParser.parseString(toolText(callTool("recorder_read_events", arguments(
                "{\"logFile\":\"" + logFile + "\",\"types\":[\"click\"],\"limit\":1}")))).getAsJsonObject();
        assertEquals(4, firstPage.get("total").getAsInt());
        assertEquals(2, firstPage.get("matched").getAsInt());
        assertEquals(1, firstPage.get("returned").getAsInt());
        assertTrue(firstPage.get("truncated").getAsBoolean());
        assertEquals(1, firstPage.get("malformed").getAsInt());
        assertEquals(2, firstPage.getAsJsonObject("counts").get("click").getAsInt());
        assertEquals("button", firstPage.getAsJsonArray("events").get(0).getAsJsonObject()
                .getAsJsonObject("element").get("tagName").getAsString());

        JsonObject secondPage = JsonParser.parseString(toolText(callTool("recorder_read_events", arguments(
                "{\"logFile\":\"" + logFile + "\",\"types\":[\"click\"],\"offset\":1,\"limit\":1}")))
        ).getAsJsonObject();
        assertEquals(1, secondPage.get("returned").getAsInt());
        assertFalse(secondPage.get("truncated").getAsBoolean());
        assertEquals("a", secondPage.getAsJsonArray("events").get(0).getAsJsonObject()
                .getAsJsonObject("element").get("tagName").getAsString());
    }

    @Test
    void generatePageObjectValidatesOptions() throws Exception {
        Path logFile = tempDir.resolve("empty.jsonl");
        Files.writeString(logFile, "{\"type\":\"session\",\"schemaVersion\":5}\n", StandardCharsets.UTF_8);

        JsonObject framework = callTool("recorder_generate_page_object",
                arguments("{\"logFile\":\"" + logFile + "\",\"framework\":\"BOGUS\"}"));
        assertTrue(toolFailed(framework));
        assertTrue(toolText(framework).contains("framework must be HTML, MUI, MAT or MAT_NON_MDC"),
                toolText(framework));

        JsonObject reserved = callTool("recorder_generate_page_object",
                arguments("{\"logFile\":\"" + logFile + "\",\"framework\":\"ANTD\"}"));
        assertTrue(toolFailed(reserved));
        assertTrue(toolText(reserved).contains("ANTD is reserved"), toolText(reserved));

        JsonObject muiVersion = callTool("recorder_generate_page_object",
                arguments("{\"logFile\":\"" + logFile + "\",\"framework\":\"MUI\",\"muiVersion\":\"V6\"}"));
        assertTrue(toolFailed(muiVersion));
        assertTrue(toolText(muiVersion).contains("muiVersion must be V4 or V5"), toolText(muiVersion));

        JsonObject basePackage = callTool("recorder_generate_page_object",
                arguments("{\"logFile\":\"" + logFile + "\",\"basePackage\":\"bad package!\"}"));
        assertTrue(toolFailed(basePackage));
        assertTrue(toolText(basePackage).contains("basePackage must be a valid Java package name"),
                toolText(basePackage));

        for (String invalid : new String[] {"com..example", ".com.example", "com.example.", "1com.example"}) {
            JsonObject dotted = callTool("recorder_generate_page_object",
                    arguments("{\"logFile\":\"" + logFile + "\",\"basePackage\":\"" + invalid + "\"}"));
            assertTrue(toolFailed(dotted), invalid);
            assertTrue(toolText(dotted).contains("basePackage must be a valid Java package name"),
                    toolText(dotted));
        }
    }

    @Test
    void pingReturnsEmptyResult() {
        JsonObject result = server.handle(request(1, "ping", null)).getAsJsonObject("result");
        assertTrue(result.entrySet().isEmpty());
    }

    @Test
    void unknownMethodReturnsJsonRpcError() {
        JsonObject error = server.handle(request(1, "unknown/method", null)).getAsJsonObject("error");
        assertEquals(-32601, error.get("code").getAsInt());
    }

    @Test
    void notificationsGetNoResponse() {
        JsonObject notification = new JsonObject();
        notification.addProperty("jsonrpc", "2.0");
        notification.addProperty("method", "notifications/initialized");
        assertNull(server.handle(notification));
    }

    @Test
    void captureInventoryRequiresConfirmedPlan() {
        JsonObject response = callTool("recorder_capture_inventory",
                arguments("{\"sessionId\":\"missing\"}"));
        assertTrue(toolFailed(response));
        assertTrue(toolText(response).contains("planId is required"), toolText(response));
    }

    @Test
    void autoConfirmStillValidatesTheSession() {
        try (McpServer autoServer = new McpServer(true, new PrintStream(OutputStream.nullOutputStream()))) {
            JsonObject response = autoServer.handle(request(1, "tools/call", toolParams(
                    "recorder_capture_inventory", arguments("{\"sessionId\":\"missing\"}"))));
            assertTrue(toolFailed(response));
            assertTrue(toolText(response).contains("Unknown sessionId"), toolText(response));
        }
    }

    @Test
    void planRejectsUnknownSession() {
        JsonObject response = callTool("recorder_plan_inventory", arguments("{\"sessionId\":\"missing\"}"));
        assertTrue(toolFailed(response));
        assertTrue(toolText(response).contains("Unknown sessionId"), toolText(response));
    }

    @Test
    void generatePageObjectRejectsMissingLog() {
        String missing = "target/missing-" + UUID.randomUUID() + ".jsonl";
        JsonObject response = callTool("recorder_generate_page_object",
                arguments("{\"logFile\":\"" + missing + "\"}"));
        assertTrue(toolFailed(response));
        assertTrue(toolText(response).contains("Capture log not found"), toolText(response));
    }

    @Test
    void serveHandlesNewlineDelimitedMessagesAndParseErrors() throws Exception {
        String input = "{\"jsonrpc\":\"2.0\",\"id\":1,\"method\":\"initialize\","
                + "\"params\":{\"protocolVersion\":\"2025-03-26\"}}\n\n{invalid\n"
                + "{\"jsonrpc\":\"2.0\",\"id\":2,\"method\":\"tools/list\"}\n";
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        server.serve(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)), out);

        String[] lines = out.toString(StandardCharsets.UTF_8).split("\n");
        assertEquals(3, lines.length, out.toString(StandardCharsets.UTF_8));
        assertEquals("2025-03-26", JsonParser.parseString(lines[0]).getAsJsonObject()
                .getAsJsonObject("result").get("protocolVersion").getAsString());
        assertEquals(-32700, JsonParser.parseString(lines[1]).getAsJsonObject()
                .getAsJsonObject("error").get("code").getAsInt());
        assertFalse(JsonParser.parseString(lines[2]).getAsJsonObject()
                .getAsJsonObject("result").getAsJsonArray("tools").isEmpty());
    }

    private JsonObject callTool(String name, JsonObject arguments) {
        return server.handle(request(1, "tools/call", toolParams(name, arguments)));
    }

    private static JsonObject toolParams(String name, JsonObject arguments) {
        JsonObject params = new JsonObject();
        params.addProperty("name", name);
        params.add("arguments", arguments);
        return params;
    }

    private static JsonObject request(int id, String method, JsonObject params) {
        JsonObject request = new JsonObject();
        request.addProperty("jsonrpc", "2.0");
        request.addProperty("id", id);
        request.addProperty("method", method);
        if (params != null) {
            request.add("params", params);
        }
        return request;
    }

    private static JsonObject arguments(String json) {
        return JsonParser.parseString(json).getAsJsonObject();
    }

    private static boolean toolFailed(JsonObject response) {
        return response.getAsJsonObject("result").get("isError").getAsBoolean();
    }

    private static String toolText(JsonObject response) {
        return response.getAsJsonObject("result").getAsJsonArray("content").get(0)
                .getAsJsonObject().get("text").getAsString();
    }
}
