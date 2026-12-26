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
package com.github.grossopa.selenium.recorder.replay;

import jakarta.annotation.Nullable;

import java.net.URI;
import java.time.Duration;

import static java.util.Objects.requireNonNull;

/**
 * The configuration of a {@link CaptureLogReplayer}: the element and state wait timeouts, the polling interval and an
 * optional base url used to replay a recording against another environment.
 *
 * <p>Example usage:
 * <pre>{@code
 * ReplayConfig config = ReplayConfig.builder()
 *         .baseUrl("http://localhost:8080")
 *         .actionTimeout(Duration.ofSeconds(5))
 *         .build();
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.19
 */
public final class ReplayConfig {

    /**
     * The default timeout for resolving a recorded element.
     */
    public static final Duration DEFAULT_ACTION_TIMEOUT = Duration.ofSeconds(10);

    /**
     * The default timeout for waiting on an overlay state anchor.
     */
    public static final Duration DEFAULT_STATE_TIMEOUT = Duration.ofSeconds(10);

    /**
     * The default interval between two wait polls.
     */
    public static final Duration DEFAULT_POLL_INTERVAL = Duration.ofMillis(200);

    private final Duration actionTimeout;
    private final Duration stateTimeout;
    private final Duration pollInterval;
    private final String baseUrl;

    private ReplayConfig(Builder builder) {
        this.actionTimeout = builder.actionTimeout;
        this.stateTimeout = builder.stateTimeout;
        this.pollInterval = builder.pollInterval;
        this.baseUrl = builder.baseUrl;
    }

    /**
     * Creates a new builder instance.
     *
     * @return the builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns the timeout for resolving a recorded element.
     *
     * @return the action timeout
     */
    public Duration getActionTimeout() {
        return actionTimeout;
    }

    /**
     * Returns the timeout for waiting on an overlay state anchor.
     *
     * @return the state timeout
     */
    public Duration getStateTimeout() {
        return stateTimeout;
    }

    /**
     * Returns the interval between two wait polls.
     *
     * @return the poll interval
     */
    public Duration getPollInterval() {
        return pollInterval;
    }

    /**
     * Returns the optional base url that replaces the origin of the recorded urls, e.g. to replay a recording
     * against a local or test environment.
     *
     * @return the base url, null when the recorded urls are used unchanged
     */
    @Nullable
    public String getBaseUrl() {
        return baseUrl;
    }

    /**
     * The builder of {@link ReplayConfig}.
     *
     * @author Jack Yin
     * @since 1.19
     */
    public static final class Builder {

        private Duration actionTimeout = DEFAULT_ACTION_TIMEOUT;
        private Duration stateTimeout = DEFAULT_STATE_TIMEOUT;
        private Duration pollInterval = DEFAULT_POLL_INTERVAL;
        private String baseUrl;

        private Builder() {
        }

        /**
         * Sets the timeout for resolving a recorded element.
         *
         * @param actionTimeout the positive action timeout
         * @return this builder
         */
        public Builder actionTimeout(Duration actionTimeout) {
            this.actionTimeout = positive(actionTimeout, "actionTimeout");
            return this;
        }

        /**
         * Sets the timeout for waiting on an overlay state anchor.
         *
         * @param stateTimeout the positive state timeout
         * @return this builder
         */
        public Builder stateTimeout(Duration stateTimeout) {
            this.stateTimeout = positive(stateTimeout, "stateTimeout");
            return this;
        }

        /**
         * Sets the interval between two wait polls.
         *
         * @param pollInterval the positive poll interval
         * @return this builder
         */
        public Builder pollInterval(Duration pollInterval) {
            this.pollInterval = positive(pollInterval, "pollInterval");
            return this;
        }

        /**
         * Sets the base url that replaces the origin of the recorded urls.
         *
         * @param baseUrl the base url, e.g. {@code http://localhost:8080}
         * @return this builder
         */
        public Builder baseUrl(@Nullable String baseUrl) {
            this.baseUrl = baseUrl;
            if (baseUrl != null) {
                URI.create(baseUrl);
            }
            return this;
        }

        /**
         * Builds the immutable configuration.
         *
         * @return the configuration
         */
        public ReplayConfig build() {
            return new ReplayConfig(this);
        }

        private static Duration positive(Duration value, String name) {
            requireNonNull(value, name + " is required");
            if (value.isZero() || value.isNegative()) {
                throw new IllegalArgumentException(name + " must be positive");
            }
            return value;
        }
    }
}
