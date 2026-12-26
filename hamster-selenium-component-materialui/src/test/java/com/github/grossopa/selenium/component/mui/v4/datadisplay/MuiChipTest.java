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
package com.github.grossopa.selenium.component.mui.v4.datadisplay;

import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static com.github.grossopa.selenium.component.mui.MuiVersion.*;
import static java.util.Collections.singletonList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Tests for {@link MuiChip}
 *
 * @author Jack Yin
 * @since 1.0
 */
class MuiChipTest {

    MuiChip testSubject;
    WebElement avatarElement = mock(WebElement.class);
    WebElement iconElement = mock(WebElement.class);
    WebElement labelElement = mock(WebElement.class);
    WebElement deleteIconElement = mock(WebElement.class);

    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    MuiConfig config = mock(MuiConfig.class);

    @BeforeEach
    void setUp() {
        when(config.getCssPrefix()).thenReturn("Mui");
        when(element.findElement(By.className("MuiChip-label"))).thenReturn(labelElement);
        testSubject = new MuiChip(element, driver, config);
    }

    private void mockAvatar() {
        when(element.findElement(By.className("MuiChip-avatar"))).thenReturn(avatarElement);
        when(element.findElements(By.className("MuiChip-avatar"))).thenReturn(singletonList(avatarElement));
    }

    private void mockIcon() {
        when(element.findElement(By.className("MuiChip-icon"))).thenReturn(iconElement);
        when(element.findElements(By.className("MuiChip-icon"))).thenReturn(singletonList(iconElement));
    }

    private void mockDeleteIcon() {
        when(element.findElement(By.className("MuiChip-deleteIcon"))).thenReturn(deleteIconElement);
        when(element.findElements(By.className("MuiChip-deleteIcon"))).thenReturn(singletonList(deleteIconElement));
    }

    @Test
    void versions() {
        assertArrayEquals(new MuiVersion[]{V4, V5, V6}, testSubject.versions().toArray());
    }

    @Test
    void getComponentName() {
        assertEquals("Chip", testSubject.getComponentName());
    }

    @Test
    void hasAvatar() {
        mockAvatar();
        assertTrue(testSubject.hasAvatar());
    }

    @Test
    void hasAvatarNegative() {
        assertFalse(testSubject.hasAvatar());
    }

    @Test
    void getAvatar() {
        mockAvatar();
        assertEquals(avatarElement, testSubject.getAvatar().getWrappedElement());
    }

    @Test
    void hasIcon() {
        mockIcon();
        assertTrue(testSubject.hasIcon());
    }

    @Test
    void hasIconNegative() {
        assertFalse(testSubject.hasIcon());
    }

    @Test
    void getIcon() {
        mockIcon();
        assertEquals(iconElement, testSubject.getIcon().getWrappedElement());
    }

    @Test
    void getLabel() {
        assertEquals(labelElement, testSubject.getLabel().getWrappedElement());
    }

    @Test
    void hasDeleteIcon() {
        mockDeleteIcon();
        assertTrue(testSubject.hasDeleteIcon());
    }

    @Test
    void hasDeleteIconNegative() {
        assertFalse(testSubject.hasDeleteIcon());
    }

    @Test
    void getDeleteIcon() {
        mockDeleteIcon();
        assertEquals(deleteIconElement, testSubject.getDeleteIcon().getWrappedElement());
    }

    @Test
    void avatarLocator() {
        assertEquals(By.className("MuiChip-avatar"), testSubject.avatarLocator());
    }

    @Test
    void iconLocator() {
        assertEquals(By.className("MuiChip-icon"), testSubject.iconLocator());
    }

    @Test
    void deleteIconLocator() {
        assertEquals(By.className("MuiChip-deleteIcon"), testSubject.deleteIconLocator());
    }

    @Test
    void isClickable() {
        when(element.getDomAttribute("class")).thenReturn(
                "MuiButtonBase-root MuiChip-root MuiChip-colorPrimary MuiChip-clickableColorPrimary "
                        + "MuiChip-deletableColorPrimary MuiChip-clickable");
        assertTrue(testSubject.isClickable());
    }

    @Test
    void isClickableNegative() {
        when(element.getDomAttribute("class")).thenReturn(
                "MuiButtonBase-root MuiChip-root MuiChip-colorPrimary MuiChip-clickableColorPrimary "
                        + "MuiChip-deletableColorPrimary");
        assertFalse(testSubject.isClickable());
    }

    @Test
    void isDeletable() {
        mockDeleteIcon();
        assertTrue(testSubject.isDeletable());
    }

    @Test
    void isDeletableNegative() {
        assertFalse(testSubject.isDeletable());
    }

    @Test
    void testToString() {
        when(element.toString()).thenReturn("element-toString");
        assertEquals("MuiChip{element=element-toString}", testSubject.toString());
    }
}
