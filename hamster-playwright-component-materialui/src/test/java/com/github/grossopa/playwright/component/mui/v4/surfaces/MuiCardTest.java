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
package com.github.grossopa.playwright.component.mui.v4.surfaces;

import com.github.grossopa.playwright.component.mui.MuiVersion;
import com.github.grossopa.playwright.component.mui.config.MuiConfig;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.microsoft.playwright.Locator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MuiCardTest {
    MuiCard testSubject;
    Locator locator = mock(Locator.class);
    ComponentDriver driver = mock(ComponentDriver.class);
    MuiConfig config = new MuiConfig();

    @BeforeEach
    void setUp() { testSubject = new MuiCard(locator, driver, config); }

    @Test void getComponentName() { assertEquals("Card", testSubject.getComponentName()); }
    @Test void versions() { assertEquals(EnumSet.of(MuiVersion.V4, MuiVersion.V5, MuiVersion.V6), testSubject.versions()); }

    /**
     * Mocks findComponent chain: locator.locator(any).first() → firstLocator
     */
    private Locator mockFindComponent() {
        Locator childLocator = mock(Locator.class);
        Locator firstLocator = mock(Locator.class);
        when(locator.locator(anyString())).thenReturn(childLocator);
        when(childLocator.first()).thenReturn(firstLocator);
        return firstLocator;
    }

    /**
     * Mocks the locator chain for getActions():
     * 1. findComponent(".MuiCardActions-root") → locator.locator(any).first() → always non-null
     * 2. actionsContainer.findComponents("button") → wrappedLocator.locator("button").all()
     */
    private void mockFindActions(Locator... buttonLocators) {
        Locator actionsRootLocator = mock(Locator.class);
        Locator actionsFirstLocator = mock(Locator.class);
        Locator buttonChildLocator = mock(Locator.class);

        when(locator.locator(anyString())).thenReturn(actionsRootLocator);
        when(actionsRootLocator.first()).thenReturn(actionsFirstLocator);
        when(actionsFirstLocator.locator(anyString())).thenReturn(buttonChildLocator);
        when(buttonChildLocator.all()).thenReturn(List.of(buttonLocators));
    }

    // getTitle
    @Test void getTitleFromCardHeader() {
        Locator firstLocator = mockFindComponent();
        when(firstLocator.innerText()).thenReturn("Card Title");
        assertEquals("Card Title", testSubject.getTitle());
    }

    // getSubtitle
    @Test void getSubtitle() {
        Locator firstLocator = mockFindComponent();
        when(firstLocator.innerText()).thenReturn("Card Subtitle");
        assertEquals("Card Subtitle", testSubject.getSubtitle());
    }

    // getContent
    @Test void getContent() {
        Locator firstLocator = mockFindComponent();
        when(firstLocator.innerText()).thenReturn("Card content text");
        assertEquals("Card content text", testSubject.getContent());
    }

    // getActions
    @Test void getActionCount() {
        mockFindActions(mock(Locator.class), mock(Locator.class));
        assertEquals(2, testSubject.getActionCount());
    }

    @Test void clickAction() {
        Locator btnLocator = mock(Locator.class);
        when(btnLocator.innerText()).thenReturn("Save");
        mockFindActions(btnLocator);
        testSubject.clickAction("Save");
        verify(btnLocator).click();
    }

    @Test void clickActionNotFound() {
        mockFindActions();
        assertThrows(IllegalArgumentException.class, () -> testSubject.clickAction("Save"));
    }

    // hasMedia - findComponent always returns non-null
    @Test void hasMedia() {
        mockFindComponent();
        assertTrue(testSubject.hasMedia());
    }

    // getMediaSrc - findComponent → media, then media.findComponent("img") → img
    @Test void getMediaSrc() {
        // First findComponent(".MuiCardMedia-root")
        Locator mediaChildLocator = mock(Locator.class);
        Locator mediaFirstLocator = mock(Locator.class);
        when(locator.locator(anyString())).thenReturn(mediaChildLocator);
        when(mediaChildLocator.first()).thenReturn(mediaFirstLocator);

        // Then media.findComponent("img") → mediaFirstLocator.locator("img").first()
        Locator imgChildLocator = mock(Locator.class);
        Locator imgFirstLocator = mock(Locator.class);
        when(mediaFirstLocator.locator(anyString())).thenReturn(imgChildLocator);
        when(imgChildLocator.first()).thenReturn(imgFirstLocator);
        when(imgFirstLocator.getAttribute("src")).thenReturn("https://example.com/image.png");

        assertEquals("https://example.com/image.png", testSubject.getMediaSrc());
    }

    // hasHeader - findComponent always returns non-null
    @Test void hasHeader() {
        mockFindComponent();
        assertTrue(testSubject.hasHeader());
    }
}
