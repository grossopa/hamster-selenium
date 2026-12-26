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
package com.github.grossopa.selenium.recorder.cli;

import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.recorder.config.ComponentFramework;
import com.github.grossopa.selenium.recorder.model.DetectedComponent;
import com.github.grossopa.selenium.recorder.model.LocatorCandidate;
import com.github.grossopa.selenium.recorder.model.LocatorType;
import com.github.grossopa.selenium.recorder.model.PageElementModel;
import com.github.grossopa.selenium.recorder.model.PageModel;
import com.github.grossopa.selenium.recorder.model.ScannedElement;
import com.github.grossopa.selenium.recorder.page.ContextPathPageStrategy;
import com.github.grossopa.selenium.recorder.session.RecorderSession;
import org.jline.reader.EndOfFileException;
import org.jline.reader.LineReader;
import org.jline.reader.UserInterruptException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests for {@link Repl}
 *
 * @author Jack Yin
 * @since 1.15
 */
class ReplTest {

    RecorderSession session = mock(RecorderSession.class);
    LineReader lineReader = mock(LineReader.class);
    ByteArrayOutputStream buffer = new ByteArrayOutputStream();
    PrintStream out = new PrintStream(buffer, true, StandardCharsets.UTF_8);

    PageModel page = new PageModel("UserLogin", "/user/login");

    LocatorCandidate locator = new LocatorCandidate(LocatorType.ID, "username", LocatorCandidate.PRIORITY_ID,
            "by id \"username\"");

    Repl testSubject;

    @BeforeEach
    void setUp() {
        testSubject = new Repl(session, lineReader, out);
        when(session.getCurrentPage()).thenReturn(page);
        when(session.getPages()).thenReturn(List.of(page));
    }

    private String output() {
        return buffer.toString(StandardCharsets.UTF_8);
    }

    @Test
    void testScan() {
        ScannedElement element = new ScannedElement(0, "button", Map.of("id", "login"), "Login", List.of(locator));
        element.setDetectedComponent(new DetectedComponent(ComponentFramework.MUI, "Button", "MuiButton",
                "com.github.grossopa.selenium.component.mui.v4.inputs.MuiButton", "toButton", false));
        when(session.scan()).thenReturn(List.of(element));

        assertTrue(testSubject.execute("scan"));
        assertTrue(output().contains("Scanned 1 elements"));
        assertTrue(output().contains("MuiButton"));
        assertTrue(output().contains("by id \"username\""));
    }

    @Test
    void testSelect() {
        when(session.select(0, "username")).thenReturn(new PageElementModel("username", locator, null));
        assertTrue(testSubject.execute("select 0 username"));
        assertTrue(output().contains("Selected element 0 as 'username'"));
        assertTrue(output().contains("UserLogin"));
    }

    @Test
    void testSelectWithMissingArgs() {
        assertTrue(testSubject.execute("select 0"));
        assertTrue(output().contains("Usage: select <index> <fieldName>"));
    }

    @Test
    void testSelectErrorReported() {
        when(session.select(any(Integer.class), anyString())).thenThrow(new IllegalArgumentException("bad"));
        assertTrue(testSubject.execute("select 9 username"));
        assertTrue(output().contains("Error: bad"));
    }

    @Test
    void testPages() {
        assertTrue(testSubject.execute("pages"));
        assertTrue(output().contains("* UserLogin"));
        assertTrue(output().contains("key=/user/login"));
    }

    @Test
    void testPageNewAndUse() {
        when(session.newPage("Custom")).thenReturn(new PageModel("Custom", "/custom"));
        assertTrue(testSubject.execute("page new Custom"));
        assertTrue(output().contains("Created new page 'Custom'"));

        when(session.usePage("UserLogin")).thenReturn(page);
        assertTrue(testSubject.execute("page use UserLogin"));
        assertTrue(output().contains("Switched to page 'UserLogin'"));
    }

    @Test
    void testPageWithInvalidArgs() {
        assertTrue(testSubject.execute("page foo bar"));
        assertTrue(output().contains("Usage: page new <name> | page use <name>"));
    }

    @Test
    void testStrategy() {
        assertTrue(testSubject.execute("strategy " + ContextPathPageStrategy.class.getName()));
        verify(session).setPageStrategy(any(ContextPathPageStrategy.class));
        assertTrue(output().contains("strategy set to"));
    }

    @Test
    void testStrategyWithUnknownClass() {
        assertTrue(testSubject.execute("strategy com.example.DoesNotExist"));
        assertTrue(output().contains("failed to load strategy class"));
    }

    @Test
    void testStrategyNotImplementingInterface() {
        assertTrue(testSubject.execute("strategy java.lang.String"));
        assertTrue(output().contains("does not implement PageIdentificationStrategy"));
    }

    @Test
    void testStatus() {
        ComponentWebDriver driver = mock(ComponentWebDriver.class);
        when(driver.getCurrentUrl()).thenReturn("http://localhost/user/login");
        when(session.getDriver()).thenReturn(driver);
        when(session.getScannedElements()).thenReturn(List.of());

        assertTrue(testSubject.execute("status"));
        assertTrue(output().contains("http://localhost/user/login"));
        assertTrue(output().contains("UserLogin"));
    }

    @Test
    void testGenerate() {
        when(session.generate()).thenReturn(List.of(Path.of("out/UserLoginPage.java")));
        assertTrue(testSubject.execute("generate"));
        assertTrue(output().contains("Generated 1 page object(s)"));
        assertTrue(output().contains("UserLoginPage.java"));
    }

    @Test
    void testHelpAndUnknownCommand() {
        assertTrue(testSubject.execute("help"));
        assertTrue(output().contains("Commands:"));
        assertTrue(testSubject.execute("foo"));
        assertTrue(output().contains("Unknown command: foo"));
    }

    @Test
    void testQuitAndBlankLine() {
        assertFalse(testSubject.execute("quit"));
        assertFalse(testSubject.execute("exit"));
        assertTrue(testSubject.execute(""));
        assertTrue(testSubject.execute("   "));
    }

    @Test
    void testRunStopsOnQuit() {
        when(lineReader.readLine(anyString())).thenReturn("help", "quit");
        testSubject.run();
        assertTrue(output().contains("Hamster Selenium Recorder"));
        assertTrue(output().contains("Commands:"));
    }

    @Test
    void testRunStopsOnEndOfFile() {
        when(lineReader.readLine(anyString())).thenThrow(new EndOfFileException("eof"));
        testSubject.run();
        assertTrue(output().contains("Hamster Selenium Recorder"));
        verify(lineReader).readLine(anyString());
    }

    @Test
    void testRunContinuesOnUserInterrupt() {
        when(lineReader.readLine(anyString()))
                .thenThrow(new UserInterruptException("ctrl-c"))
                .thenReturn("quit");
        testSubject.run();
        assertTrue(output().contains("Hamster Selenium Recorder"));
    }

    @Test
    void testScanWithNoDetectedComponent() {
        ScannedElement element = new ScannedElement(0, "div", Map.of("class", "container"), "Some text",
                List.of(locator));
        when(session.scan()).thenReturn(List.of(element));
        assertTrue(testSubject.execute("scan"));
        assertTrue(output().contains("div"));
    }

    @Test
    void testScanWithNoLocatorCandidates() {
        ScannedElement element = new ScannedElement(0, "span", Map.of(), "text", List.of());
        when(session.scan()).thenReturn(List.of(element));
        assertTrue(testSubject.execute("scan"));
        assertTrue(output().contains("-"));
    }

    @Test
    void testSelectWithNoDetectedComponent() {
        when(session.select(0, "myField")).thenReturn(new PageElementModel("myField", locator, null));
        assertTrue(testSubject.execute("select 0 myField"));
        assertTrue(output().contains("WebComponent"));
    }

    @Test
    void testPagesWhenEmpty() {
        when(session.getPages()).thenReturn(List.of());
        assertTrue(testSubject.execute("pages"));
        assertTrue(output().contains("No pages collected yet"));
    }

    @Test
    void testPagesWithMultiplePages() {
        PageModel otherPage = new PageModel("OrderList", "/order/list");
        when(session.getPages()).thenReturn(List.of(page, otherPage));
        assertTrue(testSubject.execute("pages"));
        assertTrue(output().contains("* UserLogin"));
        assertTrue(output().contains("  OrderList"));
    }

    @Test
    void testStrategyWithMissingArgs() {
        assertTrue(testSubject.execute("strategy"));
        assertTrue(output().contains("Usage: strategy"));
    }

    @Test
    void testStatusWithNullCurrentPage() {
        ComponentWebDriver driver = mock(ComponentWebDriver.class);
        when(driver.getCurrentUrl()).thenReturn("http://localhost");
        when(session.getDriver()).thenReturn(driver);
        when(session.getCurrentPage()).thenReturn(null);
        when(session.getScannedElements()).thenReturn(List.of());
        assertTrue(testSubject.execute("status"));
        assertTrue(output().contains("-"));
    }

    @Test
    void testGenerateWithNoPages() {
        when(session.generate()).thenReturn(List.of());
        assertTrue(testSubject.execute("generate"));
        assertTrue(output().contains("No pages to generate"));
    }

    @Test
    void testScanWithLongText() {
        ScannedElement element = new ScannedElement(0, "button", Map.of(),
                "This is a very long text that should be abbreviated in the output", List.of(locator));
        element.setDetectedComponent(new DetectedComponent(ComponentFramework.MUI, "Button", "MuiButton",
                "com.github.grossopa.selenium.component.mui.v4.inputs.MuiButton", "toButton", false));
        when(session.scan()).thenReturn(List.of(element));
        assertTrue(testSubject.execute("scan"));
        assertTrue(output().contains("..."));
    }
}
