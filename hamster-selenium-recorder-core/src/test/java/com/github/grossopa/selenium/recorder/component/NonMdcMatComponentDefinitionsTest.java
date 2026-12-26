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
package com.github.grossopa.selenium.recorder.component;

import com.github.grossopa.hamster.selenium.component.mat.MatComponent;
import com.github.grossopa.hamster.selenium.component.mat.MatComponents;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for {@link NonMdcMatComponentDefinitions}
 *
 * @author Jack Yin
 * @since 1.18
 */
class NonMdcMatComponentDefinitionsTest {

    @Test
    void constructor() throws Exception {
        Constructor<NonMdcMatComponentDefinitions> constructor = NonMdcMatComponentDefinitions.class
                .getDeclaredConstructor();
        constructor.setAccessible(true);
        assertThrows(java.lang.reflect.InvocationTargetException.class, constructor::newInstance);
    }

    final List<MatComponentDefinition> defaults = NonMdcMatComponentDefinitions.defaults();

    @Test
    void testDefaultsNotEmpty() {
        assertFalse(defaults.isEmpty());
        assertTrue(defaults.size() > 30, "Expected at least 30 definitions, got: " + defaults.size());
    }

    @Test
    void testSameSizeAsMdcDefaults() {
        assertEquals(MatComponentDefinitions.defaults().size(), defaults.size(),
                "non-MDC defaults should have the same size as MDC defaults");
    }

    @Test
    void testFactoryMethodsExistOnMatComponents() {
        for (MatComponentDefinition definition : defaults) {
            List<Method> methods = Arrays.stream(MatComponents.class.getMethods())
                    .filter(method -> method.getName().equals(definition.getFactoryMethodName()))
                    .toList();
            assertFalse(methods.isEmpty(),
                    "factory method not found on MatComponents: " + definition.getFactoryMethodName());
        }
    }

    @Test
    void testAllNoArgFactoryMethodsDiscovered() {
        var byFactoryMethod = defaults.stream()
                .collect(Collectors.toMap(MatComponentDefinition::getFactoryMethodName, d -> d, (a, b) -> a));

        for (Method method : MatComponents.class.getMethods()) {
            if (!method.getName().startsWith("to")) {
                continue;
            }
            if (method.getParameterCount() != 0) {
                continue;
            }
            if (!MatComponent.class.isAssignableFrom(method.getReturnType())) {
                continue;
            }
            assertTrue(byFactoryMethod.containsKey(method.getName()),
                    "auto-discovered method missing from defaults: " + method.getName());
        }
    }

    @Test
    void testAllCssClassesUseLegacyPrefix() {
        for (MatComponentDefinition definition : defaults) {
            String css = definition.getRootCssClass();
            assertTrue(css.startsWith("mat-"), "CSS class should start with 'mat-': " + css);
            assertFalse(css.startsWith("mat-mdc-"),
                    "CSS class should NOT start with 'mat-mdc-': " + css + " for " + definition.getComponentName());
        }
    }

    @Test
    void testSpecialConversions() {
        assertHasRootCss("Button", "mat-button");
        assertHasRootCss("Input", "mat-input-element");
        assertHasRootCss("Autocomplete", "mat-autocomplete-trigger");
    }

    @Test
    void testStandardConversions() {
        assertHasRootCss("Card", "mat-card");
        assertHasRootCss("Checkbox", "mat-checkbox");
        assertHasRootCss("Dialog", "mat-dialog-container");
        assertHasRootCss("FormField", "mat-form-field");
        assertHasRootCss("Select", "mat-select");
        assertHasRootCss("Menu", "mat-menu-panel");
        assertHasRootCss("Table", "mat-table");
        assertHasRootCss("Tab", "mat-tab");
        assertHasRootCss("TabGroup", "mat-tab-group");
        assertHasRootCss("List", "mat-list");
        assertHasRootCss("ChipList", "mat-chip-set");
        assertHasRootCss("SlideToggle", "mat-slide-toggle");
        assertHasRootCss("Slider", "mat-slider");
        assertHasRootCss("RadioButton", "mat-radio-button");
        assertHasRootCss("RadioGroup", "mat-radio-group");
        assertHasRootCss("ProgressBar", "mat-progress-bar");
        assertHasRootCss("Paginator", "mat-paginator");
        assertHasRootCss("Datepicker", "mat-datepicker");
        assertHasRootCss("Calendar", "mat-calendar");
        assertHasRootCss("Snackbar", "mat-simple-snack-bar");
    }

    @Test
    void testNonMdcComponentsPreserved() {
        assertHasRootCss("Accordion", "mat-accordion");
        assertHasRootCss("Badge", "mat-badge");
        assertHasRootCss("BottomSheet", "mat-bottom-sheet-container");
        assertHasRootCss("ButtonToggle", "mat-button-toggle");
        assertHasRootCss("ButtonToggleGroup", "mat-button-toggle-group");
        assertHasRootCss("Sidenav", "mat-drawer");
        assertHasRootCss("SidenavContainer", "mat-drawer-container");
        assertHasRootCss("Stepper", "mat-stepper-horizontal");
        assertHasRootCss("Step", "mat-step");
        assertHasRootCss("Tree", "mat-tree");
        assertHasRootCss("TreeNode", "mat-tree-node");
        assertHasRootCss("GridList", "mat-grid-list");
        assertHasRootCss("GridTile", "mat-grid-tile");
    }

    @Test
    void testRootCssClassesUnique() {
        Set<String> cssClasses = defaults.stream().map(MatComponentDefinition::getRootCssClass)
                .collect(Collectors.toSet());
        assertEquals(defaults.size(), cssClasses.size(), "duplicated root CSS classes found");
    }

    @Test
    void testDefinitionsSorted() {
        for (int i = 1; i < defaults.size(); i++) {
            assertTrue(defaults.get(i - 1).getTypeQualifiedName().compareTo(defaults.get(i).getTypeQualifiedName())
                    <= 0, "definitions not sorted by typeQualifiedName");
        }
    }

    private void assertHasRootCss(String componentName, String expectedCss) {
        MatComponentDefinition def = findByName(componentName);
        assertNotNull(def, "definition not found for: " + componentName);
        assertEquals(expectedCss, def.getRootCssClass(), "rootCssClass mismatch for: " + componentName);
    }

    private MatComponentDefinition findByName(String componentName) {
        return defaults.stream().filter(d -> d.getComponentName().equals(componentName)).findFirst().orElse(null);
    }
}
