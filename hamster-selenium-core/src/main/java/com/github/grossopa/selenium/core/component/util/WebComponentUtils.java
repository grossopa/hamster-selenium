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
package com.github.grossopa.selenium.core.component.util;

import com.github.grossopa.selenium.core.component.WebComponent;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;

import java.util.stream.Collectors;

import static java.util.Arrays.stream;
import static org.apache.commons.lang3.StringUtils.strip;
import static org.apache.commons.lang3.Strings.CI;

/**
 * The utils for {@link org.openqa.selenium.WebElement} and {@link WebComponent}.
 *
 * @author Jack Yin
 * @since 1.0
 */
public class WebComponentUtils {

    /**
     * Private constructor
     */
    private WebComponentUtils() {
        throw new AssertionError();
    }

    /**
     * Whether the attribute of the element contains the desired value, it uses a single space as splitter. Examples:
     * <p>
     * &lt;div class="attr-1 attr-2 attr-3"&gt;Some text&lt;/div&gt;
     * </p>
     *
     * <ul>
     *   <li>attributeContains(element, "class", "attr-1") == true</li>
     *   <li>attributeContains(element, "class", "attr-4") == false</li>
     *   <li>attributeContains(element, "class", "attr") == false // require full value to be present</li>
     *   <li>attributeContains(element, "class", "ATTR-1") == false // case sensitive</li>
     * </ul>
     *
     * @param element the attribute of the element to evaluate
     * @param attributeName the name of the tested attribute
     * @param attributeValue the desired value of the attribute
     * @return true for found any matches
     */
    public static boolean attributeContains(WebElement element, String attributeName, String attributeValue) {
        return attributeContains(element, attributeName, attributeValue, " ");
    }

    /**
     * Whether the style attribute contains desired value.
     * <p>
     * {@code
     * <div style="display : block; width: 200px; height: 50% ;   ">
     *
     * <ul>
     *   <li>styleContains(element, "display", "block") == true</li>
     *   <li>styleContains(element, "display", "none") == false</li>
     *   <li>styleContains(element, "background-color", "white") == false // require full value to be present</li>
     *   <li>styleContains(element, "WIDTH", "200PX") == true // case insensitive</li>
     * </ul>
     * }
     *
     * @param element the element to find the style from
     * @param styleName the name of the style to find
     * @param styleValue the value of the style to find
     * @return true for found any matches
     */
    public static boolean styleContains(WebElement element, String styleName, String styleValue) {
        return stream(element.getDomAttribute("style").split(";")).map(
                        str -> stream(str.split(":")).map(String::strip).collect(Collectors.joining(":")))
                .anyMatch(str -> CI.equals(str, styleName + ":" + styleValue));
    }

    /**
     * Whether the attribute of the element contains the desired value. Examples:
     * <p>
     * &lt;div class="attr-1;attr-2 ; attr-3"&gt;Some text&lt;/div&gt;
     * </p>
     *
     * <ul>
     *   <li>attributeContains(element, "class", "attr-1", ";") == true</li>
     *   <li>attributeContains(element, "class", "attr-4", ";") == false</li>
     *   <li>attributeContains(element, "class", "attr", ";") == false // require full value to be present</li>
     *   <li>attributeContains(element, "class", "ATTR-1", ";") == false // case sensitive</li>
     * </ul>
     *
     * @param element the attribute of the element to evaluate
     * @param attributeName the name of the tested attribute
     * @param attributeValue the desired value of the attribute
     * @param splitRegex the split String
     * @return true for found any matches
     */
    public static boolean attributeContains(WebElement element, String attributeName, String attributeValue,
            String splitRegex) {
        String elementAttributeValue = element.getDomAttribute(attributeName);
        if (StringUtils.isBlank(elementAttributeValue)) {
            return false;
        }
        return stream(elementAttributeValue.split(splitRegex)).anyMatch(css -> strip(css).equals(attributeValue));
    }

    /**
     * Gets the center point of the given rectangle.
     *
     * @param rect the rectangle
     * @return center point
     */
    public static Point getCenter(Rectangle rect) {
        return getCenter(rect.x, rect.y, rect.height, rect.width);
    }

    /**
     * Gets the center point of the given rectangle.
     *
     * @param x x point
     * @param y y point
     * @param height height of the rectangle
     * @param width width of the rectangle
     * @return center point
     */
    public static Point getCenter(int x, int y, int height, int width) {
        return new Point(x + (width >> 1), y + (height >> 1));
    }
}
