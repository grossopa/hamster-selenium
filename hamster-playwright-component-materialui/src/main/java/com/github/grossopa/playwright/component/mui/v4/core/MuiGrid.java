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
package com.github.grossopa.playwright.component.mui.v4.core;

import static com.github.grossopa.utils.consts.HtmlConstants.CLASS;

import com.github.grossopa.playwright.component.mui.AbstractMuiComponent;
import com.github.grossopa.playwright.component.mui.MuiVersion;
import com.github.grossopa.playwright.component.mui.config.MuiConfig;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.microsoft.playwright.Locator;

import java.util.EnumSet;
import java.util.Set;

import static com.github.grossopa.playwright.component.mui.MuiVersion.V4;
import static com.github.grossopa.playwright.component.mui.MuiVersion.V5;
import static com.github.grossopa.playwright.component.mui.MuiVersion.V6;

/**
 * The grid creates visual consistency between layouts while allowing flexibility across a wide variety of designs.
 *
 * <p>Material Design's responsive UI is based on a 12-column grid layout. Grid supports both container 
 * and item modes for flexible layout construction.</p>
 *
 * @author Jack Yin
 * @since 1.12
 */
public class MuiGrid extends AbstractMuiComponent {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "Grid";

    /**
     * Constructs an instance with the delegated locator and driver
     *
     * @param locator the delegated Locator
     * @param driver the ComponentDriver
     * @param config the Material UI configuration
     */
    public MuiGrid(Locator locator, ComponentDriver driver, MuiConfig config) {
        super(locator, driver, config);
    }

    @Override
    public Set<MuiVersion> versions() {
        return EnumSet.of(V4, V5, V6);
    }

    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }

    /**
     * Checks if the grid element is a container.
     *
     * <p>An element can be both a container and an item.</p>
     *
     * @return true if it is a Grid container component
     */
    public boolean isContainer() {
        String className = getAttribute(CLASS);
        return className != null && className.contains(config.getCssPrefix() + "Grid-container");
    }

    /**
     * Checks if the grid element is an item.
     *
     * <p>An element can be both a container and an item.</p>
     *
     * @return true if it is a Grid item component
     */
    public boolean isItem() {
        String className = getAttribute(CLASS);
        return className != null && className.contains(config.getCssPrefix() + "Grid-item");
    }

    /**
     * Calculates the padding spacing value for grid items.
     *
     * <p>By default, spacing follows: output(spacing) = spacing * 8px for gap, 
     * and spacing * 4px for padding on each item.</p>
     *
     * @param num the spacing number defined in props
     * @return the padding value in pixels for item grid
     */
    public int gridItemSpacingValue(int num) {
        return num * 4;
    }

    /**
     * Gets the spacing value from the grid container.
     *
     * @return the spacing value, or 0 if not set
     */
    public int getSpacing() {
        String className = getAttribute(CLASS);
        if (className != null) {
            for (int i = 0; i <= 10; i++) {
                if (className.contains("spacing-" + i)) {
                    return i;
                }
            }
        }
        return 0;
    }

    /**
     * Checks if the grid uses wrap layout.
     *
     * @return true if wrap is enabled, false otherwise
     */
    public boolean isWrap() {
        String className = getAttribute(CLASS);
        return className == null || !className.contains("nowrap");
    }

    /**
     * Gets the direction of the grid layout.
     *
     * @return the direction ("row", "column", "row-reverse", or "column-reverse")
     */
    public String getDirection() {
        String className = getAttribute(CLASS);
        if (className != null) {
            if (className.contains("direction-column-reverse")) return "column-reverse";
            if (className.contains("direction-row-reverse")) return "row-reverse";
            if (className.contains("direction-column")) return "column";
        }
        return "row"; // default
    }

    /**
     * Gets the justification alignment.
     *
     * @return the justification ("flex-start", "center", "flex-end", "space-between", etc.)
     */
    public String getJustifyContent() {
        String className = getAttribute(CLASS);
        if (className != null) {
            if (className.contains("justify-content-center")) return "center";
            if (className.contains("justify-content-flex-end")) return "flex-end";
            if (className.contains("justify-content-space-between")) return "space-between";
            if (className.contains("justify-content-space-around")) return "space-around";
        }
        return "flex-start"; // default
    }

    /**
     * Gets the align items property.
     *
     * @return the alignment ("flex-start", "center", "flex-end", "stretch", or "baseline")
     */
    public String getAlignItems() {
        String className = getAttribute(CLASS);
        if (className != null) {
            if (className.contains("align-items-center")) return "center";
            if (className.contains("align-items-flex-end")) return "flex-end";
            if (className.contains("align-items-stretch")) return "stretch";
            if (className.contains("align-items-baseline")) return "baseline";
        }
        return "flex-start"; // default
    }
}
