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
