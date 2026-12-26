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
package com.github.grossopa.hamster.selenium.component.mat.main;

import com.github.grossopa.hamster.selenium.component.mat.config.MatConfig;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static com.google.common.collect.Lists.newArrayList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Tests for {@link MatFormField}
 *
 * @author Jack Yin
 * @since 1.6
 */
class MatFormFieldTest {

    MatFormField testSubject;

    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    MatConfig config = mock(MatConfig.class);

    @BeforeEach
    void setUp() {
        when(config.getComponentCssPrefix()).thenReturn("mat-mdc-");
        when(config.getTagPrefix()).thenReturn("mat-");
        testSubject = new MatFormField(element, driver, config);
    }

    @Test
    void validate() {
        when(element.getDomAttribute("class")).thenReturn("mat-mdc-form-field");
        assertTrue(testSubject.validate());
    }

    @Test
    void validateFalse() {
        when(element.getDomAttribute("class")).thenReturn("mat-mdc-form-field-333");
        assertFalse(testSubject.validate());
    }


    @Test
    void getComponentName() {
        assertEquals("FormField", testSubject.getComponentName());
    }

    @Test
    void testToString() {
        when(element.toString()).thenReturn("inner-element");
        assertEquals("MatFormField{element=inner-element}", testSubject.toString());
    }

    @Test
    void getPrefix() {
        // MDC path returns empty, fallback to legacy
        when(element.findElements(By.className("mat-mdc-form-field-text-prefix"))).thenReturn(newArrayList());
        WebElement prefixElement = mock(WebElement.class);
        when(element.findElement(By.className("mat-mdc-form-field-prefix"))).thenReturn(prefixElement);
        assertEquals(prefixElement, testSubject.getPrefix().getWrappedElement());
    }

    @Test
    void getPrefixMdc() {
        WebElement prefixElement = mock(WebElement.class);
        when(element.findElements(By.className("mat-mdc-form-field-text-prefix"))).thenReturn(
                newArrayList(prefixElement));
        assertNotNull(testSubject.getPrefix());
    }

    @Test
    void getSuffixMdc() {
        WebElement suffixElement = mock(WebElement.class);
        when(element.findElements(By.className("mat-mdc-form-field-text-suffix"))).thenReturn(
                newArrayList(suffixElement));
        assertNotNull(testSubject.getSuffix());
    }

    @Test
    void getHintMdc() {
        WebElement hintElement = mock(WebElement.class);
        when(element.findElements(By.className("mat-mdc-form-field-hint"))).thenReturn(
                newArrayList(hintElement));
        assertNotNull(testSubject.getHint());
    }

    @Test
    void getLabelMdc() {
        WebElement labelElement = mock(WebElement.class);
        when(element.findElements(By.cssSelector(".mat-mdc-floating-label"))).thenReturn(
                newArrayList(labelElement));
        assertNotNull(testSubject.getLabel());
    }

    @Test
    void getErrorMdc() {
        WebElement wrapperElement = mock(WebElement.class);
        when(element.findElement(By.className("mat-mdc-form-field-subscript-wrapper"))).thenReturn(wrapperElement);
        WebElement errorElement = mock(WebElement.class);
        when(wrapperElement.findElements(By.className("mat-mdc-form-field-error"))).thenReturn(
                newArrayList(errorElement));
        assertNotNull(testSubject.getError());
    }

    @Test
    void getInfix() {
        WebElement infixElement = mock(WebElement.class);
        when(element.findElement(By.className("mat-mdc-form-field-infix"))).thenReturn(infixElement);
        assertEquals(infixElement, testSubject.getInfix().getWrappedElement());
    }

    @Test
    void getSuffix() {
        // MDC path returns empty, fallback to legacy
        when(element.findElements(By.className("mat-mdc-form-field-text-suffix"))).thenReturn(newArrayList());
        WebElement suffixElement = mock(WebElement.class);
        when(element.findElement(By.className("mat-mdc-form-field-suffix"))).thenReturn(suffixElement);
        assertEquals(suffixElement, testSubject.getSuffix().getWrappedElement());
    }

    @Test
    void getHint() {
        // MDC path returns empty, fallback to legacy
        when(element.findElements(By.className("mat-mdc-form-field-hint"))).thenReturn(newArrayList());
        WebElement hintElement = mock(WebElement.class);
        when(element.findElement(By.className("mat-mdc-hint"))).thenReturn(hintElement);
        assertEquals(hintElement, testSubject.getHint().getWrappedElement());
    }

    @Test
    void getInput() {
        WebElement infixElement = mock(WebElement.class);
        when(element.findElement(By.className("mat-mdc-form-field-infix"))).thenReturn(infixElement);

        WebElement inputElement = mock(WebElement.class);
        when(infixElement.findElement(By.xpath("./input"))).thenReturn(inputElement);
        assertEquals(inputElement, testSubject.getInput().getWrappedElement());
    }

    @Test
    void getLabel() {
        // MDC path returns empty, fallback to legacy
        when(element.findElements(By.cssSelector(".mat-mdc-floating-label"))).thenReturn(newArrayList());
        WebElement infixElement = mock(WebElement.class);
        when(element.findElement(By.className("mat-mdc-form-field-infix"))).thenReturn(infixElement);

        WebElement labelElement = mock(WebElement.class);
        when(infixElement.findElement(By.xpath(
                ".//*[contains(@class,\"mat-mdc-form-field-label-wrapper\")]/child::label/child::mat-label"))).thenReturn(
                labelElement);
        assertEquals(labelElement, testSubject.getLabel().getWrappedElement());
    }

    @Test
    void getError() {
        WebElement wrapperElement = mock(WebElement.class);
        when(element.findElement(By.className("mat-mdc-form-field-subscript-wrapper"))).thenReturn(wrapperElement);
        // MDC path returns empty, fallback to legacy
        when(wrapperElement.findElements(By.className("mat-mdc-form-field-error"))).thenReturn(newArrayList());
        WebElement errorElement = mock(WebElement.class);
        when(wrapperElement.findElement(By.className("mat-mdc-error"))).thenReturn(errorElement);
        assertEquals(errorElement, testSubject.getError().getWrappedElement());
    }

}
