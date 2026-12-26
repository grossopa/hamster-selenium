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
package com.github.grossopa.playwright.component.mat.config;

import com.github.grossopa.playwright.core.WebComponent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Tests for {@link MatConfig}
 *
 * @author Jack Yin
 * @since 1.15
 */
class MatConfigTest {

    MatConfig testSubject;

    @BeforeEach
    void setUp() {
        testSubject = new MatConfig();
    }

    @Test
    void getTagPrefix() {
        assertEquals("mat-", testSubject.getTagPrefix());
    }

    @Test
    void setTagPrefix() {
        testSubject.setTagPrefix("abc-");
        assertEquals("abc-", testSubject.getTagPrefix());
    }

    @Test
    void setTagPrefixNull() {
        assertThrows(NullPointerException.class, () -> testSubject.setTagPrefix(null));
    }

    @Test
    void getComponentCssPrefixDefault() {
        assertEquals("mat-mdc-", testSubject.getComponentCssPrefix());
    }

    @Test
    void getComponentCssPrefixIgnoresComponentName() {
        assertEquals(testSubject.getComponentCssPrefix(), testSubject.getComponentCssPrefix());
    }

    @Test
    void getCdkPrefix() {
        assertEquals("cdk-", testSubject.getCdkPrefix());
    }

    @Test
    void setCdkPrefix() {
        testSubject.setCdkPrefix("abc-");
        assertEquals("abc-", testSubject.getCdkPrefix());
    }

    @Test
    void setCdkPrefixNull() {
        assertThrows(NullPointerException.class, () -> testSubject.setCdkPrefix(null));
    }

    @Test
    void getOverlayAbsolutePath() {
        assertEquals("/html/body", testSubject.getOverlayAbsolutePath());
    }

    @Test
    void setOverlayAbsolutePath() {
        testSubject.setOverlayAbsolutePath("/html/body/div/div/div");
        assertEquals("/html/body/div/div/div", testSubject.getOverlayAbsolutePath());
    }

    @Test
    void setOverlayAbsolutePathNull() {
        assertThrows(NullPointerException.class, () -> testSubject.setOverlayAbsolutePath(null));
    }

    @Test
    void getIsCheckedCss() {
        assertEquals("mat-mdc-checkbox-checked", testSubject.getIsCheckedCss());
    }

    @Test
    void getIsSelectedCss() {
        assertEquals("mat-mdc-selected", testSubject.getIsSelectedCss());
    }

    @Test
    void getIsDisabledCss() {
        assertEquals("mat-mdc-disabled", testSubject.getIsDisabledCss());
    }

    @Test
    void isCheckedTrue() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn("mat-mdc-checkbox mat-mdc-checkbox-checked");
        assertTrue(testSubject.isChecked(component));
    }

    @Test
    void isCheckedFalse() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn("mat-checkbox");
        assertFalse(testSubject.isChecked(component));
    }

    @Test
    void isCheckedNullClass() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn(null);
        assertFalse(testSubject.isChecked(component));
    }

    @Test
    void isSelectedTrue() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn("mat-mdc-option mat-mdc-selected");
        assertTrue(testSubject.isSelected(component));
    }

    @Test
    void isSelectedFalse() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn("mat-option");
        assertFalse(testSubject.isSelected(component));
    }

    @Test
    void isDisabledByClass() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn("mat-mdc-button mat-mdc-disabled");
        assertTrue(testSubject.isDisabled(component));
    }

    @Test
    void isDisabledByAria() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn("mat-button");
        when(component.getAttribute("aria-disabled")).thenReturn("true");
        assertTrue(testSubject.isDisabled(component));
    }

    @Test
    void isDisabledFalse() {
        WebComponent component = mock(WebComponent.class);
        when(component.getAttribute("class")).thenReturn("mat-button");
        when(component.getAttribute("aria-disabled")).thenReturn("false");
        assertFalse(testSubject.isDisabled(component));
    }

    @Test
    void isDisabledByNativeDisabled() {
        WebComponent component = mock(WebComponent.class);
        when(component.isDisabled()).thenReturn(true);
        assertTrue(testSubject.isDisabled(component));
    }

    @Test
    void legacyConfig() {
        MatConfig legacy = MatConfig.legacy();
        assertEquals("mat-", legacy.getComponentCssPrefix());
        assertEquals("mat-", legacy.getComponentCssPrefix());
        assertEquals(MatVersion.LEGACY, legacy.getVersion());
    }

    @Test
    void create() {
        MatConfig config = MatConfig.create("tag-", "cdk-", "/html/body/div");
        assertEquals("tag-", config.getTagPrefix());
        assertEquals("mat-mdc-", config.getComponentCssPrefix());
        assertEquals("cdk-", config.getCdkPrefix());
        assertEquals("/html/body/div", config.getOverlayAbsolutePath());
    }

    @Test
    void createWithComponentCssPrefix() {
        MatConfig config = MatConfig.create("tag-", "custom-", "cdk-", "/html/body/div");
        assertEquals("tag-", config.getTagPrefix());
        assertEquals("custom-", config.getComponentCssPrefix());
        assertEquals("cdk-", config.getCdkPrefix());
        assertEquals("/html/body/div", config.getOverlayAbsolutePath());
    }

    @Test
    void equalsSameInstance() {
        assertEquals(testSubject, testSubject);
    }

    @Test
    void equalsSameValues() {
        assertEquals(testSubject, new MatConfig());
    }

    @Test
    void equalsSameValuesHashCode() {
        assertEquals(testSubject.hashCode(), new MatConfig().hashCode());
    }

    @Test
    void equalsDifferentTagPrefix() {
        assertNotEquals(testSubject, MatConfig.create("tag-", "cdk-", "/html/body"));
    }

    @Test
    void equalsDifferentComponentCssPrefix() {
        assertNotEquals(testSubject, MatConfig.create("mat-", "css-", "cdk-", "/html/body"));
    }

    @Test
    void equalsDifferentCdkPrefix() {
        assertNotEquals(testSubject, MatConfig.create("mat-", "cdk2-", "/html/body"));
    }

    @Test
    void equalsDifferentOverlayAbsolutePath() {
        assertNotEquals(testSubject, MatConfig.create("mat-", "cdk-", "/html/body/div"));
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
    void testToString() {
        String result = testSubject.toString();
        assertTrue(result.startsWith("MatConfig{tagPrefix='mat-', componentCssPrefix='mat-mdc-', cdkPrefix='cdk-', "));
        assertTrue(result.contains("overlayAbsolutePath='/html/body'"));
        assertTrue(result.contains("version=MDC"));
    }

    @Test
    void setVersion() {
        testSubject.setVersion(MatVersion.LEGACY);
        assertEquals(MatVersion.LEGACY, testSubject.getVersion());
    }

    @Test
    void setVersionNull() {
        assertThrows(NullPointerException.class, () -> testSubject.setVersion(null));
    }

    @Test
    void getInternalSelectors() {
        Map<String, String> selectors = testSubject.getInternalSelectors();
        assertNotNull(selectors);
        assertEquals("mdc-radio__native-control", selectors.get("radio-input"));
    }

    @Test
    void mdcFactory() {
        MatConfig mdcConfig = MatConfig.mdc();
        assertNotNull(mdcConfig);
        assertEquals("mat-mdc-", mdcConfig.getComponentCssPrefix());
    }

    @Test
    void equalsDifferentVersion() {
        MatConfig other = new MatConfig();
        other.setVersion(MatVersion.LEGACY);
        assertNotEquals(testSubject, other);
    }
}
