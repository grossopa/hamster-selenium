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
package com.github.grossopa.selenium.recorder.scan;

import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.recorder.config.RecorderConfig;
import com.github.grossopa.selenium.recorder.model.LocatorCandidate;
import com.github.grossopa.selenium.recorder.model.LocatorType;
import com.github.grossopa.selenium.recorder.model.ScannedElement;
import com.github.grossopa.selenium.recorder.scan.strategy.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests for {@link DefaultElementScanner}
 *
 * @author Jack Yin
 * @since 1.15
 */
class DefaultElementScannerTest {

    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    RecorderConfig config = RecorderConfig.builder().keyAttribute("data-testid").extraSelector("[data-x]").build();
    DefaultElementScanner testSubject = new DefaultElementScanner(config);

    @BeforeEach
    void setUp() {
        when(driver.executeScript(anyString(), any(), any(), any(), any(), any())).thenReturn(
                List.of(Map.of("tagName", "button", "text", "Login", "attributes",
                                Map.of("id", "login-btn", "data-testid", "login"), "ancestor", Map.of(),
                                "siblingCount", 1, "nameSiblingCounts", Map.of()),
                        Map.of("tagName", "input", "text", "", "attributes", Map.of("name", "password"),
                                "ancestor", Map.of(), "siblingCount", 1, "siblingIndex", 1,
                                "nameSiblingCounts", Map.of())));
    }

    @Test
    void testScan() {
        List<ScannedElement> result = testSubject.scan(driver);
        assertEquals(2, result.size());

        ScannedElement first = result.get(0);
        assertEquals(0, first.getIndex());
        assertEquals("button", first.getTagName());
        assertEquals("Login", first.getText());
        assertEquals("login-btn", first.getAttributes().get("id"));

        // id > text > custom attribute > marker (no name attribute on this element)
        List<LocatorCandidate> candidates = first.getLocatorCandidates();
        assertEquals(4, candidates.size());
        assertEquals(LocatorType.ID, candidates.get(0).getType());
        assertEquals(LocatorType.XPATH, candidates.get(1).getType());
        assertEquals("//button[normalize-space()=\"Login\"]", candidates.get(1).getValue());
        assertEquals(LocatorType.XPATH, candidates.get(2).getType());
        assertEquals("//*[@data-testid=\"login\"]", candidates.get(2).getValue());
        assertEquals(LocatorCandidate.PRIORITY_MARKER, candidates.get(3).getPriority());

        ScannedElement second = result.get(1);
        assertEquals(LocatorType.NAME, second.getBestLocator().getType());
        assertEquals("password", second.getBestLocator().getValue());
    }

    @Test
    void testScanWithNonListResult() {
        when(driver.executeScript(anyString(), any(), any(), any(), any(), any())).thenReturn("invalid");
        assertTrue(testSubject.scan(driver).isEmpty());
    }

    @Test
    void testScanExcludesElementWithNoMatchingStrategy() {
        when(driver.executeScript(anyString(), any(), any(), any(), any(), any())).thenReturn(
                List.of(Map.of("tagName", "div", "text", "", "attributes", Map.of(), "ancestor", Map.of(),
                        "siblingCount", 1, "nameSiblingCounts", Map.of())));
        List<ScannedElement> result = testSubject.scan(driver);
        assertTrue(result.isEmpty());
    }

    @Test
    void testCreateDefaultLocatorCandidateStrategies() {
        List<LocatorCandidateStrategy> strategies = DefaultElementScanner.createDefaultLocatorCandidateStrategies(config);
        assertEquals(7, strategies.size());
        assertInstanceOf(IdLocatorCandidateStrategy.class, strategies.get(0));
        assertInstanceOf(NameLocatorCandidateStrategy.class, strategies.get(1));
        assertInstanceOf(TextLocatorCandidateStrategy.class, strategies.get(2));
        assertInstanceOf(CustomAttributeLocatorCandidateStrategy.class, strategies.get(3));
        assertInstanceOf(AncestorLocatorCandidateStrategy.class, strategies.get(4));
        assertInstanceOf(IndexedSiblingLocatorCandidateStrategy.class, strategies.get(5));
        assertInstanceOf(SiblingListLocatorCandidateStrategy.class, strategies.get(6));
    }

    @Test
    void testGetStrategies() {
        List<LocatorCandidateStrategy> strategies = testSubject.getStrategies();
        assertEquals(7, strategies.size());
    }

    @Test
    void testMarkerLocator() {
        assertEquals(By.xpath("//*[@data-hamster-rec-idx=\"3\"]"), DefaultElementScanner.markerLocator(3));
    }

    @Test
    void testClearMarkers() {
        DefaultElementScanner.clearMarkers(driver);
        verify(driver).executeScript(anyString());
    }

    @Test
    void testScanWithAncestorAndSiblingData() {
        Map<String, Object> ancestorData = Map.of("id", "main-form", "testId", "form-testid",
                "childXpath", "//*[local-name()='fieldset']");
        Map<String, Object> nameCounts = Map.of("input", 3, "button", 1);
        when(driver.executeScript(anyString(), any(), any(), any(), any(), any())).thenReturn(
                List.of(Map.of("tagName", "input", "text", "", "attributes", Map.of("name", "username"),
                        "ancestor", ancestorData, "siblingCount", 3, "siblingIndex", 2,
                        "nameSiblingCounts", nameCounts)));
        List<ScannedElement> result = testSubject.scan(driver);
        assertEquals(1, result.size());
        // ancestor locator should be generated with the ancestor data
        List<LocatorCandidate> candidates = result.get(0).getLocatorCandidates();
        assertTrue(candidates.stream().anyMatch(c -> c.getType() == LocatorType.XPATH
                && c.getPriority() == LocatorCandidate.PRIORITY_ANCESTOR));
        // indexed sibling locator should also be generated
        assertTrue(candidates.stream().anyMatch(c -> c.getType() == LocatorType.XPATH
                && c.getPriority() == LocatorCandidate.PRIORITY_INDEXED_SIBLING
                && c.getValue().contains("[2]")));
    }

    @Test
    void testScanWithMissingAncestorData() {
        // ancestor is an empty map, siblingCount is absent, nameSiblingCounts is absent
        when(driver.executeScript(anyString(), any(), any(), any(), any(), any())).thenReturn(
                List.of(Map.of("tagName", "input", "text", "", "attributes", Map.of("name", "email"))));
        List<ScannedElement> result = testSubject.scan(driver);
        assertEquals(1, result.size());
    }
}
