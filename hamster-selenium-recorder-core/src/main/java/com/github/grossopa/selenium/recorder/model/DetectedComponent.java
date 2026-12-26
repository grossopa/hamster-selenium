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
package com.github.grossopa.selenium.recorder.model;

import com.github.grossopa.selenium.recorder.config.ComponentFramework;

import java.util.Objects;

import static java.util.Objects.requireNonNull;

/**
 * The result of a component detection, describing which component library type a DOM element belongs to, e.g. an
 * element with css class {@code MuiButton-root} is detected as {@code MuiButton} with factory method {@code
 * toButton()}.
 *
 * @author Jack Yin
 * @since 1.15
 */
public class DetectedComponent {

    private final ComponentFramework framework;
    private final String componentName;
    private final String typeName;
    private final String typeQualifiedName;
    private final String factoryMethodName;
    private final boolean requiresArgs;

    /**
     * Constructs an instance with the detection details.
     *
     * @param framework the component framework that this component belongs to, must not be null
     * @param componentName the component name, e.g. "Button", must not be null
     * @param typeName the simple type name of the component class, e.g. "MuiButton", must not be null
     * @param typeQualifiedName the fully qualified name of the component class, e.g.
     * "com.github.grossopa.selenium.component.mui.v4.inputs.MuiButton", must not be null
     * @param factoryMethodName the factory method name in the components class, e.g. "toButton", must not be null
     * @param requiresArgs whether the factory method requires additional arguments; if true the generated page object
     * falls back to plain {@code WebComponent} access
     */
    public DetectedComponent(ComponentFramework framework, String componentName, String typeName,
            String typeQualifiedName, String factoryMethodName, boolean requiresArgs) {
        this.framework = requireNonNull(framework);
        this.componentName = requireNonNull(componentName);
        this.typeName = requireNonNull(typeName);
        this.typeQualifiedName = requireNonNull(typeQualifiedName);
        this.factoryMethodName = requireNonNull(factoryMethodName);
        this.requiresArgs = requiresArgs;
    }

    /**
     * Gets the component framework that this component belongs to.
     *
     * @return the component framework
     */
    public ComponentFramework getFramework() {
        return framework;
    }

    /**
     * Gets the component name, e.g. "Button".
     *
     * @return the component name
     */
    public String getComponentName() {
        return componentName;
    }

    /**
     * Gets the simple type name of the component class, e.g. "MuiButton".
     *
     * @return the simple type name of the component class
     */
    public String getTypeName() {
        return typeName;
    }

    /**
     * Gets the fully qualified name of the component class.
     *
     * @return the fully qualified name of the component class
     */
    public String getTypeQualifiedName() {
        return typeQualifiedName;
    }

    /**
     * Gets the factory method name in the components class, e.g. "toButton".
     *
     * @return the factory method name
     */
    public String getFactoryMethodName() {
        return factoryMethodName;
    }

    /**
     * Whether the factory method requires additional arguments.
     *
     * @return whether the factory method requires additional arguments
     */
    public boolean isRequiresArgs() {
        return requiresArgs;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DetectedComponent that)) {
            return false;
        }
        return requiresArgs == that.requiresArgs && framework == that.framework
                && componentName.equals(that.componentName) && typeName.equals(that.typeName)
                && typeQualifiedName.equals(that.typeQualifiedName)
                && factoryMethodName.equals(that.factoryMethodName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(framework, componentName, typeName, typeQualifiedName, factoryMethodName, requiresArgs);
    }

    @Override
    public String toString() {
        return "DetectedComponent{" + "framework=" + framework + ", componentName='" + componentName + '\''
                + ", typeName='" + typeName + '\'' + ", factoryMethodName='" + factoryMethodName + '\''
                + ", requiresArgs=" + requiresArgs + '}';
    }
}
