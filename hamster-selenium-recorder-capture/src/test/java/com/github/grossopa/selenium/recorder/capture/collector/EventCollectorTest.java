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
        assertEquals(2, header.get("schemaVersion").getAsInt());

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
}