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
package com.github.grossopa.selenium.recorder.replay;

import com.github.grossopa.selenium.recorder.codegen.capture.CaptureElement;
import com.github.grossopa.selenium.recorder.codegen.capture.CaptureEvent;
import com.github.grossopa.selenium.recorder.codegen.capture.CaptureLocator;
import com.github.grossopa.selenium.recorder.codegen.capture.CaptureLog;
import com.github.grossopa.selenium.recorder.codegen.capture.CaptureState;
import jakarta.annotation.Nullable;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;

import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.joining;
import static org.apache.commons.lang3.Strings.CI;
import static org.apache.commons.lang3.Strings.CS;

/**
 * Replays a captured interaction log in a fresh browser session.
 *
 * <p>The engine re-executes {@code click}, {@code input} and {@code change} events through Selenium, resolving the
 * target element by trying the captured locator candidates in priority order until one matches a displayed element.
 * {@code navigate} events ensure the recorded url is open; {@code state} events and {@code stateHint} members act as
 * explicit waits on the overlay anchor so the replay pauses until a recorded dialog, drawer or menu is open or
 * closed. Masked values, file selections and form submits are skipped and reported in the {@link ReplayResult}.</p>
 *
 * <p>Example usage:
 * <pre>{@code
 * CaptureLog log = CaptureLogReader.read(Path.of("recording.jsonl"));
 * ReplayResult result = new CaptureLogReplayer().replay(log, new ChromeDriver());
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.19
 * @see ReplayConfig
 * @see CaptureLog
 */
public final class CaptureLogReplayer {

    private static final String TYPE_NAVIGATE = "navigate";
    private static final String TYPE_CLICK = "click";
    private static final String TYPE_INPUT = "input";
    private static final String TYPE_CHANGE = "change";
    private static final String TYPE_SUBMIT = "submit";
    private static final String TYPE_FILE = "file";
    private static final String TYPE_STATE = "state";
    private static final String MASKED_VALUE = "[MASKED]";

    private final ReplayConfig config;

    /**
     * Constructs a replayer with the default configuration.
     */
    public CaptureLogReplayer() {
        this(ReplayConfig.builder().build());
    }

    /**
     * Constructs a replayer with the given configuration.
     *
     * @param config the replay configuration, must not be null
     */
    public CaptureLogReplayer(ReplayConfig config) {
        this.config = requireNonNull(config, "config is required");
    }

    /**
     * Replays the captured events of the given log in the given browser session. The driver is not quit by this
     * method.
     *
     * @param log the capture log to replay, must not be null
     * @param driver the browser session to replay in, must not be null
     * @return the replay summary
     * @throws ReplayException when an event cannot be replayed
     */
    public ReplayResult replay(CaptureLog log, WebDriver driver) {
        requireNonNull(log, "log is required");
        requireNonNull(driver, "driver is required");
        openStartPage(log, driver);
        return new Session(driver, log.getEvents().size()).run(log.getEvents());
    }

    // State events can be flushed before the load-time navigate event, so the start page is opened up front.
    private void openStartPage(CaptureLog log, WebDriver driver) {
        String url = log.getEvents().stream()
                .filter(event -> TYPE_NAVIGATE.equals(event.getType()))
                .map(CaptureEvent::getUrl)
                .filter(candidate -> candidate != null)
                .findFirst()
                .orElse(log.getStartUrl());
        String target = mapUrl(url);
        if (target == null || sameDocument(driver.getCurrentUrl(), target)) {
            return;
        }
        try {
            driver.get(target);
        } catch (RuntimeException e) {
            throw new ReplayException(0, TYPE_NAVIGATE, "failed to open the start page " + target, e);
        }
    }

    private String mapUrl(String url) {
        if (url == null || config.getBaseUrl() == null) {
            return url;
        }
        try {
            URI captured = URI.create(url);
            URI base = URI.create(config.getBaseUrl());
            String path = joinPath(base.getPath(), captured.getPath());
            return new URI(base.getScheme(), base.getUserInfo(), base.getHost(), base.getPort(),
                    path, captured.getQuery(), captured.getFragment()).toString();
        } catch (URISyntaxException | IllegalArgumentException e) {
            return url;
        }
    }

    private static String joinPath(@Nullable String basePath, @Nullable String capturedPath) {
        String base = StringUtils.removeEnd(StringUtils.defaultString(basePath), "/");
        String captured = StringUtils.defaultString(capturedPath);
        if (captured.isEmpty()) {
            return base.isEmpty() ? "/" : base;
        }
        if (base.isEmpty()) {
            return captured;
        }
        return captured.startsWith("/") ? base + captured : base + "/" + captured;
    }

    static By toBy(CaptureLocator locator) {
        return toBy(locator, null);
    }

    static By toBy(CaptureLocator locator, @Nullable String tag) {
        return switch (locator.getType()) {
            case "css", "cssPath" -> By.cssSelector(locator.getValue());
            // Text comparison ignores case: CSS text-transform (e.g. MUI uppercase buttons) changes innerText
            // while the DOM keeps the source casing. The captured tag narrows the search when known.
            case "text" -> {
                String scope = StringUtils.isNotBlank(tag) ? "//" + tag
                        : "//*[self::button or self::a or self::label or @role='button' or @role='link']";
                yield By.xpath(scope + "[normalize-space(translate(., "
                        + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'))="
                        + xpathLiteral(locator.getValue().toLowerCase(Locale.ROOT)) + "]");
            }
            default -> null;
        };
    }

    static String xpathLiteral(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        if (!value.contains("\"")) {
            return "\"" + value + "\"";
        }
        String[] parts = value.split("'", -1);
        StringBuilder builder = new StringBuilder("concat(");
        for (int index = 0; index < parts.length; index++) {
            if (index > 0) {
                builder.append(", \"'\", ");
            }
            builder.append('\'').append(parts[index]).append('\'');
        }
        return builder.append(')').toString();
    }

    static boolean sameDocument(String currentUrl, String targetUrl) {
        if (currentUrl == null || targetUrl == null) {
            return false;
        }
        try {
            URI current = URI.create(currentUrl);
            URI target = URI.create(targetUrl);
            return CI.equals(current.getScheme(), target.getScheme())
                    && CI.equals(current.getAuthority(), target.getAuthority())
                    && CS.equals(normalizePath(current.getPath()), normalizePath(target.getPath()))
                    && CS.equals(current.getQuery(), target.getQuery());
        } catch (IllegalArgumentException e) {
            return CS.equals(currentUrl, targetUrl);
        }
    }

    private static String normalizePath(String path) {
        if (path == null || path.isEmpty()) {
            return "";
        }
        return "/".equals(path) ? "" : StringUtils.removeEnd(path, "/");
    }

    private static List<By> toBys(List<CaptureLocator> locators, @Nullable String tag) {
        List<By> bys = new ArrayList<>();
        for (CaptureLocator locator : locators) {
            By by = toBy(locator, tag);
            if (by != null) {
                bys.add(by);
            }
        }
        return bys;
    }

    private static String describe(List<By> bys) {
        return bys.stream().map(By::toString).collect(joining(", "));
    }

    private static String elementKey(CaptureElement element) {
        List<CaptureLocator> locators = element.getLocators();
        if (locators.isEmpty()) {
            return null;
        }
        CaptureLocator first = locators.get(0);
        return first.getType() + ":" + first.getValue();
    }

    private static WebElement findFirstDisplayed(WebDriver driver, List<By> bys) {
        for (By by : bys) {
            List<WebElement> candidates;
            try {
                candidates = driver.findElements(by);
            } catch (StaleElementReferenceException | NoSuchElementException e) {
                continue;
            }
            for (WebElement candidate : candidates) {
                try {
                    if (candidate.isDisplayed()) {
                        return candidate;
                    }
                } catch (StaleElementReferenceException ignored) {
                    // the element was re-rendered; the next poll retries the candidates
                }
            }
        }
        return null;
    }

    private final class Session {

        private final WebDriver driver;
        private final ReplayResult result;
        private CaptureState openState;
        private String lastInputKey;
        private String lastInputValue;

        private Session(WebDriver driver, int totalEvents) {
            this.driver = driver;
            this.result = new ReplayResult(totalEvents);
        }

        private ReplayResult run(List<CaptureEvent> events) {
            int index = 0;
            for (CaptureEvent event : events) {
                index++;
                try {
                    dispatch(event, index);
                } catch (ReplayException e) {
                    throw e;
                } catch (RuntimeException e) {
                    throw new ReplayException(index, event.getType(), "unexpected driver failure", e);
                }
            }
            return result;
        }

        private void dispatch(CaptureEvent event, int index) {
            if (!TYPE_INPUT.equals(event.getType()) && !TYPE_CHANGE.equals(event.getType())) {
                lastInputKey = null;
                lastInputValue = null;
            }
            switch (event.getType()) {
                case TYPE_NAVIGATE -> navigate(event, index);
                case TYPE_CLICK -> click(event, index);
                case TYPE_INPUT -> input(event, index);
                case TYPE_CHANGE -> change(event, index);
                case TYPE_STATE -> state(event, index);
                case TYPE_SUBMIT -> result.skip(index, TYPE_SUBMIT,
                        "form submit is implied by the recorded click and is not replayed");
                case TYPE_FILE -> result.skip(index, TYPE_FILE,
                        "file selection requires a local path and is not replayed");
                default -> result.skip(index, event.getType(), "the event type is not supported by the replay engine");
            }
        }

        private void navigate(CaptureEvent event, int index) {
            String target = mapUrl(event.getUrl());
            if (target == null) {
                result.skip(index, TYPE_NAVIGATE, "the navigate event has no url");
                return;
            }
            if (!sameDocument(driver.getCurrentUrl(), target)) {
                driver.get(target);
            }
            result.navigationProcessed();
        }

        private void click(CaptureEvent event, int index) {
            Integer button = event.getButton();
            if (button != null && button != 0) {
                result.skip(index, TYPE_CLICK, "the click used mouse button " + button + " and is not replayed");
                return;
            }
            CaptureElement element = requireElement(event, index, TYPE_CLICK);
            waitForStateHint(event, index, TYPE_CLICK);
            resolve(element, index, TYPE_CLICK).click();
            result.actionReplayed();
        }

        private void input(CaptureEvent event, int index) {
            CaptureElement element = requireElement(event, index, TYPE_INPUT);
            String value = event.getValue();
            if (value == null) {
                result.skip(index, TYPE_INPUT, "the input event has no recorded value");
                return;
            }
            if (MASKED_VALUE.equals(value)) {
                result.skip(index, TYPE_INPUT, "the recorded value is masked");
                return;
            }
            waitForStateHint(event, index, TYPE_INPUT);
            WebElement target = resolve(element, index, TYPE_INPUT);
            target.clear();
            target.sendKeys(value);
            rememberInput(element, value);
            result.actionReplayed();
        }

        private void change(CaptureEvent event, int index) {
            CaptureElement element = requireElement(event, index, TYPE_CHANGE);
            waitForStateHint(event, index, TYPE_CHANGE);
            WebElement target = resolve(element, index, TYPE_CHANGE);
            String value = event.getValue();
            if ("select".equalsIgnoreCase(element.getTag())) {
                if (value == null) {
                    result.skip(index, TYPE_CHANGE, "the select change has no recorded value");
                    return;
                }
                new Select(target).selectByValue(value);
                result.actionReplayed();
                return;
            }
            Boolean checked = event.getChecked();
            if (checked != null) {
                if (target.isSelected() == checked) {
                    result.skip(index, TYPE_CHANGE, "the checkbox or radio is already in the recorded state");
                    return;
                }
                target.click();
                result.actionReplayed();
                return;
            }
            if (value == null) {
                result.skip(index, TYPE_CHANGE, "the change event has no recorded value");
                return;
            }
            if (MASKED_VALUE.equals(value)) {
                result.skip(index, TYPE_CHANGE, "the recorded value is masked");
                return;
            }
            if (CS.equals(elementKey(element), lastInputKey) && CS.equals(value, lastInputValue)) {
                result.skip(index, TYPE_CHANGE, "the change repeats the preceding input value");
                return;
            }
            target.clear();
            target.sendKeys(value);
            rememberInput(element, value);
            result.actionReplayed();
        }

        private void state(CaptureEvent event, int index) {
            CaptureState anchor = event.getState();
            if (anchor != null) {
                waitForStateVisible(anchor, index, TYPE_STATE);
                openState = anchor;
                result.stateSynchronized();
                return;
            }
            if (openState == null) {
                result.skip(index, TYPE_STATE, "the state close event has no tracked open anchor");
                return;
            }
            waitForStateClosed(openState, index);
            openState = null;
            result.stateSynchronized();
        }

        private void waitForStateHint(CaptureEvent event, int index, String type) {
            CaptureState hint = event.getStateHint();
            if (hint != null) {
                waitForStateVisible(hint, index, type);
            }
        }

        private void waitForStateVisible(CaptureState state, int index, String type) {
            List<By> bys = toBys(state.getLocators(), state.getTag());
            if (bys.isEmpty()) {
                return;
            }
            try {
                stateWait().until(d -> findFirstDisplayed(d, bys) != null);
            } catch (TimeoutException e) {
                throw new ReplayException(index, type, "the state anchor did not become visible: " + describe(bys));
            }
        }

        private void waitForStateClosed(CaptureState state, int index) {
            List<By> bys = toBys(state.getLocators(), state.getTag());
            if (bys.isEmpty()) {
                return;
            }
            try {
                stateWait().until(d -> findFirstDisplayed(d, bys) == null);
            } catch (TimeoutException e) {
                throw new ReplayException(index, TYPE_STATE, "the state anchor did not close: " + describe(bys));
            }
        }

        private WebElement resolve(CaptureElement element, int index, String type) {
            List<By> bys = toBys(element.getLocators(), element.getTag());
            if (bys.isEmpty()) {
                throw new ReplayException(index, type, "the captured element has no supported locators");
            }
            try {
                return actionWait().until(d -> findFirstDisplayed(d, bys));
            } catch (TimeoutException e) {
                throw new ReplayException(index, type, "no element matched " + describe(bys)
                        + " within " + config.getActionTimeout().toMillis() + " ms");
            }
        }

        private CaptureElement requireElement(CaptureEvent event, int index, String type) {
            CaptureElement element = event.getElement();
            if (element == null) {
                throw new ReplayException(index, type, "the event has no target element");
            }
            return element;
        }

        private void rememberInput(CaptureElement element, String value) {
            lastInputKey = elementKey(element);
            lastInputValue = value;
        }

        private FluentWait<WebDriver> actionWait() {
            return new WebDriverWait(driver, config.getActionTimeout())
                    .pollingEvery(config.getPollInterval())
                    .ignoring(NoSuchElementException.class, StaleElementReferenceException.class);
        }

        private FluentWait<WebDriver> stateWait() {
            return new WebDriverWait(driver, config.getStateTimeout())
                    .pollingEvery(config.getPollInterval())
                    .ignoring(NoSuchElementException.class, StaleElementReferenceException.class);
        }
    }
}
