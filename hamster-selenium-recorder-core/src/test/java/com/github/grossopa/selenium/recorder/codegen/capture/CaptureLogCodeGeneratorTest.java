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

import com.github.grossopa.selenium.recorder.config.ComponentFramework;
import com.github.grossopa.selenium.recorder.config.RecorderConfig;
import com.github.grossopa.selenium.recorder.model.PageModel;
import com.github.grossopa.selenium.recorder.page.ContextPathPageStrategy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for {@link CaptureLogCodeGenerator}.
 *
 * @author Jack Yin
 * @since 1.19
 */
class CaptureLogCodeGeneratorTest {

    private static final String LOG = """
            {"type":"session","schemaVersion":1,"browser":"chrome","startUrl":"https://shop.example.com/"}
            {"type":"navigate","timestamp":10000,"url":"https://shop.example.com/","element":null,"seq":1,"frameUrl":"https://shop.example.com/"}
            {"type":"click","timestamp":10001,"url":"https://shop.example.com/","element":{"tag":"input","id":"search-input","name":null,"text":null,"locators":[{"type":"css","value":"#search-input"},{"type":"cssPath","value":"form > input"}]},"seq":2,"frameUrl":"https://shop.example.com/"}
            {"type":"click","timestamp":10002,"url":"https://shop.example.com/search?q=cats","element":{"tag":"h2","name":null,"text":"The first result","locators":[{"type":"css","value":"h2:first-of-type"},{"type":"cssPath","value":"#results > h2"}]},"seq":3,"frameUrl":"https://shop.example.com/search?q=cats"}
            {"type":"navigate","timestamp":10003,"url":"https://shop.example.com/cart","element":null,"seq":4,"frameUrl":"https://shop.example.com/cart"}
            """;

    private static final String LOG_MUI = """
            {"type":"session","schemaVersion":3,"browser":"chrome","startUrl":"https://mui.example.com/"}
            {"type":"click","timestamp":1,"url":"https://mui.example.com/","element":{"tag":"button","id":"open","text":"Open dialog","classes":["MuiButtonBase-root MuiButton-root MuiButton-outlined","MuiStack-root"],"locators":[{"type":"css","value":"#open"}]},"seq":1,"frameUrl":"https://mui.example.com/"}
            {"type":"click","timestamp":2,"url":"https://mui.example.com/","element":{"tag":"button","id":"plain","text":"Plain","classes":["plain-button"],"locators":[{"type":"css","value":"#plain"}]},"seq":2,"frameUrl":"https://mui.example.com/"}
            """;

    @TempDir
    Path tempDir;

    private final CaptureLogCodeGenerator testSubject = new CaptureLogCodeGenerator();

    private RecorderConfig config() {
        return RecorderConfig.builder().framework(ComponentFramework.HTML).outputDir(tempDir)
                .basePackage("com.example.pages").build();
    }

    @Test
    void mapsCaptureLogIntoPages() throws Exception {
        List<PageModel> pages = testSubject.map(writeLog(), new ContextPathPageStrategy());

        assertEquals(2, pages.size(), "urls without captured elements must not become pages");
        assertEquals("Home", pages.get(0).getName());
        assertEquals("/", pages.get(0).getPageKey());
        assertEquals("Search", pages.get(1).getName());
        assertEquals("/search", pages.get(1).getPageKey());
    }

    @Test
    void generatesPageObjectsForPagesWithElements() throws Exception {
        List<Path> files = testSubject.generate(writeLog(), config());

        assertEquals(2, files.size(), "one page object per page with captured elements expected");
        Path homePage = tempDir.resolve("com/example/pages/HomePage.java");
        Path searchPage = tempDir.resolve("com/example/pages/SearchPage.java");
        assertEquals(List.of(homePage, searchPage), files);

        String home = Files.readString(homePage);
        assertTrue(home.contains("package com.example.pages;"));
        assertTrue(home.contains("public class HomePage"));
        assertTrue(home.contains("public WebComponent searchInput()"));
        assertTrue(home.contains("driver.findComponent(By.id(\"search-input\"))"));

        String search = Files.readString(searchPage);
        assertTrue(search.contains("public class SearchPage"));
        assertTrue(search.contains("public WebComponent theFirstResult()"));
        assertTrue(search.contains("driver.findComponent(By.cssSelector(\"h2:first-of-type\"))"));
        assertFalse(search.contains("search-input"), "elements must stay on their own page");
    }

    @Test
    void generatesXpathLocatorsFromCapturedText() throws Exception {
        String log = """
                {"type":"session","schemaVersion":3,"browser":"chrome","startUrl":"https://mui.example.com/"}
                {"type":"click","timestamp":1,"url":"https://mui.example.com/","element":{"tag":"button","text":"Save changes","classes":[],"locators":[{"type":"text","value":"Save changes"},{"type":"cssPath","value":"main > button:nth-of-type(2)"}]},"seq":1,"frameUrl":"https://mui.example.com/"}
                """;
        Path file = tempDir.resolve("text-xpath.jsonl");
        Files.writeString(file, log);

        List<Path> files = testSubject.generate(file, config());

        String code = Files.readString(files.get(0));
        assertTrue(code.contains(
                "driver.findComponent(By.xpath(\"//button[normalize-space()=\\\"Save changes\\\"]\"))"), code);
        assertTrue(code.contains("Located by xpath \"//button[normalize-space()=\"Save changes\"]\""), code);
        assertFalse(code.contains("main > button:nth-of-type(2)"), "the css path must not be used when text exists");
    }

    @Test
    void generatesMuiComponentAccessorsFromCapturedClasses() throws Exception {
        Path file = tempDir.resolve("mui.jsonl");
        Files.writeString(file, LOG_MUI);
        RecorderConfig muiConfig = RecorderConfig.builder().framework(ComponentFramework.MUI).outputDir(tempDir)
                .basePackage("com.example.mui").build();

        List<Path> files = testSubject.generate(file, muiConfig);

        assertEquals(1, files.size());
        String code = Files.readString(files.get(0));
        assertTrue(code.contains("import com.github.grossopa.selenium.component.mui.v4.inputs.MuiButton;"), code);
        assertTrue(code.contains("public MuiButton open()"), code);
        assertTrue(code.contains("driver.findComponent(By.id(\"open\")).as(components).toButton()"), code);
        assertTrue(code.contains("with text \"Open dialog\""), code);
        assertTrue(code.contains("public WebComponent plain()"), code);
        assertTrue(code.contains("with text \"Plain\""), code);
    }

    private Path writeLog() throws Exception {
        Path file = tempDir.resolve("capture.jsonl");
        Files.writeString(file, LOG);
        return file;
    }
}
