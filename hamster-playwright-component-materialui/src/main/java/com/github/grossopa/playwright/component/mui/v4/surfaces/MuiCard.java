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
package com.github.grossopa.playwright.component.mui.v4.surfaces;

import com.github.grossopa.playwright.component.mui.AbstractMuiComponent;
import com.github.grossopa.playwright.component.mui.MuiVersion;
import com.github.grossopa.playwright.component.mui.config.MuiConfig;
import com.github.grossopa.playwright.core.ComponentDriver;
import com.github.grossopa.playwright.core.WebComponent;
import com.microsoft.playwright.Locator;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import static com.github.grossopa.playwright.component.mui.MuiVersion.*;
import static com.github.grossopa.utils.consts.HtmlConstants.BUTTON;

/**
 * Cards contain content and actions about a single subject.
 *
 * <p>Cards are flexible containers that can display various types of content including 
 * headers, media, content sections, and action buttons.</p>
 *
 * @see <a href="https://material-ui.com/components/cards/">
 * https://material-ui.com/components/cards/</a>
 * @author Jack Yin
 * @since 1.12
 */
public class MuiCard extends AbstractMuiComponent {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "Card";

    /**
     * Constructs an MuiCard instance with the delegated locator and driver
     *
     * @param locator the delegated Locator
     * @param driver the ComponentDriver
     * @param config the Material UI configuration
     */
    public MuiCard(Locator locator, ComponentDriver driver, MuiConfig config) {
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
     * Gets the card title if available.
     *
     * @return the card title or null if not found
     */
    public String getTitle() {
        WebComponent titleElement = findComponent("." + config.getCssPrefix() + "CardHeader-title");
        if (titleElement != null) {
            return titleElement.innerText();
        }
        
        // Try to find title in other common locations
        WebComponent h1 = findComponent("h1");
        if (h1 != null) return h1.innerText();
        
        WebComponent h2 = findComponent("h2");
        return h2 != null ? h2.innerText() : null;
    }

    /**
     * Gets the card subtitle if available.
     *
     * @return the subtitle or null if not found
     */
    public String getSubtitle() {
        WebComponent subtitleElement = findComponent("." + config.getCssPrefix() + "CardHeader-subheader");
        return subtitleElement != null ? subtitleElement.innerText() : null;
    }

    /**
     * Gets the card content.
     *
     * @return the card content text
     */
    public String getContent() {
        WebComponent contentElement = findComponent("." + config.getCssPrefix() + "CardContent-root");
        return contentElement != null ? contentElement.innerText() : locator.innerText();
    }

    /**
     * Gets the card actions (buttons).
     *
     * @return list of action button WebComponents
     */
    public List<WebComponent> getActions() {
        WebComponent actionsContainer = findComponent("." + config.getCssPrefix() + "CardActions-root");
        if (actionsContainer != null) {
            return actionsContainer.findComponents(BUTTON);
        }
        return findComponents(BUTTON);
    }

    /**
     * Gets the count of action buttons.
     *
     * @return the number of action buttons
     */
    public int getActionCount() {
        return getActions().size();
    }

    /**
     * Clicks an action button by its text.
     *
     * @param buttonText the text of the button to click
     * @throws IllegalArgumentException if button not found
     */
    public void clickAction(String buttonText) {
        List<WebComponent> actions = getActions();
        WebComponent targetButton = actions.stream()
                .filter(button -> buttonText.equals(button.innerText()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Action button with text '" + buttonText + "' not found"));
        targetButton.click();
    }

    /**
     * Checks if the card has a media element (image, video, etc.).
     *
     * @return true if the card has media, false otherwise
     */
    public boolean hasMedia() {
        return findComponent("." + config.getCssPrefix() + "CardMedia-root") != null;
    }

    /**
     * Gets the card media image source URL.
     *
     * @return the image URL, or null if no media
     */
    public String getMediaSrc() {
        WebComponent media = findComponent("." + config.getCssPrefix() + "CardMedia-root");
        if (media != null) {
            WebComponent img = media.findComponent("img");
            return img != null ? img.getAttribute("src") : null;
        }
        return null;
    }

    /**
     * Checks if the card has a header section.
     *
     * @return true if card has header, false otherwise
     */
    public boolean hasHeader() {
        return findComponent("." + config.getCssPrefix() + "CardHeader-root") != null;
    }
}
