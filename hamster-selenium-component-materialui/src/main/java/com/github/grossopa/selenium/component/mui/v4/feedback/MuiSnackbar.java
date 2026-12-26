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
package com.github.grossopa.selenium.component.mui.v4.feedback;

import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.component.mui.v4.AbstractMuiComponent;
import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.component.WebComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import jakarta.annotation.Nullable;

import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

import static com.github.grossopa.selenium.component.mui.MuiVersion.V4;
import static com.github.grossopa.selenium.component.mui.MuiVersion.V5;
import static com.github.grossopa.selenium.core.util.SeleniumUtils.executeIgnoringStaleElementReference;
import static com.github.grossopa.selenium.component.mui.MuiVersion.V6;

/**
 * Snackbars provide brief messages about app processes. The component is also known as a toast.
 *
 * @author Jack Yin
 * @see <a href="https://material-ui.com/components/snackbars/">https://material-ui.com/components/snackbars/</a>
 * @since 1.0
 */
public class MuiSnackbar extends AbstractMuiComponent {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "Snackbar";

    private final Long autoHideDuration;

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI configuration
     */
    public MuiSnackbar(WebElement element, ComponentWebDriver driver, MuiConfig config) {
        this(element, driver, config, null);
    }

    @Override
    public Set<MuiVersion> versions() {
        return EnumSet.of(V4, V5, V6);
    }

    /**
     * Constructs an instance with the delegated element and root driver
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI configuration
     * @param autoHideDuration optional, the autoHideDuration in milliseconds
     */
    public MuiSnackbar(WebElement element, ComponentWebDriver driver, MuiConfig config, Long autoHideDuration) {
        super(element, driver, config);
        this.autoHideDuration = autoHideDuration;
    }

    /**
     * Gets the inner {@link MuiSnackbarContent} element.
     *
     * <p>
     * Note that the result would be null if the content is customized.
     * </p>
     *
     * @return the inner {@link MuiSnackbarContent} element.
     */
    public MuiSnackbarContent getContent() {
        WebComponent component = this.findComponent(By.className(config.getCssPrefix() + "SnackbarContent-root"));
        return new MuiSnackbarContent(component, driver, config);
    }

    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }


    /**
     * Kicks off the check for the snackbar to disappear automatically.
     *
     * @return the wait for waiting this to be disappeared
     */
    public WebDriverWait startAutoHideCheck() {
        return startAutoHideCheck(autoHideDuration);
    }

    /**
     * Kicks off the check for the snackbar to disappear automatically. throws {@link IllegalArgumentException} when the
     * autoHideDuration is null or &lt;= 0.
     *
     * @param autoHideDuration the expected auto hide duration
     * @return the wait for waiting this to be disappeared
     */
    public WebDriverWait startAutoHideCheck(Long autoHideDuration) {
        if (autoHideDuration == null || autoHideDuration <= 0) {
            throw new IllegalArgumentException("Invalid autoHideDuration value: " + autoHideDuration);
        }
        WebDriverWait wait = driver.createWait(autoHideDuration);
        wait.until(d -> executeIgnoringStaleElementReference(() -> !this.isDisplayed(), true));
        return wait;
    }

    /**
     * Gets the autoHideDuration in Milliseconds.
     *
     * @return the autoHideDuration in Milliseconds.
     */
    @Nullable
    public Long getAutoHideDuration() {
        return this.autoHideDuration;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MuiSnackbar)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        MuiSnackbar that = (MuiSnackbar) o;
        return Objects.equals(autoHideDuration, that.autoHideDuration);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), autoHideDuration);
    }

    @Override
    public String toString() {
        return "MuiSnackbar{" + "autoHideDuration=" + autoHideDuration + ", element=" + element + '}';
    }
}
