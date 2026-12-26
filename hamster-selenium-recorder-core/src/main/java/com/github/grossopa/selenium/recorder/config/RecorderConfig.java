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
package com.github.grossopa.selenium.recorder.config;

import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.recorder.page.ContextPathPageStrategy;
import com.github.grossopa.selenium.recorder.page.PageIdentificationStrategy;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static java.util.Objects.requireNonNull;

/**
 * The configuration of a recorder session, covering the key attributes to scan, the target component framework,
 * the page identification strategy and the page object generation output.
 *
 * <p>Example usage:
 * <pre>{@code
 * RecorderConfig config = RecorderConfig.builder()
 *         .framework(ComponentFramework.MUI)
 *         .muiVersion(MuiVersion.V5)
 *         .keyAttribute("data-testid")
 *         .outputDir(Path.of("generated-pageobjects"))
 *         .basePackage("com.example.pageobjects")
 *         .build();
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.15
 * @see ComponentFramework
 * @see PageIdentificationStrategy
 */
public class RecorderConfig {

    /**
     * The default key attributes to scan: id and name.
     */
    public static final List<String> DEFAULT_KEY_ATTRIBUTES = List.of("id", "name");

    /**
     * The default base package of the generated page objects.
     */
    public static final String DEFAULT_BASE_PACKAGE = "com.example.pageobjects";

    private final List<String> keyAttributes;
    private final List<String> extraSelectors;
    private final ComponentFramework framework;
    private final MuiVersion muiVersion;
    private final Path outputDir;
    private final String basePackage;
    private PageIdentificationStrategy pageStrategy;

    /**
     * Constructs an instance with all configuration values.
     *
     * @param keyAttributes the key attributes to collect when scanning, must not be null
     * @param extraSelectors the additional CSS selectors for finding interactive elements, must not be null
     * @param framework the target component framework, must not be null
     * @param muiVersion the Material UI version, only relevant when framework is {@link ComponentFramework#MUI}
     * @param outputDir the output directory of the generated page objects, must not be null
     * @param basePackage the base package of the generated page objects, must not be null
     * @param pageStrategy the strategy for identifying which page the current url belongs to, must not be null
     */
    public RecorderConfig(List<String> keyAttributes, List<String> extraSelectors, ComponentFramework framework,
            MuiVersion muiVersion, Path outputDir, String basePackage, PageIdentificationStrategy pageStrategy) {
        this.keyAttributes = new ArrayList<>(requireNonNull(keyAttributes));
        this.extraSelectors = new ArrayList<>(requireNonNull(extraSelectors));
        this.framework = requireNonNull(framework);
        this.muiVersion = requireNonNull(muiVersion);
        this.outputDir = requireNonNull(outputDir);
        this.basePackage = requireNonNull(basePackage);
        this.pageStrategy = requireNonNull(pageStrategy);
    }

    /**
     * Creates a new builder instance with default values.
     *
     * @return the created builder instance
     */
    public static RecorderConfigBuilder builder() {
        return new RecorderConfigBuilder();
    }

    /**
     * Gets the key attributes to collect when scanning elements. The default value is {@code [id, name]} and the user
     * could add customized attributes such as {@code data-testid}.
     *
     * @return the key attributes to collect when scanning elements
     */
    public List<String> getKeyAttributes() {
        return keyAttributes;
    }

    /**
     * Gets the additional CSS selectors for finding interactive elements besides the built-in ones.
     *
     * @return the additional CSS selectors for finding interactive elements
     */
    public List<String> getExtraSelectors() {
        return extraSelectors;
    }

    /**
     * Gets the target component framework that the user selects.
     *
     * @return the target component framework
     */
    public ComponentFramework getFramework() {
        return framework;
    }

    /**
     * Gets the Material UI version, only relevant when framework is {@link ComponentFramework#MUI}.
     *
     * @return the Material UI version
     */
    public MuiVersion getMuiVersion() {
        return muiVersion;
    }

    /**
     * Gets the output directory of the generated page objects.
     *
     * @return the output directory of the generated page objects
     */
    public Path getOutputDir() {
        return outputDir;
    }

    /**
     * Gets the base package of the generated page objects.
     *
     * @return the base package of the generated page objects
     */
    public String getBasePackage() {
        return basePackage;
    }

    /**
     * Gets the strategy for identifying which page the current url belongs to.
     *
     * @return the page identification strategy
     */
    public PageIdentificationStrategy getPageStrategy() {
        return pageStrategy;
    }

    /**
     * Sets the strategy for identifying which page the current url belongs to, allowing the user to replace the
     * default {@link ContextPathPageStrategy} at runtime.
     *
     * @param pageStrategy the new page identification strategy to set
     */
    public void setPageStrategy(PageIdentificationStrategy pageStrategy) {
        this.pageStrategy = requireNonNull(pageStrategy);
    }

    /**
     * The builder of {@link RecorderConfig}.
     *
     * @author Jack Yin
     * @since 1.15
     */
    public static class RecorderConfigBuilder {

        private final List<String> keyAttributes = new ArrayList<>(DEFAULT_KEY_ATTRIBUTES);
        private final List<String> extraSelectors = new ArrayList<>();
        private ComponentFramework framework = ComponentFramework.MUI;
        private MuiVersion muiVersion = MuiVersion.V4;
        private Path outputDir = Path.of("generated-pageobjects");
        private String basePackage = DEFAULT_BASE_PACKAGE;
        private PageIdentificationStrategy pageStrategy = new ContextPathPageStrategy();

        /**
         * Adds a customized key attribute to collect when scanning, e.g. {@code data-testid}.
         *
         * @param keyAttribute the key attribute name to add
         * @return this builder instance
         */
        public RecorderConfigBuilder keyAttribute(String keyAttribute) {
            if (!this.keyAttributes.contains(keyAttribute)) {
                this.keyAttributes.add(keyAttribute);
            }
            return this;
        }

        /**
         * Adds an additional CSS selector for finding interactive elements.
         *
         * @param extraSelector the CSS selector to add
         * @return this builder instance
         */
        public RecorderConfigBuilder extraSelector(String extraSelector) {
            this.extraSelectors.add(extraSelector);
            return this;
        }

        /**
         * Sets the target component framework.
         *
         * @param framework the component framework to set
         * @return this builder instance
         */
        public RecorderConfigBuilder framework(ComponentFramework framework) {
            this.framework = framework;
            return this;
        }

        /**
         * Sets the Material UI version.
         *
         * @param muiVersion the Material UI version to set
         * @return this builder instance
         */
        public RecorderConfigBuilder muiVersion(MuiVersion muiVersion) {
            this.muiVersion = muiVersion;
            return this;
        }

        /**
         * Sets the output directory of the generated page objects.
         *
         * @param outputDir the output directory to set
         * @return this builder instance
         */
        public RecorderConfigBuilder outputDir(Path outputDir) {
            this.outputDir = outputDir;
            return this;
        }

        /**
         * Sets the base package of the generated page objects.
         *
         * @param basePackage the base package to set
         * @return this builder instance
         */
        public RecorderConfigBuilder basePackage(String basePackage) {
            this.basePackage = basePackage;
            return this;
        }

        /**
         * Sets the page identification strategy.
         *
         * @param pageStrategy the page identification strategy to set
         * @return this builder instance
         */
        public RecorderConfigBuilder pageStrategy(PageIdentificationStrategy pageStrategy) {
            this.pageStrategy = pageStrategy;
            return this;
        }

        /**
         * Builds the {@link RecorderConfig} instance.
         *
         * @return the built {@link RecorderConfig} instance
         */
        public RecorderConfig build() {
            return new RecorderConfig(keyAttributes, extraSelectors, framework, muiVersion, outputDir, basePackage,
                    pageStrategy);
        }
    }
}
