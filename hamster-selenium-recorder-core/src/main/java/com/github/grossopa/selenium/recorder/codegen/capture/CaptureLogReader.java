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
 * members are both accepted.</p>
 *
 * @author Jack Yin
 * @since 1.19
 * @see CaptureLog
 */
public final class CaptureLogReader {

    /**
     * The current schema version written by the capture module.
     */
    public static final int SCHEMA_VERSION = 2;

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
        int schemaVersion = version.getAsInt();
        if (schemaVersion < MIN_SCHEMA_VERSION || schemaVersion > SCHEMA_VERSION) {
            throw new IllegalArgumentException(
                    "Unsupported capture log schema version " + schemaVersion + " at line " + lineNumber);
        }
    }

    private static CaptureEvent toEvent(JsonObject json, String type) {
        long timestamp = json.has("timestamp") && !json.get("timestamp").isJsonNull()
                ? json.get("timestamp").getAsLong() : 0L;
        return new CaptureEvent(type, timestamp, getString(json, "url"), getString(json, "frameUrl"),
                toElement(json), toState(json, "state"), toState(json, "stateHint"));
    }

    private static CaptureState toState(JsonObject json, String member) {
        JsonElement stateJson = json.get(member);
        if (stateJson == null || !stateJson.isJsonObject()) {
            return null;
        }
        JsonObject state = stateJson.getAsJsonObject();
        return new CaptureState(getString(state, "tag"), getString(state, "id"), getString(state, "role"),
                getString(state, "ariaLabel"), toLocators(state));
    }

    private static CaptureElement toElement(JsonObject json) {
        JsonElement elementJson = json.get("element");
        if (elementJson == null || !elementJson.isJsonObject()) {
            return null;
        }
        JsonObject element = elementJson.getAsJsonObject();
        return new CaptureElement(getString(element, "tag"), getString(element, "id"), getString(element, "name"),
                getString(element, "text"), toLocators(element));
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
        return value != null && !value.isJsonNull() ? value.getAsString() : null;
    }
}
