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
package com.github.grossopa.selenium.recorder.codegen;

import org.apache.commons.lang3.StringUtils;

import java.util.Locale;

/**
 * Utility for deriving valid Java class names from page names.
 *
 * @author Jack Yin
 * @since 1.15
 */
public class PageObjectNaming {

    /**
     * The suffix appended to generated page object class names if not present.
     */
    public static final String PAGE_SUFFIX = "Page";

    /**
     * private constructor
     */
    private PageObjectNaming() {
        throw new AssertionError();
    }

    /**
     * Derives a valid Java class name from the given page name by capitalizing each alphanumeric segment and appending
     * {@value #PAGE_SUFFIX} if not present, e.g. "user login" to "UserLoginPage". All upper case segments are
     * normalized to lower case first so names captured from CSS text-transform (e.g. "SAVE CHANGES") still produce
     * camel case names.
     *
     * @param pageName the page name to derive the class name from
     * @return the derived class name
     */
    public static String toClassName(String pageName) {
        StringBuilder builder = new StringBuilder();
        int index = 0;
        while (index < pageName.length()) {
            char current = pageName.charAt(index);
            if (Character.isLetterOrDigit(current)) {
                int end = index;
                while (end < pageName.length() && Character.isLetterOrDigit(pageName.charAt(end))) {
                    end++;
                }
                appendSegment(builder, pageName.substring(index, end));
                index = end;
            } else {
                index++;
            }
        }
        String className = builder.isEmpty() ? PAGE_SUFFIX : builder.toString();
        if (Character.isDigit(className.charAt(0))) {
            className = PAGE_SUFFIX + className;
        }
        if (!className.endsWith(PAGE_SUFFIX)) {
            className = className + PAGE_SUFFIX;
        }
        return className;
    }

    private static void appendSegment(StringBuilder builder, String segment) {
        String normalized = segment.equals(segment.toUpperCase(Locale.ROOT))
                ? segment.toLowerCase(Locale.ROOT) : segment;
        builder.append(Character.toUpperCase(normalized.charAt(0))).append(normalized.substring(1));
    }

    /**
     * Derives a valid Java method/field name from the given name by lower-casing the first character of the camel
     * case form, e.g. "Submit Button" to "submitButton", "Edit page" to "editPage" and "SAVE CHANGES" to
     * "saveChanges". Unlike {@link #toClassName(String)} no page suffix is added or removed.
     *
     * @param name the name to derive the method name from
     * @return the derived method name, {@code page} if the name has no alphanumeric characters
     */
    public static String toMethodName(String name) {
        StringBuilder builder = new StringBuilder();
        int index = 0;
        while (index < name.length()) {
            char current = name.charAt(index);
            if (Character.isLetterOrDigit(current)) {
                int end = index;
                while (end < name.length() && Character.isLetterOrDigit(name.charAt(end))) {
                    end++;
                }
                appendSegment(builder, name.substring(index, end));
                index = end;
            } else {
                index++;
            }
        }
        if (builder.isEmpty()) {
            return PAGE_SUFFIX.toLowerCase(Locale.ROOT);
        }
        if (Character.isDigit(builder.charAt(0))) {
            builder.insert(0, PAGE_SUFFIX);
        }
        return StringUtils.uncapitalize(builder.toString());
    }

    /**
     * Derives a valid Java class name for a nested page object, e.g. a UI state such as "delete-dialog" to
     * "DeleteDialog". Unlike {@link #toClassName(String)} no page suffix is appended.
     *
     * @param name the name to derive the nested class name from
     * @return the derived nested class name
     * @since 1.19
     */
    public static String toStateClassName(String name) {
        return StringUtils.capitalize(toMethodName(name));
    }
}
