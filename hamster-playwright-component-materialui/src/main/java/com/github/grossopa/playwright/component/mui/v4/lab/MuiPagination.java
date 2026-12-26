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
package com.github.grossopa.playwright.component.mui.v4.lab;

import com.github.grossopa.playwright.component.mui.AbstractMuiComponent;
import com.github.grossopa.playwright.component.mui.config.MuiConfig;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.WebComponent;
import com.microsoft.playwright.Locator;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import static com.github.grossopa.playwright.component.mui.MuiVersion.*;
import static com.github.grossopa.utils.consts.HtmlConstants.CLASS;

/**
 * Pagination component allows users to select a specific page from a range of pages.
 *
 * <p>Pagination is used to split large sets of content into smaller chunks across multiple pages.
 * It supports various display variants and navigation controls.</p>
 *
 * @author Jack Yin
 * @see <a href="https://material-ui.com/components/pagination/">
 * https://material-ui.com/components/pagination/</a>
 * @since 1.12
 */
public class MuiPagination extends AbstractMuiComponent {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "Pagination";

    /**
     * Constructs an instance with the delegated locator and driver
     *
     * @param locator the delegated Locator
     * @param driver the ComponentDriver
     * @param config the Material UI configuration
     */
    public MuiPagination(Locator locator, ComponentDriver driver, MuiConfig config) {
        super(locator, driver, config);
    }

    @Override
    public Set<com.github.grossopa.playwright.component.mui.MuiVersion> versions() {
        return EnumSet.of(V4, V5, V6);
    }

    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }

    /**
     * Gets all page buttons.
     *
     * @return list of page button WebComponents
     */
    public List<WebComponent> getPages() {
        return findComponents("[role=\"button\"]:not([aria-label])");
    }

    /**
     * Gets the total number of pages.
     *
     * @return the page count
     */
    public int getPageCount() {
        return getPages().size();
    }

    /**
     * Gets the currently selected page number.
     *
     * @return the current page number (1-based)
     */
    public int getCurrentPage() {
        List<WebComponent> pages = getPages();
        for (int i = 0; i < pages.size(); i++) {
            String ariaCurrent = pages.get(i).getAttribute("aria-current");
            if ("true".equals(ariaCurrent)) {
                return i + 1;
            }
        }
        return 1; // default
    }

    /**
     * Navigates to a specific page.
     *
     * @param pageNumber the page number to navigate to (1-based)
     * @throws IndexOutOfBoundsException if page number is out of range
     */
    public void goToPage(int pageNumber) {
        List<WebComponent> pages = getPages();
        if (pageNumber < 1 || pageNumber > pages.size()) {
            throw new IndexOutOfBoundsException(
                    "Page number " + pageNumber + " is out of bounds. Available pages: " + pages.size());
        }
        pages.get(pageNumber - 1).click();
    }

    /**
     * Clicks the next page button.
     */
    public void nextPage() {
        WebComponent nextButton = findComponent("[aria-label=\"Go to next page\"]");
        if (nextButton != null) {
            nextButton.click();
        }
    }

    /**
     * Clicks the previous page button.
     */
    public void previousPage() {
        WebComponent prevButton = findComponent("[aria-label=\"Go to previous page\"]");
        if (prevButton != null) {
            prevButton.click();
        }
    }

    /**
     * Clicks the first page button.
     */
    public void firstPage() {
        WebComponent firstButton = findComponent("[aria-label=\"Go to first page\"]");
        if (firstButton != null) {
            firstButton.click();
        }
    }

    /**
     * Clicks the last page button.
     */
    public void lastPage() {
        WebComponent lastButton = findComponent("[aria-label=\"Go to last page\"]");
        if (lastButton != null) {
            lastButton.click();
        }
    }

    /**
     * Checks if the pagination uses circular navigation.
     *
     * @return true if circular, false otherwise
     */
    public boolean isCircular() {
        String className = getAttribute(CLASS);
        return className != null && className.contains(config.getCssPrefix() + "Pagination-circular");
    }

    /**
     * Gets the pagination variant.
     *
     * @return the variant ("text", "outlined", or "default")
     */
    public String getVariant() {
        String className = getAttribute(CLASS);
        if (className != null) {
            if (className.contains(config.getCssPrefix() + "Pagination-outlined")) return "outlined";
            if (className.contains(config.getCssPrefix() + "Pagination-text")) return "text";
        }
        return "default";
    }

    /**
     * Gets the pagination size.
     *
     * @return the size ("small", "medium", or "large")
     */
    public String getSize() {
        String className = getAttribute(CLASS);
        if (className != null) {
            if (className.contains(config.getCssPrefix() + "Pagination-sizeSmall")) return "small";
            if (className.contains(config.getCssPrefix() + "Pagination-sizeLarge")) return "large";
        }
        return "medium"; // default
    }

    /**
     * Checks if there is a next page available.
     *
     * @return true if next page exists, false if on last page
     */
    public boolean hasNextPage() {
        WebComponent nextButton = findComponent("[aria-label=\"Go to next page\"]");
        return nextButton != null && !"true".equals(nextButton.getAttribute("disabled"));
    }

    /**
     * Checks if there is a previous page available.
     *
     * @return true if previous page exists, false if on first page
     */
    public boolean hasPreviousPage() {
        WebComponent prevButton = findComponent("[aria-label=\"Go to previous page\"]");
        return prevButton != null && !"true".equals(prevButton.getAttribute("disabled"));
    }
}
