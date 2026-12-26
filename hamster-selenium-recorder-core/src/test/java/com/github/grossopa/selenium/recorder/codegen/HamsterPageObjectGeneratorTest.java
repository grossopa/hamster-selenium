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
package com.github.grossopa.selenium.recorder.codegen;

import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.recorder.config.ComponentFramework;
import com.github.grossopa.selenium.recorder.config.RecorderConfig;
import com.github.grossopa.selenium.recorder.model.DetectedComponent;
import com.github.grossopa.selenium.recorder.model.LocatorCandidate;
import com.github.grossopa.selenium.recorder.model.LocatorType;
import com.github.grossopa.selenium.recorder.model.PageElementModel;
import com.github.grossopa.selenium.recorder.model.PageModel;
import com.github.grossopa.selenium.recorder.model.StateModel;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for {@link HamsterPageObjectGenerator}
 *
 * @author Jack Yin
 * @since 1.15
 */
class HamsterPageObjectGeneratorTest {

    @TempDir
    Path tempDir;

    HamsterPageObjectGenerator testSubject = new HamsterPageObjectGenerator();

    DetectedComponent muiTextField = new DetectedComponent(ComponentFramework.MUI, "TextField", "MuiTextField",
            "com.github.grossopa.selenium.component.mui.v4.inputs.MuiTextField", "toTextField", false);

    DetectedComponent muiSelect = new DetectedComponent(ComponentFramework.MUI, "Select", "MuiSelect",
            "com.github.grossopa.selenium.component.mui.v4.inputs.MuiSelect", "toSelect", true);

    DetectedComponent htmlSelect = new DetectedComponent(ComponentFramework.HTML, "Select", "HtmlSelect",
            "com.github.grossopa.selenium.component.html.HtmlSelect", "toSelect", false);

    DetectedComponent matButton = new DetectedComponent(ComponentFramework.MAT, "Button", "MatButton",
            "com.github.grossopa.hamster.selenium.component.mat.main.MatButton", "toButton", false);

    private RecorderConfig config(ComponentFramework framework, MuiVersion muiVersion) {
        return RecorderConfig.builder().framework(framework).muiVersion(muiVersion).outputDir(tempDir)
                .basePackage("com.example.po").build();
    }

    private PageModel page() {
        PageModel page = new PageModel("User Login", "/user/login");
        page.addElement(new PageElementModel("username",
                new LocatorCandidate(LocatorType.ID, "username", LocatorCandidate.PRIORITY_ID, "by id \"username\""),
                muiTextField));
        page.addElement(new PageElementModel("banner",
                new LocatorCandidate(LocatorType.CSS_SELECTOR, "[data-testid=\"banner\"]",
                        LocatorCandidate.PRIORITY_CUSTOM_ATTRIBUTE, "by attribute data-testid"),
                null));
        return page;
    }

    private String generateAndRead(RecorderConfig config, PageModel page) throws IOException {
        List<Path> files = testSubject.generate(List.of(page), config);
        assertEquals(1, files.size());
        assertEquals(tempDir.resolve("com/example/po/UserLoginPage.java"), files.get(0));
        return Files.readString(files.get(0));
    }

    @Test
    void testGenerateMuiV4Page() throws IOException {
        String code = generateAndRead(config(ComponentFramework.MUI, MuiVersion.V4), page());
        assertTrue(code.contains("package com.example.po;"));
        assertTrue(code.contains("public class UserLoginPage"));
        assertTrue(code.contains("this.components = MuiComponents.mui();"));
        assertTrue(code.contains("public MuiTextField username()"));
        assertTrue(code.contains("driver.findComponent(By.id(\"username\")).as(components).toTextField()"));
        assertTrue(code.contains("public WebComponent banner()"));
        assertTrue(code.contains("driver.findComponent(By.cssSelector(\"[data-testid=\\\"banner\\\"]\"))"));
        assertTrue(code.contains("import org.openqa.selenium.By;"));
    }

    @Test
    void testGenerateElementJavadocWithCapturedText() throws IOException {
        PageModel page = new PageModel("Home", "/");
        page.addElement(new PageElementModel("saveChanges",
                new LocatorCandidate(LocatorType.ID, "save", LocatorCandidate.PRIORITY_ID, "by id \"save\""),
                muiTextField, false, "Save changes"));
        page.addElement(new PageElementModel("banner",
                new LocatorCandidate(LocatorType.CSS_SELECTOR, ".banner", LocatorCandidate.PRIORITY_CUSTOM_ATTRIBUTE,
                        "by css"), null, false, null));

        List<Path> files = testSubject.generate(List.of(page),
                config(ComponentFramework.MUI, MuiVersion.V4));

        assertEquals(1, files.size());
        assertEquals(tempDir.resolve("com/example/po/HomePage.java"), files.get(0));
        String code = Files.readString(files.get(0));
        assertTrue(code.contains("* Finds the MuiTextField component \"saveChanges\" with text \"Save changes\"."),
                code);
        assertTrue(code.contains("* <p>Located by id \"save\".</p>"), code);
        assertTrue(code.contains("* Finds the web component \"banner\"."), code);
        assertTrue(code.contains("* <p>Located by css selector \".banner\".</p>"), code);
    }

    @Test
    void testGenerateEscapesJavadocCommentTerminators() throws IOException {
        PageModel page = new PageModel("User Login", "/user/login");
        page.addElement(new PageElementModel("save",
                new LocatorCandidate(LocatorType.CSS_SELECTOR, "#save*/x",
                        LocatorCandidate.PRIORITY_CUSTOM_ATTRIBUTE, "by css"), null, false, "Save */ now"));

        String code = generateAndRead(config(ComponentFramework.HTML, MuiVersion.V4), page);

        assertTrue(code.contains("with text \"Save *&#47; now\""), code);
        assertTrue(code.contains("css selector \"#save*&#47;x\""), code);
        assertFalse(code.contains("* Finds the web component \"save\" with text \"Save */ now\"."), code);
    }

    @Test
    void testGenerateMuiV5Page() throws IOException {
        String code = generateAndRead(config(ComponentFramework.MUI, MuiVersion.V5), page());
        assertTrue(code.contains("this.components = MuiComponents.muiV5();"));
    }

    @Test
    void testGenerateHtmlPage() throws IOException {
        PageModel page = new PageModel("User Login", "/user/login");
        page.addElement(new PageElementModel("country",
                new LocatorCandidate(LocatorType.NAME, "country", LocatorCandidate.PRIORITY_NAME,
                        "by name \"country\""), htmlSelect));
        String code = generateAndRead(config(ComponentFramework.HTML, MuiVersion.V4), page);
        assertTrue(code.contains("this.components = HtmlComponents.html();"));
        assertTrue(code.contains("public HtmlSelect country()"));
        assertTrue(code.contains("driver.findComponent(By.name(\"country\")).as(components).toSelect()"));
    }

    @Test
    void testGenerateMatPage() throws IOException {
        PageModel page = new PageModel("User Login", "/user/login");
        page.addElement(new PageElementModel("submitBtn",
                new LocatorCandidate(LocatorType.ID, "submit", LocatorCandidate.PRIORITY_ID, "by id \"submit\""),
                matButton));
        String code = generateAndRead(config(ComponentFramework.MAT, MuiVersion.V4), page);
        assertTrue(code.contains("this.components = MatComponents.mat();"));
        assertTrue(code.contains("public MatButton submitBtn()"));
        assertTrue(code.contains("driver.findComponent(By.id(\"submit\")).as(components).toButton()"));
        assertTrue(code.contains("import com.github.grossopa.hamster.selenium.component.mat.MatComponents;"));
    }

    @Test
    void testGenerateMatNonMdcPage() throws IOException {
        PageModel page = new PageModel("User Login", "/user/login");
        page.addElement(new PageElementModel("submitBtn",
                new LocatorCandidate(LocatorType.ID, "submit", LocatorCandidate.PRIORITY_ID, "by id \"submit\""),
                matButton));
        String code = generateAndRead(config(ComponentFramework.MAT_NON_MDC, MuiVersion.V4), page);
        assertTrue(code.contains("this.components = MatComponents.mat(MatConfig.legacy());"));
        assertTrue(code.contains("public MatButton submitBtn()"));
        assertTrue(code.contains("driver.findComponent(By.id(\"submit\")).as(components).toButton()"));
        assertTrue(code.contains("import com.github.grossopa.hamster.selenium.component.mat.MatComponents;"));
        assertTrue(code.contains("import com.github.grossopa.hamster.selenium.component.mat.config.MatConfig;"));
    }

    @Test
    void testGenerateWithXpathLocator() throws IOException {
        PageModel page = new PageModel("User Login", "/user/login");
        page.addElement(new PageElementModel("comment",
                new LocatorCandidate(LocatorType.XPATH, "//button[normalize-space()='Comment']",
                        LocatorCandidate.PRIORITY_TEXT, "by text \"Comment\""), null));
        String code = generateAndRead(config(ComponentFramework.MUI, MuiVersion.V4), page);
        assertTrue(code.contains("driver.findComponent(By.xpath(\"//button[normalize-space()='Comment']\"))"));
    }

    @Test
    void testGenerateSkipsEmptyPages() {
        PageModel emptyPage = new PageModel("Home", "/");
        List<Path> files = testSubject.generate(List.of(emptyPage, page()),
                config(ComponentFramework.MUI, MuiVersion.V4));
        assertEquals(1, files.size());
        assertEquals(tempDir.resolve("com/example/po/UserLoginPage.java"), files.get(0));
    }

    @Test
    void testGenerateFallsBackToWebComponentWhenFactoryRequiresArgs() throws IOException {
        PageModel page = new PageModel("User Login", "/user/login");
        page.addElement(new PageElementModel("select",
                new LocatorCandidate(LocatorType.ID, "sel", LocatorCandidate.PRIORITY_ID, "by id \"sel\""),
                muiSelect));
        String code = generateAndRead(config(ComponentFramework.MUI, MuiVersion.V4), page);
        assertTrue(code.contains("public WebComponent select()"));
        assertTrue(code.contains("driver.findComponent(By.id(\"sel\"))"));
    }

    @Test
    void testGenerateListComponentWithDetectedComponent() throws IOException {
        PageModel page = new PageModel("User Login", "/user/login");
        page.addElement(new PageElementModel("buttons",
                new LocatorCandidate(LocatorType.CSS_SELECTOR, ".section .MuiButton-root",
                        LocatorCandidate.PRIORITY_CUSTOM_ATTRIBUTE, "by css"),
                muiTextField, true));
        String code = generateAndRead(config(ComponentFramework.MUI, MuiVersion.V4), page);
        assertTrue(code.contains("public List<MuiTextField> buttons()"));
        assertTrue(code.contains("driver.findComponents(By.cssSelector(\".section .MuiButton-root\")).stream()"
                + ".map(c -> c.as(components).toTextField()).toList()"));
        assertTrue(code.contains("import java.util.List;"));
    }

    @Test
    void testGenerateListComponentWithoutDetectedComponent() throws IOException {
        PageModel page = new PageModel("User Login", "/user/login");
        page.addElement(new PageElementModel("items",
                new LocatorCandidate(LocatorType.CSS_SELECTOR, ".container .MuiBox-root",
                        LocatorCandidate.PRIORITY_CUSTOM_ATTRIBUTE, "by css"),
                null, true));
        String code = generateAndRead(config(ComponentFramework.MUI, MuiVersion.V4), page);
        assertTrue(code.contains("public List<WebComponent> items()"));
        assertTrue(code.contains("driver.findComponents(By.cssSelector(\".container .MuiBox-root\"))"));
    }

    @Test
    void testGenerateNestedStateClass() throws IOException {
        PageModel page = page();
        StateModel state = new StateModel("deleteDialog", "ID:delete-dialog",
                new LocatorCandidate(LocatorType.ID, "delete-dialog", LocatorCandidate.PRIORITY_ID,
                        "state anchor"));
        state.addElement(new PageElementModel("confirmBtn",
                new LocatorCandidate(LocatorType.ID, "confirm", LocatorCandidate.PRIORITY_ID, "by id \"confirm\""),
                null));
        page.addState(state);
        String code = generateAndRead(config(ComponentFramework.HTML, MuiVersion.V4), page);
        assertTrue(code.contains("public DeleteDialog deleteDialog()"));
        assertTrue(code.contains("return new DeleteDialog();"));
        assertTrue(code.contains("public class DeleteDialog"));
        assertTrue(code.contains("public boolean isDisplayed()"));
        assertTrue(code.contains("driver.findComponents(By.id(\"delete-dialog\")).stream()"
                + ".anyMatch(WebComponent::isDisplayed)"));
        assertTrue(code.contains("public WebComponent confirmBtn()"));
        assertTrue(code.contains("driver.findComponent(By.id(\"confirm\"))"));
    }

    @Test
    void testGeneratePageWithOnlyStates() throws IOException {
        PageModel page = new PageModel("User Login", "/user/login");
        StateModel state = new StateModel("dialog", "CSS:div.dialog",
                new LocatorCandidate(LocatorType.CSS_SELECTOR, "div.dialog",
                        LocatorCandidate.PRIORITY_CUSTOM_ATTRIBUTE, "state anchor"));
        state.addElement(new PageElementModel("okBtn",
                new LocatorCandidate(LocatorType.ID, "ok", LocatorCandidate.PRIORITY_ID, "by id \"ok\""), null));
        page.addState(state);
        String code = generateAndRead(config(ComponentFramework.HTML, MuiVersion.V4), page);
        assertTrue(code.contains("public class UserLoginPage"));
        assertTrue(code.contains("public Dialog dialog()"));
        assertTrue(code.contains("driver.findComponents(By.cssSelector(\"div.dialog\"))"));
    }

    @Test
    void testGenerateListWithRequiresArgsFallsBackToWebComponentList() throws IOException {
        PageModel page = new PageModel("User Login", "/user/login");
        page.addElement(new PageElementModel("selects",
                new LocatorCandidate(LocatorType.CSS_SELECTOR, ".section .MuiSelect-root",
                        LocatorCandidate.PRIORITY_CUSTOM_ATTRIBUTE, "by css"),
                muiSelect, true));
        String code = generateAndRead(config(ComponentFramework.MUI, MuiVersion.V4), page);
        assertTrue(code.contains("public List<WebComponent> selects()"));
        assertTrue(code.contains("driver.findComponents(By.cssSelector(\".section .MuiSelect-root\"))"));
    }
}
