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
package com.github.grossopa.selenium.recorder.cli;

import com.github.grossopa.selenium.component.mui.MuiVersion;
import com.github.grossopa.selenium.recorder.config.ComponentFramework;
import com.github.grossopa.selenium.recorder.config.RecorderConfig;
import com.github.grossopa.selenium.recorder.monitor.RecorderEventType;
import com.github.grossopa.selenium.recorder.session.RecorderSession;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import org.openqa.selenium.WebDriver;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * The picocli entry point of the recorder CLI. It parses the command line options, launches the browser, starts the
 * {@link RecorderSession} and hands over to the interactive {@link Repl}.
 *
 * @author Jack Yin
 * @since 1.15
 * @see Repl
 * @see BrowserFactory
 */
@Command(name = "hamster-recorder", mixinStandardHelpOptions = true, version = "1.15",
        description = "Records page elements at runtime and generates hamster selenium page objects.")
public class RecorderCommand implements Callable<Integer> {

    private static final Logger LOGGER = Logger.getLogger(RecorderCommand.class.getName());

    @Option(names = "--browser", description = "the browser to launch: chrome, edge or firefox (default: chrome)")
    private String browser = "chrome";

    @Option(names = "--url", description = "the initial url to open")
    private String url;

    @Option(names = "--framework", description = "the component framework: mui or html (default: mui)")
    private String framework = "mui";

    @Option(names = "--mui-version", description = "the Material UI version: v4 or v5 (default: v4)")
    private String muiVersion = "v4";

    @Option(names = { "-a", "--attributes" }, split = ",",
            description = "additional key attributes to scan, e.g. data-testid")
    private List<String> attributes = new ArrayList<>();

    @Option(names = { "-s", "--selector" }, split = ",",
            description = "additional CSS selectors to scan, e.g. table,form,h1")
    private List<String> selectors = new ArrayList<>();

    @Option(names = "--output-dir", description = "the output directory of the generated page objects")
    private String outputDir = "generated-pageobjects";

    @Option(names = "--package", description = "the base package of the generated page objects")
    private String basePackage = RecorderConfig.DEFAULT_BASE_PACKAGE;

    /**
     * The main entry of the recorder CLI.
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.exit(new CommandLine(new RecorderCommand()).execute(args));
    }

    @Override
    public Integer call() {
        RecorderConfig config;
        try {
            config = buildConfig();
        } catch (RuntimeException exception) {
            LOGGER.log(Level.SEVERE, "Invalid options: {0}", exception.getMessage());
            return 2;
        }
        WebDriver driver = BrowserFactory.create(browser);
        try (RecorderSession session = new RecorderSession(driver, config)) {
            session.addEventListener(event -> {
                if (event.getType() == RecorderEventType.PAGE_CHANGED && session.getCurrentPage() != null) {
                    LOGGER.log(Level.INFO, "[recorder] url changed to {0}, current page: {1}",
                            new Object[] { event.getUrl(), session.getCurrentPage().getName() });
                }
            });
            if (url != null && !url.isBlank()) {
                session.getDriver().get(url);
            }
            try (Terminal terminal = TerminalBuilder.builder().system(true).build()) {
                LineReader lineReader = LineReaderBuilder.builder().terminal(terminal).build();
                new Repl(session, lineReader, System.out).run();
            }
        } catch (IOException exception) {
            LOGGER.log(Level.SEVERE, "Failed to run the recorder: {0}", exception.getMessage());
            return 1;
        }
        return 0;
    }

    /**
     * Builds the {@link RecorderConfig} from the parsed command line options.
     *
     * @return the built recorder configuration
     */
    RecorderConfig buildConfig() {
        RecorderConfig.RecorderConfigBuilder builder = RecorderConfig.builder()
                .framework(ComponentFramework.of(framework))
                .muiVersion(MuiVersion.valueOf(muiVersion.toUpperCase(Locale.ROOT)))
                .outputDir(java.nio.file.Path.of(outputDir)).basePackage(basePackage);
        attributes.forEach(builder::keyAttribute);
        selectors.forEach(builder::extraSelector);
        return builder.build();
    }
}
