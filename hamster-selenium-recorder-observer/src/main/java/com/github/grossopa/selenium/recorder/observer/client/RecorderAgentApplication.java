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
package com.github.grossopa.selenium.recorder.observer.client;

import com.github.grossopa.selenium.recorder.capture.BrowserType;
import com.github.grossopa.selenium.recorder.capture.CaptureConfig;
import com.github.grossopa.selenium.recorder.capture.CaptureSession;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.ParameterException;
import picocli.CommandLine.Spec;
import picocli.CommandLine.Model.CommandSpec;

import java.nio.file.Path;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.Callable;

import static org.apache.commons.lang3.StringUtils.defaultIfBlank;
import static org.apache.commons.lang3.StringUtils.isBlank;
import static org.apache.commons.lang3.StringUtils.substring;
import static org.apache.commons.lang3.StringUtils.upperCase;

/**
 * Starts one capture session and connects it to an observer hub. Multiple instances of this
 * command can run as independent recorder processes against the same observer; each one has a
 * unique session identifier and its own local JSONL log.
 *
 * <p>Example:
 * <pre>{@code
 * hamster-recorder-agent --observer http://127.0.0.1:8765 --token 0123abcd \
 *     --name "login flow" --url https://example.com/login --output recording-login.jsonl
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.19
 */
@Command(name = "hamster-recorder-agent", mixinStandardHelpOptions = true,
        description = "Captures browser interactions and streams them to a hamster recorder observer.")
public final class RecorderAgentApplication implements Callable<Integer> {

    @Spec
    private CommandSpec spec;

    @Option(names = "--observer", defaultValue = "http://127.0.0.1:8765",
            description = "Observer hub URL (default: ${DEFAULT-VALUE}).")
    private String observerUrl;

    @Option(names = "--token", required = true, description = "Shared observer token.")
    private String token;

    @Option(names = "--name", defaultValue = "recorder",
            description = "Display name of this recorder (default: ${DEFAULT-VALUE}).")
    private String name;

    @Option(names = "--browser", defaultValue = "chrome",
            description = "Browser to launch: chrome or edge (default: ${DEFAULT-VALUE}).")
    private String browser;

    @Option(names = "--headless", description = "Run the browser in headless mode.")
    private boolean headless;

    @Option(names = "--url", description = "URL to open after the capture agent is injected.")
    private String startUrl;

    @Option(names = "--output", description = "Local JSONL output file.")
    private Path output;

    @Option(names = "--session-id", description = "Explicit session identifier (default: random).")
    private String sessionId;

    /**
     * Runs the recorder agent until the observer requests a stop or the JVM shuts down.
     *
     * @return the process exit code
     * @throws Exception when the capture session cannot be started
     */
    @Override
    public Integer call() throws Exception {
        BrowserType browserType = parseBrowser();
        String id = isBlank(sessionId) ? UUID.randomUUID().toString() : sessionId;
        Path outputFile = output == null
                ? Path.of("recording-" + substring(id, 0, 8) + ".jsonl") : output;
        String displayName = defaultIfBlank(name, "recorder-" + substring(id, 0, 8));
        ObserverClient client = new ObserverClient(observerUrl, token);
        CaptureConfig config = CaptureConfig.builder()
                .browser(browserType)
                .headless(headless)
                .startUrl(startUrl)
                .outputFile(outputFile)
                .build();

        System.out.println("[agent] session  : " + id);
        System.out.println("[agent] observer : " + observerUrl);
        System.out.println("[agent] log file : " + outputFile.toAbsolutePath());
        try (CaptureSession capture = CaptureSession.start(config)) {
            RecorderAgent agent = new RecorderAgent(capture, client, id, displayName,
                    browserType.name().toLowerCase(Locale.ROOT), startUrl,
                    outputFile.toAbsolutePath().toString());
            Thread shutdownHook = new Thread(() -> {
                agent.stop();
                detachQuietly(client, id);
                capture.close();
            }, "hamster-recorder-shutdown");
            Runtime.getRuntime().addShutdownHook(shutdownHook);
            try {
                agent.start();
                agent.await();
            } finally {
                removeShutdownHookQuietly(shutdownHook);
            }
            detachQuietly(client, id);
        }
        System.out.println("[agent] stopped");
        return 0;
    }

    /**
     * The process entry point.
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.exit(new CommandLine(new RecorderAgentApplication()).execute(args));
    }

    private BrowserType parseBrowser() {
        try {
            return BrowserType.valueOf(upperCase(browser.strip(), Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new ParameterException(spec.commandLine(), "Unsupported browser: " + browser);
        }
    }

    private static void detachQuietly(ObserverClient client, String sessionId) {
        try {
            client.detach(sessionId);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception ignored) {
            // the observer may already be gone
        }
    }

    private static void removeShutdownHookQuietly(Thread hook) {
        try {
            Runtime.getRuntime().removeShutdownHook(hook);
        } catch (IllegalStateException ignored) {
            // the JVM is already shutting down and the hook is running
        }
    }
}
