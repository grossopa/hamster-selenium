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
package com.github.grossopa.selenium.recorder.capture;

import com.google.gson.JsonObject;
import org.openqa.selenium.By;

import java.util.Objects;
import java.util.Set;

import static java.util.Objects.requireNonNull;
import static org.apache.commons.lang3.StringUtils.isBlank;

/**
 * A serializable element locator used to limit a page inventory to one element subtree. The wire format is
 * {@code {"type":"css","value":"#checkout"}} so an observer or an AI planner can propose the same scope to an
 * independent recorder process.
 *
 * <p>The supported types mirror the common Selenium locator strategies plus the locator candidate types used by the
 * capture agent ({@code cssPath} and {@code text}).
 *
 * @author Jack Yin
 * @since 1.19
 */
public final class CaptureLocator {

    /**
     * CSS selector type.
     */
    public static final String CSS = "css";

    /**
     * CSS path type captured by the agent; evaluated as a CSS selector.
     */
    public static final String CSS_PATH = "cssPath";

    /**
     * XPath type.
     */
    public static final String XPATH = "xpath";

    /**
     * Element id type.
     */
    public static final String ID = "id";

    /**
     * Element name type.
     */
    public static final String NAME = "name";

    /**
     * Class name type.
     */
    public static final String CLASS_NAME = "className";

    /**
     * Tag name type.
     */
    public static final String TAG_NAME = "tagName";

    /**
     * Exact link text type.
     */
    public static final String LINK_TEXT = "linkText";

    /**
     * Partial link text type.
     */
    public static final String PARTIAL_LINK_TEXT = "partialLinkText";

    /**
     * Exact visible text type, evaluated with a normalized-text XPath.
     */
    public static final String TEXT = "text";

    private static final Set<String> TYPES = Set.of(CSS, CSS_PATH, XPATH, ID, NAME, CLASS_NAME, TAG_NAME,
            LINK_TEXT, PARTIAL_LINK_TEXT, TEXT);

    private final String type;
    private final String value;

    private CaptureLocator(String type, String value) {
        this.type = type;
        this.value = value;
    }

    /**
     * Creates a CSS selector locator.
     *
     * @param selector the CSS selector
     * @return the locator
     */
    public static CaptureLocator css(String selector) {
        return of(CSS, selector);
    }

    /**
     * Creates an XPath locator.
     *
     * @param expression the XPath expression
     * @return the locator
     */
    public static CaptureLocator xpath(String expression) {
        return of(XPATH, expression);
    }

    /**
     * Creates an id locator.
     *
     * @param id the element id
     * @return the locator
     */
    public static CaptureLocator id(String id) {
        return of(ID, id);
    }

    /**
     * Creates a name locator.
     *
     * @param name the element name
     * @return the locator
     */
    public static CaptureLocator name(String name) {
        return of(NAME, name);
    }

    /**
     * Creates a class name locator.
     *
     * @param className the class name
     * @return the locator
     */
    public static CaptureLocator className(String className) {
        return of(CLASS_NAME, className);
    }

    /**
     * Creates a tag name locator.
     *
     * @param tagName the tag name
     * @return the locator
     */
    public static CaptureLocator tagName(String tagName) {
        return of(TAG_NAME, tagName);
    }

    /**
     * Creates a link text locator.
     *
     * @param linkText the exact link text
     * @return the locator
     */
    public static CaptureLocator linkText(String linkText) {
        return of(LINK_TEXT, linkText);
    }

    /**
     * Creates a partial link text locator.
     *
     * @param partialLinkText the partial link text
     * @return the locator
     */
    public static CaptureLocator partialLinkText(String partialLinkText) {
        return of(PARTIAL_LINK_TEXT, partialLinkText);
    }

    /**
     * Creates a locator from a wire type and value.
     *
     * @param type  the locator type, one of the constants on this class
     * @param value the locator value
     * @return the locator
     * @throws IllegalArgumentException when the type is unsupported or the value is blank
     */
    public static CaptureLocator of(String type, String value) {
        requireNonNull(type, "type is required");
        requireNonNull(value, "value is required");
        if (!TYPES.contains(type)) {
            throw new IllegalArgumentException("unsupported locator type: " + type);
        }
        if (isBlank(value)) {
            throw new IllegalArgumentException("locator value is required");
        }
        return new CaptureLocator(type, value);
    }

    /**
     * Parses a locator from its wire format.
     *
     * @param json the JSON object with {@code type} and {@code value}
     * @return the locator
     * @throws IllegalArgumentException when the JSON is malformed or the locator is unsupported
     */
    public static CaptureLocator fromJson(JsonObject json) {
        requireNonNull(json, "json is required");
        if (!json.has("type") || !json.get("type").isJsonPrimitive()
                || !json.has("value") || !json.get("value").isJsonPrimitive()) {
            throw new IllegalArgumentException("locator requires type and value");
        }
        return of(json.get("type").getAsString(), json.get("value").getAsString());
    }

    /**
     * Returns the locator type.
     *
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * Returns the locator value.
     *
     * @return the value
     */
    public String getValue() {
        return value;
    }

    /**
     * Converts this locator to a Selenium {@link By} instance.
     *
     * @return the Selenium locator
     */
    public By toBy() {
        return switch (type) {
            case CSS, CSS_PATH -> By.cssSelector(value);
            case XPATH -> By.xpath(value);
            case ID -> By.id(value);
            case NAME -> By.name(value);
            case CLASS_NAME -> By.className(value);
            case TAG_NAME -> By.tagName(value);
            case LINK_TEXT -> By.linkText(value);
            case PARTIAL_LINK_TEXT -> By.partialLinkText(value);
            case TEXT -> By.xpath("//*[normalize-space()=" + xpathLiteral(value) + "]");
            default -> throw new IllegalStateException("unsupported locator type: " + type);
        };
    }

    /**
     * Serializes this locator to its wire format.
     *
     * @return the JSON object
     */
    public JsonObject toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("type", type);
        json.addProperty("value", value);
        return json;
    }

    private static String xpathLiteral(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        if (!value.contains("\"")) {
            return "\"" + value + "\"";
        }
        String[] parts = value.split("'", -1);
        StringBuilder literal = new StringBuilder("concat(");
        for (int index = 0; index < parts.length; index++) {
            if (index > 0) {
                literal.append(", \"'\", ");
            }
            literal.append('\'').append(parts[index]).append('\'');
        }
        return literal.append(')').toString();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CaptureLocator that)) {
            return false;
        }
        return type.equals(that.type) && value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, value);
    }

    @Override
    public String toString() {
        return type + "=" + value;
    }
}
