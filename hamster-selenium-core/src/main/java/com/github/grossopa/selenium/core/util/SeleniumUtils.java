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

package com.github.grossopa.selenium.core.util;

import com.github.grossopa.selenium.core.element.TextNodeElement;
import com.github.grossopa.selenium.core.element.TextNodeType;
import com.github.grossopa.selenium.core.element.UnknownTextNodeTypeException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;

import jakarta.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static java.util.Arrays.stream;
import static java.util.stream.Collectors.joining;
import static org.apache.commons.lang3.StringUtils.contains;
import static org.apache.commons.lang3.StringUtils.isBlank;
import static org.openqa.selenium.Keys.BACK_SPACE;

/**
 * The Selenium framework utils.
 *
 * <p>This utility class provides various helper methods for common Selenium operations
 * that are not available in the standard Selenium API or are cumbersome to implement.
 * The methods in this class handle edge cases, provide enhanced functionality, and
 * improve the robustness of Selenium-based tests.</p>
 *
 * <p>Key utilities provided:
 * <ul>
 *   <li><strong>Error Handling:</strong> {@link #executeIgnoringStaleElementReference(Supplier, Object)} for graceful handling of stale elements</li>
 *   <li><strong>Element State:</strong> {@link #isNotDisplayed(WebElement)} for safe element visibility checking</li>
 *   <li><strong>Text Operations:</strong> {@link #cleanText(WebElement)} for clearing input fields</li>
 *   <li><strong>XPath Helpers:</strong> {@link #enrichQuote(String)} for proper XPath string escaping</li>
 *   <li><strong>DOM Navigation:</strong> Methods for finding child text nodes and comments</li>
 *   <li><strong>Attribute Handling:</strong> {@link #isTrueAttribute(WebElement, String)} for boolean attribute checking</li>
 * </ul>
 *
 * <p>Example usage:
 * <pre>{@code
 * // Safe element interaction
 * String text = SeleniumUtils.executeIgnoringStaleElementReference(
 *     () -> element.getText(), 
 *     "Default Text"
 * );
 * 
 * // Clean input field
 * SeleniumUtils.cleanText(inputElement);
 * 
 * // Safe visibility check
 * if (!SeleniumUtils.isNotDisplayed(element)) {
 *     // Element is displayed, perform actions
 * }
 * 
 * // Find child text nodes
 * List<TextNodeElement> textNodes = SeleniumUtils.findChildTextNodes(driver, element);
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.1
 */
public class SeleniumUtils {

    /**
     * private constructor
     */
    private SeleniumUtils() {
        throw new AssertionError();
    }

    /**
     * Executes a method with allowance of throwing the {@link StaleElementReferenceException}.
     *
     * @param <T> the return type
     * @param function the function to execute, if {@link StaleElementReferenceException} is thrown then will return the
     * default Value.
     * @param defaultValue the default value to return
     * @return result or defaultValue if function throws {@link StaleElementReferenceException}
     */
    @Nullable
    public static <T> T executeIgnoringStaleElementReference(Supplier<T> function, T defaultValue) {
        try {
            return function.get();
        } catch (StaleElementReferenceException exception) {
            return defaultValue;
        }
    }

    /**
     * Safely determines whether a given element is displayed.
     *
     * <ul>
     *   <li>element is not displayed.</li>
     *   <li>element is stale.</li>
     *   <li>element is null.</li>
     * </ul>
     *
     * @param element the nullable to check
     * @return true if the element is not displayed.
     */
    public static boolean isNotDisplayed(@Nullable WebElement element) {
        try {
            return element == null || !element.isDisplayed();
        } catch (StaleElementReferenceException exception) {
            return true;
        }
    }

    /**
     * Cleans the text of an input element by simulating to press backspace key.
     *
     * @param inputElement the input element to clean
     * @since 1.3
     */
    @SuppressWarnings("java:S6212")
    public static void cleanText(WebElement inputElement) {
        String text = inputElement.getDomAttribute("value");
        if (text == null) {
            // the value attribute may be absent when the value is only set as a DOM property
            text = inputElement.getDomProperty("value");
        }
        if (text == null) {
            return;
        }
        for (int i = 0; i < text.length(); i++) {
            inputElement.sendKeys(BACK_SPACE);
        }
    }

    /**
     * Wraps the term with single or double quotes for xpath query. The function most likely will NOT work if the term
     * contains both single and double quotes.
     *
     * @param term the term to be wrapped
     * @return the wrapped result
     */
    public static String enrichQuote(String term) {
        if (contains(term, '\"')) {
            return '\'' + term + '\'';
        } else {
            return '\"' + term + '\"';
        }
    }

    /**
     * Gets the child text contents, including elements, texts and comments.
     *
     * <p>
     * {@code
     * <div id="the-parent-element">
     *   <!-- comment -->
     *   SOME TEXT
     *   <span id="child-span">some child span text</span>
     *   some other text
     * </div>
     * }</p>
     *
     * @param driver the web driver
     * @param element the parent element to find the child node in
     * @param textNodeProperties text node and comment node including properties
     * @return found result
     */
    @SuppressWarnings("unchecked")
    public static List<Object> findChildNodes(JavascriptExecutor driver, WebElement element,
            String... textNodeProperties) {
        if (textNodeProperties.length == 0) {
            textNodeProperties = TEXT_NODE_PROPERTIES;
        }
        String propertyString = stream(textNodeProperties).map(p -> p + ":nodes[i]." + p).collect(joining(", "));
        //@formatter:off
        return (List<Object>) driver.executeScript(""
                + "var nodes = arguments[0].childNodes;"
                + "var result = [];"
                + "for (var i = 0; i < nodes.length; i++) {"
                + "  if (nodes[i].nodeName === '#text' || nodes[i].nodeName === '#comment') {"
                + "    result.push({" + propertyString + "});"
                + "  } else {"
                + "    result.push(nodes[i]);"
                + "  }"
                + "}"
                + "return result;", element);
        //@formatter:on
    }

    /**
     * Finds the child text and comment nodes. the text will be stripped to remove the potential leading and tailing
     * line breaks.
     *
     * @param driver the root driver to execute the scripts
     * @param element the element to find child text nodes from
     * @return the found result
     */
    public static List<TextNodeElement> findChildTextNodes(JavascriptExecutor driver, WebElement element) {
        return findChildTextNodes(driver, element, true);
    }

    /**
     * Finds the child text and comment nodes.
     *
     * @param driver the root driver to execute the scripts
     * @param element the element to find child text nodes from
     * @param stripText true to strip the text to remove the potential leading and tailing line breaks
     * @return the found result
     */
    @SuppressWarnings("unchecked")
    public static List<TextNodeElement> findChildTextNodes(JavascriptExecutor driver, WebElement element,
            boolean stripText) {
        String propertyString = stream(TEXT_NODE_PROPERTIES).map(p -> p + ":nodes[i]." + p).collect(joining(", "));

        //@formatter:off
        List<Object> lists = (List<Object>) driver.executeScript(""
                + "var nodes = arguments[0].childNodes;"
                + "var result = [];"
                + "for (var i = 0; i < nodes.length; i++) {"
                + "  if (nodes[i].nodeName === '#text' || nodes[i].nodeName === '#comment') {"
                + "    result.push({" + propertyString + "});"
                + "  }"
                + "}"
                + "return result;", element);
        //@formatter:on

        List<TextNodeElement> results = new ArrayList<>();

        for (Object item : lists) {
            if (item instanceof Map) {
                Map<String, Object> map = (Map<String, Object>) item;
                TextNodeType textNodeType = findTextNodeType(map);
                String textNodeText = findTextNodeText(map);

                if (stripText) {
                    textNodeText = textNodeText.strip();
                }

                results.add(new TextNodeElement(textNodeType, textNodeText));
            }
        }
        return results;
    }

    private static final String[] TEXT_NODE_PROPERTIES = {"nodeName", "nodeType", "nodeValue",
            "textContent", "wholeText", "data"};

    private static TextNodeType findTextNodeType(Map<String, Object> map) {
        String nodeTypeString = (String) map.get("nodeName");
        TextNodeType nodeType;
        if ("#comment".equals(nodeTypeString)) {
            nodeType = TextNodeType.COMMENT;
        } else if ("#text".equals(nodeTypeString)) {
            nodeType = TextNodeType.TEXT;
        } else {
            throw new UnknownTextNodeTypeException(nodeTypeString);
        }
        return nodeType;
    }

    private static String findTextNodeText(Map<String, Object> map) {
        // following the order by best property to find the text from
        String[] candidateProperties = {"data", "nodeValue", "textContent", "wholeText"};
        for (String property : candidateProperties) {
            String value = (String) map.get(property);
            if (!isBlank(value)) {
                return value;
            }
        }
        return "";
    }

    /**
     * This method is helpful when there are multiple different values for same meaning of attribute especially for
     * boolean attributes below.
     * <p>
     * async, autofocus, autoplay, checked, compact, complete, controls, declare, defaultchecked, defaultselected,
     * defer, disabled, draggable, ended, formnovalidate, hidden, indeterminate, iscontenteditable, ismap, itemscope,
     * loop, multiple, muted, nohref, noresize, noshade, novalidate, nowrap, open, paused, pubdate, readonly, required,
     * reversed, scoped, seamless, seeking, selected, truespeed, willvalidate
     * </p>
     *
     * @param element the element to find the attribute from
     * @param attributeName the attribute to find from the element
     * @return true if the value is not blank and not false
     */
    public static boolean isTrueAttribute(WebElement element, String attributeName) {
        String value = element.getDomAttribute(attributeName);
        return !("false".equalsIgnoreCase(value) || isBlank(value));
    }

}
