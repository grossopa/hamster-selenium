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

package com.github.grossopa.selenium.examples;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/**
 * Stops a running Edge Driver Service by killing the process that occupies the configured port.
 *
 * <p>This utility is designed to be run independently from {@link StartDriverServiceEdge}.
 * It detects the operating system and uses the appropriate system command to find and
 * terminate the driver process:</p>
 * <ul>
 *   <li>macOS / Linux: {@code lsof -ti TCP:PORT -sTCP:LISTEN} + {@code kill}</li>
 *   <li>Windows: {@code netstat -ano} + {@code taskkill /F /PID}</li>
 * </ul>
 *
 * @author Jack Yin
 * @since 1.0
 * @see StartDriverServiceEdge
 */
public class StopDriverServiceEdge {

    /**
     * Default port number for the Edge Driver Service. Must match the port used by
     * {@link StartDriverServiceEdge#PORT}.
     */
    public static final int DEFAULT_PORT = 38383;

    /**
     * Stops the driver service running on the specified port.
     *
     * @param port the port number to check and kill
     * @return {@code true} if a process was found and terminated, {@code false} if no
     *         process was running on the given port
     * @throws IOException          if the system command execution fails
     * @throws InterruptedException if the thread is interrupted while waiting for the process
     */
    public static boolean stopDriver(int port) throws IOException, InterruptedException {
        String osName = System.getProperty("os.name", "").toLowerCase(Locale.ENGLISH);
        boolean isWindows = osName.contains("win");

        if (isWindows) {
            return stopDriverWindows(port);
        } else {
            return stopDriverUnix(port);
        }
    }

    /**
     * Stops the driver service on the default port {@value DEFAULT_PORT}.
     *
     * @return {@code true} if a process was terminated
     * @throws IOException          if the system command execution fails
     * @throws InterruptedException if the thread is interrupted
     */
    public static boolean stopDriver() throws IOException, InterruptedException {
        return stopDriver(DEFAULT_PORT);
    }

    // =====================================================================
    // Unix (macOS / Linux) implementation
    // =====================================================================

    private static boolean stopDriverUnix(int port) throws IOException, InterruptedException {
        // Find PID(s) LISTENING on the port, client connections (e.g. leftover sockets of the
        // calling JVM) must be excluded, otherwise the calling process may kill itself
        ProcessBuilder pb = new ProcessBuilder("lsof", "-ti", "TCP:" + port, "-sTCP:LISTEN");
        pb.redirectErrorStream(true);
        Process process = pb.start();

        String pids;
        List<String> lines = IOUtils.readLines(process.getInputStream(), java.nio.charset.StandardCharsets.UTF_8);
        pids = String.join("\n", lines).trim();
        process.waitFor();

        if (pids.isEmpty()) {
            System.out.println("[INFO] No driver process found on port " + port);
            return false;
        }

        // Kill each PID
        for (String pidStr : pids.split("\\n")) {
            String pid = pidStr.trim();
            if (StringUtils.isNotBlank(pid)) {
                System.out.println("[INFO] Killing process " + pid + " on port " + port);
                new ProcessBuilder("kill", pid).start().waitFor();
            }
        }

        System.out.println("[INFO] EdgeDriver service stopped");
        return true;
    }

    // =====================================================================
    // Windows implementation
    // =====================================================================

    private static boolean stopDriverWindows(int port) throws IOException, InterruptedException {
        // Find PID using netstat
        ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "netstat -ano | findstr :" + port);
        pb.redirectErrorStream(true);
        Process process = pb.start();

        String pid = null;
        List<String> lines = IOUtils.readLines(process.getInputStream(), java.nio.charset.StandardCharsets.UTF_8);
        for (String line : lines) {
            // Format: TCP  0.0.0.0:38383  0.0.0.0:0  LISTENING  12345
            String[] parts = line.trim().split("\\s+");
            if (parts.length >= 5 && line.contains("LISTENING")) {
                pid = parts[parts.length - 1];
                break;
            }
        }
        process.waitFor();

        if (StringUtils.isBlank(pid)) {
            System.out.println("[INFO] No driver process found on port " + port);
            return false;
        }

        // Kill the PID
        System.out.println("[INFO] Killing process " + pid + " on port " + port);
        new ProcessBuilder("taskkill", "/F", "/PID", pid).start().waitFor();
        System.out.println("[INFO] EdgeDriver service stopped");
        return true;
    }

    // =====================================================================
    // Main entry point
    // =====================================================================

    /**
     * Main entry point. Stops the Edge Driver Service running on the default port
     * ({@value DEFAULT_PORT}), or on a custom port specified as the first argument.
     *
     * @param args optional: first argument is the port number (e.g. {@code "38383"})
     * @throws IOException          if the system command execution fails
     * @throws InterruptedException if the thread is interrupted
     */
    @SuppressWarnings("all")
    public static void main(String[] args) throws IOException, InterruptedException {
        int port = DEFAULT_PORT;
        if (args.length > 0) {
            try {
                port = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("[WARN] Invalid port number: " + args[0] + ", using default " + DEFAULT_PORT);
            }
        }

        boolean stopped = stopDriver(port);
        if (!stopped) {
            System.out.println("[INFO] No running driver service to stop.");
        }
    }
}
