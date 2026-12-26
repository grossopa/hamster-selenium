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
import com.github.grossopa.selenium.recorder.model.LocatorType;
import com.github.grossopa.selenium.recorder.model.PageElementModel;
import com.github.grossopa.selenium.recorder.model.PageModel;
import com.github.grossopa.selenium.recorder.model.StateModel;
import com.github.grossopa.selenium.recorder.page.ContextPathPageStrategy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for {@link CaptureLogPageMapper}.
 *
 * @author Jack Yin
 * @since 1.19
 */
class CaptureLogPageMapperTest {

    private final CaptureLogPageMapper testSubject = new CaptureLogPageMapper();

    @Test
    void mapsTextCandidateToNormalizedXpathInsteadOfCssPath() {
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/", element("button", null, null, "Save changes",
                        new CaptureLocator("text", "Save changes"), cssPath("form > button:nth-of-type(2)")))));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        PageElementModel save = pages.get(0).getElements().get(0);
        assertEquals("saveChanges", save.getFieldName());
        assertEquals(LocatorType.XPATH, save.getLocator().getType());
        assertEquals("//button[normalize-space()=\"Save changes\"]", save.getLocator().getValue());
    }

    @Test
    void keepsCssPathWhenTextCandidateCannotBecomeXpath() {
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/", element("button", null, null, "Don't \"stop\"",
                        new CaptureLocator("text", "Don't \"stop\""), cssPath("form > button:nth-of-type(2)")))));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        PageElementModel button = pages.get(0).getElements().get(0);
        assertEquals(LocatorType.CSS_SELECTOR, button.getLocator().getType());
        assertEquals("form > button:nth-of-type(2)", button.getLocator().getValue());
    }

    @Test
    void mapsPageAndDeduplicatesRepeatedEvents() {
        CaptureLog log = new CaptureLog("chrome", "https://example.com/", List.of(
                event("click", "https://example.com/", element("input", "q", "q", null, css("#q"))),
                event("input", "https://example.com/", element("input", "q", "q", null, css("#q"))),
                event("click", "https://example.com/", element("button", "search-button", null, "Search",
                        css("#search-button"), css("button[name=\"go\"]")))));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        assertEquals(1, pages.size());
        PageModel home = pages.get(0);
        assertEquals("Home", home.getName());
        assertEquals("/", home.getPageKey());
        assertEquals(2, home.getElements().size());

        PageElementModel q = home.getElements().get(0);
        assertEquals("q", q.getFieldName());
        assertEquals(LocatorType.ID, q.getLocator().getType());
        assertEquals("q", q.getLocator().getValue());

        PageElementModel searchButton = home.getElements().get(1);
        assertEquals("searchButton", searchButton.getFieldName());
        assertEquals(LocatorType.ID, searchButton.getLocator().getType());
        assertEquals("search-button", searchButton.getLocator().getValue());
    }

    @Test
    void foldsNumericPathSegmentsIntoOnePage() {
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/user/123", element("button", "save", null, null, css("#save"))),
                event("click", "https://example.com/user/456", element("button", "cancel", null, null,
                        css("#cancel")))));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        assertEquals(1, pages.size());
        assertEquals("/user/{id}", pages.get(0).getPageKey());
        assertEquals("User", pages.get(0).getName());
        assertEquals(List.of("save", "cancel"),
                pages.get(0).getElements().stream().map(PageElementModel::getFieldName).toList());
    }

    @Test
    void generatesUniqueFieldNamesForAnonymousElements() {
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/list", element("div", null, null, null,
                        cssPath("div:nth-of-type(1)"))),
                event("click", "https://example.com/list", element("div", null, null, null,
                        cssPath("div:nth-of-type(2)")))));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        assertEquals(List.of("element", "element2"),
                pages.get(0).getElements().stream().map(PageElementModel::getFieldName).toList());
        assertEquals(LocatorType.CSS_SELECTOR, pages.get(0).getElements().get(0).getLocator().getType());
        assertEquals("div:nth-of-type(1)", pages.get(0).getElements().get(0).getLocator().getValue());
    }

    @Test
    void detectsMuiComponentsFromCapturedClassAttributes() {
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/", elementWithClasses("button", "open-dialog", null, "Open dialog",
                        List.of("MuiButtonBase-root MuiButton-root MuiButton-outlined", "MuiStack-root"),
                        css("#open-dialog"))),
                event("click", "https://example.com/", elementWithClasses("button", "plain", null, "Plain",
                        List.of("btn primary"), css("#plain")))));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy(), ComponentFramework.MUI);

        PageElementModel button = pages.get(0).getElements().get(0);
        assertEquals("MuiButton", button.getDetectedComponent().getTypeName());
        assertEquals("toButton", button.getDetectedComponent().getFactoryMethodName());
        assertEquals("Open dialog", button.getText());
        assertNull(pages.get(0).getElements().get(1).getDetectedComponent());

        List<PageModel> htmlPages = testSubject.map(log, new ContextPathPageStrategy());
        assertNull(htmlPages.get(0).getElements().get(0).getDetectedComponent());
    }

    @Test
    void locatesAncestorDetectedComponentAtTheAncestor() {
        CaptureElement label = new CaptureElement("span", null, null, "username@gmail.com",
                List.of("MuiTypography-root MuiListItemText-primary", "MuiListItem-root"),
                List.of(new CaptureAncestor("li", List.of(
                        new CaptureLocator("text", "username@gmail.com"),
                        new CaptureLocator("cssPath", "div > ul > li:nth-of-type(1)")))),
                List.of(new CaptureLocator("cssPath", "div > ul > li:nth-of-type(1) > div > span")));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/", label)));

        PageElementModel item = testSubject.map(log, new ContextPathPageStrategy(), ComponentFramework.MUI)
                .get(0).getElements().get(0);

        assertEquals("MuiListItem", item.getDetectedComponent().getTypeName());
        assertEquals("toListItem", item.getDetectedComponent().getFactoryMethodName());
        assertEquals("usernameGmailCom", item.getFieldName());
        assertEquals("username@gmail.com", item.getText());
        assertEquals(LocatorType.XPATH, item.getLocator().getType());
        assertEquals("//li[normalize-space()=\"username@gmail.com\"]", item.getLocator().getValue());
    }

    @Test
    void typesTextFieldAtItsRootAncestor() {
        CaptureElement input = new CaptureElement("input", "email", "email", null,
                List.of("MuiInputBase-input", "MuiInputBase-root", "MuiFormControl-root MuiTextField-root"),
                List.of(
                        new CaptureAncestor("div", List.of(cssPath("div > div:nth-of-type(1)"))),
                        new CaptureAncestor("div", List.of(cssPath("form > div:nth-of-type(1)")))),
                List.of(new CaptureLocator("css", "#email")));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/", input)));

        PageElementModel email = testSubject.map(log, new ContextPathPageStrategy(), ComponentFramework.MUI)
                .get(0).getElements().get(0);

        assertEquals("MuiTextField", email.getDetectedComponent().getTypeName());
        assertEquals("toTextField", email.getDetectedComponent().getFactoryMethodName());
        assertEquals("email", email.getFieldName());
        assertEquals(LocatorType.CSS_SELECTOR, email.getLocator().getType());
        assertEquals("form > div:nth-of-type(1)", email.getLocator().getValue());
    }

    @Test
    void doesNotTypeAncestorDetectedComponentsWithoutCapturedAncestors() {
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/", elementWithClasses("span", null, null, "username@gmail.com",
                        List.of("MuiTypography-root", "MuiListItem-root"),
                        cssPath("div > ul > li:nth-of-type(1) > span")))));

        PageElementModel span = testSubject.map(log, new ContextPathPageStrategy(), ComponentFramework.MUI)
                .get(0).getElements().get(0);

        assertNull(span.getDetectedComponent());
        assertEquals(LocatorType.CSS_SELECTOR, span.getLocator().getType());
        assertEquals("div > ul > li:nth-of-type(1) > span", span.getLocator().getValue());
    }

    @Test
    void fallsBackToLeafWhenAncestorHasNoUsableLocator() {
        CaptureElement span = new CaptureElement("span", null, null, "username@gmail.com",
                List.of("MuiTypography-root", "MuiListItem-root"),
                List.of(new CaptureAncestor("li", List.of(new CaptureLocator("role", "button")))),
                List.of(new CaptureLocator("cssPath", "div > ul > li:nth-of-type(1) > span")));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/", span)));

        PageElementModel element = testSubject.map(log, new ContextPathPageStrategy(), ComponentFramework.MUI)
                .get(0).getElements().get(0);

        assertNull(element.getDetectedComponent());
        assertEquals("div > ul > li:nth-of-type(1) > span", element.getLocator().getValue());
    }

    @Test
    void deduplicatesDifferentLeavesInsideTheSameComponentRoot() {
        CaptureAncestor root = new CaptureAncestor("li", List.of(css("#item")));
        CaptureElement first = new CaptureElement("span", null, null, "First item",
                List.of("MuiListItemText-primary", "MuiListItem-root"), List.of(root),
                List.of(cssPath("div > ul > li:nth-of-type(1) > span")));
        CaptureElement second = new CaptureElement("span", null, null, "Second item",
                List.of("MuiListItemText-secondary", "MuiListItem-root"), List.of(root),
                List.of(cssPath("div > ul > li:nth-of-type(1) > div")));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/", first),
                event("click", "https://example.com/", second)));

        List<PageElementModel> elements = testSubject.map(log, new ContextPathPageStrategy(),
                ComponentFramework.MUI).get(0).getElements();

        assertEquals(1, elements.size());
        assertEquals("firstItem", elements.get(0).getFieldName());
        assertEquals(LocatorType.ID, elements.get(0).getLocator().getType());
        assertEquals("item", elements.get(0).getLocator().getValue());
    }

    @Test
    void groupsStateHintEventsIntoStateModel() {
        CaptureState hint = state("div", "smoke-dialog", "dialog", "Smoke Dialog", css("#smoke-dialog"));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/", element("button", "open-dialog", null, null,
                        css("#open-dialog"))),
                eventWithHint("input", "https://example.com/", element("input", "dialog-note", null, null,
                        css("#dialog-note")), hint),
                eventWithHint("click", "https://example.com/", element("button", "dialog-ok", null, "OK",
                        css("#dialog-ok")), hint)));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        assertEquals(1, pages.size());
        PageModel page = pages.get(0);
        assertEquals(List.of("openDialog"),
                page.getElements().stream().map(PageElementModel::getFieldName).toList());
        assertEquals(1, page.getStates().size());

        StateModel state = page.getStates().get(0);
        assertEquals("smokeDialog", state.getName());
        assertEquals("smoke-dialog|Smoke Dialog|dialog|#smoke-dialog", state.getStateKey());
        assertEquals(LocatorType.ID, state.getAnchor().getType());
        assertEquals("smoke-dialog", state.getAnchor().getValue());
        assertEquals(List.of("dialogNote", "dialogOk"),
                state.getElements().stream().map(PageElementModel::getFieldName).toList());
    }

    @Test
    void derivesStateNamesFromAriaLabelAndRole() {
        CaptureState labeled = state("div", null, null, "Confirm Dialog", css("[data-testid=\"confirm\"]"));
        CaptureState unlabeled = state("div", null, "alertdialog", null, css(".alert-dialog"));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                eventWithHint("click", "https://example.com/", element("button", "yes", null, null, css("#yes")),
                        labeled),
                eventWithHint("click", "https://example.com/", element("button", "no", null, null, css("#no")),
                        unlabeled)));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        assertEquals(List.of("confirmDialog", "alertdialog"),
                pages.get(0).getStates().stream().map(StateModel::getName).toList());
    }

    @Test
    void keepsDistinctDialogsWithTheSameRoleAsSeparateStates() {
        CaptureState first = state("div", null, "dialog", null, cssPath("#first-dialog"));
        CaptureState second = state("div", null, "dialog", null, cssPath("#second-dialog"));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                eventWithHint("click", "https://example.com/", element("button", "first-ok", null, null,
                        css("#first-ok")), first),
                eventWithHint("click", "https://example.com/", element("button", "second-ok", null, null,
                        css("#second-ok")), second)));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        assertEquals(2, pages.get(0).getStates().size());
        assertEquals(List.of("dialog", "dialog2"),
                pages.get(0).getStates().stream().map(StateModel::getName).toList());
        assertEquals(List.of("||dialog|#first-dialog", "||dialog|#second-dialog"),
                pages.get(0).getStates().stream().map(StateModel::getStateKey).toList());
    }

    @Test
    void detectsMatComponentsForMdcAndLegacyFrameworks() {
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/", elementWithClasses("button", "mdc", null, null,
                        List.of("mat-mdc-button-base mat-mdc-button"), css("#mdc"))),
                event("click", "https://example.com/", elementWithClasses("div", "legacy", null, null,
                        List.of("mat-accordion"), css("#legacy")))));

        PageModel mdcPage = testSubject.map(log, new ContextPathPageStrategy(), ComponentFramework.MAT).get(0);
        assertEquals("MatButton", mdcPage.getElements().get(0).getDetectedComponent().getTypeName());
        assertEquals("toButton", mdcPage.getElements().get(0).getDetectedComponent().getFactoryMethodName());

        PageModel legacyPage = testSubject.map(log, new ContextPathPageStrategy(),
                ComponentFramework.MAT_NON_MDC).get(0);
        assertEquals("MatAccordion", legacyPage.getElements().get(1).getDetectedComponent().getTypeName());

        PageModel htmlPage = testSubject.map(log, new ContextPathPageStrategy(), ComponentFramework.ANTD).get(0);
        assertTrue(htmlPage.getElements().stream().allMatch(element -> element.getDetectedComponent() == null));
    }

    @Test
    void skipsTextCandidatesAtTheTruncationLimit() {
        String text = "a".repeat(80);
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/", element("button", null, null, text,
                        new CaptureLocator("text", text), cssPath("button:nth-of-type(1)")))));

        PageElementModel button = testSubject.map(log, new ContextPathPageStrategy()).get(0).getElements().get(0);

        assertEquals(LocatorType.CSS_SELECTOR, button.getLocator().getType());
        assertEquals("button:nth-of-type(1)", button.getLocator().getValue());
    }

    @Test
    void avoidsStateNameCollisionWithPageElements() {
        CaptureState hint = state("div", null, "dialog", null, css(".dialog"));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                event("click", "https://example.com/", element("button", "dialog", null, null, css("#dialog"))),
                eventWithHint("click", "https://example.com/", element("button", "ok", null, null, css("#ok")),
                        hint)));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        assertEquals(List.of("dialog"), pages.get(0).getElements().stream()
                .map(PageElementModel::getFieldName).toList());
        assertEquals(List.of("dialog2"),
                pages.get(0).getStates().stream().map(StateModel::getName).toList());
    }

    @Test
    void mapsPageInventoryWithoutInteractions() {
        CaptureState hint = state("div", "smoke-dialog", "dialog", "Smoke Dialog", css("#smoke-dialog"));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                inventoryEvent("https://example.com/", element("button", "open-dialog", null, "Open",
                        css("#open-dialog"))),
                inventoryStateEvent("https://example.com/", hint),
                inventoryEvent("https://example.com/", element("input", "dialog-note", null, null,
                        css("#dialog-note")), hint),
                inventoryEvent("https://example.com/", element("button", "dialog-ok", null, "OK",
                        css("#dialog-ok")), hint)));

        PageModel page = testSubject.map(log, new ContextPathPageStrategy()).get(0);

        assertEquals(List.of("openDialog"),
                page.getElements().stream().map(PageElementModel::getFieldName).toList());
        assertEquals(1, page.getStates().size());
        StateModel state = page.getStates().get(0);
        assertEquals("smokeDialog", state.getName());
        assertEquals(List.of("dialogNote", "dialogOk"),
                state.getElements().stream().map(PageElementModel::getFieldName).toList());
    }

    @Test
    void createsStateShellFromInventoryEvenWhenEmpty() {
        CaptureState hint = state("div", "empty-dialog", "dialog", "Empty Dialog", css("#empty-dialog"));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                inventoryStateEvent("https://example.com/", hint)));

        PageModel page = testSubject.map(log, new ContextPathPageStrategy()).get(0);

        assertTrue(page.getElements().isEmpty());
        assertEquals(1, page.getStates().size());
        assertEquals("emptyDialog", page.getStates().get(0).getName());
        assertTrue(page.getStates().get(0).getElements().isEmpty());
    }

    @Test
    void usesTestIdsForFieldAndStateNames() {
        CaptureElement button = new CaptureElement("button", null, null, "open-dialog", "Open", List.of(),
                List.of(), List.of(css("[data-testid=\"open-dialog\"]")));
        CaptureState hint = new CaptureState("div", null, "confirm-dialog", "dialog", null,
                List.of(css("[data-testid=\"confirm-dialog\"]")));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                inventoryEvent("https://example.com/", button),
                inventoryEvent("https://example.com/", element("button", null, null, "Confirm",
                        css("[data-testid=\"confirm\"]")), hint)));

        PageModel page = testSubject.map(log, new ContextPathPageStrategy()).get(0);

        assertEquals("openDialog", page.getElements().get(0).getFieldName());
        assertEquals("confirmDialog", page.getStates().get(0).getName());
        assertEquals("confirm", page.getStates().get(0).getElements().get(0).getFieldName());
        assertEquals("||confirm-dialog|dialog|[data-testid=\"confirm-dialog\"]",
                page.getStates().get(0).getStateKey());
    }

    @Test
    void avoidsStateAnchorCandidatesSharedAcrossStates() {
        CaptureState first = state("div", null, "dialog", null,
                css("div[role=\"dialog\"]"), cssPath("#first-dialog"));
        CaptureState second = state("div", null, "dialog", null,
                css("div[role=\"dialog\"]"), cssPath("#second-dialog"));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                eventWithHint("click", "https://example.com/", element("button", "first-ok", null, null,
                        css("#first-ok")), first),
                eventWithHint("click", "https://example.com/", element("button", "second-ok", null, null,
                        css("#second-ok")), second)));

        List<StateModel> states = testSubject.map(log, new ContextPathPageStrategy()).get(0).getStates();

        assertEquals(2, states.size());
        assertEquals(List.of("#first-dialog", "#second-dialog"),
                states.stream().map(state -> state.getAnchor().getValue()).toList());
        assertEquals(List.of(LocatorType.CSS_SELECTOR, LocatorType.CSS_SELECTOR),
                states.stream().map(state -> state.getAnchor().getType()).toList());
    }

    @Test
    void keepsStateAnchorSelectionWithinEachPage() {
        CaptureState first = state("div", null, "dialog", null,
                css("#dialog-a"), cssPath("div[role=\"dialog\"]"));
        CaptureState second = state("div", null, "dialog", null,
                cssPath("div[role=\"dialog\"]"));
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                eventWithHint("click", "https://example.com/a", element("button", "a-ok", null, null,
                        css("#a-ok")), first),
                eventWithHint("click", "https://example.com/b", element("button", "b-ok", null, null,
                        css("#b-ok")), second)));

        List<PageModel> pages = testSubject.map(log, new ContextPathPageStrategy());

        assertEquals(2, pages.size());
        StateModel pageA = pages.stream().filter(page -> "/a".equals(page.getPageKey())).findFirst()
                .orElseThrow().getStates().get(0);
        StateModel pageB = pages.stream().filter(page -> "/b".equals(page.getPageKey())).findFirst()
                .orElseThrow().getStates().get(0);
        assertEquals("dialog-a", pageA.getAnchor().getValue());
        assertEquals("div[role=\"dialog\"]", pageB.getAnchor().getValue());
    }

    @Test
    void skipsEventsWithoutElementLocatorOrCapturableUrl() {
        CaptureLog log = new CaptureLog("chrome", null, List.of(
                new CaptureEvent("navigate", 1, "https://example.com/", "https://example.com/", null),
                event("click", "about:blank", element("button", "go", null, null, css("#go"))),
                event("click", "https://example.com/", element("button", null, null, null,
                        new CaptureLocator("role", "button")))));

        assertTrue(testSubject.map(log, new ContextPathPageStrategy()).isEmpty());
    }

    private static CaptureEvent event(String type, String url, CaptureElement element) {
        return new CaptureEvent(type, 0, url, url, element);
    }

    private static CaptureEvent eventWithHint(String type, String url, CaptureElement element, CaptureState hint) {
        return new CaptureEvent(type, 0, url, url, element, null, hint);
    }

    private static CaptureEvent inventoryEvent(String url, CaptureElement element) {
        return new CaptureEvent("inventory", 0, url, url, element);
    }

    private static CaptureEvent inventoryEvent(String url, CaptureElement element, CaptureState hint) {
        return new CaptureEvent("inventory", 0, url, url, element, null, hint);
    }

    private static CaptureEvent inventoryStateEvent(String url, CaptureState state) {
        return new CaptureEvent("inventory", 0, url, url, null, state, null);
    }

    private static CaptureState state(String tag, String id, String role, String ariaLabel,
            CaptureLocator... locators) {
        return new CaptureState(tag, id, role, ariaLabel, List.of(locators));
    }

    private static CaptureElement element(String tag, String id, String name, String text,
            CaptureLocator... locators) {
        return new CaptureElement(tag, id, name, text, List.of(), List.of(), List.of(locators));
    }

    private static CaptureElement elementWithClasses(String tag, String id, String name, String text,
            List<String> classes, CaptureLocator... locators) {
        return new CaptureElement(tag, id, name, text, classes, List.of(), List.of(locators));
    }

    private static CaptureLocator css(String selector) {
        return new CaptureLocator("css", selector);
    }

    private static CaptureLocator cssPath(String selector) {
        return new CaptureLocator("cssPath", selector);
    }
}
