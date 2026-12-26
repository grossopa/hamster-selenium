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
package com.github.grossopa.utils.intercepting;

import java.util.Collection;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import static java.text.MessageFormat.format;
import static java.util.Objects.requireNonNull;
import static org.apache.commons.lang3.ObjectUtils.getIfNull;
import static org.apache.commons.lang3.StringUtils.defaultIfBlank;
import static org.apache.commons.lang3.StringUtils.join;

/**
 * Prints log before, after and when exception happens with time spent in millisecond.
 *
 * <pre>
 * <code>
 * InterceptingHandler handler = new LoggingHandler(0L);
 * // or with a custom logger
 * InterceptingHandler handler = new LoggingHandler(100L, Logger.getLogger("my-logger"));
 * </code>
 * </pre>
 *
 * @author Jack Yin
 * @since 1.4
 * @see InterceptingHandler
 * @see MethodInfo
 */
public class LoggingHandler implements InterceptingHandler {

    /**
     * The threshold in milliseconds. Only actions taking longer than this value will be logged.
     */
    private final long thresholdInMillis;

    /**
     * The logger instance used for outputting log messages.
     */
    private final Logger log;

    /**
     * Constructs an instance with threshold milliseconds for printing log using a default logger named after this
     * class.
     *
     * @param thresholdInMillis only when the time spent is longer than the threshold then log will be printed. 0 for
     * printing all actions.
     */
    public LoggingHandler(long thresholdInMillis) {
        this(thresholdInMillis, Logger.getLogger(LoggingHandler.class.getName()));
    }

    /**
     * Constructs an instance with threshold milliseconds for printing log.
     *
     * @param thresholdInMillis only when the time spent is longer than the threshold then log will be printed. 0 for
     * printing all actions.
     * @param log the customized logger
     */
    public LoggingHandler(long thresholdInMillis, Logger log) {
        this.thresholdInMillis = thresholdInMillis;
        this.log = requireNonNull(log);
    }

    /**
     * Gets the threshold for logging.
     *
     * @return the threshold for logging in milliseconds
     */
    public long getThresholdInMillis() {
        return thresholdInMillis;
    }

    /**
     * Gets the logger instance.
     *
     * @return the logger instance
     */
    public Logger getLog() {
        return log;
    }

    @Override
    public void onBefore(MethodInfo<?> methodInfo) {
        log.fine(() -> format("{0}({1})\n      Source: {2}\n", methodInfo.getName(), buildParamsString(methodInfo),
                methodInfo.getSource()));
    }

    @Override
    public void onAfter(MethodInfo<?> methodInfo, Object resultValue) {
        if (methodInfo.getEndTimeInMillis() == null) {
            methodInfo.executionDone();
        }
        if (getIfNull(methodInfo.getTimeElapsedInMillis(), 0L) >= thresholdInMillis) {
            log.info(() -> buildLoggingString(methodInfo) + buildResultString(resultValue));
        }
    }

    @Override
    public void onException(MethodInfo<?> methodInfo, Exception exception) {
        if (methodInfo.getEndTimeInMillis() == null) {
            methodInfo.executionDone();
        }
        log.log(Level.WARNING, exception, () -> buildLoggingString(methodInfo));
    }

    private String buildParamsString(MethodInfo<?> methodInfo) {
        return defaultIfBlank(join(methodInfo.getParams(), ", "), "");
    }

    private String buildLoggingString(MethodInfo<?> methodInfo) {
        return format("{0}({1})      Time spent {2}ms.\n      Source: {3}\n", methodInfo.getName(),
                buildParamsString(methodInfo), methodInfo.getTimeElapsedInMillis(), methodInfo.getSource());
    }

    @SuppressWarnings({"rawtypes", "java:S6212"})
    private String buildResultString(Object resultValue) {
        String result = "      Result: {0}\n";
        if (resultValue instanceof Map map) {
            result = "      Result: count: " + map.size() + ", {0}\n";
        } else if (resultValue instanceof Collection coll) {
            result = "      Result: count: " + coll.size() + ", {0}\n";
        }
        return format(result, resultValue);
    }
}
