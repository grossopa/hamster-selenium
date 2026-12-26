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
package com.github.grossopa.selenium.core.intercepting;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Interactive;
import org.openqa.selenium.interactions.Locatable;

import java.net.URL;
import java.util.Collection;

/**
 * The methods that could be intercepted.
 *
 * @author Jack Yin
 * @since 1.4
 */
public class InterceptingMethods {

    /**
     * private constructor
     */
    private InterceptingMethods() {
        throw new AssertionError();
    }

    /**
     * Represents the {@link org.openqa.selenium.WebElement#click()}
     */
    public static final String ELEMENT_CLICK = "element.click";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#submit()}
     */
    public static final String ELEMENT_SUBMIT = "element.submit";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#sendKeys(CharSequence...)}
     */
    public static final String ELEMENT_SEND_KEYS = "element.sendKeys";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#clear()}
     */
    public static final String ELEMENT_CLEAR = "element.clear";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#getTagName()}
     */
    public static final String ELEMENT_GET_TAG_NAME = "element.getTagName";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#getDomAttribute(String)}
     */
    public static final String ELEMENT_GET_ATTRIBUTE = "element.getAttribute";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#getDomAttribute(String)}
     */
    public static final String ELEMENT_GET_DOM_ATTRIBUTE = "element.getAttribute";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#getDomProperty(String)}
     */
    public static final String ELEMENT_GET_DOM_PROPERTY = "element.getDomProperty";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#isSelected()}
     */
    public static final String ELEMENT_IS_SELECTED = "element.isSelected";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#isEnabled()}
     */
    public static final String ELEMENT_IS_ENABLED = "element.isEnabled";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#getText()}
     */
    public static final String ELEMENT_GET_TEXT = "element.getText";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#findElements(By)}
     */
    public static final String ELEMENT_FIND_ELEMENTS = "element.findElements";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#findElement(By)}
     */
    public static final String ELEMENT_FIND_ELEMENT = "element.findElement";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#isDisplayed()}
     */
    public static final String ELEMENT_IS_DISPLAYED = "element.isDisplayed";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#getLocation()}
     */
    public static final String ELEMENT_GET_LOCATION = "element.getLocation";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#getSize()}
     */
    public static final String ELEMENT_GET_SIZE = "element.getSize";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#getRect()}
     */
    public static final String ELEMENT_GET_RECT = "element.getRect";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#getCssValue(String)}
     */
    public static final String ELEMENT_GET_CSS_VALUE = "element.getCssValue";

    /**
     * Represents the {@link org.openqa.selenium.WebElement#getScreenshotAs(OutputType)}
     */
    public static final String ELEMENT_GET_SCREENSHOT_AS = "element.getScreenshotAs";

    /**
     * Represents the {@link WebElement#getAriaRole()}
     */
    public static final String ELEMENT_GET_ARIA_ROLE = "element.getAriaRole";

    /**
     * Represents the {@link WebElement#getAccessibleName()}
     */
    public static final String ELEMENT_GET_ACCESSIBLE_NAME = "element.getAccessibleName";

    /**
     * Represents the {@link WebElement#getShadowRoot()}
     */
    public static final String ELEMENT_GET_SHADOW_ROOT = "element.getShadowRoot";

    /**
     * Represents the {@link Locatable#getCoordinates()}
     */
    public static final String ELEMENT_GET_COORDINATES = "element.getCoordinates";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver#get(String)}
     */
    public static final String DRIVER_GET = "driver.get";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver#getCurrentUrl()}
     */
    public static final String DRIVER_GET_CURRENT_URL = "driver.getCurrentUrl";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver#getTitle()}
     */
    public static final String DRIVER_GET_TITLE = "driver.getTitle";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver#findElements(By)}
     */
    public static final String DRIVER_FIND_ELEMENTS = "driver.findElements";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver#findElement(By)}
     */
    public static final String DRIVER_FIND_ELEMENT = "driver.findElement";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver#getPageSource()}
     */
    public static final String DRIVER_GET_PAGE_SOURCE = "driver.getPageSource";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver#close()}
     */
    public static final String DRIVER_CLOSE = "driver.close";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver#quit()}
     */
    public static final String DRIVER_QUIT = "driver.quit";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver#getWindowHandles()}
     */
    public static final String DRIVER_GET_WINDOW_HANDLES = "driver.getWindowHandles";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver#getWindowHandle()}
     */
    public static final String DRIVER_GET_WINDOW_HANDLE = "driver.getWindowHandle";

    /**
     * Represents the {@link org.openqa.selenium.JavascriptExecutor#executeScript(String, Object...)}
     */
    public static final String DRIVER_EXECUTE_SCRIPT = "driver.executeScript";

    /**
     * Represents the {@link org.openqa.selenium.JavascriptExecutor#executeAsyncScript(String, Object...)}
     */
    public static final String DRIVER_EXECUTE_ASYNC_SCRIPT = "driver.executeAsyncScript";

    /**
     * Represents the {@link org.openqa.selenium.TakesScreenshot#getScreenshotAs(OutputType)}
     */
    public static final String DRIVER_GET_SCREENSHOT_AS = "driver.getScreenshotAs";

    /**
     * Represents the {@link Interactive#perform(Collection)}
     */
    public static final String DRIVER_PERFORM = "driver.perform";

    /**
     * Represents the {@link Interactive#resetInputState()}
     */
    public static final String DRIVER_RESET_INPUT_STATE = "driver.resetInputState";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver.TargetLocator#frame(int)} and other overloaded methods.
     */
    public static final String TARGETLOCATOR_FRAME = "targetLocator.frame";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver.TargetLocator#parentFrame()}
     */
    public static final String TARGETLOCATOR_PARENT_FRAME = "targetLocator.parentFrame";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver.TargetLocator#window(String)}
     */
    public static final String TARGETLOCATOR_WINDOW = "targetLocator.window";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver.TargetLocator#newWindow(WindowType)}
     */
    public static final String TARGETLOCATOR_NEW_WINDOW = "targetLocator.newWindow";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver.TargetLocator#defaultContent()}
     */
    public static final String TARGETLOCATOR_DEFAULT_CONTENT = "targetLocator.defaultContent";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver.TargetLocator#activeElement()}
     */
    public static final String TARGETLOCATOR_ACTIVE_ELEMENT = "targetLocator.activeElement";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver.Navigation#back()}
     */
    public static final String NAVIGATION_BACK = "navigation.back";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver.Navigation#forward()}
     */
    public static final String NAVIGATION_FORWARD = "navigation.forward";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver.Navigation#to(URL)} and other overloaded methods.
     */
    public static final String NAVIGATION_TO = "navigation.to";

    /**
     * Represents the {@link org.openqa.selenium.WebDriver.Navigation#refresh()}.
     */
    public static final String NAVIGATION_REFRESH = "navigation.refresh";

    /**
     * Represents the {@link org.openqa.selenium.Alert#dismiss()}.
     */
    public static final String ALERT_DISMISS = "alert.dismiss";

    /**
     * Represents the {@link org.openqa.selenium.Alert#accept()}.
     */
    public static final String ALERT_ACCEPT = "alert.accept";

    /**
     * Represents the {@link org.openqa.selenium.Alert#getText()}.
     */
    public static final String ALERT_GET_TEXT = "alert.getText";

    /**
     * Represents the {@link org.openqa.selenium.Alert#sendKeys(String)}.
     */
    public static final String ALERT_SEND_KEYS = "alert.sendKeys";


}
