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

package com.github.grossopa.selenium.core;

import com.github.grossopa.selenium.core.component.WebComponent;
import com.github.grossopa.utils.GracefulThreadSleep;
import org.jspecify.annotations.NonNull;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.Interactive;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.WebDriverWait;

import jakarta.annotation.Nullable;
import java.time.Duration;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

import static java.util.Objects.requireNonNull;
import static org.apache.commons.lang3.ObjectUtils.getIfNull;

/**
 * The abstract implementation of {@link ComponentWebDriver} with generic type support.
 *
 * <p>This class provides a base implementation for ComponentWebDriver that encapsulates
 * a standard Selenium WebDriver and adds component-based interaction capabilities.
 * It serves as a foundation for concrete implementations that may add browser-specific
 * functionality or other customizations.</p>
 *
 * <p>Key features of this implementation include:
 * <ul>
 *   <li>Component-based element finding through {@link #findComponent(By)} and {@link #findComponents(By)}</li>
 *   <li>Utility methods for common web interactions like scrolling and moving to elements</li>
 *   <li>Enhanced wait mechanisms with {@link #createWait(long)}</li>
 *   <li>Thread sleep management with {@link #threadSleep(long)}</li>
 * </ul>
 *
 * @author Jack Yin
 * @since 1.4
 * @see ComponentWebDriver
 * @see WebComponent
 */
public abstract class AbstractComponentWebDriver implements ComponentWebDriver {

    protected final WebDriver driver;
    protected final GracefulThreadSleep threadSleep;

    /**
     * Constructs an instance with given non-null {@link WebDriver} and {@link GracefulThreadSleep} instances.
     *
     * @param driver the existing non-null driver to encapsulate. Must not be null.
     * @param threadSleep optional, the graceful thread sleep instance. If null, a default instance will be created.
     * @throws NullPointerException if driver is null
     */
    protected AbstractComponentWebDriver(WebDriver driver, @Nullable GracefulThreadSleep threadSleep) {
        requireNonNull(driver);
        this.driver = driver;
        this.threadSleep = getIfNull(threadSleep, GracefulThreadSleep::new);
    }

    @Override
    public List<WebComponent> findComponents(By by) {
        return driver.findElements(by).stream().map(this::mapElement).toList();
    }

    @Override
    public <T> T findComponentAs(By by, Function<WebComponent, T> mappingFunction) {
        return mappingFunction.apply(this.findComponent(by));
    }

    @Override
    public <T> List<T> findComponentsAs(By by, Function<WebComponent, T> mappingFunction) {
        return findComponents(by).stream().map(mappingFunction).toList();
    }

    @Override
    public WebComponent findComponent(By by) {
        return mapElement(driver.findElement(by));
    }

    @Override
    public void get(@NonNull String url) {
        driver.get(url);
    }

    @Override
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    @Override
    public String getTitle() {
        return driver.getTitle();
    }

    @Override
    public List<WebElement> findElements(By by) {
        return driver.findElements(by);
    }

    @Override
    public WebElement findElement(By by) {
        return driver.findElement(by);
    }

    @Override
    public Actions createActions() {
        return new Actions(this);
    }

    @Override
    @SuppressWarnings("java:S6212")
    public WebDriverWait createWait(long waitInMilliseconds) {
        WebDriverWait wait = new WebDriverWait(this, Duration.ofMillis(waitInMilliseconds));
        wait.withTimeout(Duration.ofMillis(waitInMilliseconds));
        return wait;
    }

    @Override
    public void moveTo(WebElement element) {
        createActions().moveToElement(element).perform();
    }

    @Override
    public void scrollTo(WebElement element) {
        executeScript("arguments[0].scrollIntoView();", element);
    }

    @Override
    public void threadSleep(long millis) {
        threadSleep.sleep(millis);
    }

    @Override
    public String getPageSource() {
        return driver.getPageSource();
    }

    @Override
    public void close() {
        driver.close();
    }

    @Override
    public void quit() {
        driver.quit();
    }

    @Override
    public Set<String> getWindowHandles() {
        return driver.getWindowHandles();
    }

    @Override
    public String getWindowHandle() {
        return driver.getWindowHandle();
    }

    @Override
    public TargetLocator switchTo() {
        return driver.switchTo();
    }

    @Override
    public Navigation navigate() {
        return driver.navigate();
    }

    @Override
    public Options manage() {
        return driver.manage();
    }

    @Override
    public Capabilities getCapabilities() {
        return ((HasCapabilities) driver).getCapabilities();
    }

    @Override
    public Object executeScript(String script, Object... args) {
        return ((JavascriptExecutor) driver).executeScript(script, args);
    }

    @Override
    public Object executeAsyncScript(String script, Object... args) {
        return ((JavascriptExecutor) driver).executeAsyncScript(script, args);
    }

    @Override
    public <X> X getScreenshotAs(OutputType<X> target) {
        return ((TakesScreenshot) driver).getScreenshotAs(target);
    }

    @Override
    public void perform(Collection<Sequence> actions) {
        ((Interactive) driver).perform(actions);
    }

    @Override
    public void resetInputState() {
        ((Interactive) driver).resetInputState();
    }

    @Override
    public WebDriver getWrappedDriver() {
        return driver;
    }
}
