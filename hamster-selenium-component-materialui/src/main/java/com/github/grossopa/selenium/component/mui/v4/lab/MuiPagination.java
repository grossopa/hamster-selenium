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
package com.github.grossopa.selenium.component.mui.v4.lab;

import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.component.mui.exception.PaginationNotFoundException;
import com.github.grossopa.selenium.component.mui.v4.AbstractMuiComponent;
import com.github.grossopa.selenium.component.mui.v4.inputs.MuiButton;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.api.Pagination;
import com.github.grossopa.selenium.core.locator.By2;
import com.google.common.collect.Sets;
import org.openqa.selenium.WebElement;

import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import static com.github.grossopa.selenium.component.mui.MuiVersion.*;
import static org.apache.commons.lang3.ObjectUtils.getIfNull;

/**
 * The Pagination component enables the user to select a specific page from a range of pages.
 *
 * @author Jack Yin
 * @see <a href="https://material-ui.com/components/pagination/">https://material-ui.com/components/pagination/</a>
 * @since 1.3
 */
public class MuiPagination extends AbstractMuiComponent implements Pagination<MuiButton, MuiButton, MuiButton> {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "Pagination";

    private final MuiPaginationLocators locators;

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI configuration
     */
    public MuiPagination(WebElement element, ComponentWebDriver driver, MuiConfig config) {
        this(element, driver, config, null);
    }

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI configuration
     * @param locators optional, the locators for buttons
     */
    public MuiPagination(WebElement element, ComponentWebDriver driver, MuiConfig config,
            MuiPaginationLocators locators) {
        super(element, driver, config);
        this.locators = getIfNull(locators, MuiPaginationLocators::createDefault);
    }

    @Override
    public Set<MuiVersion> versions() {
        return EnumSet.of(V4, V5, V6);
    }

    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }

    @Override
    public boolean isEnabled() {
        MuiButton currentButton = this.findComponentAs(By2.attrExact("aria-current", "true"),
                component -> new MuiButton(component, driver, config));
        return currentButton.isEnabled();
    }

    @Override
    public List<MuiButton> pageButtons() {
        return locators.getPageButtonsFinder().apply(this);
    }

    @Override
    public MuiButton previousButton() {
        return locators.getPreviousButtonFinder().apply(this);
    }

    @Override
    public MuiButton nextButton() {
        return locators.getNextButtonFinder().apply(this);
    }

    @Override
    public MuiButton firstButton() {
        return locators.getFirstButtonFinder().apply(this);
    }

    @Override
    public MuiButton lastButton() {
        return locators.getLastButtonFinder().apply(this);
    }

    @Override
    @SuppressWarnings({"java:S6212", "java:S135"})
    public void setPageIndex(int index) {
        if (getCurrentPageIndex() == index) {
            return;
        }

        Set<Integer> scannedIndices = Sets.newHashSet();

        List<MuiButton> pageButtons = pageButtons();
        int firstIndex = locators.getPageIndexFinder().apply(pageButtons.get(0));
        scannedIndices.add(firstIndex);
        if (firstIndex == index) {
            pageButtons.get(0).click();
            return;
        }

        int lastIndex = locators.getPageIndexFinder().apply(pageButtons.get(pageButtons.size() - 1));
        scannedIndices.add(lastIndex);
        if (lastIndex == index) {
            pageButtons.get(pageButtons.size() - 1).click();
            return;
        }

        int lastMinIndex = -1;
        int lastMaxIndex = -1;

        while (true) {
            int minIndex = locators.getPageIndexFinder().apply(pageButtons.get(1));
            int maxIndex = locators.getPageIndexFinder().apply(pageButtons.get(pageButtons.size() - 2));
            scannedIndices.add(minIndex);
            scannedIndices.add(maxIndex);

            if (minIndex == lastMinIndex && maxIndex == lastMaxIndex) {
                throw new PaginationNotFoundException(index, scannedIndices.stream().sorted().toList());
            }

            if (index < minIndex) {
                pageButtons.get(1).click();
                pageButtons = pageButtons();
            } else if (index > maxIndex) {
                pageButtons.get(pageButtons.size() - 2).click();
                pageButtons = pageButtons();
            } else {
                pageButtons.get(index - minIndex + 1).click();
                return;
            }

            lastMinIndex = minIndex;
            lastMaxIndex = maxIndex;
        }
    }

    @Override
    public int getCurrentPageIndex() {
        List<MuiButton> currentButtons = this.findComponentsAs(By2.attrExact("aria-current", "true"),
                component -> new MuiButton(component, driver, config));
        return currentButtons.isEmpty() ? -1 : locators.getPageIndexFinder().apply(currentButtons.get(0));
    }

    /**
     * Gets the locators
     *
     * @return the locators
     */
    public MuiPaginationLocators getLocators() {
        return locators;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MuiPagination that)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        return locators.equals(that.locators);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), locators);
    }

    @Override
    public String toString() {
        return "MuiPagination{" + "locators=" + locators + ", element=" + element + '}';
    }
}
