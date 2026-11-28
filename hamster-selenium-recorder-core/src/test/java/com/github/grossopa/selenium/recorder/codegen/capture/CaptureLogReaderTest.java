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

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for {@link CaptureLogReader}.
 *
 * @author Jack Yin
 * @since 1.19
 */
class CaptureLogReaderTest {

    private static final String LOG = """
            {"type":"session","schemaVersion":1,"browser":"chrome","headless":true,"startUrl":"https://example.com/"}
            {"type":"navigate","timestamp":1000,"url":"https://example.com/","element":null,"value":"https://example.com/","seq":1,"frameUrl":"https://example.com/"}
            {"type":"click","timestamp":2000,"url":"https://example.com/","element":{"tag":"input","id":"q","name":"q","text":null,"locators":[{"type":"css","value":"#q"},{"type":"cssPath","value":"form > input"}]},"value":null,"seq":2,"frameUrl":"https://example.com/"}
            {"type":"input","timestamp":3000,"url":"https://example.com/","element":{"tag":"input","id":"q","name":"q","text":null,"locators":[{"type":"css","value":"#q"}]},"value":"Jack","seq":3,"frameUrl":"https://example.com/"}
            """;

    private static final String LOG_V2 = """
            {"type":"session","schemaVersion":2,"browser":"edge","headless":true,"startUrl":"https://example.com/"}
            {"type":"click","timestamp":2000,"url":"https://example.com/","element":{"tag":"button","id":"open","locators":[{"type":"css","value":"#open"}]},"value":null,"seq":1,"frameUrl":"https://example.com/"}
            {"type":"state","timestamp":2500,"url":"https://example.com/","element":null,"value":null,"state":{"tag":"div","id":"smoke-dialog","role":"dialog","ariaLabel":"Smoke Dialog","locators":[{"type":"css","value":"#smoke-dialog"},{"type":"cssPath","value":"#smoke-dialog"}]},"seq":2,"frameUrl":"https://example.com/"}
            {"type":"input","timestamp":3000,"url":"https://example.com/","element":{"tag":"input","id":"note","locators":[{"type":"css","value":"#note"}]},"value":"hello","stateHint":{"tag":"div","id":"smoke-dialog","role":"dialog","ariaLabel":null,"locators":[{"type":"css","value":"#smoke-dialog"}]},"seq":3,"frameUrl":"https://example.com/"}
            {"type":"state","timestamp":4000,"url":"https://example.com/","element":null,"value":null,"state":null,"seq":4,"frameUrl":"https://example.com/"}
            """;

    @TempDir
    Path tempDir;

    @Test
    void readsHeaderAndEvents() throws Exception {
        CaptureLog log = CaptureLogReader.read(write("capture.jsonl", LOG));

        assertEquals("chrome", log.getBrowser());
        assertEquals("https://example.com/", log.getStartUrl());
        List<CaptureEvent> events = log.getEvents();
        assertEquals(3, events.size());

        CaptureEvent navigate = events.get(0);
        assertEquals("navigate", navigate.getType());
        assertEquals(1000L, navigate.getTimestamp());
        assertNull(navigate.getElement());

        CaptureEvent click = events.get(1);
        assertEquals("click", click.getType());
        assertEquals("https://example.com/", click.getFrameUrl());
        CaptureElement element = click.getElement();
        assertEquals("input", element.getTag());
        assertEquals("q", element.getId());
        assertEquals("q", element.getName());
        assertEquals(2, element.getLocators().size());
        assertEquals("css", element.getLocators().get(0).getType());
        assertEquals("#q", element.getLocators().get(0).getValue());
        assertEquals("cssPath", element.getLocators().get(1).getType());
    }

    @Test
    void ignoresBlankLinesAndMissingHeader() throws Exception {
        String log = "\n"
                + "{\"type\":\"click\",\"timestamp\":5,\"url\":\"https://example.com/\","
                + "\"element\":{\"tag\":\"button\",\"locators\":[{\"type\":\"css\",\"value\":\"#go\"}]}}\n";
        CaptureLog captureLog = CaptureLogReader.read(write("headerless.jsonl", log));

        assertNull(captureLog.getBrowser());
        assertEquals(1, captureLog.getEvents().size());
        assertEquals(1, captureLog.getEvents().get(0).getElement().getLocators().size());
    }

    @Test
    void readsStateAnchorsFromSchemaVersionTwo() throws Exception {
        CaptureLog log = CaptureLogReader.read(write("capture-v2.jsonl", LOG_V2));

        assertEquals("edge", log.getBrowser());
        List<CaptureEvent> events = log.getEvents();
        assertEquals(4, events.size());

        CaptureEvent stateOpened = events.get(1);
        assertEquals("state", stateOpened.getType());
        assertNull(stateOpened.getStateHint());
        CaptureState state = stateOpened.getState();
        assertEquals("div", state.getTag());
        assertEquals("smoke-dialog", state.getId());
        assertEquals("dialog", state.getRole());
        assertEquals("Smoke Dialog", state.getAriaLabel());
        assertEquals("css", state.getLocators().get(0).getType());
        assertEquals("#smoke-dialog", state.getLocators().get(0).getValue());

        CaptureEvent input = events.get(2);
        assertNull(input.getState());
        assertEquals("smoke-dialog", input.getStateHint().getId());

        CaptureEvent stateClosed = events.get(3);
        assertEquals("state", stateClosed.getType());
        assertNull(stateClosed.getState());
    }

    @Test
    void rejectsUnsupportedSchemaVersion() throws Exception {
        Path file = write("v3.jsonl", "{\"type\":\"session\",\"schemaVersion\":3}\n");
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> CaptureLogReader.read(file));
        assertTrue(exception.getMessage().contains("schema version"));
    }

    @Test
    void rejectsMalformedLine() throws Exception {
        Path file = write("broken.jsonl", "not-json\n");
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> CaptureLogReader.read(file));
        assertTrue(exception.getMessage().contains("line 1"));
    }

    private Path write(String fileName, String content) throws Exception {
        Path file = tempDir.resolve(fileName);
        Files.writeString(file, content);
        return file;
    }
}
