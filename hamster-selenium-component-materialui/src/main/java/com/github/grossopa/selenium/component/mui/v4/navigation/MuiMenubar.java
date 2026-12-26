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
package com.github.grossopa.selenium.component.mui.v4.navigation;

import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.component.mui.v4.AbstractMuiComponent;
import com.github.grossopa.selenium.component.mui.config.MuiConfig;
import com.github.grossopa.selenium.core.ComponentWebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

import static com.github.grossopa.selenium.component.mui.MuiVersion.V6;

/**
 * Represents a Material UI Menubar component introduced in MUI v9.
 *
 * <p>A Menubar is a horizontal bar that contains a list of menu triggers. Each trigger can open a dropdown popup
 * containing menu items. It is commonly used in application headers and toolbars for navigation and command
 * access.</p>
 *
 * <p>The Menubar is <strong>not a standard MUI component</strong> but rather a <strong>component recipe</strong>
 * composed from Base UI's {@code Menubar} primitive styled with standard MUI building blocks. The root element
 * is a custom styled {@code <div>} with {@code role="menubar"}. The trigger buttons use {@code MuiButton-root}
 * CSS class, and the dropdown menu items use {@code MuiListItemButton-root} CSS class.</p>
 *
 * <p>The component structure typically contains:
 * <ul>
 *   <li>Trigger buttons with CSS class {@code MuiButton-root} for each menu (e.g., File, Help)</li>
 *   <li>Dropdown popups rendered via Base UI Portal containing {@code MuiList-root} with
 *       {@code MuiListItemButton-root} items</li>
 * </ul>
 *
 * <p>Key features:
 * <ul>
 *   <li>Access trigger buttons via {@link #getMenuItems()}</li>
 *   <li>Open a specific menu trigger by index or label via {@link #openMenuItem(int)} and
 *       {@link #openMenuItem(String)}</li>
 *   <li>Validation via {@code role="menubar"} attribute</li>
 *   <li>Supports MUI version V6+</li>
 * </ul>
 *
 * @author Jack Yin
 * @since 1.18
 * @see MuiMenu
 * @see MuiMenuItem
 * @see <a href="https://mui.com/material-ui/react-menubar/">https://mui.com/material-ui/react-menubar/</a>
 */
public class MuiMenubar extends AbstractMuiComponent {

    /**
     * The component name
     */
    public static final String COMPONENT_NAME = "Menubar";

    /**
     * Constructs a MuiMenubar instance with the delegated element and root driver.
     *
     * @param element the delegated element
     * @param driver the root driver
     * @param config the Material UI configuration
     */
    public MuiMenubar(WebElement element, ComponentWebDriver driver, MuiConfig config) {
        super(element, driver, config);
    }

    @Override
    public String getComponentName() {
        return COMPONENT_NAME;
    }

    @Override
    public Set<MuiVersion> versions() {
        return EnumSet.of(V6);
    }

    @Override
    public boolean validate() {
        return "menubar".equals(element.getAttribute("role"));
    }

    /**
     * Gets all menu trigger buttons within this menubar. Each trigger is a {@code MuiButton} that opens a dropdown
     * popup when clicked.
     *
     * @return the list of trigger button components
     */
    public List<MuiMenuItem> getMenuItems() {
        return this.findComponents(By.className(config.getCssPrefix() + "Button-root")).stream()
                .map(component -> new MuiMenuItem(component, driver, config)).toList();
    }

    /**
     * Opens the menu trigger at the specified index by clicking it.
     *
     * @param index the zero-based index of the menu trigger to open
     */
    public void openMenuItem(int index) {
        List<MuiMenuItem> items = getMenuItems();
        items.get(index).click();
    }

    /**
     * Opens the menu trigger with the specified label text by clicking it.
     *
     * @param label the text label of the menu trigger to open
     */
    public void openMenuItem(String label) {
        getMenuItems().stream().filter(item -> label.equals(item.getText())).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No menu item found with label: " + label))
                .click();
    }
}
