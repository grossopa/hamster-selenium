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
package com.github.grossopa.playwright.component.mat.main;

import com.github.grossopa.playwright.component.mat.AbstractMatComponent;
import com.github.grossopa.playwright.component.mat.config.MatConfig;
import com.github.grossopa.playwright.component.mat.finder.MatOverlayFinder;
import com.github.grossopa.playwright.component.mat.main.sub.MatOption;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.WebComponent;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

import jakarta.annotation.Nullable;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * {@code <mat-select>} is a form control for selecting a value from a list of options, displayed in a floating panel.
 *
 * @author Jack Yin
 * @see <a href="https://material.angular.io/components/select/overview">
 * https://material.angular.io/components/select/overview</a>
 * @since 1.16
 */
public class MatSelect extends AbstractMatComponent {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "Select";

    private final MatOverlayFinder overlayFinder;

    /**
     * Constructs an instance with the delegated locator and root driver.
     *
     * @param locator the delegated locator
     * @param driver the root driver
     * @param config the Material UI Angular configuration
     */
    public MatSelect(Locator locator, ComponentDriver driver, MatConfig config) {
        this(locator, driver, config, null);
    }

    /**
     * Constructs an instance with the delegated locator and root driver.
     *
     * @param locator the delegated locator
     * @param driver the root driver
     * @param config the Material UI Angular configuration
     * @param overlayFinder optional, the overlay finder for locating the overlay container
     */
    public MatSelect(Locator locator, ComponentDriver driver, MatConfig config,
            @Nullable MatOverlayFinder overlayFinder) {
        super(locator, driver, config);
        this.overlayFinder = (overlayFinder != null) ? overlayFinder : new MatOverlayFinder(driver, config);
    }

    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }

    @Override
    public boolean validate() {
        return attributeContains(CLASS, config.getComponentCssPrefix() + "select");
    }

    /**
     * Gets the selected value text displayed in the trigger.
     *
     * @return the selected value text
     */
    public String getSelectedValue() {
        return this.findComponent("." + config.getComponentCssPrefix() + "select-value").innerText();
    }

    /**
     * Gets the trigger element.
     *
     * @return the trigger element
     */
    public WebComponent getTrigger() {
        return this.findComponent("." + config.getComponentCssPrefix() + "select-trigger");
    }

    /**
     * Opens the select options panel by clicking the trigger.
     */
    public void openOptions() {
        if (tryToFindSelectPanel().isEmpty()) {
            this.getTrigger().click();
        }
    }

    /**
     * Closes the select options panel by pressing Escape.
     */
    public void closeOptions() {
        if (tryToFindSelectPanel().isPresent()) {
            driver.page().keyboard().press("Escape");
            driver.page().waitForSelector("." + config.getComponentCssPrefix() + "select-panel",
                    new Page.WaitForSelectorOptions().setState(WaitForSelectorState.HIDDEN));
        }
    }

    /**
     * Gets all options from the opened panel.
     *
     * @return the list of options
     */
    public List<MatOption> getOptions() {
        WebComponent panel = tryToFindSelectPanel().orElseThrow(
                () -> new IllegalStateException("Select panel is not open. Call openOptions() first."));
        return panel.findComponents(config.getTagPrefix() + "option")
                .stream().map(c -> new MatOption(c, driver, config)).toList();
    }

    /**
     * Selects an option by its visible text.
     *
     * @param text the visible text to match
     */
    public void selectByVisibleText(String text) {
        openOptions();
        List<MatOption> options = getOptions();
        for (MatOption option : options) {
            if (text.equals(option.innerText())) {
                option.click();
                return;
            }
        }
    }

    /**
     * Selects an option by index.
     *
     * @param index the zero-based index
     */
    public void selectByIndex(int index) {
        openOptions();
        getOptions().get(index).click();
    }

    /**
     * Whether the select is in multiple selection mode.
     *
     * @return true if multiple selection is enabled
     */
    public boolean isMultiple() {
        return attributeContains(CLASS, config.getComponentCssPrefix() + "select-multiple");
    }

    protected Optional<WebComponent> tryToFindSelectPanel() {
        // MDC renders the select panel inline within the component rather than in the
        // body-level cdk-overlay-container; search the full page first
        String panelSelector = "." + config.getComponentCssPrefix() + "select-panel";
        List<WebComponent> pagePanels = driver.findComponents(panelSelector);
        List<WebComponent> visiblePanels = pagePanels.stream().filter(WebComponent::isVisible).toList();
        if (!visiblePanels.isEmpty()) {
            return Optional.of(visiblePanels.get(visiblePanels.size() - 1));
        }
        // fall back to the legacy body-level overlay container lookup
        try {
            MatOverlayContainer container = overlayFinder.findTopVisibleContainer();
            if (container != null) {
                List<WebComponent> panels = container.findComponents(panelSelector);
                return panels.isEmpty() ? Optional.empty() : Optional.of(panels.get(panels.size() - 1));
            }
        } catch (Exception ex) {
            // no visible overlay container
        }
        return Optional.empty();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MatSelect that)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        return overlayFinder.equals(that.overlayFinder);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), overlayFinder);
    }

    @Override
    public String toString() {
        return "MatSelect{" + "overlayFinder=" + overlayFinder + ", locator=" + locator() + '}';
    }
}
