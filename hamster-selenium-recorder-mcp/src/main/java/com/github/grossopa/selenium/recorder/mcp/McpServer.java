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

import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.recorder.capture.BrowserType;
import com.github.grossopa.selenium.recorder.capture.CaptureConfig;
import com.github.grossopa.selenium.recorder.capture.CaptureLocator;
import com.github.grossopa.selenium.recorder.capture.CaptureSession;
import com.github.grossopa.selenium.recorder.codegen.capture.CaptureLogCodeGenerator;
import com.github.grossopa.selenium.recorder.config.ComponentFramework;
import com.github.grossopa.selenium.recorder.config.RecorderConfig;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

import static java.util.Objects.requireNonNull;
import static org.apache.commons.lang3.Strings.CI;

/**
 * A stdio Model Context Protocol server exposing the capture recorder to AI hosts. It speaks newline-delimited
 * JSON-RPC 2.0 and implements the MCP {@code initialize}, {@code ping}, {@code tools/list}, {@code tools/call},
 * {@code prompts/list} and {@code prompts/get} methods. Capture sessions run in isolated Chromium browsers owned by
 * this process.
 *
 * <p>Inventory capture is plan gated: {@code recorder_capture_inventory} requires a {@code planId} issued by
 * {@code recorder_plan_inventory}, and the MCP host must show the plan to the user before continuing. Starting the
 * server with {@code --auto-confirm} removes the gate for unattended runs while keeping the same wire format.
 *
 * @author Jack Yin
 * @since 1.19
 */
public class McpServer implements AutoCloseable {

    private static final Set<String> PROTOCOL_VERSIONS = Set.of("2025-06-18", "2025-03-26", "2024-11-05");
    private static final String LATEST_PROTOCOL_VERSION = "2025-06-18";
    private static final long PLAN_TTL_MILLIS = TimeUnit.MINUTES.toMillis(10);
    private static final String SERVER_NAME = "hamster-selenium-recorder";
    private static final String SERVER_VERSION = loadVersion();
    private static final long DEFAULT_WAIT_TIMEOUT_MILLIS = 10_000L;
    private static final long MAX_WAIT_TIMEOUT_MILLIS = 120_000L;
    private static final int DEFAULT_INVENTORY_LIMIT = 200;
    private static final int DEFAULT_READ_LIMIT = 100;
    private static final int MAX_RESULT_LIMIT = 500;
    private static final Pattern JAVA_PACKAGE_SEGMENT = Pattern.compile("[A-Za-z_$][A-Za-z0-9_$]*");

    private static final Gson GSON = new GsonBuilder().serializeNulls().create();

    private static final String TOOLS_JSON = """
            [
              {
                "name": "recorder_start_session",
                "description": "Start an isolated Chromium capture session on a start URL. Returns the sessionId used by the other recorder tools.",
                "inputSchema": {
                  "type": "object",
                  "properties": {
                    "startUrl": {"type": "string", "description": "http(s) page to open"},
                    "browser": {"type": "string", "enum": ["chrome", "edge"], "default": "chrome"},
                    "headless": {"type": "boolean", "default": true},
                    "outputFile": {"type": "string", "description": "JSONL capture log path; defaults to a unique file under ~/.hamster-recorder/logs"}
                  },
                  "required": ["startUrl"]
                }
              },
              {
                "name": "recorder_list_sessions",
                "description": "List the capture sessions owned by this MCP server.",
                "inputSchema": {"type": "object", "properties": {}}
              },
              {
                "name": "recorder_navigate",
                "description": "Open an http(s) URL in the session browser, e.g. to capture another page.",
                "inputSchema": {
                  "type": "object",
                  "properties": {
                    "sessionId": {"type": "string"},
                    "url": {"type": "string", "description": "http(s) URL to open"}
                  },
                  "required": ["sessionId", "url"]
                }
              },
              {
                "name": "recorder_click",
                "description": "Click the single element matched by an element locator.",
                "inputSchema": {
                  "type": "object",
                  "properties": {
                    "sessionId": {"type": "string"},
                    "locator": {
                      "type": "object",
                      "description": "Element locator that must match exactly one element",
                      "properties": {
                        "type": {"type": "string", "enum": ["css", "cssPath", "xpath", "id", "name", "className", "tagName", "linkText", "partialLinkText", "text"]},
                        "value": {"type": "string"}
                      },
                      "required": ["type", "value"],
                      "additionalProperties": false
                    }
                  },
                  "required": ["sessionId", "locator"]
                }
              },
              {
                "name": "recorder_type",
                "description": "Type text into the single editable element matched by an element locator; clears the field first unless clear is false.",
                "inputSchema": {
                  "type": "object",
                  "properties": {
                    "sessionId": {"type": "string"},
                    "locator": {
                      "type": "object",
                      "description": "Element locator that must match exactly one element",
                      "properties": {
                        "type": {"type": "string", "enum": ["css", "cssPath", "xpath", "id", "name", "className", "tagName", "linkText", "partialLinkText", "text"]},
                        "value": {"type": "string"}
                      },
                      "required": ["type", "value"],
                      "additionalProperties": false
                    },
                    "text": {"type": "string"},
                    "clear": {"type": "boolean", "default": true}
                  },
                  "required": ["sessionId", "locator", "text"]
                }
              },
              {
                "name": "recorder_select",
                "description": "Select an option of the single native select element matched by an element locator, using exactly one of value, text or index.",
                "inputSchema": {
                  "type": "object",
                  "properties": {
                    "sessionId": {"type": "string"},
                    "locator": {
                      "type": "object",
                      "description": "Element locator that must match exactly one element",
                      "properties": {
                        "type": {"type": "string", "enum": ["css", "cssPath", "xpath", "id", "name", "className", "tagName", "linkText", "partialLinkText", "text"]},
                        "value": {"type": "string"}
                      },
                      "required": ["type", "value"],
                      "additionalProperties": false
                    },
                    "value": {"type": "string", "description": "Option value attribute"},
                    "text": {"type": "string", "description": "Visible option text"},
                    "index": {"type": "integer", "description": "Zero-based option index"}
                  },
                  "required": ["sessionId", "locator"]
                }
              },
              {
                "name": "recorder_wait_for",
                "description": "Wait until exactly one element matched by an element locator is present, visible or clickable.",
                "inputSchema": {
                  "type": "object",
                  "properties": {
                    "sessionId": {"type": "string"},
                    "locator": {
                      "type": "object",
                      "description": "Element locator that must match exactly one element",
                      "properties": {
                        "type": {"type": "string", "enum": ["css", "cssPath", "xpath", "id", "name", "className", "tagName", "linkText", "partialLinkText", "text"]},
                        "value": {"type": "string"}
                      },
                      "required": ["type", "value"],
                      "additionalProperties": false
                    },
                    "state": {"type": "string", "enum": ["present", "visible", "clickable"], "default": "visible"},
                    "timeoutMillis": {"type": "integer", "default": 10000, "description": "Maximum wait between 0 and 120000 milliseconds"}
                  },
                  "required": ["sessionId", "locator"]
                }
              },
              {
                "name": "recorder_plan_inventory",
                "description": "Build an inventory plan for the user to confirm. A scope locator is validated immediately and must match exactly one element. Show the returned scope and description to the user first; the planId is then required by recorder_capture_inventory unless the server runs in --auto-confirm mode. Omit scope for a whole-page inventory.",
                "inputSchema": {
                  "type": "object",
                  "properties": {
                    "sessionId": {"type": "string"},
                    "scope": {
                      "type": "object",
                      "description": "Element locator limiting the inventory to one element subtree; omit for a whole-page inventory",
                      "properties": {
                        "type": {"type": "string", "enum": ["css", "cssPath", "xpath", "id", "name", "className", "tagName", "linkText", "partialLinkText", "text"]},
                        "value": {"type": "string"}
                      },
                      "required": ["type", "value"],
                      "additionalProperties": false
                    }
                  },
                  "required": ["sessionId"]
                }
              },
              {
                "name": "recorder_capture_inventory",
                "description": "Record schema v5 inventory events for a confirmed plan. A scoped locator must match exactly one element; the scan covers that subtree and visible overlays containing it, never an implicit whole-page baseline. The response includes a control/state summary and can cap returned events with limit.",
                "inputSchema": {
                  "type": "object",
                  "properties": {
                    "planId": {"type": "string", "description": "Plan id returned by recorder_plan_inventory"},
                    "sessionId": {"type": "string", "description": "Only allowed with --auto-confirm when no planId is given"},
                    "scope": {
                      "type": "object",
                      "description": "Only allowed with --auto-confirm; same shape as the recorder_plan_inventory scope",
                      "properties": {
                        "type": {"type": "string", "enum": ["css", "cssPath", "xpath", "id", "name", "className", "tagName", "linkText", "partialLinkText", "text"]},
                        "value": {"type": "string"}
                      },
                      "required": ["type", "value"],
                      "additionalProperties": false
                    },
                    "limit": {"type": "integer", "default": 200, "minimum": 1, "maximum": 500, "description": "Maximum events returned in the events array; count always reports the total"}
                  }
                }
              },
              {
                "name": "recorder_capture_snapshot",
                "description": "Record a manual snapshot event with the current URL, title and semantic overlay state.",
                "inputSchema": {
                  "type": "object",
                  "properties": {"sessionId": {"type": "string"}},
                  "required": ["sessionId"]
                }
              },
              {
                "name": "recorder_read_events",
                "description": "Read recorded JSONL events from an active session log or a capture log file, with optional type filter, pagination and per-type counts.",
                "inputSchema": {
                  "type": "object",
                  "properties": {
                    "sessionId": {"type": "string", "description": "Active session id; reads its outputFile"},
                    "logFile": {"type": "string", "description": "Path to a JSONL capture log, e.g. after recorder_stop_session"},
                    "types": {"type": "array", "items": {"type": "string"}, "description": "Only return events whose type is in this list"},
                    "offset": {"type": "integer", "default": 0, "minimum": 0},
                    "limit": {"type": "integer", "default": 100, "minimum": 1, "maximum": 500}
                  }
                }
              },
              {
                "name": "recorder_pause",
                "description": "Pause automatic event capture; manual inventory and snapshot calls keep working.",
                "inputSchema": {
                  "type": "object",
                  "properties": {"sessionId": {"type": "string"}},
                  "required": ["sessionId"]
                }
              },
              {
                "name": "recorder_resume",
                "description": "Resume automatic event capture.",
                "inputSchema": {
                  "type": "object",
                  "properties": {"sessionId": {"type": "string"}},
                  "required": ["sessionId"]
                }
              },
              {
                "name": "recorder_stop_session",
                "description": "Close the browser and flush the JSONL capture log.",
                "inputSchema": {
                  "type": "object",
                  "properties": {"sessionId": {"type": "string"}},
                  "required": ["sessionId"]
                }
              },
              {
                "name": "recorder_generate_page_object",
                "description": "Generate Java page objects from a capture log without opening a browser.",
                "inputSchema": {
                  "type": "object",
                  "properties": {
                    "logFile": {"type": "string", "description": "JSONL log written by a capture session"},
                    "framework": {"type": "string", "enum": ["HTML", "MUI", "MAT", "MAT_NON_MDC"], "default": "HTML"},
                    "muiVersion": {"type": "string", "enum": ["V4", "V5"], "default": "V4", "description": "Material UI version, only used when framework is MUI"},
                    "basePackage": {"type": "string", "default": "com.example.pageobjects"},
                    "outputDir": {"type": "string", "description": "Defaults to a pageobjects directory next to the log"}
                  },
                  "required": ["logFile"]
                }
              }
            ]
            """;

    private static final JsonArray TOOLS = decorateTools(JsonParser.parseString(TOOLS_JSON).getAsJsonArray());

    private static JsonArray decorateTools(JsonArray tools) {
        for (JsonElement element : tools) {
            JsonObject tool = element.getAsJsonObject();
            String name = tool.get("name").getAsString();
            tool.addProperty("title", toolTitle(name));
            tool.add("annotations", toolAnnotations(name));
        }
        return tools;
    }

    private static String toolTitle(String name) {
        return switch (name) {
            case "recorder_start_session" -> "Start capture session";
            case "recorder_list_sessions" -> "List capture sessions";
            case "recorder_navigate" -> "Navigate browser";
            case "recorder_click" -> "Click element";
            case "recorder_type" -> "Type text";
            case "recorder_select" -> "Select option";
            case "recorder_wait_for" -> "Wait for element";
            case "recorder_plan_inventory" -> "Plan inventory capture";
            case "recorder_capture_inventory" -> "Capture inventory";
            case "recorder_capture_snapshot" -> "Capture snapshot";
            case "recorder_read_events" -> "Read capture events";
            case "recorder_pause" -> "Pause capture";
            case "recorder_resume" -> "Resume capture";
            case "recorder_stop_session" -> "Stop capture session";
            case "recorder_generate_page_object" -> "Generate page objects";
            default -> name;
        };
    }

    private static JsonObject toolAnnotations(String name) {
        boolean readOnly = switch (name) {
            case "recorder_list_sessions", "recorder_read_events", "recorder_plan_inventory" -> true;
            default -> false;
        };
        boolean idempotent = switch (name) {
            case "recorder_list_sessions", "recorder_read_events", "recorder_pause", "recorder_resume",
                    "recorder_wait_for" -> true;
            default -> false;
        };
        boolean openWorld = switch (name) {
            case "recorder_start_session", "recorder_navigate", "recorder_click", "recorder_type",
                    "recorder_select", "recorder_wait_for", "recorder_plan_inventory",
                    "recorder_capture_inventory", "recorder_capture_snapshot" -> true;
            default -> false;
        };
        JsonObject annotations = new JsonObject();
        annotations.addProperty("readOnlyHint", readOnly);
        annotations.addProperty("destructiveHint", false);
        annotations.addProperty("idempotentHint", idempotent);
        annotations.addProperty("openWorldHint", openWorld);
        return annotations;
    }

    private final boolean autoConfirm;
    private final PrintStream log;
    private final Map<String, SessionEntry> sessions = new ConcurrentHashMap<>();
    private final Map<String, PendingPlan> plans = new ConcurrentHashMap<>();

    /**
     * Creates a server with the default stderr logger.
     *
     * @param autoConfirm {@code true} to allow inventory capture without a plan id
     */
    public McpServer(boolean autoConfirm) {
        this(autoConfirm, System.err);
    }

    /**
     * Creates a server.
     *
     * @param autoConfirm {@code true} to allow inventory capture without a plan id
     * @param log the log sink for protocol-neutral diagnostics; must never be stdout
     */
    public McpServer(boolean autoConfirm, PrintStream log) {
        this.autoConfirm = autoConfirm;
        this.log = requireNonNull(log, "log is required");
    }

    /**
     * Serves MCP messages from the input stream until EOF and closes all capture sessions afterwards.
     *
     * @param in the newline-delimited JSON-RPC input
     * @param out the newline-delimited JSON-RPC output
     * @throws IOException when reading or writing fails
     */
    public void serve(InputStream in, OutputStream out) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out, StandardCharsets.UTF_8));
        try {
            String line;
            while ((line = reader.readLine()) != null) {
                if (StringUtils.isBlank(line)) {
                    continue;
                }
                JsonObject response = handleLine(line);
                if (response != null) {
                    write(writer, response);
                }
            }
        } finally {
            close();
        }
    }

    private JsonObject handleLine(String line) {
        JsonElement tree;
        try {
            tree = JsonParser.parseString(line);
        } catch (RuntimeException e) {
            return errorResponse(null, -32700, "Parse error");
        }
        if (!tree.isJsonObject()) {
            return errorResponse(null, -32600, "Invalid Request: a JSON object is required");
        }
        return handle(tree.getAsJsonObject());
    }

    /**
     * Handles one JSON-RPC request or notification.
     *
     * @param request the parsed request
     * @return the response, or {@code null} for notifications
     */
    public JsonObject handle(JsonObject request) {
        JsonElement id = request.get("id");
        boolean notification = id == null || id.isJsonNull();
        JsonElement methodElement = request.get("method");
        if (methodElement == null || !methodElement.isJsonPrimitive()) {
            return notification ? null : errorResponse(id, -32600, "Invalid Request: method is required");
        }
        String method = methodElement.getAsString();
        if (StringUtils.startsWith(method, "notifications/")) {
            return null;
        }
        try {
            JsonObject result = switch (method) {
                case "initialize" -> initialize(requestParams(request));
                case "ping" -> new JsonObject();
                case "tools/list" -> listTools();
                case "tools/call" -> callTool(requestParams(request));
                case "prompts/list" -> listPrompts();
                case "prompts/get" -> getPrompt(requestParams(request));
                default -> null;
            };
            if (result == null) {
                return notification ? null : errorResponse(id, -32601, "Method not found: " + method);
            }
            return response(id, result);
        } catch (IllegalArgumentException e) {
            return errorResponse(id, -32602, e.getMessage());
        } catch (RuntimeException e) {
            return errorResponse(id, -32603, "Internal error: " + e.getMessage());
        }
    }

    private static JsonObject requestParams(JsonObject request) {
        JsonElement params = request.get("params");
        if (params == null || params.isJsonNull()) {
            return null;
        }
        if (!params.isJsonObject()) {
            throw new IllegalArgumentException("params must be an object");
        }
        return params.getAsJsonObject();
    }

    private static JsonObject initialize(JsonObject params) {
        String requested = params != null && params.has("protocolVersion")
                && params.get("protocolVersion").isJsonPrimitive()
                ? params.get("protocolVersion").getAsString() : "";
        String version = PROTOCOL_VERSIONS.contains(requested) ? requested : LATEST_PROTOCOL_VERSION;

        JsonObject capabilities = new JsonObject();
        capabilities.add("tools", new JsonObject());
        capabilities.add("prompts", new JsonObject());
        JsonObject serverInfo = new JsonObject();
        serverInfo.addProperty("name", SERVER_NAME);
        serverInfo.addProperty("version", SERVER_VERSION);

        JsonObject result = new JsonObject();
        result.addProperty("protocolVersion", version);
        result.add("capabilities", capabilities);
        result.add("serverInfo", serverInfo);
        result.addProperty("instructions",
                "Capture sessions run in isolated Chromium browsers. Use the capture_page_object_workflow prompt or "
                        + "call recorder_plan_inventory and show the plan to the user; only after confirmation call "
                        + "recorder_capture_inventory with the planId. Scoped locators must match exactly one element. "
                        + "Whole-page inventory is never captured implicitly. Use recorder_navigate, recorder_click, "
                        + "recorder_type, recorder_select and recorder_wait_for to reach dialogs, menus or other pages, "
                        + "and recorder_read_events to verify recorded interactions.");
        return result;
    }

    private static JsonObject listTools() {
        JsonObject result = new JsonObject();
        result.add("tools", TOOLS.deepCopy());
        return result;
    }

    private static JsonObject listPrompts() {
        JsonObject result = new JsonObject();
        result.add("prompts", McpPrompts.list());
        return result;
    }

    private static JsonObject getPrompt(JsonObject params) {
        if (params == null) {
            throw new IllegalArgumentException("params are required");
        }
        String name = requireString(params, "name");
        JsonObject arguments = params.has("arguments") && params.get("arguments").isJsonObject()
                ? params.getAsJsonObject("arguments") : new JsonObject();
        return McpPrompts.get(name, arguments);
    }

    private JsonObject callTool(JsonObject params) {
        if (params == null) {
            throw new IllegalArgumentException("params are required");
        }
        String name = requireString(params, "name");
        if (!hasTool(name)) {
            throw new IllegalArgumentException("Unknown tool: " + name);
        }
        JsonObject arguments = params.has("arguments") && params.get("arguments").isJsonObject()
                ? params.getAsJsonObject("arguments") : new JsonObject();
        log.println("[mcp] tool " + name);
        try {
            return toolResponse(execute(name, arguments));
        } catch (ToolException | IllegalArgumentException e) {
            return toolError(e.getMessage());
        } catch (Exception e) {
            return toolError(name + " failed: " + e.getMessage());
        }
    }

    private static boolean hasTool(String name) {
        for (JsonElement element : TOOLS) {
            if (name.equals(element.getAsJsonObject().get("name").getAsString())) {
                return true;
            }
        }
        return false;
    }

    private JsonObject execute(String name, JsonObject arguments) throws IOException {
        return switch (name) {
            case "recorder_start_session" -> startSession(arguments);
            case "recorder_list_sessions" -> listSessions();
            case "recorder_navigate" -> navigate(arguments);
            case "recorder_click" -> click(arguments);
            case "recorder_type" -> type(arguments);
            case "recorder_select" -> select(arguments);
            case "recorder_wait_for" -> waitFor(arguments);
            case "recorder_plan_inventory" -> planInventory(arguments);
            case "recorder_capture_inventory" -> captureInventory(arguments);
            case "recorder_capture_snapshot" -> captureSnapshot(arguments);
            case "recorder_read_events" -> readEvents(arguments);
            case "recorder_pause" -> setPaused(arguments, true);
            case "recorder_resume" -> setPaused(arguments, false);
            case "recorder_stop_session" -> stopSession(arguments);
            case "recorder_generate_page_object" -> generatePageObject(arguments);
            default -> throw new IllegalArgumentException("Unknown tool: " + name);
        };
    }

    private JsonObject startSession(JsonObject arguments) throws IOException {
        String startUrl = requireString(arguments, "startUrl");
        requireHttpUrl(startUrl, "startUrl");
        BrowserType browser = browserType(arguments);
        boolean headless = !arguments.has("headless") || arguments.get("headless").isJsonNull()
                || arguments.get("headless").getAsBoolean();
        Path outputFile = outputFile(arguments);

        CaptureConfig config = CaptureConfig.builder().browser(browser).headless(headless)
                .startUrl(startUrl).outputFile(outputFile).build();
        CaptureSession session = CaptureSession.start(config);
        String sessionId = UUID.randomUUID().toString();
        sessions.put(sessionId, new SessionEntry(session, startUrl, Instant.now()));
        log.println("[mcp] session " + sessionId + " started for " + startUrl);

        JsonObject payload = new JsonObject();
        payload.addProperty("sessionId", sessionId);
        payload.addProperty("startUrl", startUrl);
        payload.addProperty("browser", browser.name().toLowerCase(Locale.ROOT));
        payload.addProperty("headless", headless);
        payload.addProperty("outputFile", session.getOutputFile().toString());
        return payload;
    }

    private JsonObject listSessions() {
        JsonArray array = new JsonArray();
        for (Map.Entry<String, SessionEntry> entry : sessions.entrySet()) {
            SessionEntry sessionEntry = entry.getValue();
            JsonObject item = new JsonObject();
            item.addProperty("sessionId", entry.getKey());
            item.addProperty("startUrl", sessionEntry.startUrl());
            item.addProperty("startedAt", sessionEntry.startedAt().toString());
            item.addProperty("paused", sessionEntry.session().isPaused());
            item.addProperty("outputFile", sessionEntry.session().getOutputFile().toString());
            item.addProperty("currentUrl", currentUrl(sessionEntry.session()));
            array.add(item);
        }
        JsonObject payload = new JsonObject();
        payload.add("sessions", array);
        return payload;
    }

    private JsonObject navigate(JsonObject arguments) {
        String sessionId = requireString(arguments, "sessionId");
        String url = requireString(arguments, "url");
        requireHttpUrl(url, "url");
        CaptureSession session = requireSession(sessionId);
        session.navigate(url);
        JsonObject payload = new JsonObject();
        payload.addProperty("sessionId", sessionId);
        payload.addProperty("url", url);
        payload.addProperty("currentUrl", currentUrl(session));
        payload.addProperty("title", currentTitle(session));
        return payload;
    }

    private JsonObject click(JsonObject arguments) {
        String sessionId = requireString(arguments, "sessionId");
        CaptureLocator locator = requiredLocator(arguments);
        CaptureSession session = requireSession(sessionId);
        WebElement element = requireSingleElement(session, locator, "recorder_click");
        element.click();
        JsonObject payload = new JsonObject();
        payload.addProperty("sessionId", sessionId);
        payload.add("locator", locator.toJson());
        payload.addProperty("clicked", true);
        payload.addProperty("currentUrl", currentUrl(session));
        return payload;
    }

    private JsonObject type(JsonObject arguments) {
        String sessionId = requireString(arguments, "sessionId");
        CaptureLocator locator = requiredLocator(arguments);
        String text = rawString(arguments, "text");
        if (StringUtils.isBlank(text)) {
            throw new IllegalArgumentException("text is required");
        }
        boolean clear = !arguments.has("clear") || arguments.get("clear").isJsonNull()
                || arguments.get("clear").getAsBoolean();
        CaptureSession session = requireSession(sessionId);
        WebElement element = requireSingleElement(session, locator, "recorder_type");
        if (clear) {
            element.clear();
        }
        element.sendKeys(text);
        JsonObject payload = new JsonObject();
        payload.addProperty("sessionId", sessionId);
        payload.add("locator", locator.toJson());
        payload.addProperty("text", text);
        payload.addProperty("cleared", clear);
        payload.addProperty("value", element.getAttribute("value"));
        return payload;
    }

    private JsonObject select(JsonObject arguments) {
        String sessionId = requireString(arguments, "sessionId");
        CaptureLocator locator = requiredLocator(arguments);
        String value = optionalString(arguments, "value");
        String text = optionalString(arguments, "text");
        JsonElement indexElement = arguments.get("index");
        boolean hasIndex = indexElement != null && !indexElement.isJsonNull();
        int provided = (value == null ? 0 : 1) + (text == null ? 0 : 1) + (hasIndex ? 1 : 0);
        if (provided != 1) {
            throw new IllegalArgumentException("exactly one of value, text or index is required");
        }
        int index = 0;
        if (hasIndex) {
            if (!indexElement.isJsonPrimitive() || !indexElement.getAsJsonPrimitive().isNumber()) {
                throw new IllegalArgumentException("index must be an integer");
            }
            index = indexElement.getAsInt();
        }
        CaptureSession session = requireSession(sessionId);
        WebElement element = requireSingleElement(session, locator, "recorder_select");
        Select select = new Select(element);
        if (value != null) {
            select.selectByValue(value);
        } else if (text != null) {
            select.selectByVisibleText(text);
        } else {
            select.selectByIndex(index);
        }
        WebElement selected = select.getFirstSelectedOption();
        JsonObject payload = new JsonObject();
        payload.addProperty("sessionId", sessionId);
        payload.add("locator", locator.toJson());
        payload.addProperty("selectedValue", selected.getAttribute("value"));
        payload.addProperty("selectedText", selected.getText());
        return payload;
    }

    private JsonObject waitFor(JsonObject arguments) {
        String sessionId = requireString(arguments, "sessionId");
        CaptureLocator locator = requiredLocator(arguments);
        String state = optionalString(arguments, "state");
        if (state == null) {
            state = "visible";
        }
        if (!Set.of("present", "visible", "clickable").contains(state)) {
            throw new IllegalArgumentException("state must be present, visible or clickable");
        }
        long timeoutMillis = timeoutMillis(arguments);
        CaptureSession session = requireSession(sessionId);
        long deadline = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(timeoutMillis);
        int lastCount = 0;
        while (true) {
            try {
                List<WebElement> matches = session.getDriver().findElements(locator.toBy());
                lastCount = 0;
                for (WebElement element : matches) {
                    if (matchesState(element, state)) {
                        lastCount++;
                    }
                }
                if (lastCount == 1) {
                    JsonObject payload = new JsonObject();
                    payload.addProperty("sessionId", sessionId);
                    payload.add("locator", locator.toJson());
                    payload.addProperty("state", state);
                    payload.addProperty("matched", 1);
                    return payload;
                }
            } catch (RuntimeException ignored) {
                // the page may still be navigating; retry until the deadline
            }
            if (System.nanoTime() >= deadline) {
                break;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new ToolException("recorder_wait_for was interrupted");
            }
        }
        throw new ToolException("Timed out after " + timeoutMillis + "ms waiting for " + describeScope(locator)
                + " to be " + state + " (matched " + lastCount + ")");
    }

    private static boolean matchesState(WebElement element, String state) {
        return switch (state) {
            case "present" -> true;
            case "visible" -> element.isDisplayed();
            case "clickable" -> element.isDisplayed() && element.isEnabled();
            default -> false;
        };
    }

    private static long timeoutMillis(JsonObject arguments) {
        JsonElement element = arguments.get("timeoutMillis");
        if (element == null || element.isJsonNull()) {
            return DEFAULT_WAIT_TIMEOUT_MILLIS;
        }
        if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isNumber()) {
            throw new IllegalArgumentException("timeoutMillis must be a number");
        }
        long value = element.getAsLong();
        if (value < 0 || value > MAX_WAIT_TIMEOUT_MILLIS) {
            throw new IllegalArgumentException("timeoutMillis must be between 0 and " + MAX_WAIT_TIMEOUT_MILLIS);
        }
        return value;
    }

    private static WebElement requireSingleElement(CaptureSession session, CaptureLocator locator, String action) {
        List<WebElement> matches;
        try {
            matches = session.getDriver().findElements(locator.toBy());
        } catch (RuntimeException e) {
            throw new ToolException(action + ": failed to find " + describeScope(locator) + ": " + e.getMessage());
        }
        if (matches.isEmpty()) {
            throw new ToolException(action + ": no element matches " + describeScope(locator));
        }
        if (matches.size() > 1) {
            throw new ToolException(action + ": " + matches.size() + " elements match " + describeScope(locator)
                    + "; the locator must match exactly one element");
        }
        return matches.get(0);
    }

    private static void validateScopeMatchesSingle(CaptureSession session, CaptureLocator scope) {
        int matches;
        try {
            matches = session.getDriver().findElements(scope.toBy()).size();
        } catch (RuntimeException e) {
            throw new ToolException("recorder_plan_inventory: scope " + describeScope(scope)
                    + " could not be evaluated: " + e.getMessage());
        }
        if (matches == 0) {
            throw new ToolException("recorder_plan_inventory: no element matches " + describeScope(scope)
                    + "; adjust the locator before planning");
        }
        if (matches > 1) {
            throw new ToolException("recorder_plan_inventory: " + matches + " elements match " + describeScope(scope)
                    + "; the locator must match exactly one element");
        }
    }

    private static String scopeEmptyNote(CaptureSession session, CaptureLocator scope) {
        if (scope == null) {
            return "No visible controls were captured; the page may still be loading.";
        }
        String label = describeScope(scope);
        try {
            List<WebElement> matches = session.getDriver().findElements(scope.toBy());
            if (matches.isEmpty()) {
                return "Scope " + label + " matched no element at capture time; the page may have changed or navigated.";
            }
            if (matches.size() > 1) {
                return "Scope " + label + " matched " + matches.size()
                        + " elements at capture time; the locator must match exactly one element.";
            }
            WebElement element = matches.get(0);
            if (!element.isDisplayed()) {
                return "Scope " + label + " matched one element, but it is hidden; no visible controls were captured.";
            }
            return "Scope " + label + " matched one visible element, but it contained no visible controls.";
        } catch (RuntimeException e) {
            return "Scope " + label
                    + " could not be evaluated at capture time; the element may be stale or the page is navigating.";
        }
    }

    private JsonObject planInventory(JsonObject arguments) {
        String sessionId = requireString(arguments, "sessionId");
        CaptureLocator scope = optionalScope(arguments);
        CaptureSession session = requireSession(sessionId);
        if (scope != null) {
            validateScopeMatchesSingle(session, scope);
        }
        purgeExpiredPlans();
        String planId = UUID.randomUUID().toString();
        plans.put(planId, new PendingPlan(sessionId, scope, System.currentTimeMillis()));

        JsonObject payload = new JsonObject();
        payload.addProperty("planId", planId);
        payload.addProperty("sessionId", sessionId);
        payload.add("scope", scope == null ? JsonNull.INSTANCE : scope.toJson());
        payload.addProperty("description", describeScope(scope));
        payload.addProperty("requiresConfirmation", !autoConfirm);
        payload.addProperty("expiresInSeconds", TimeUnit.MILLISECONDS.toSeconds(PLAN_TTL_MILLIS));
        return payload;
    }

    private JsonObject captureInventory(JsonObject arguments) throws IOException {
        String planId = optionalString(arguments, "planId");
        PendingPlan plan = null;
        if (planId != null) {
            purgeExpiredPlans();
            plan = plans.remove(planId);
            if (plan == null) {
                throw new ToolException("Unknown or expired planId; call recorder_plan_inventory again");
            }
        } else if (!autoConfirm) {
            throw new ToolException("planId is required: call recorder_plan_inventory and confirm the plan with "
                    + "the user first, or start the server with --auto-confirm");
        }
        String sessionId = plan != null ? plan.sessionId() : requireString(arguments, "sessionId");
        CaptureLocator scope = plan != null ? plan.scope() : optionalScope(arguments);
        int limit = boundedInt(arguments, "limit", DEFAULT_INVENTORY_LIMIT, 1, MAX_RESULT_LIMIT);
        CaptureSession session = requireSession(sessionId);

        List<JsonObject> events = scope == null
                ? session.captureInventory()
                : session.captureInventory(scope);
        log.println("[mcp] " + (scope == null ? "whole-page" : "scoped (" + describeScope(scope) + ")")
                + " inventory captured: " + events.size() + " event(s)");

        int controls = 0;
        int states = 0;
        for (JsonObject event : events) {
            if (event.has("element") && event.get("element").isJsonObject()) {
                controls++;
            } else {
                states++;
            }
        }
        int returned = Math.min(events.size(), limit);
        JsonArray array = new JsonArray();
        for (int index = 0; index < returned; index++) {
            array.add(events.get(index));
        }

        JsonObject summary = new JsonObject();
        summary.addProperty("controls", controls);
        summary.addProperty("states", states);
        JsonObject payload = new JsonObject();
        payload.addProperty("sessionId", sessionId);
        payload.add("scope", scope == null ? JsonNull.INSTANCE : scope.toJson());
        payload.addProperty("count", events.size());
        payload.addProperty("returned", returned);
        payload.addProperty("truncated", events.size() > returned);
        payload.add("summary", summary);
        payload.add("events", array);
        if (events.isEmpty()) {
            payload.addProperty("note", scope == null
                    ? "No visible controls were captured; the page may still be loading."
                    : scopeEmptyNote(session, scope));
        }
        return payload;
    }

    private JsonObject captureSnapshot(JsonObject arguments) throws IOException {
        String sessionId = requireString(arguments, "sessionId");
        CaptureSession session = requireSession(sessionId);
        JsonObject event = session.captureSnapshot();
        JsonObject payload = new JsonObject();
        payload.addProperty("sessionId", sessionId);
        payload.add("event", event);
        return payload;
    }

    private JsonObject readEvents(JsonObject arguments) throws IOException {
        String sessionId = optionalString(arguments, "sessionId");
        String logFileValue = optionalString(arguments, "logFile");
        Path logFile;
        if (logFileValue != null) {
            logFile = Path.of(logFileValue).toAbsolutePath();
        } else if (sessionId != null) {
            logFile = requireSession(sessionId).getOutputFile().toAbsolutePath();
        } else {
            throw new IllegalArgumentException("sessionId or logFile is required");
        }
        if (!Files.isRegularFile(logFile)) {
            throw new ToolException("Capture log not found: " + logFile);
        }
        Set<String> types = eventTypes(arguments);
        int offset = boundedInt(arguments, "offset", 0, 0, Integer.MAX_VALUE);
        int limit = boundedInt(arguments, "limit", DEFAULT_READ_LIMIT, 1, MAX_RESULT_LIMIT);

        List<JsonObject> matched = new ArrayList<>();
        Map<String, Integer> counts = new LinkedHashMap<>();
        int total = 0;
        int malformed = 0;
        try (BufferedReader reader = Files.newBufferedReader(logFile, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (StringUtils.isBlank(line)) {
                    continue;
                }
                JsonElement tree;
                try {
                    tree = JsonParser.parseString(line);
                } catch (RuntimeException e) {
                    malformed++;
                    continue;
                }
                if (!tree.isJsonObject()) {
                    malformed++;
                    continue;
                }
                JsonObject event = tree.getAsJsonObject();
                total++;
                String type = event.has("type") && event.get("type").isJsonPrimitive()
                        ? event.get("type").getAsString() : "unknown";
                counts.merge(type, 1, Integer::sum);
                if (types.isEmpty() || types.contains(type)) {
                    matched.add(event);
                }
            }
        }
        int from = Math.min(offset, matched.size());
        int to = Math.min(matched.size(), from + limit);
        JsonArray events = new JsonArray();
        for (int index = from; index < to; index++) {
            events.add(matched.get(index));
        }
        JsonObject countPayload = new JsonObject();
        counts.forEach(countPayload::addProperty);

        JsonObject payload = new JsonObject();
        payload.addProperty("logFile", logFile.toString());
        payload.addProperty("total", total);
        payload.addProperty("matched", matched.size());
        payload.addProperty("offset", offset);
        payload.addProperty("limit", limit);
        payload.addProperty("returned", to - from);
        payload.addProperty("truncated", matched.size() > to);
        payload.addProperty("malformed", malformed);
        payload.add("counts", countPayload);
        payload.add("events", events);
        return payload;
    }

    private JsonObject setPaused(JsonObject arguments, boolean paused) {
        String sessionId = requireString(arguments, "sessionId");
        CaptureSession session = requireSession(sessionId);
        session.setPaused(paused);
        JsonObject payload = new JsonObject();
        payload.addProperty("sessionId", sessionId);
        payload.addProperty("paused", paused);
        return payload;
    }

    private JsonObject stopSession(JsonObject arguments) {
        String sessionId = requireString(arguments, "sessionId");
        SessionEntry entry = sessions.remove(sessionId);
        if (entry == null) {
            throw new ToolException("Unknown sessionId: " + sessionId);
        }
        Path outputFile = entry.session().getOutputFile();
        entry.session().close();
        log.println("[mcp] session " + sessionId + " stopped");

        JsonObject payload = new JsonObject();
        payload.addProperty("sessionId", sessionId);
        payload.addProperty("outputFile", outputFile.toString());
        payload.addProperty("stopped", true);
        return payload;
    }

    private JsonObject generatePageObject(JsonObject arguments) throws IOException {
        Path logFile = Path.of(requireString(arguments, "logFile")).toAbsolutePath();
        if (!Files.isRegularFile(logFile)) {
            throw new ToolException("Capture log not found: " + logFile);
        }
        String frameworkName = optionalString(arguments, "framework");
        ComponentFramework framework = frameworkName == null
                ? ComponentFramework.HTML : parseFramework(frameworkName);
        MuiVersion muiVersion = parseMuiVersion(arguments);
        String basePackage = optionalString(arguments, "basePackage");
        if (basePackage == null) {
            basePackage = RecorderConfig.DEFAULT_BASE_PACKAGE;
        }
        if (!isValidJavaPackage(basePackage)) {
            throw new IllegalArgumentException("basePackage must be a valid Java package name");
        }
        String outputDirValue = optionalString(arguments, "outputDir");
        Path outputDir = outputDirValue == null
                ? logFile.getParent().resolve("pageobjects")
                : Path.of(outputDirValue).toAbsolutePath();

        RecorderConfig config = RecorderConfig.builder().framework(framework).muiVersion(muiVersion)
                .outputDir(outputDir).basePackage(basePackage).build();
        List<Path> files = new CaptureLogCodeGenerator().generate(logFile, config);
        if (files.isEmpty()) {
            throw new ToolException("No page objects were generated from " + logFile);
        }

        JsonArray sources = new JsonArray();
        for (Path file : files) {
            JsonObject source = new JsonObject();
            source.addProperty("file", file.toString());
            source.addProperty("content", Files.readString(file));
            sources.add(source);
        }
        JsonObject payload = new JsonObject();
        payload.addProperty("logFile", logFile.toString());
        payload.addProperty("framework", framework.name());
        payload.addProperty("muiVersion", muiVersion.name());
        payload.addProperty("basePackage", basePackage);
        payload.addProperty("outputDir", outputDir.toString());
        JsonArray paths = new JsonArray();
        files.forEach(path -> paths.add(path.toString()));
        payload.add("files", paths);
        payload.add("sources", sources);
        return payload;
    }

    private CaptureSession requireSession(String sessionId) {
        SessionEntry entry = sessions.get(sessionId);
        if (entry == null) {
            throw new ToolException("Unknown sessionId: " + sessionId);
        }
        return entry.session();
    }

    private static CaptureLocator requiredLocator(JsonObject arguments) {
        JsonElement element = arguments.get("locator");
        if (element == null || element.isJsonNull()) {
            throw new IllegalArgumentException("locator is required");
        }
        return parseLocator(element, "locator");
    }

    private static CaptureLocator optionalScope(JsonObject arguments) {
        JsonElement element = arguments.get("scope");
        if (element == null || element.isJsonNull()) {
            return null;
        }
        return parseLocator(element, "scope");
    }

    private static CaptureLocator parseLocator(JsonElement element, String member) {
        if (!element.isJsonObject()) {
            throw new IllegalArgumentException(member + " must be an object with type and value");
        }
        JsonObject locator = element.getAsJsonObject();
        return CaptureLocator.of(requireString(locator, "type"), requireString(locator, "value"));
    }

    private void purgeExpiredPlans() {
        long cutoff = System.currentTimeMillis() - PLAN_TTL_MILLIS;
        plans.entrySet().removeIf(entry -> entry.getValue().createdAtMillis() < cutoff);
    }

    private Path outputFile(JsonObject arguments) throws IOException {
        String value = optionalString(arguments, "outputFile");
        if (value == null) {
            return createDefaultOutputFile();
        }
        Path outputFile = Path.of(value).toAbsolutePath();
        if (outputFile.getParent() != null) {
            Files.createDirectories(outputFile.getParent());
        }
        return outputFile;
    }

    private static Path createDefaultOutputFile() throws IOException {
        // Default capture logs live in the user's private home directory, never in a shared temp directory.
        Path directory = Path.of(System.getProperty("user.home"), ".hamster-recorder", "logs");
        Files.createDirectories(directory);
        return Files.createTempFile(directory, "hamster-recorder-", ".jsonl");
    }

    private static boolean isValidJavaPackage(String value) {
        if (StringUtils.isEmpty(value)) {
            return false;
        }
        for (String segment : value.split("\\.", -1)) {
            if (!JAVA_PACKAGE_SEGMENT.matcher(segment).matches()) {
                return false;
            }
        }
        return true;
    }

    private static BrowserType browserType(JsonObject arguments) {
        String value = optionalString(arguments, "browser");
        if (value == null) {
            return BrowserType.CHROME;
        }
        if (CI.equals(value, "chrome")) {
            return BrowserType.CHROME;
        }
        if (CI.equals(value, "edge")) {
            return BrowserType.EDGE;
        }
        throw new IllegalArgumentException("browser must be chrome or edge");
    }

    private static ComponentFramework parseFramework(String name) {
        ComponentFramework framework;
        try {
            framework = ComponentFramework.of(name);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("framework must be HTML, MUI, MAT or MAT_NON_MDC");
        }
        if (framework == ComponentFramework.ANTD) {
            throw new IllegalArgumentException("framework ANTD is reserved and not supported yet");
        }
        return framework;
    }

    private static MuiVersion parseMuiVersion(JsonObject arguments) {
        String value = optionalString(arguments, "muiVersion");
        if (value == null || CI.equals(value, "V4")) {
            return MuiVersion.V4;
        }
        if (CI.equals(value, "V5")) {
            return MuiVersion.V5;
        }
        throw new IllegalArgumentException("muiVersion must be V4 or V5");
    }

    private static int boundedInt(JsonObject arguments, String member, int fallback, int minimum, int maximum) {
        JsonElement element = arguments.get(member);
        if (element == null || element.isJsonNull()) {
            return fallback;
        }
        if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isNumber()) {
            throw new IllegalArgumentException(member + " must be an integer");
        }
        int value;
        try {
            value = element.getAsInt();
        } catch (RuntimeException e) {
            throw new IllegalArgumentException(member + " must be an integer");
        }
        if (value < minimum || value > maximum) {
            throw new IllegalArgumentException(member + " must be between " + minimum + " and " + maximum);
        }
        return value;
    }

    private static Set<String> eventTypes(JsonObject arguments) {
        JsonElement element = arguments.get("types");
        if (element == null || element.isJsonNull()) {
            return Set.of();
        }
        if (!element.isJsonArray()) {
            throw new IllegalArgumentException("types must be an array of event types");
        }
        Set<String> types = new LinkedHashSet<>();
        for (JsonElement item : element.getAsJsonArray()) {
            if (!item.isJsonPrimitive()) {
                throw new IllegalArgumentException("types must be an array of event types");
            }
            String value = StringUtils.strip(item.getAsString());
            if (StringUtils.isNotBlank(value)) {
                types.add(value);
            }
        }
        return types;
    }

    private static void requireHttpUrl(String url, String field) {
        URI uri;
        try {
            uri = URI.create(url);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(field + " must be a valid http(s) URL");
        }
        String scheme = uri.getScheme();
        if (!CI.equals("http", scheme) && !CI.equals("https", scheme)) {
            throw new IllegalArgumentException(field + " must be a valid http(s) URL");
        }
    }

    private static String currentTitle(CaptureSession session) {
        try {
            return session.getDriver().getTitle();
        } catch (RuntimeException e) {
            return "";
        }
    }

    private static String currentUrl(CaptureSession session) {
        try {
            return session.getDriver().getCurrentUrl();
        } catch (RuntimeException e) {
            return "";
        }
    }

    private static String describeScope(CaptureLocator scope) {
        return scope == null ? "whole page" : scope.getType() + "=" + scope.getValue();
    }

    private static String requireString(JsonObject owner, String member) {
        String value = optionalString(owner, member);
        if (value == null) {
            throw new IllegalArgumentException(member + " is required");
        }
        return value;
    }

    private static String optionalString(JsonObject owner, String member) {
        JsonElement element = owner.get(member);
        if (element == null || element.isJsonNull() || !element.isJsonPrimitive()) {
            return null;
        }
        String value = StringUtils.strip(element.getAsString());
        return StringUtils.isBlank(value) ? null : value;
    }

    private static String rawString(JsonObject owner, String member) {
        JsonElement element = owner.get(member);
        if (element == null || element.isJsonNull() || !element.isJsonPrimitive()) {
            return "";
        }
        return element.getAsString();
    }

    private static JsonObject response(JsonElement id, JsonObject result) {
        JsonObject response = new JsonObject();
        response.addProperty("jsonrpc", "2.0");
        response.add("id", id == null ? JsonNull.INSTANCE : id);
        response.add("result", result);
        return response;
    }

    private static JsonObject errorResponse(JsonElement id, int code, String message) {
        JsonObject error = new JsonObject();
        error.addProperty("code", code);
        error.addProperty("message", message);
        JsonObject response = new JsonObject();
        response.addProperty("jsonrpc", "2.0");
        response.add("id", id == null ? JsonNull.INSTANCE : id);
        response.add("error", error);
        return response;
    }

    private static JsonObject toolResponse(JsonObject payload) {
        return toolResult(GSON.toJson(payload), false);
    }

    private static JsonObject toolError(String message) {
        return toolResult(message == null ? "tool failed" : message, true);
    }

    private static JsonObject toolResult(String text, boolean error) {
        JsonObject content = new JsonObject();
        content.addProperty("type", "text");
        content.addProperty("text", text);
        JsonArray array = new JsonArray();
        array.add(content);
        JsonObject result = new JsonObject();
        result.add("content", array);
        result.addProperty("isError", error);
        return result;
    }

    private static void write(BufferedWriter writer, JsonObject message) throws IOException {
        writer.write(GSON.toJson(message));
        writer.newLine();
        writer.flush();
    }

    private static String loadVersion() {
        try (InputStream stream = McpServer.class.getResourceAsStream("version.properties")) {
            if (stream != null) {
                Properties properties = new Properties();
                properties.load(stream);
                String version = StringUtils.strip(properties.getProperty("version"));
                if (StringUtils.isNotBlank(version) && !version.contains("${")) {
                    return version;
                }
            }
        } catch (IOException e) {
            // fall through to the development marker
        }
        return "development";
    }

    @Override
    public void close() {
        for (String sessionId : sessions.keySet()) {
            SessionEntry entry = sessions.remove(sessionId);
            if (entry == null) {
                continue;
            }
            try {
                entry.session().close();
            } catch (RuntimeException e) {
                log.println("[mcp] failed to close session " + sessionId + ": " + e.getMessage());
            }
        }
    }

    private record SessionEntry(CaptureSession session, String startUrl, Instant startedAt) {
    }

    private record PendingPlan(String sessionId, CaptureLocator scope, long createdAtMillis) {
    }

    private static final class ToolException extends RuntimeException {

        private static final long serialVersionUID = 1L;

        private ToolException(String message) {
            super(message);
        }
    }
}
