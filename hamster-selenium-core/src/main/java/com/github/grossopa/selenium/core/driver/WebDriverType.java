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

package com.github.grossopa.selenium.core.driver;

import jakarta.annotation.Nullable;

/**
 * Available Web Driver types.
 *
 * <p>This enum represents the different types of web browsers that can be automated
 * using Selenium WebDriver. Each type provides a specific implementation for
 * browser-specific operations through the {@link WebDriverTypeFunction} interface.</p>
 *
 * <p>The enum uses a visitor pattern implementation where each browser type
 * implements the {@link #apply(WebDriverTypeFunction, Object)} method to delegate
 * execution to the appropriate method in the function interface. This design allows
 * for type-specific behavior without using instanceof checks.</p>
 *
 * <p>Supported browser types:
 * <ul>
 *   <li>{@link #CHROME} - Google Chrome</li>
 *   <li>{@link #EDGE} - Microsoft Edge</li>
 *   <li>{@link #FIREFOX} - Mozilla Firefox</li>
 *   <li>{@link #IE} - Internet Explorer</li>
 *   <li>{@link #SAFARI} - Apple Safari</li>
 * </ul>
 *
 * <p>Example usage:
 * <pre>{@code
 * WebDriverType.CHROME.apply(new WebDriverTypeFunction<WebDriverOptions, WebDriver>() {
 *     public WebDriver applyChrome(WebDriverOptions options) {
 *         // Chrome-specific implementation
 *         return new ChromeDriver(options.getChromeOptions());
 *     }
 *     
 *     // ... other browser implementations
 * }, webDriverOptions);
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.0
 * @see WebDriverTypeFunction
 */
public enum WebDriverType {

    /**
     * Represents the Chrome browser
     *
     * <p>Google Chrome is a widely-used web browser developed by Google. When using
     * this driver type, the {@link WebDriverTypeFunction#applyChrome(Object)} method
     * will be invoked.</p>
     */
    CHROME {
        @Override
        public <T, R> R apply(WebDriverTypeFunction<T, R> function, T input) {
            return function.applyChrome(input);
        }
    },
    
    /**
     * Represents the Microsoft Edge browser
     *
     * <p>Microsoft Edge is a web browser developed by Microsoft. When using
     * this driver type, the {@link WebDriverTypeFunction#applyEdge(Object)} method
     * will be invoked.</p>
     */
    EDGE {
        @Override
        public <T, R> R apply(WebDriverTypeFunction<T, R> function, T input) {
            return function.applyEdge(input);
        }
    },
    
    /**
     * Represents the Firefox browser
     *
     * <p>Mozilla Firefox is a free and open-source web browser developed by Mozilla.
     * When using this driver type, the {@link WebDriverTypeFunction#applyFirefox(Object)} method
     * will be invoked.</p>
     */
    FIREFOX {
        @Override
        public <T, R> R apply(WebDriverTypeFunction<T, R> function, T input) {
            return function.applyFirefox(input);
        }
    },
    
    /**
     * Represents the Internet Explorer browser
     *
     * <p>Internet Explorer is a web browser developed by Microsoft. Note that
     * IE support in Selenium is deprecated and this option should only be
     * used for legacy applications. When using this driver type, the
     * {@link WebDriverTypeFunction#applyIE(Object)} method will be invoked.</p>
     */
    IE {
        @Override
        public <T, R> R apply(WebDriverTypeFunction<T, R> function, T input) {
            return function.applyIE(input);
        }
    },
    
    /**
     * Represents the Safari browser
     *
     * <p>Safari is a web browser developed by Apple Inc. It is the default
     * browser on macOS and iOS devices. When using this driver type, the
     * {@link WebDriverTypeFunction#applySafari(Object)} method will be invoked.</p>
     */
    SAFARI {
        @Override
        public <T, R> R apply(WebDriverTypeFunction<T, R> function, T input) {
            return function.applySafari(input);
        }
    };

    /**
     * Invokes the corresponding type of action of the given function instance.
     *
     * @param function
     *         the function with all types of actions to invoke
     * @param input
     *         the input parameter for function to invoke with
     * @param <T>
     *         the input parameter type
     * @param <R>
     *         the return type
     * @return the function execution result
     */
    @Nullable
    public abstract <T, R> R apply(WebDriverTypeFunction<T, R> function, @Nullable T input);

    /**
     * The browser actions definition.
     *
     * @param <T>
     *         the input parameter type
     * @param <R>
     *         the return type
     */
    public interface WebDriverTypeFunction<T, R> {

        /**
         * Executes when the enum type is {@link WebDriverType#CHROME}.
         *
         * @param input
         *         the input parameter
         * @return the execution result
         */
        @Nullable
        R applyChrome(@Nullable T input);

        /**
         * Executes when the enum type is {@link WebDriverType#EDGE}.
         *
         * @param input
         *         the input parameter
         * @return the execution result
         */
        @Nullable
        R applyEdge(@Nullable T input);

        /**
         * Executes when the enum type is {@link WebDriverType#FIREFOX}.
         *
         * @param input
         *         the input parameter
         * @return the execution result
         */
        @Nullable
        R applyFirefox(@Nullable T input);

        /**
         * Executes when the enum type is {@link WebDriverType#IE}.
         *
         * @param input
         *         the input parameter
         * @return the execution result
         */
        @Nullable
        R applyIE(@Nullable T input);

        /**
         * Executes when the enum type is {@link WebDriverType#SAFARI}.
         *
         * @param input
         *         the input parameter
         * @return the execution result
         */
        @Nullable
        R applySafari(@Nullable T input);
    }
}
