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
package com.github.grossopa.selenium.recorder.codegen.capture;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static java.util.Objects.requireNonNull;

/**
 * Reads the versioned JSONL produced by the {@code hamster-selenium-recorder-capture} module into a
 * {@link CaptureLog}. The session header line is parsed for validation and session attributes, every other line is
 * converted into a {@link CaptureEvent}.
 *
 * <p>Schema version 1 logs without state anchors and schema version 2 logs with {@code state}/{@code stateHint}
 * members are both accepted. Schema version 3 adds the {@code classes} member of captured elements; it is optional
 * and older logs simply yield no component detection. Schema version 4 adds the {@code ancestors} member with the
 * locator candidates of the class-carrying ancestors, so components detected on an ancestor can be located at that
 * ancestor instead of the clicked leaf. Schema version 5 adds the optional {@code testId} member of captured
 * elements and state anchors, used for unique field and state naming, and accepts {@code inventory} events that list
 * page controls without requiring an interaction.</p>
 *
 * @author Jack Yin
 * @since 1.19
 * @see CaptureLog
 */
public final class CaptureLogReader {

    /**
     * The current schema version written by the capture module.
     */
    public static final int SCHEMA_VERSION = 5;

    /**
     * The oldest schema version still supported by this reader.
     */
    public static final int MIN_SCHEMA_VERSION = 1;

    private static final String TYPE_SESSION = "session";

    private CaptureLogReader() {
        throw new AssertionError();
    }

    /**
     * Reads the given JSONL capture log file.
     *
     * @param file the JSONL file written by the capture collector
     * @return the parsed capture log
     * @throws IOException when the file cannot be read
     * @throws IllegalArgumentException when a line is not valid JSON or the schema version is not supported
     */
    public static CaptureLog read(Path file) throws IOException {
        requireNonNull(file, "file is required");
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        String browser = null;
        String startUrl = null;
        List<CaptureEvent> events = new ArrayList<>();
        boolean headerSeen = false;
        for (int index = 0; index < lines.size(); index++) {
            String line = lines.get(index).strip();
            if (line.isEmpty()) {
                continue;
            }
            JsonObject json = parse(line, index + 1);
            String type = getString(json, "type");
            if (TYPE_SESSION.equals(type)) {
                if (!headerSeen) {
                    validateSchemaVersion(json, index + 1);
                    browser = getString(json, "browser");
                    startUrl = getString(json, "startUrl");
                    headerSeen = true;
                }
                continue;
            }
            if (type != null) {
                events.add(toEvent(json, type));
            }
        }
        return new CaptureLog(browser, startUrl, events);
    }

    private static JsonObject parse(String line, int lineNumber) {
        try {
            return JsonParser.parseString(line).getAsJsonObject();
        } catch (JsonSyntaxException | IllegalStateException | UnsupportedOperationException e) {
            throw new IllegalArgumentException("Malformed capture log line " + lineNumber, e);
        }
    }

    private static void validateSchemaVersion(JsonObject json, int lineNumber) {
        JsonElement version = json.get("schemaVersion");
        if (version == null || version.isJsonNull()) {
            return;
        }
        int schemaVersion;
        try {
            schemaVersion = version.getAsInt();
        } catch (RuntimeException e) {
            throw new IllegalArgumentException(
                    "Malformed capture log schema version at line " + lineNumber, e);
        }
        if (schemaVersion < MIN_SCHEMA_VERSION || schemaVersion > SCHEMA_VERSION) {
            throw new IllegalArgumentException(
                    "Unsupported capture log schema version " + schemaVersion + " at line " + lineNumber);
        }
    }

    private static CaptureEvent toEvent(JsonObject json, String type) {
        long timestamp = json.has("timestamp") && !json.get("timestamp").isJsonNull()
                ? json.get("timestamp").getAsLong() : 0L;
        return new CaptureEvent(type, timestamp, getString(json, "url"), getString(json, "frameUrl"),
                toElement(json), toState(json, "state"), toState(json, "stateHint"),
                getString(json, "value"), getChecked(json), getInteger(json, "button"));
    }

    // Older capture agents recorded checked for text inputs as well; only checkable elements keep it so replay
    // never mistakes a text change for a checkbox toggle.
    private static Boolean getChecked(JsonObject json) {
        if (!isCheckableElement(json)) {
            return null;
        }
        JsonElement checked = json.get("checked");
        return checked != null && checked.isJsonPrimitive() && checked.getAsJsonPrimitive().isBoolean()
                ? checked.getAsBoolean() : null;
    }

    private static boolean isCheckableElement(JsonObject json) {
        JsonElement elementJson = json.get("element");
        if (elementJson == null || !elementJson.isJsonObject()) {
            return false;
        }
        String elementType = getString(elementJson.getAsJsonObject(), "type");
        return "checkbox".equalsIgnoreCase(elementType) || "radio".equalsIgnoreCase(elementType);
    }

    private static Integer getInteger(JsonObject json, String member) {
        JsonElement value = json.get(member);
        return value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber()
                ? value.getAsInt() : null;
    }

    private static CaptureState toState(JsonObject json, String member) {
        JsonElement stateJson = json.get(member);
        if (stateJson == null || !stateJson.isJsonObject()) {
            return null;
        }
        JsonObject state = stateJson.getAsJsonObject();
        return new CaptureState(getString(state, "tag"), getString(state, "id"), getString(state, "testId"),
                getString(state, "role"), getString(state, "ariaLabel"), toLocators(state));
    }

    private static CaptureElement toElement(JsonObject json) {
        JsonElement elementJson = json.get("element");
        if (elementJson == null || !elementJson.isJsonObject()) {
            return null;
        }
        JsonObject element = elementJson.getAsJsonObject();
        return new CaptureElement(getString(element, "tag"), getString(element, "id"), getString(element, "name"),
                getString(element, "testId"), getString(element, "text"), toStringList(element, "classes"),
                toAncestors(element), toLocators(element));
    }

    private static List<CaptureAncestor> toAncestors(JsonObject element) {
        List<CaptureAncestor> ancestors = new ArrayList<>();
        JsonElement ancestorJson = element.get("ancestors");
        if (ancestorJson == null || !ancestorJson.isJsonArray()) {
            return ancestors;
        }
        for (JsonElement candidate : ancestorJson.getAsJsonArray()) {
            if (!candidate.isJsonObject()) {
                continue;
            }
            JsonObject ancestor = candidate.getAsJsonObject();
            ancestors.add(new CaptureAncestor(getString(ancestor, "tag"), toLocators(ancestor)));
        }
        return ancestors;
    }

    private static List<String> toStringList(JsonObject json, String member) {
        List<String> values = new ArrayList<>();
        JsonElement array = json.get(member);
        if (array == null || !array.isJsonArray()) {
            return values;
        }
        for (JsonElement value : array.getAsJsonArray()) {
            if (value.isJsonPrimitive()) {
                values.add(value.getAsString());
            }
        }
        return values;
    }

    private static List<CaptureLocator> toLocators(JsonObject container) {
        List<CaptureLocator> locators = new ArrayList<>();
        JsonElement locatorJson = container.get("locators");
        if (locatorJson == null || !locatorJson.isJsonArray()) {
            return locators;
        }
        JsonArray array = locatorJson.getAsJsonArray();
        for (JsonElement candidate : array) {
            if (!candidate.isJsonObject()) {
                continue;
            }
            JsonObject locator = candidate.getAsJsonObject();
            String type = getString(locator, "type");
            String value = getString(locator, "value");
            if (type != null && value != null) {
                locators.add(new CaptureLocator(type, value));
            }
        }
        return locators;
    }

    private static String getString(JsonObject json, String member) {
        JsonElement value = json.get(member);
        return value != null && value.isJsonPrimitive() ? value.getAsString() : null;
    }
}
