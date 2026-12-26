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

package com.github.grossopa.selenium.component.mui.v4.inputs;

import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.selenium.core.locator.By2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.ArrayList;
import java.util.List;

import static com.github.grossopa.selenium.component.mui.MuiVersion.V4;
import static com.github.grossopa.selenium.component.mui.MuiVersion.V5;
import static com.github.grossopa.selenium.component.mui.MuiVersion.V6;
import static java.util.Arrays.asList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link MuiRating}
 *
 * @author Jack Yin
 * @since 1.0
 */
class MuiRatingTest {

    MuiRating testSubject;
    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    MuiConfig config = mock(MuiConfig.class);

    WebComponent starComponent1 = mock(WebComponent.class);
    WebComponent starComponent2 = mock(WebComponent.class);
    WebComponent starComponent3 = mock(WebComponent.class);
    WebComponent starComponent4 = mock(WebComponent.class);
    WebComponent starComponent5 = mock(WebComponent.class);
    WebComponent starComponentParent1 = mock(WebComponent.class);
    WebComponent starComponentParent2 = mock(WebComponent.class);
    WebComponent starComponentParent3 = mock(WebComponent.class);
    WebComponent starComponentParent4 = mock(WebComponent.class);
    WebComponent starComponentParent5 = mock(WebComponent.class);

    List<WebComponent> starComponents = asList(starComponent1, starComponent2, starComponent3, starComponent4,
            starComponent5);

    @BeforeEach
    void setUp() {
        WebElement starElement1 = mock(WebElement.class);
        WebElement starElement2 = mock(WebElement.class);
        WebElement starElement3 = mock(WebElement.class);
        WebElement starElement4 = mock(WebElement.class);
        WebElement starElement5 = mock(WebElement.class);
        List<WebElement> starElements = asList(starElement1, starElement2, starElement3, starElement4, starElement5);

        when(element.findElements(By.className("MuiRating-icon"))).thenReturn(starElements);
        when(driver.mapElement(starElement1)).thenReturn(starComponent1);
        when(driver.mapElement(starElement2)).thenReturn(starComponent2);
        when(driver.mapElement(starElement3)).thenReturn(starComponent3);
        when(driver.mapElement(starElement4)).thenReturn(starComponent4);
        when(driver.mapElement(starElement5)).thenReturn(starComponent5);

        when(starComponent1.findComponent(By2.parent())).thenReturn(starComponentParent1);
        when(starComponent2.findComponent(By2.parent())).thenReturn(starComponentParent2);
        when(starComponent3.findComponent(By2.parent())).thenReturn(starComponentParent3);
        when(starComponent4.findComponent(By2.parent())).thenReturn(starComponentParent4);
        when(starComponent5.findComponent(By2.parent())).thenReturn(starComponentParent5);


        testSubject = new MuiRating(element, driver, config);
        when(config.getCssPrefix()).thenReturn("Mui");
    }

    /**
     * Mocks a rating with fractional precision, e.g. decimalCount 2 and iconCount 4 simulates a 2-stars rating
     * with precision 0.5.
     *
     * @param decimalCount the number of MuiRating-decimal spans
     * @param iconCount the number of MuiRating-icon spans
     */
    private void mockDecimalRating(int decimalCount, int iconCount) {
        List<WebElement> decimals = new ArrayList<>();
        for (int i = 0; i < decimalCount; i++) {
            decimals.add(mock(WebElement.class));
        }
        when(element.findElements(By.className("MuiRating-decimal"))).thenReturn(decimals);

        List<WebElement> icons = new ArrayList<>();
        for (int i = 0; i < iconCount; i++) {
            icons.add(mock(WebElement.class));
        }
        when(element.findElements(By.className("MuiRating-icon"))).thenReturn(icons);
        for (int i = 0; i < iconCount; i++) {
            when(driver.mapElement(icons.get(i))).thenReturn(starComponents.get(i));
        }
    }

    @Test
    void getComponentName() {
        assertEquals("Rating", testSubject.getComponentName());
    }

    @Test
    void versions() {
        assertTrue(testSubject.versions().contains(V4));
        assertTrue(testSubject.versions().contains(V5));
        assertTrue(testSubject.versions().contains(V6));
    }

    @Test
    void getValue() {
        when(starComponent3.attributeContains(eq("class"), any())).thenReturn(true);
        assertEquals(3.0, testSubject.getValue());
    }

    @Test
    void getValueFromCheckedInput() {
        WebElement checkedInput = mock(WebElement.class);
        when(checkedInput.getAttribute("value")).thenReturn("2.5");
        when(element.findElements(By.cssSelector("input:checked"))).thenReturn(List.of(checkedInput));
        assertEquals(2.5, testSubject.getValue());
    }

    @Test
    void getValueFromCheckedEmptyInput() {
        WebElement checkedInput = mock(WebElement.class);
        when(checkedInput.getAttribute("value")).thenReturn("");
        when(element.findElements(By.cssSelector("input:checked"))).thenReturn(List.of(checkedInput));
        assertEquals(0.0, testSubject.getValue());
    }

    @Test
    void getValueReadOnlyWithPrecision() {
        mockDecimalRating(2, 4);
        when(starComponent1.attributeContains("class", "MuiRating-iconFilled")).thenReturn(true);
        when(starComponent2.attributeContains("class", "MuiRating-iconFilled")).thenReturn(true);
        when(starComponent3.attributeContains("class", "MuiRating-iconFilled")).thenReturn(true);
        assertEquals(1.5, testSubject.getValue());
    }

    @Test
    void setValue() {
        testSubject.setValue(2);
        verify(starComponentParent2).click();
    }

    @Test
    void setValue_invalid() {
        assertThrows(IllegalArgumentException.class, () -> testSubject.setValue(6));
        assertThrows(IllegalArgumentException.class, () -> testSubject.setValue(-1));
    }

    @Test
    void setValueDoubleWithPrecision() {
        mockDecimalRating(2, 4);
        when(starComponentParent4.getSize()).thenReturn(new Dimension(20, 10));
        Actions actions = mock(Actions.class);
        when(driver.createActions()).thenReturn(actions);
        when(actions.moveToElement(starComponentParent4, -2, 5)).thenReturn(actions);
        when(actions.click()).thenReturn(actions);

        testSubject.setValue(1.5);

        verify(actions).perform();
    }

    @Test
    void setValueDouble_invalid() {
        assertThrows(IllegalArgumentException.class, () -> testSubject.setValue(5.5));
        assertThrows(IllegalArgumentException.class, () -> testSubject.setValue(-0.5));
    }

    @Test
    void setValueDoubleZeroDoesNotClick() {
        testSubject.setValue(0d);
        verify(starComponentParent1, never()).click();
        verify(starComponentParent2, never()).click();
    }

    @Test
    void getPrecision() {
        assertEquals(1.0, testSubject.getPrecision());
    }

    @Test
    void getPrecisionWithDecimals() {
        mockDecimalRating(2, 4);
        assertEquals(0.5, testSubject.getPrecision());
    }

    @Test
    void getMaxValue() {
        assertEquals(5, testSubject.getMaxValue());
    }

    @Test
    void getMaxValueWithDecimals() {
        mockDecimalRating(2, 4);
        assertEquals(2, testSubject.getMaxValue());
    }

    @Test
    void getStars() {
        List<WebComponent> stars = testSubject.getStars();
        assertEquals(5, stars.size());
        assertEquals(starComponent1, stars.get(0));
        assertEquals(starComponent2, stars.get(1));
        assertEquals(starComponent3, stars.get(2));
        assertEquals(starComponent4, stars.get(3));
        assertEquals(starComponent5, stars.get(4));
    }

    @Test
    void isReadOnly() {
        when(element.getDomAttribute("class")).thenReturn("MuiRating-root Mui-readOnly");
        assertTrue(testSubject.isReadOnly());
        
        when(element.getDomAttribute("class")).thenReturn("MuiRating-root");
        assertFalse(testSubject.isReadOnly());
    }
}