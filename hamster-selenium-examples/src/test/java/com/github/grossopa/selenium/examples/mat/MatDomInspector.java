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
package com.github.grossopa.selenium.examples.mat;

import com.github.grossopa.selenium.examples.helper.AbstractBrowserSupport;
import org.openqa.selenium.By;

import static com.github.grossopa.selenium.core.driver.WebDriverType.EDGE;

/**
 * Diagnostic tool to inspect the actual DOM structure of the Angular Material doc site.
 */
public class MatDomInspector extends AbstractBrowserSupport {

    public static void main(String[] args) throws Exception {
        MatDomInspector inspector = new MatDomInspector();
        inspector.setUpDriver(EDGE);

        try {
            // Navigate to button examples
            inspector.navigateToExamples("https://material.angular.dev/components/button/examples");
            
            // Wait for Angular to render
            Thread.sleep(5000);

            // Check what IDs exist on the page
            System.out.println("=== Checking button page structure ===");
            
            // Check if button-overview exists
            var overviewElements = driver.findElements(By.id("button-overview"));
            System.out.println("#button-overview found: " + overviewElements.size());
            
            // Check for button-overview-example
            var exampleElements = driver.findElements(By.tagName("button-overview-example"));
            System.out.println("<button-overview-example> found: " + exampleElements.size());
            
            // Print all example component tag names
            var allExamples = driver.findElements(By.cssSelector("[class*='mat-mdc']"));
            System.out.println("Elements with mat-mdc class: " + allExamples.size());
            
            // Print all IDs on the page
            String ids = (String) driver.executeScript(
                "return Array.from(document.querySelectorAll('[id]')).map(e => e.id).join(', ')");
            System.out.println("All IDs on page: " + ids);
            
            // Print all custom element tag names
            String tags = (String) driver.executeScript(
                "return Array.from(document.querySelectorAll('button-overview-example, [class*=button]'))" +
                ".map(e => e.tagName + '.' + e.className).join('\\n')");
            System.out.println("Button-related elements:\n" + tags);

            // Check sections inside button-overview
            String sections = (String) driver.executeScript(
                "var ex = document.getElementById('button-overview');" +
                "if(!ex) return 'button-overview not found';" +
                "var children = ex.children;" +
                "var result = 'Direct children: ' + children.length + '\\n';" +
                "for(var i = 0; i < children.length; i++) {" +
                "  result += i + ': ' + children[i].tagName + '.' + (children[i].className||'').substring(0,80) + '\\n';" +
                "}" +
                "return result;");
            System.out.println("=== button-overview children ===\n" + sections);

            // Check all sections and their buttons
            String allSections = (String) driver.executeScript(
                "var ex = document.getElementById('button-overview');" +
                "if(!ex) return 'not found';" +
                // Check for button-overview-example
                "var boe = ex.querySelectorAll('button-overview-example');" +
                "var result = 'button-overview-example count: ' + boe.length + '\\n';" +
                // Check the wrapper div structure
                "var wrapper = ex.querySelector('.docs-example-viewer-wrapper');" +
                "if(wrapper) {" +
                "  result += 'wrapper children: ' + wrapper.children.length + '\\n';" +
                "  for(var i = 0; i < wrapper.children.length; i++) {" +
                "    result += '  ' + i + ': ' + wrapper.children[i].tagName + '.' + (wrapper.children[i].className||'').substring(0,80) + '\\n';" +
                "  }" +
                "  var exampleDiv = wrapper.querySelector('.docs-example');" +
                "  if(exampleDiv) {" +
                "    result += 'exampleDiv children: ' + exampleDiv.children.length + '\\n';" +
                "    for(var i = 0; i < exampleDiv.children.length; i++) {" +
                "      result += '  ' + i + ': ' + exampleDiv.children[i].tagName + '\\n';" +
                "    }" +
                "  }" +
                "}" +
                // Check sections
                "var secs = ex.querySelectorAll('section');" +
                "result += '\\nTotal sections: ' + secs.length + '\\n';" +
                "for(var i = 0; i < Math.min(secs.length, 12); i++) {" +
                "  var btns = secs[i].querySelectorAll('[class*=button-base]');" +
                "  var texts = Array.from(btns).map(b => b.textContent.trim()).join(', ');" +
                "  result += 'section[' + i + ']: ' + btns.length + ' buttons: ' + texts + '\\n';" +
                "}" +
                "return result;");
            System.out.println("=== Detailed structure ===\n" + allSections);

        } finally {
            driver.quit();
            driver = null;
        }
    }
}
