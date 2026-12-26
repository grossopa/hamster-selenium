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
import com.github.grossopa.hamster.selenium.core.util.SimpleEqualsTester;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.DefaultWebComponent;
import com.github.grossopa.selenium.core.locator.By2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.invocation.InvocationOnMock;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link MatSlider}
 *
 * @author Jack Yin
 * @since 1.7
 */
class MatSliderTest {

    MatSlider testSubject;
    WebElement element = mock(WebElement.class);
    ComponentWebDriver driver = mock(ComponentWebDriver.class);
    MatConfig config = mock(MatConfig.class);
    WebElement hiddenInput = mock(WebElement.class);

    Actions actions = mock(Actions.class);
    Actions actions1 = mock(Actions.class);
    Actions actions2 = mock(Actions.class);

    WebElement thumb1 = mock(WebElement.class);
    String rawValue1 = "160.0";

    WebElement sliderWrapper = mock(WebElement.class);

    Integer x = 50;
    Integer y = 150;
    Integer height = 400;
    Integer width = 400;
    Double minValue = 100d;
    Double maxValue = 300d;
    boolean vertical = false;

    Integer thumbRadius = 20;

    private double moveByOffsetAnswer(String rawValue, InvocationOnMock answer) {
        int targetX = answer.getArgument(0);
        int targetY = answer.getArgument(1);
        double currentPercentage = (Double.parseDouble(rawValue) - minValue) / (maxValue - minValue);
        double deltaPercentage;
        if (vertical) {
            deltaPercentage = (double) -targetY / (double) height;
        } else {
            deltaPercentage = (double) targetX / (double) width;
        }
        return minValue + (currentPercentage + deltaPercentage) * (maxValue - minValue);
    }

    @BeforeEach
    void setUp() {
        when(config.getComponentCssPrefix()).thenReturn("mat-mdc-");
        when(config.getTagPrefix()).thenReturn("mat-");
        when(driver.mapElement(any())).then(a -> new DefaultWebComponent(a.getArgument(0), driver));
        when(driver.createActions()).thenReturn(actions);

        when(actions.moveToElement(element)).thenReturn(actions);
        when(actions.clickAndHold(any())).then(a -> {
            DefaultWebComponent thumb = a.getArgument(0);
            if (thumb.getWrappedElement() == thumb1) {
                return actions1;
            } else {
                return actions2;
            }
        });
        when(actions1.moveByOffset(anyInt(), anyInt())).then(a -> {
            double doubleValue = moveByOffsetAnswer(rawValue1, a);
            rawValue1 = String.valueOf((double) Math.round(doubleValue * 100) / 100);
            return actions1;
        });

        when(actions1.release()).thenReturn(actions1);
        when(actions2.release()).thenReturn(actions2);

        when(element.findElement(By.className("mat-mdc-slider-thumb"))).thenReturn(thumb1);
        when(element.findElements(By.className("mat-mdc-slider-thumb"))).thenReturn(List.of(thumb1));
        when(element.findElement(By2.attrExact("type", "hidden", "input"))).thenReturn(hiddenInput);

        when(element.findElement(By.className("mat-mdc-slider-wrapper"))).thenReturn(sliderWrapper);
        when(sliderWrapper.getRect()).then(a -> new Rectangle(x, y, height, width));

        when(element.getDomAttribute("class")).then(a -> "mat-mdc-slider");
        when(hiddenInput.getDomAttribute("value")).then(a -> rawValue1);

        when(element.getDomAttribute("aria-valuemin")).then(a -> minValue.toString());
        when(element.getDomAttribute("aria-valuemax")).then(a -> maxValue.toString());
        when(element.getDomAttribute("aria-valuenow")).then(a -> rawValue1);

        when(thumb1.getRect()).then(a -> {
            double currentPercentage = (Double.parseDouble(rawValue1) - minValue) / (maxValue - minValue);

            int thumbX;
            int thumbY;
            if (vertical) {
                thumbX = x + width / 2 - thumbRadius;
                thumbY = (int) Math.round(y + height * (1 - currentPercentage)) - thumbRadius;
            } else {
                thumbX = (int) Math.round(x + width * currentPercentage) - thumbRadius;
                thumbY = y + height / 2 - thumbRadius;
            }

            return new Rectangle(thumbX, thumbY, thumbRadius << 1, thumbRadius << 1);
        });

        testSubject = new MatSlider(element, driver, config);
    }

    @Test
    void getComponentName() {
        assertEquals("Slider", testSubject.getComponentName());
    }

    @Test
    void validate() {
        when(element.getDomAttribute("class")).thenReturn("mat-mdc-slider");
        assertTrue(testSubject.validate());
    }

    @Test
    void validateNegative() {
        when(element.getDomAttribute("class")).thenReturn("mat-mdc-slider-23");
        assertFalse(testSubject.validate());
    }

    @Test
    void getValue() {
        assertEquals("160.0", testSubject.getValue());
    }

    @Test
    void getValueInteger() {
        assertEquals(160, testSubject.getValueInteger());
    }

    @Test
    void getValueLong() {
        assertEquals(160L, testSubject.getValueLong());
    }

    @Test
    void getValueDouble() {
        assertEquals(160d, testSubject.getValueDouble());
    }

    @Test
    void getMinValue() {
        assertEquals(minValue.toString(), testSubject.getMinValue());
    }

    @Test
    void getMinValueInteger() {
        assertEquals(minValue.intValue(), testSubject.getMinValueInteger());
    }

    @Test
    void getMinValueLong() {
        assertEquals(minValue.longValue(), testSubject.getMinValueLong());
    }

    @Test
    void getMinValueDouble() {
        assertEquals(minValue, testSubject.getMinValueDouble());
    }

    @Test
    void getMaxValue() {
        assertEquals(maxValue.toString(), testSubject.getMaxValue());
    }

    @Test
    void getMaxValueInteger() {
        assertEquals(maxValue.intValue(), testSubject.getMaxValueInteger());
    }

    @Test
    void getMaxValueLong() {
        assertEquals(maxValue.longValue(), testSubject.getMaxValueLong());
    }

    @Test
    void getMaxValueDouble() {
        assertEquals(maxValue, testSubject.getMaxValueDouble());
    }

    @Test
    void getFirstThumb() {
        assertEquals(thumb1, testSubject.getFirstThumb().getWrappedElement());
    }

    @Test
    void isVertical() {
        when(element.getDomAttribute("class")).then(a -> "mat-mdc-slider mat-mdc-slider-vertical");
        assertTrue(testSubject.isVertical());
    }

    @Test
    void isVerticalNegative() {
        when(element.getDomAttribute("class")).then(a -> "mat-mdc-slider ");
        assertFalse(testSubject.isVertical());
    }

    @Test
    void isInverted() {
        when(element.getDomAttribute("class")).then(a -> "mat-mdc-slider mat-mdc-slider-axis-inverted");
        assertTrue(testSubject.isInverted());
    }

    @Test
    void isInvertedNegative() {
        when(element.getDomAttribute("class")).then(a -> "mat-mdc-slider");
        assertFalse(testSubject.isInverted());
    }

    @Test
    void setValueInteger() {
        testSubject.setValue(160);
        assertEquals("160.0", testSubject.getValue());

        testSubject.setValue(240);
        assertEquals("240.0", testSubject.getValue());

        testSubject.setValue(100);
        assertEquals("100.0", testSubject.getValue());

        testSubject.setValue(300);
        assertEquals("300.0", testSubject.getValue());
    }

    @Test
    void setValueLong() {
        testSubject.setValue(160L);
        assertEquals("160.0", testSubject.getValue());

        testSubject.setValue(240L);
        assertEquals("240.0", testSubject.getValue());

        testSubject.setValue(100L);
        assertEquals("100.0", testSubject.getValue());

        testSubject.setValue(300L);
        assertEquals("300.0", testSubject.getValue());
    }

    @Test
    void setValueDouble() {
        testSubject.setValue(160D);
        assertEquals("160.0", testSubject.getValue());

        testSubject.setValue(240D);
        assertEquals("240.0", testSubject.getValue());

        testSubject.setValue(100D);
        assertEquals("100.0", testSubject.getValue());

        testSubject.setValue(300D);
        assertEquals("300.0", testSubject.getValue());
    }

    @Test
    void setValueIntegerOutBoundRight() {
        assertThrows(IllegalArgumentException.class, () -> testSubject.setValue(301));
    }

    @Test
    void setValueIntegerOutBoundLeft() {
        assertThrows(IllegalArgumentException.class, () -> testSubject.setValue(99));
    }

    @Test
    void moveThumbNormal() {
        testSubject.moveThumb(0.1);
        assertEquals("120.0", testSubject.getValue());
        assertEquals("70,330,40,40", rectToString(thumb1.getRect()));

        testSubject.moveThumb(0.2);
        assertEquals("140.0", testSubject.getValue());
        assertEquals("110,330,40,40", rectToString(thumb1.getRect()));

        testSubject.moveThumb(1.0);
        assertEquals("300.0", testSubject.getValue());
        assertEquals("430,330,40,40", rectToString(thumb1.getRect()));

        testSubject.moveThumb(0.0);
        assertEquals("100.0", testSubject.getValue());
        assertEquals("30,330,40,40", rectToString(thumb1.getRect()));
    }

    @Test
    void moveThumbNormalVertical() {
        // sets and verify vertical
        isVertical();
        vertical = true;

        testSubject.moveThumb(0.1);
        assertEquals("280.0", testSubject.getValue());
        assertEquals("230,170,40,40", rectToString(thumb1.getRect()));

        testSubject.moveThumb(0.2);
        assertEquals("260.0", testSubject.getValue());
        assertEquals("230,210,40,40", rectToString(thumb1.getRect()));

        testSubject.moveThumb(1.0);
        assertEquals("100.0", testSubject.getValue());
        assertEquals("230,530,40,40", rectToString(thumb1.getRect()));

        testSubject.moveThumb(0.0);
        assertEquals("300.0", testSubject.getValue());
        assertEquals("230,130,40,40", rectToString(thumb1.getRect()));
    }

    @Test
    void moveThumbOutBoundLeft() {
        assertThrows(IllegalArgumentException.class, () -> testSubject.moveThumb(-0.1));
    }

    @Test
    void moveThumbOutBoundRight() {
        assertThrows(IllegalArgumentException.class, () -> testSubject.moveThumb(1.2));
    }

    private String rectToString(Rectangle rect) {
        return rect.x + "," + rect.y + "," + rect.width + "," + rect.height;
    }

    @Test
    void setValueIntegerByIndex1() {
        assertEquals("150,330,40,40", rectToString(thumb1.getRect()));
        testSubject.setValue(0, 280);
        assertEquals("390,330,40,40", rectToString(thumb1.getRect()));
    }

    @Test
    void setValueIntegerByRef1() {
        assertEquals("150,330,40,40", rectToString(thumb1.getRect()));
        testSubject.setValue(new DefaultWebComponent(thumb1, driver), 280);
        assertEquals("390,330,40,40", rectToString(thumb1.getRect()));
    }

    @Test
    void setValueLongByIndex1() {
        assertEquals("150,330,40,40", rectToString(thumb1.getRect()));
        testSubject.setValue(0, 280L);
        assertEquals("390,330,40,40", rectToString(thumb1.getRect()));
    }

    @Test
    void setValueLongByRef1() {
        assertEquals("150,330,40,40", rectToString(thumb1.getRect()));
        testSubject.setValue(new DefaultWebComponent(thumb1, driver), 280L);
        assertEquals("390,330,40,40", rectToString(thumb1.getRect()));
    }

    @Test
    void setValueDoubleByIndex1() {
        assertEquals("150,330,40,40", rectToString(thumb1.getRect()));
        testSubject.setValue(0, 280d);
        assertEquals("390,330,40,40", rectToString(thumb1.getRect()));
    }

    @Test
    void setValueDoubleByRef1() {
        assertEquals("150,330,40,40", rectToString(thumb1.getRect()));
        testSubject.setValue(new DefaultWebComponent(thumb1, driver), 280d);
        assertEquals("390,330,40,40", rectToString(thumb1.getRect()));
    }

    @Test
    void moveThumbByIndex1() {
        assertEquals("150,330,40,40", rectToString(thumb1.getRect()));
        testSubject.moveThumb(0, 0.9d);
        assertEquals("390,330,40,40", rectToString(thumb1.getRect()));
    }

    @Test
    void moveThumbByRef1() {
        assertEquals("150,330,40,40", rectToString(thumb1.getRect()));
        testSubject.moveThumb(new DefaultWebComponent(thumb1, driver), 0.9d);
        assertEquals("390,330,40,40", rectToString(thumb1.getRect()));
    }

    @Test
    void getAllThumbs() {
        assertEquals(1, testSubject.getAllThumbs().size());
        assertEquals(thumb1, testSubject.getAllThumbs().get(0).getWrappedElement());
    }

    @Test
    void getValueFallbackToInputAttribute() {
        when(element.getDomAttribute("aria-valuenow")).thenReturn(null);
        when(driver.executeScript(anyString(), eq("aria-valuenow"))).thenReturn("42.5");
        assertEquals("42.5", testSubject.getValue());
    }

    @Test
    void getMinValueFallbackToInputAttribute() {
        when(element.getDomAttribute("aria-valuemin")).thenReturn(null);
        when(driver.executeScript(anyString(), eq("min"))).thenReturn("0");
        assertEquals("0", testSubject.getMinValue());
    }

    @Test
    void getMaxValueFallbackToInputAttribute() {
        when(element.getDomAttribute("aria-valuemax")).thenReturn(null);
        when(driver.executeScript(anyString(), eq("max"))).thenReturn("100");
        assertEquals("100", testSubject.getMaxValue());
    }

    @Test
    void getInputAttributeReturnsNullWhenAllEmpty() {
        when(element.getDomAttribute("aria-valuenow")).thenReturn(null);
        when(driver.executeScript(anyString(), anyString())).thenReturn(null);
        assertNull(testSubject.getValue());
    }

    @Test
    void getInputAttributeSkipsEmptyAndNullStrings() {
        when(element.getDomAttribute("aria-valuenow")).thenReturn(null);
        when(driver.executeScript(anyString(), eq("aria-valuenow"))).thenReturn("");
        when(driver.executeScript(anyString(), eq("aria-valuetext"))).thenReturn("null");
        when(driver.executeScript(anyString(), eq("value"))).thenReturn("77");
        assertEquals("77", testSubject.getValue());
    }

    @Test
    void getFirstThumbMdc() {
        WebElement mdcThumb = mock(WebElement.class);
        when(element.findElements(By.className("mdc-slider__thumb"))).thenReturn(List.of(mdcThumb));
        assertEquals(mdcThumb, testSubject.getFirstThumb().getWrappedElement());
    }

    @Test
    void testEquals() {
        WebElement element1 = mock(WebElement.class);
        WebElement element2 = mock(WebElement.class);

        SimpleEqualsTester tester = new SimpleEqualsTester();
        tester.addEqualityGroup(new MatSlider(element1, driver, config), new MatSlider(element1, driver, config));
        tester.addEqualityGroup(new MatSlider(element2, driver, config));

        tester.testEquals();
    }

    @Test
    void testToString() {
        testSubject = new MatSlider(element, driver, config);
        when(element.toString()).thenReturn("element-toString");
        assertEquals("MatSlider{element=element-toString}", testSubject.toString());
    }
}
