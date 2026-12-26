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
package com.github.grossopa.playwright.component.mui.config;

import com.github.grossopa.playwright.component.mui.MuiVersion;
import com.github.grossopa.playwright.core.WebComponent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Tests for {@link MuiConfig}
 *
 * @author Jack Yin
 * @since 1.12
 */
class MuiConfigTest {

    MuiConfig testSubject;

    @BeforeEach
    void setUp() {
        testSubject = new MuiConfig();
    }

    @Test
    void defaultValues() {
        assertEquals(MuiVersion.V4, testSubject.getVersion());
        assertEquals("Mui", testSubject.getCssPrefix());
        assertEquals("/html/body", testSubject.getOverlayAbsolutePath());
    }

    @Test
    void setAndGetVersion() {
        testSubject.setVersion(MuiVersion.V5);
        assertEquals(MuiVersion.V5, testSubject.getVersion());
    }

    @Test
    void setAndGetCssPrefix() {
        testSubject.setCssPrefix("My");
        assertEquals("My", testSubject.getCssPrefix());
    }

    @Test
    void setAndGetOverlayAbsolutePath() {
        testSubject.setOverlayAbsolutePath("/custom/path");
        assertEquals("/custom/path", testSubject.getOverlayAbsolutePath());
    }

    @Test
    void getRootCss() {
        assertEquals("MuiButton-root", testSubject.getRootCss("Button"));
        assertEquals("MuiTextField-root", testSubject.getRootCss("TextField"));
    }

    @Test
    void getRootCssCustomPrefix() {
        testSubject.setCssPrefix("My");
        assertEquals("MyButton-root", testSubject.getRootCss("Button"));
    }

    @Test
    void getModalClasses() {
        Set<String> classes = testSubject.getModalClasses();
        assertEquals(5, classes.size());
        assertTrue(classes.contains("MuiDrawer-root"));
        assertTrue(classes.contains("MuiDialog-root"));
        assertTrue(classes.contains("MuiPopover-root"));
        assertTrue(classes.contains("MuiPager-root"));
        assertTrue(classes.contains("MuiMenu-root"));
    }

    @Test
    void sliderThumbLocator() {
        assertEquals(".MuiSlider-thumb", testSubject.sliderThumbLocator());
    }

    @Test
    void sliderThumbLocatorCustomPrefix() {
        testSubject.setCssPrefix("My");
        assertEquals(".MySlider-thumb", testSubject.sliderThumbLocator());
    }

    @Test
    void isCheckedCss() {
        assertEquals("Mui-checked", testSubject.getIsCheckedCss());
    }

    @Test
    void isSelectedCss() {
        assertEquals("Mui-selected", testSubject.getIsSelectedCss());
    }

    @Test
    void isDisabledCss() {
        assertEquals("Mui-disabled", testSubject.getIsDisabledCss());
    }

    @Test
    void isCheckedTrue() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn("MuiButton-root Mui-checked");
        assertTrue(testSubject.isChecked(component));
    }

    @Test
    void isCheckedFalse() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn("MuiButton-root");
        assertFalse(testSubject.isChecked(component));
    }

    @Test
    void isCheckedNullComponent() {
        assertFalse(testSubject.isChecked(null));
    }

    @Test
    void isCheckedNullClassName() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn(null);
        assertFalse(testSubject.isChecked(component));
    }

    @Test
    void isSelectedTrue() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn("MuiTab-root Mui-selected");
        assertTrue(testSubject.isSelected(component));
    }

    @Test
    void isSelectedFalse() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn("MuiTab-root");
        assertFalse(testSubject.isSelected(component));
    }

    @Test
    void isSelectedNullComponent() {
        assertFalse(testSubject.isSelected(null));
    }

    @Test
    void isSelectedNullClassName() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn(null);
        assertFalse(testSubject.isSelected(component));
    }

    @Test
    void isDisabledTrue() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn("MuiButton-root Mui-disabled");
        assertTrue(testSubject.isDisabled(component));
    }

    @Test
    void isDisabledFalse() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn("MuiButton-root");
        assertFalse(testSubject.isDisabled(component));
    }

    @Test
    void isDisabledNullComponent() {
        assertTrue(testSubject.isDisabled(null));
    }

    @Test
    void isDisabledNullClassName() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn(null);
        assertFalse(testSubject.isDisabled(component));
    }

    @Test
    void equalsSame() {
        assertEquals(testSubject, testSubject);
    }

    @Test
    void equalsEqual() {
        MuiConfig other = new MuiConfig();
        assertEquals(testSubject, other);
        assertEquals(testSubject.hashCode(), other.hashCode());
    }

    @Test
    void equalsDifferentVersion() {
        MuiConfig other = new MuiConfig();
        other.setVersion(MuiVersion.V5);
        assertNotEquals(testSubject, other);
    }

    @Test
    void equalsDifferentPrefix() {
        MuiConfig other = new MuiConfig();
        other.setCssPrefix("My");
        assertNotEquals(testSubject, other);
    }

    @Test
    void equalsDifferentOverlay() {
        MuiConfig other = new MuiConfig();
        other.setOverlayAbsolutePath("/custom");
        assertNotEquals(testSubject, other);
    }

    @Test
    void equalsNull() {
        assertNotEquals(null, testSubject);
    }

    @Test
    void equalsDifferentType() {
        assertNotEquals("string", testSubject);
    }

    @Test
    void toStringContainsFields() {
        String str = testSubject.toString();
        assertTrue(str.contains("V4"));
        assertTrue(str.contains("Mui"));
        assertTrue(str.contains("/html/body"));
    }
}
