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
package com.github.grossopa.selenium.recorder.session;

import com.github.grossopa.selenium.core.ComponentWebDriver;
import com.github.grossopa.selenium.core.DefaultComponentWebDriver;
import com.github.grossopa.selenium.core.intercepting.InterceptingWebDriver;
import com.github.grossopa.selenium.recorder.codegen.HamsterPageObjectGenerator;
import com.github.grossopa.selenium.recorder.codegen.PageObjectGenerator;
import com.github.grossopa.selenium.recorder.component.ComponentDetector;
import com.github.grossopa.selenium.recorder.component.ComponentDetectors;
import com.github.grossopa.selenium.recorder.config.RecorderConfig;
import com.github.grossopa.selenium.recorder.model.DetectedComponent;
import com.github.grossopa.selenium.recorder.model.LocatorCandidate;
import com.github.grossopa.selenium.recorder.model.LocatorType;
import com.github.grossopa.selenium.recorder.model.PageElementModel;
import com.github.grossopa.selenium.recorder.model.PageModel;
import com.github.grossopa.selenium.recorder.model.ScannedElement;
import com.github.grossopa.selenium.recorder.monitor.RecorderEventListener;
import com.github.grossopa.selenium.recorder.monitor.RecorderEventType;
import com.github.grossopa.selenium.recorder.monitor.RecordingInterceptingHandler;
import com.github.grossopa.selenium.recorder.page.PageIdentification;
import com.github.grossopa.selenium.recorder.page.PageIdentificationStrategy;
import com.github.grossopa.selenium.recorder.page.PageRegistry;
import com.github.grossopa.selenium.recorder.scan.DefaultElementScanner;
import com.github.grossopa.selenium.recorder.scan.ElementScanner;
import jakarta.annotation.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;
import java.util.logging.Level;

import static java.util.Objects.requireNonNull;

/**
 * The orchestration of one recorder session. It wraps the user provided {@link WebDriver} with the intercepting
 * mechanism for the runtime real-time monitoring, provides the scanning and guided selection of page elements,
 * manages the page classification and finally generates the page object model source code.
 *
 * <p>Example usage:
 * <pre>{@code
 * try (RecorderSession session = new RecorderSession(driver, RecorderConfig.builder().build())) {
 *     session.scan();
 *     session.select(3, "loginButton");
 *     session.generate();
 * }
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.15
 * @see RecorderConfig
 * @see PageRegistry
 */
public class RecorderSession implements AutoCloseable {

    private static final Logger logger = Logger.getLogger(RecorderSession.class.getName());

    private final WebDriver rawDriver;
    private final RecorderConfig config;
    private final RecordingInterceptingHandler handler;
    private final ComponentWebDriver driver;
    private final ElementScanner scanner;
    private final List<ComponentDetector> detectors;
    private final PageRegistry registry;
    private final PageObjectGenerator generator;
    private List<ScannedElement> scannedElements = new ArrayList<>();

    /**
     * Constructs an instance with the user provided driver and the recorder configuration, using the default scanner,
     * the detectors of the configured framework and the Hamster page object generator.
     *
     * @param driver the user provided web driver to be wrapped for monitoring, must not be null
     * @param config the recorder configuration, must not be null
     */
    public RecorderSession(WebDriver driver, RecorderConfig config) {
        this(driver, config, new DefaultElementScanner(config), ComponentDetectors.forFramework(config),
                new HamsterPageObjectGenerator());
    }

    /**
     * Constructs an instance with all customizable collaborators, mainly used for testing.
     *
     * @param rawDriver the user provided web driver to be wrapped for monitoring, must not be null
     * @param config the recorder configuration, must not be null
     * @param scanner the element scanner, must not be null
     * @param detectors the component detectors of the selected framework, must not be null
     * @param generator the page object generator, must not be null
     */
    public RecorderSession(WebDriver rawDriver, RecorderConfig config, ElementScanner scanner,
            List<ComponentDetector> detectors, PageObjectGenerator generator) {
        this.rawDriver = requireNonNull(rawDriver);
        this.config = requireNonNull(config);
        this.scanner = requireNonNull(scanner);
        this.detectors = new ArrayList<>(requireNonNull(detectors));
        this.generator = requireNonNull(generator);
        this.registry = new PageRegistry(config.getPageStrategy());
        this.handler = new RecordingInterceptingHandler(rawDriver::getCurrentUrl);
        this.handler.addListener(event -> {
            if (event.getType() == RecorderEventType.PAGE_CHANGED && event.getUrl() != null) {
                registry.classify(event.getUrl());
            }
        });
        this.driver = new DefaultComponentWebDriver(new InterceptingWebDriver(rawDriver, handler));
        initialize();
    }

    /**
     * Gets the intercepting component web driver wrapped by this session, all user interactions through this driver
     * are monitored.
     *
     * @return the intercepting component web driver
     */
    public ComponentWebDriver getDriver() {
        return driver;
    }

    /**
     * Gets the recorder configuration of this session.
     *
     * @return the recorder configuration
     */
    public RecorderConfig getConfig() {
        return config;
    }

    /**
     * Scans the current page for the key interactive elements, marks them with temporary attributes and detects the
     * known components of the selected framework.
     *
     * @return the scanned elements with their locator candidates
     */
    public List<ScannedElement> scan() {
        scannedElements = scanner.scan(driver);
        for (ScannedElement element : scannedElements) {
            detectComponent(element);
        }
        return scannedElements;
    }

    /**
     * Gets the scanned elements of the last {@link #scan()} invocation.
     *
     * @return the scanned elements, empty if not scanned yet
     */
    public List<ScannedElement> getScannedElements() {
        return scannedElements;
    }

    /**
     * Selects the scanned element with the given index into the current page with the given field name.
     *
     * <p>The best locator candidate (lowest priority value) is chosen. If the chosen locator matches more than one
     * element on the page and is not a list locator, the method iterates through the remaining non-list candidates in
     * priority order to find the first unique one. If no unique non-list locator is found, it falls back to a list
     * locator; otherwise the original best locator is kept with a warning logged to {@link System#err}.</p>
     *
     * @param index the scan index of the element to select
     * @param fieldName the field/method name of the element in the generated page object, must be a valid java
     * identifier
     * @return the added page element
     * @throws IllegalArgumentException if the index is out of range, the field name is invalid or already exists
     */
    public PageElementModel select(int index, String fieldName) {
        ScannedElement scanned = findScanned(index);
        validateFieldName(fieldName);
        PageModel page = currentOrClassify();
        LocatorCandidate locator = Optional.ofNullable(scanned.getBestLocator())
                .orElseThrow(() -> new IllegalArgumentException("No locator candidate found for element: " + index));

        // uniqueness verification: if the best locator matches multiple elements, try the next unique non-list
        // candidate in priority order before falling back to a list locator
        if (!locator.isList() && verifyLocatorCount(locator) > 1) {
            Optional<LocatorCandidate> resolved = resolveNonUniqueLocator(locator, scanned.getLocatorCandidates());
            if (resolved.isPresent()) {
                locator = resolved.get();
            } else {
                logger.log(Level.WARNING,
                        "locator {0} matches multiple elements, consider using a more specific locator for element: {1}",
                        new Object[] { locator.getDescription(), index });
            }
        }

        PageElementModel element = new PageElementModel(fieldName, locator, scanned.getDetectedComponent(), false,
                scanned.getText());
        if (!page.addElement(element)) {
            throw new IllegalArgumentException("Field name already exists in page " + page.getName() + ": " + fieldName);
        }
        return element;
    }

    /**
     * Gets all collected pages.
     *
     * @return all collected pages
     */
    public List<PageModel> getPages() {
        return registry.getPages();
    }

    /**
     * Gets the current page that new selections are added to.
     *
     * @return the current page, null if no page is classified yet
     */
    @Nullable
    public PageModel getCurrentPage() {
        return registry.getCurrentPage();
    }

    /**
     * Explicitly opens a new page with the given name, overriding the strategy decision. The page key is derived from
     * the current url with the configured strategy.
     *
     * @param name the display name of the new page
     * @return the created page
     */
    public PageModel newPage(String name) {
        String currentUrl = rawDriver.getCurrentUrl();
        PageIdentification identification = registry.getStrategy().identify(currentUrl, registry.getPages());
        String pageKey = identification.isMatched() ? identification.getMatchedPage().getPageKey()
                : identification.getSuggestedKey();
        return registry.newPage(name, pageKey);
    }

    /**
     * Explicitly switches to the existing page with the given name, overriding the strategy decision.
     *
     * @param name the name of the existing page to use
     * @return the matched page
     * @throws IllegalArgumentException if no page with the given name exists
     */
    public PageModel usePage(String name) {
        return registry.usePage(name);
    }

    /**
     * Replaces the page identification strategy at runtime.
     *
     * @param strategy the new page identification strategy to set
     */
    public void setPageStrategy(PageIdentificationStrategy strategy) {
        registry.setStrategy(strategy);
        config.setPageStrategy(strategy);
    }

    /**
     * Registers a listener to receive the recorder events such as interactions and page changes.
     *
     * @param listener the listener to add
     */
    public void addEventListener(RecorderEventListener listener) {
        handler.addListener(listener);
    }

    /**
     * Generates the page object source code for all collected pages into the configured output directory.
     *
     * @return the paths of the written source files
     */
    public List<Path> generate() {
        return generator.generate(registry.getPages(), config);
    }

    @Override
    public void close() {
        DefaultElementScanner.clearMarkers(driver);
        driver.quit();
    }

    private void initialize() {
        String url = rawDriver.getCurrentUrl();
        handler.initializeUrl(url);
        registry.classify(url);
    }

    private ScannedElement findScanned(int index) {
        return scannedElements.stream().filter(element -> element.getIndex() == index).findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "No scanned element found with index: " + index + ", please run scan first"));
    }

    private PageModel currentOrClassify() {
        PageModel current = registry.getCurrentPage();
        return current != null ? current : registry.classify(rawDriver.getCurrentUrl());
    }

    private void detectComponent(ScannedElement element) {
        if (detectors.isEmpty()) {
            return;
        }
        try {
            WebElement webElement = driver.findElement(DefaultElementScanner.markerLocator(element.getIndex()));
            for (ComponentDetector detector : detectors) {
                Optional<DetectedComponent> detected = detector.detect(webElement, driver);
                if (detected.isPresent()) {
                    element.setDetectedComponent(detected.get());
                    return;
                }
            }
        } catch (RuntimeException exception) {
            // silently ignore detection failures (element may have disappeared)
        }
    }

    private void validateFieldName(String fieldName) {
        requireNonNull(fieldName);
        if (fieldName.isEmpty() || !Character.isJavaIdentifierStart(fieldName.charAt(0))) {
            throw new IllegalArgumentException("Invalid field name: " + fieldName);
        }
        for (int i = 1; i < fieldName.length(); i++) {
            if (!Character.isJavaIdentifierPart(fieldName.charAt(i))) {
                throw new IllegalArgumentException("Invalid field name: " + fieldName);
            }
        }
    }

    /**
     * Resolves a non-unique locator by searching for the first unique non-list candidate in priority order, falling
     * back to the first list locator if no unique one is found.
     *
     * @param bestLocator the current best (non-unique) locator candidate
     * @param candidates all locator candidates sorted by priority
     * @return an {@link Optional} containing the resolved unique locator, or empty if none found
     */
    private Optional<LocatorCandidate> resolveNonUniqueLocator(LocatorCandidate bestLocator,
            List<LocatorCandidate> candidates) {
        LocatorCandidate listLocator = null;
        for (LocatorCandidate candidate : candidates) {
            if (candidate.isList()) {
                listLocator = candidate;
                continue;
            }
            if (candidate == bestLocator) {
                continue;
            }
            if (verifyLocatorCount(candidate) == 1) {
                return Optional.of(candidate);
            }
        }
        return Optional.ofNullable(listLocator);
    }

    /**
     * Verifies how many elements the given locator matches on the current page by executing a JavaScript snippet.
     *
     * <p>For CSS selectors (ID, NAME, CSS_SELECTOR) the method uses {@code document.querySelectorAll}. For XPath
     * locators it uses {@code document.evaluate} with {@code XPathResult.ORDERED_NODE_SNAPSHOT_TYPE} to correctly
     * count all matching nodes.</p>
     *
     * @param locator the locator candidate to verify
     * @return the number of matched elements, 0 if verification fails
     */
    private int verifyLocatorCount(LocatorCandidate locator) {
        try {
            String script;
            if (locator.getType() == LocatorType.XPATH) {
                String escaped = locator.getValue().replace("'", "\\'");
                script = "var result = document.evaluate('" + escaped
                        + "', document, null, XPathResult.ORDERED_NODE_SNAPSHOT_TYPE, null);"
                        + "return result.snapshotLength;";
            } else {
                String selector = locator.getType().toSelectorString(locator.getValue());
                script = "return document.querySelectorAll('" + selector.replace("'", "\\'") + "').length;";
            }
            Object result = ((org.openqa.selenium.JavascriptExecutor) rawDriver).executeScript(script);
            return result instanceof Number num ? num.intValue() : 0;
        } catch (RuntimeException exception) {
            return 0;
        }
    }
}
