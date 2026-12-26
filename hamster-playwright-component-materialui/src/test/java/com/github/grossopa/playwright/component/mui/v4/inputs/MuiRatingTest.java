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
package com.github.grossopa.playwright.component.mui.v4.inputs;

import com.github.grossopa.playwright.component.mui.MuiVersion;
import com.github.grossopa.playwright.component.mui.config.MuiConfig;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.WebComponent;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.BoundingBox;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MuiRatingTest {
    MuiRating testSubject;
    Locator locator = mock(Locator.class);
    ComponentDriver driver = mock(ComponentDriver.class);
    MuiConfig config = new MuiConfig();

    @BeforeEach
    void setUp() {
        testSubject = new MuiRating(locator, driver, config);
    }

    @Test
    void getComponentName() {
        assertEquals("Rating", testSubject.getComponentName());
    }

    @Test
    void versions() {
        assertEquals(EnumSet.of(MuiVersion.V4, MuiVersion.V5, MuiVersion.V6), testSubject.versions());
    }

    @Test
    void isReadOnlyTrue() {
        when(locator.getAttribute("class")).thenReturn("MuiRating-root Mui-readOnly");
        assertTrue(testSubject.isReadOnly());
    }

    @Test
    void isReadOnlyFalse() {
        when(locator.getAttribute("class")).thenReturn("MuiRating-root");
        assertFalse(testSubject.isReadOnly());
    }

    @Test
    void isReadOnlyNull() {
        when(locator.getAttribute("class")).thenReturn(null);
        assertFalse(testSubject.isReadOnly());
    }

    private void mockStars(Locator... starLocators) {
        Locator childLocator = mock(Locator.class);
        when(locator.locator(anyString())).thenReturn(childLocator);
        when(childLocator.all()).thenReturn(List.of(starLocators));
        // editable ratings expose the value via the checked input, default to no checked input
        Locator checkedInputsLocator = mock(Locator.class);
        when(checkedInputsLocator.all()).thenReturn(List.of());
        when(locator.locator("input:checked")).thenReturn(checkedInputsLocator);
    }

    /**
     * Mocks a 2-stars rating with precision 0.5 (4 icons in 2 decimal containers).
     *
     * @param filledIcons the number of icons with the MuiRating-iconFilled class
     * @return the mocked icon locators
     */
    private List<Locator> mockDecimalRating(int filledIcons) {
        List<Locator> icons = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            Locator icon = mock(Locator.class);
            String className = i < filledIcons ? "MuiRating-icon MuiRating-iconFilled" : "MuiRating-icon";
            when(icon.getAttribute("class")).thenReturn(className);
            icons.add(icon);
        }
        Locator starsLocator = mock(Locator.class);
        when(starsLocator.all()).thenReturn(icons);
        Locator decimalsLocator = mock(Locator.class);
        when(decimalsLocator.all()).thenReturn(List.of(mock(Locator.class), mock(Locator.class)));
        Locator checkedInputsLocator = mock(Locator.class);
        when(checkedInputsLocator.all()).thenReturn(List.of());
        when(locator.locator(".MuiRating-icon")).thenReturn(starsLocator);
        when(locator.locator(".MuiRating-decimal")).thenReturn(decimalsLocator);
        when(locator.locator("input:checked")).thenReturn(checkedInputsLocator);
        return icons;
    }

    @Test
    void getStars() {
        Locator star1 = mock(Locator.class);
        Locator star2 = mock(Locator.class);
        mockStars(star1, star2);
        List<WebComponent> stars = testSubject.getStars();
        assertEquals(2, stars.size());
    }

    @Test
    void getMaxValue() {
        mockStars(mock(Locator.class), mock(Locator.class), mock(Locator.class));
        assertEquals(3, testSubject.getMaxValue());
    }

    @Test
    void getValueReturnsThree() {
        Locator star1 = mock(Locator.class);
        Locator star2 = mock(Locator.class);
        Locator star3 = mock(Locator.class);
        when(star1.getAttribute("class")).thenReturn("MuiRating-icon MuiRating-iconFilled");
        when(star2.getAttribute("class")).thenReturn("MuiRating-icon MuiRating-iconFilled");
        when(star3.getAttribute("class")).thenReturn("MuiRating-icon MuiRating-iconFilled");
        mockStars(star1, star2, star3);
        assertEquals(3.0, testSubject.getValue());
    }

    @Test
    void getValueReturnsZeroWhenNoFilled() {
        Locator star1 = mock(Locator.class);
        Locator star2 = mock(Locator.class);
        when(star1.getAttribute("class")).thenReturn("MuiRating-icon");
        when(star2.getAttribute("class")).thenReturn("MuiRating-icon");
        mockStars(star1, star2);
        assertEquals(0.0, testSubject.getValue());
    }

    @Test
    void getValueReturnsZeroWhenNoStars() {
        mockStars();
        assertEquals(0.0, testSubject.getValue());
    }

    @Test
    void getValueFromCheckedInput() {
        mockStars();
        Locator checkedInput = mock(Locator.class);
        when(checkedInput.getAttribute("value")).thenReturn("2.5");
        Locator checkedInputsLocator = mock(Locator.class);
        when(checkedInputsLocator.all()).thenReturn(List.of(checkedInput));
        when(locator.locator("input:checked")).thenReturn(checkedInputsLocator);
        assertEquals(2.5, testSubject.getValue());
    }

    @Test
    void getValueFromCheckedEmptyInput() {
        mockStars();
        Locator checkedInput = mock(Locator.class);
        when(checkedInput.getAttribute("value")).thenReturn("");
        Locator checkedInputsLocator = mock(Locator.class);
        when(checkedInputsLocator.all()).thenReturn(List.of(checkedInput));
        when(locator.locator("input:checked")).thenReturn(checkedInputsLocator);
        assertEquals(0.0, testSubject.getValue());
    }

    @Test
    void getValueReadOnlyWithPrecision() {
        mockDecimalRating(3);
        assertEquals(1.5, testSubject.getValue());
    }

    @Test
    void getPrecision() {
        mockStars(mock(Locator.class), mock(Locator.class));
        assertEquals(1.0, testSubject.getPrecision());
    }

    @Test
    void getPrecisionWithDecimals() {
        mockDecimalRating(0);
        assertEquals(0.5, testSubject.getPrecision());
    }

    @Test
    void getMaxValueWithDecimals() {
        mockDecimalRating(0);
        assertEquals(2, testSubject.getMaxValue());
    }

    @Test
    void setValueClicksStar() {
        Locator star1 = mock(Locator.class);
        Locator star2 = mock(Locator.class);
        when(star1.getAttribute("class")).thenReturn("MuiRating-icon");
        when(star2.getAttribute("class")).thenReturn("MuiRating-icon");
        mockStars(star1, star2);
        testSubject.setValue(2);
        verify(star2).click();
    }

    @Test
    void setValueZeroDoesNotClick() {
        Locator star1 = mock(Locator.class);
        mockStars(star1);
        testSubject.setValue(0);
        verify(star1, never()).click();
    }

    @Test
    void setValueTooLargeThrows() {
        mockStars(mock(Locator.class));
        assertThrows(IllegalArgumentException.class, () -> testSubject.setValue(5));
    }

    @Test
    void setValueNegativeThrows() {
        mockStars(mock(Locator.class));
        assertThrows(IllegalArgumentException.class, () -> testSubject.setValue(-1));
    }

    @Test
    void setValueDoubleClicksStar() {
        Locator star1 = mock(Locator.class);
        Locator star2 = mock(Locator.class);
        mockStars(star1, star2);
        testSubject.setValue(2.0);
        verify(star2).click();
    }

    @Test
    void setValueDoubleWithPrecision() {
        List<Locator> icons = mockDecimalRating(3);
        Locator label = mock(Locator.class);
        when(icons.get(3).locator("xpath=..")).thenReturn(label);
        BoundingBox boundingBox = new BoundingBox();
        boundingBox.x = 0;
        boundingBox.y = 0;
        boundingBox.width = 20;
        boundingBox.height = 10;
        when(label.boundingBox()).thenReturn(boundingBox);

        testSubject.setValue(1.5);

        ArgumentCaptor<Locator.ClickOptions> captor = ArgumentCaptor.forClass(Locator.ClickOptions.class);
        verify(label).click(captor.capture());
        assertEquals(7.5, captor.getValue().position.x);
        assertEquals(5.0, captor.getValue().position.y);
    }

    @Test
    void setValueDoubleTooLargeThrows() {
        mockStars(mock(Locator.class));
        assertThrows(IllegalArgumentException.class, () -> testSubject.setValue(1.5));
    }

    @Test
    void setValueDoubleNegativeThrows() {
        mockStars(mock(Locator.class));
        assertThrows(IllegalArgumentException.class, () -> testSubject.setValue(-0.5));
    }
}
