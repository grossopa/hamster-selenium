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
package com.github.grossopa.selenium.component.antd;

import com.github.grossopa.selenium.component.antd.config.AntdConfig;
import com.github.grossopa.selenium.component.antd.dataentry.*;
import com.github.grossopa.selenium.component.antd.datadisplay.*;
import com.github.grossopa.selenium.component.antd.feedback.*;
import com.github.grossopa.selenium.component.antd.general.AntdButton;
import com.github.grossopa.selenium.component.antd.layout.*;
import com.github.grossopa.selenium.component.antd.navigation.*;
import com.github.grossopa.selenium.core.component.AbstractComponents;
import com.github.grossopa.selenium.core.component.WebComponent;

import static java.util.Objects.requireNonNull;

/**
 * This class contains all Antd components that a {@link com.github.grossopa.selenium.core.component.WebComponent} could
 * be converted to.
 *
 * <p>The components are organized following the Ant Design documentation categories:
 * <ul>
 *   <li><strong>General:</strong> Button</li>
 *   <li><strong>Layout:</strong> Divider, Space</li>
 *   <li><strong>Navigation:</strong> Breadcrumb, Menu, Pagination, Steps</li>
 *   <li><strong>Data Entry:</strong> Checkbox, Radio, Select, Input, Switch</li>
 *   <li><strong>Data Display:</strong> Avatar, Badge, Card, Collapse, List, Tabs, Tag, Empty</li>
 *   <li><strong>Feedback:</strong> Alert, Drawer, Modal, Progress, Skeleton, Spin</li>
 * </ul>
 *
 * @author Jack Yin
 * @since 1.4
 */
@SuppressWarnings({"java:S1188", "java:S1401"})
public class AntdComponents extends AbstractComponents {

    AntdConfig config;

    /**
     * Constructs an instance with default {@link AntdConfig}.
     */
    public AntdComponents() {
        this(new AntdConfig());
    }

    /**
     * Constructs an instance with provided {@link AntdConfig}.
     *
     * @param config the Antd configuration instance
     */
    public AntdComponents(AntdConfig config) {
        this.config = requireNonNull(config);
    }

    /**
     * Creates an instance of {@link AntdComponents} with default {@link AntdConfig}.
     *
     * @return the newly created instance with default {@link AntdConfig}.
     */
    public static AntdComponents antd() {
        return new AntdComponents();
    }

    /**
     * Creates an instance of {@link AntdComponents} with given {@link AntdConfig}.
     *
     * @param config the config instance
     * @return the instance of {@link AntdComponents} with given {@link AntdConfig}.
     */
    public static AntdComponents antd(AntdConfig config) {
        return new AntdComponents(config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdButton} instance.
     *
     * @return wrapped {@link AntdButton} instance on the given component
     */
    public AntdButton toButton() {
        return new AntdButton(component, driver, config);
    }

    // Layout components

    /**
     * Wraps the current {@link WebComponent} to {@link AntdDivider} instance.
     *
     * @return wrapped {@link AntdDivider} instance on the given component
     * @since 1.15
     */
    public AntdDivider toDivider() {
        return new AntdDivider(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdSpace} instance.
     *
     * @return wrapped {@link AntdSpace} instance on the given component
     * @since 1.15
     */
    public AntdSpace toSpace() {
        return new AntdSpace(component, driver, config);
    }

    // Navigation components

    /**
     * Wraps the current {@link WebComponent} to {@link AntdBreadcrumb} instance.
     *
     * @return wrapped {@link AntdBreadcrumb} instance on the given component
     * @since 1.15
     */
    public AntdBreadcrumb toBreadcrumb() {
        return new AntdBreadcrumb(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdMenu} instance.
     *
     * @return wrapped {@link AntdMenu} instance on the given component
     * @since 1.15
     */
    public AntdMenu toMenu() {
        return new AntdMenu(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdPagination} instance.
     *
     * @return wrapped {@link AntdPagination} instance on the given component
     * @since 1.15
     */
    public AntdPagination toPagination() {
        return new AntdPagination(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdSteps} instance.
     *
     * @return wrapped {@link AntdSteps} instance on the given component
     * @since 1.15
     */
    public AntdSteps toSteps() {
        return new AntdSteps(component, driver, config);
    }

    // Data Entry components

    /**
     * Wraps the current {@link WebComponent} to {@link AntdCheckbox} instance.
     *
     * @return wrapped {@link AntdCheckbox} instance on the given component
     * @since 1.15
     */
    public AntdCheckbox toCheckbox() {
        return new AntdCheckbox(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdRadio} instance.
     *
     * @return wrapped {@link AntdRadio} instance on the given component
     * @since 1.15
     */
    public AntdRadio toRadio() {
        return new AntdRadio(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdSwitch} instance.
     *
     * @return wrapped {@link AntdSwitch} instance on the given component
     * @since 1.15
     */
    public AntdSwitch toSwitch() {
        return new AntdSwitch(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdInput} instance.
     *
     * @return wrapped {@link AntdInput} instance on the given component
     * @since 1.15
     */
    public AntdInput toInput() {
        return new AntdInput(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdSelect} instance.
     *
     * @return wrapped {@link AntdSelect} instance on the given component
     * @since 1.15
     */
    public AntdSelect toSelect() {
        return new AntdSelect(component, driver, config);
    }

    // Data Display components

    /**
     * Wraps the current {@link WebComponent} to {@link AntdAvatar} instance.
     *
     * @return wrapped {@link AntdAvatar} instance on the given component
     * @since 1.15
     */
    public AntdAvatar toAvatar() {
        return new AntdAvatar(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdBadge} instance.
     *
     * @return wrapped {@link AntdBadge} instance on the given component
     * @since 1.15
     */
    public AntdBadge toBadge() {
        return new AntdBadge(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdCard} instance.
     *
     * @return wrapped {@link AntdCard} instance on the given component
     * @since 1.15
     */
    public AntdCard toCard() {
        return new AntdCard(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdCollapse} instance.
     *
     * @return wrapped {@link AntdCollapse} instance on the given component
     * @since 1.15
     */
    public AntdCollapse toCollapse() {
        return new AntdCollapse(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdList} instance.
     *
     * @return wrapped {@link AntdList} instance on the given component
     * @since 1.15
     */
    public AntdList toList() {
        return new AntdList(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdTabs} instance.
     *
     * @return wrapped {@link AntdTabs} instance on the given component
     * @since 1.15
     */
    public AntdTabs toTabs() {
        return new AntdTabs(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdTag} instance.
     *
     * @return wrapped {@link AntdTag} instance on the given component
     * @since 1.15
     */
    public AntdTag toTag() {
        return new AntdTag(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdEmpty} instance.
     *
     * @return wrapped {@link AntdEmpty} instance on the given component
     * @since 1.15
     */
    public AntdEmpty toEmpty() {
        return new AntdEmpty(component, driver, config);
    }

    // Feedback components

    /**
     * Wraps the current {@link WebComponent} to {@link AntdAlert} instance.
     *
     * @return wrapped {@link AntdAlert} instance on the given component
     * @since 1.15
     */
    public AntdAlert toAlert() {
        return new AntdAlert(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdModal} instance.
     *
     * @return wrapped {@link AntdModal} instance on the given component
     * @since 1.15
     */
    public AntdModal toModal() {
        return new AntdModal(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdProgress} instance.
     *
     * @return wrapped {@link AntdProgress} instance on the given component
     * @since 1.15
     */
    public AntdProgress toProgress() {
        return new AntdProgress(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdSkeleton} instance.
     *
     * @return wrapped {@link AntdSkeleton} instance on the given component
     * @since 1.15
     */
    public AntdSkeleton toSkeleton() {
        return new AntdSkeleton(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdSpin} instance.
     *
     * @return wrapped {@link AntdSpin} instance on the given component
     * @since 1.15
     */
    public AntdSpin toSpin() {
        return new AntdSpin(component, driver, config);
    }

    /**
     * Wraps the current {@link WebComponent} to {@link AntdDrawer} instance.
     *
     * @return wrapped {@link AntdDrawer} instance on the given component
     * @since 1.15
     */
    public AntdDrawer toDrawer() {
        return new AntdDrawer(component, driver, config);
    }
}
