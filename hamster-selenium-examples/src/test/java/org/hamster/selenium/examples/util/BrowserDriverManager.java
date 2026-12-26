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
package org.hamster.selenium.examples.util;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * Browser Driver Manager Utility
 * 
 * This utility helps to check browser versions and download corresponding WebDriver executables.
 * 
 * @author Jack Yin
 * @since 1.15.0
 */
@SuppressWarnings("all")
public class BrowserDriverManager {
    
    // WebDriver download URLs
    private static final String CHROME_DRIVER_BASE_URL = "https://chromedriver.storage.googleapis.com/";
    private static final String EDGE_DRIVER_BASE_URL = "https://msedgedriver.microsoft.com/";
    
    /**
     * Checks Chrome browser version on the system
     * 
     * @return Chrome version string or null if not found
     */
    public static String getChromeVersion() {
        ChromeVersionDetector detector = new ChromeVersionDetector();
        return detector.getVersion();
    }
    
    /**
     * Checks Edge browser version on the system
     * 
     * @return Edge version string or null if not found
     */
    public static String getEdgeVersion() {
        EdgeVersionDetector detector = new EdgeVersionDetector();
        return detector.getVersion();
    }
    
    /**
     * Downloads ChromeDriver for the specified version
     * 
     * @param version Chrome major version
     * @param destinationPath Path to save the downloaded driver
     * @return true if successful, false otherwise
     */
    public static boolean downloadChromeDriver(String version, String destinationPath) {
        try {
            // Get the latest matching chromedriver version
            String downloadUrl = CHROME_DRIVER_BASE_URL + "LATEST_RELEASE_" + version;
            String latestVersion = readStringFromUrl(downloadUrl);
            
            String os = System.getProperty("os.name").toLowerCase();
            String driverFile;
            if (os.contains("win")) {
                driverFile = "chromedriver_win32.zip";
            } else if (os.contains("mac")) {
                String arch = System.getProperty("os.arch").toLowerCase();
                if (arch.contains("aarch64") || arch.contains("arm")) {
                    driverFile = "chromedriver_mac_arm64.zip"; // M1/M2 Macs
                } else {
                    driverFile = "chromedriver_mac64.zip"; // Intel Macs
                }
            } else {
                driverFile = "chromedriver_linux64.zip";
            }
            
            String fullDownloadUrl = CHROME_DRIVER_BASE_URL + latestVersion + "/" + driverFile;
            return downloadAndExtractFile(fullDownloadUrl, destinationPath, "chromedriver", latestVersion);
        } catch (Exception e) {
            System.err.println("Error downloading ChromeDriver: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Downloads EdgeDriver for the specified version
     * 
     * @param version Edge major version
     * @param destinationPath Path to save the downloaded driver
     * @return true if successful, false otherwise
     */
    public static boolean downloadEdgeDriver(String version, String destinationPath) {
        try {
            String os = System.getProperty("os.name").toLowerCase();
            String driverFile;
            if (os.contains("win")) {
                driverFile = "edgedriver_win64.zip";
            } else if (os.contains("mac")) {
                String arch = System.getProperty("os.arch").toLowerCase();
                if (arch.contains("aarch64") || arch.contains("arm")) {
                    driverFile = "edgedriver_mac64_m1.zip"; // M1/M2 Macs
                } else {
                    driverFile = "edgedriver_mac64.zip"; // Intel Macs
                }
            } else {
                driverFile = "edgedriver_linux64.zip";
            }
            
            String fullDownloadUrl = EDGE_DRIVER_BASE_URL + version + "/" + driverFile;
            return downloadAndExtractFile(fullDownloadUrl, destinationPath, "msedgedriver", version);
        } catch (Exception e) {
            System.err.println("Error downloading EdgeDriver: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Helper method to read string content from URL
     * 
     * @param urlString URL to read from
     * @return Content as string
     * @throws IOException if an I/O error occurs
     */
    private static String readStringFromUrl(String urlString) throws IOException {
        try (InputStream is = new URL(urlString).openStream()) {
            return IOUtils.toString(is, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
    
    /**
     * Helper method to download and extract file from URL
     * 
     * @param urlString URL to download from
     * @param destinationPath Path to save the file
     * @param executableName Name of the executable file
     * @param version Version of the driver
     * @return true if successful, false otherwise
     * @throws IOException if an I/O error occurs
     */
    private static boolean downloadAndExtractFile(String urlString, String destinationPath, String executableName, String version) throws IOException {
        URL url = new URL(urlString);
        String os = System.getProperty("os.name").toLowerCase();
        String finalExecutableName = executableName;
        
        // Add extension for Windows
        if (os.contains("win")) {
            finalExecutableName += ".exe";
        }
        
        // Add version number to the executable name
        String versionedExecutableName = finalExecutableName;
        if (StringUtils.isNotEmpty(version)) {
            int dotIndex = version.indexOf('.');
            String majorVersion = (dotIndex != -1) ? version.substring(0, dotIndex) : version;
            versionedExecutableName = finalExecutableName + "_" + majorVersion;
        }
        
        Path zipPath = Paths.get(destinationPath, executableName + ".zip");
        Path executablePath = Paths.get(destinationPath, versionedExecutableName);
        
        // Check if the executable already exists
        if (Files.exists(executablePath)) {
            System.out.println("Driver file already exists: " + executablePath.toString());
            System.out.println("Skipping download...");
            return true;
        }
        
        // Download the zip file
        try (InputStream in = url.openStream()) {
            Files.copy(in, zipPath, StandardCopyOption.REPLACE_EXISTING);
        }
        
        // Extract the executable
        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipPath.toFile()))) {
            ZipEntry zipEntry;
            while ((zipEntry = zis.getNextEntry()) != null) {
                // Look for the executable file (not directory)
                if (!zipEntry.isDirectory() && (zipEntry.getName().equals(executableName) || 
                      zipEntry.getName().equals(executableName + ".exe") ||
                      zipEntry.getName().endsWith("/" + executableName) ||
                      zipEntry.getName().endsWith("\\" + executableName) ||
                      zipEntry.getName().endsWith("/" + executableName + ".exe") ||
                      zipEntry.getName().endsWith("\\" + executableName + ".exe"))) {
                    
                    // Extract the file
                    Files.copy(zis, executablePath, StandardCopyOption.REPLACE_EXISTING);
                    break;
                }
            }
        }
        
        // Make the file executable (non-Windows)
        if (!os.contains("win")) {
            executablePath.toFile().setExecutable(true, false);
        } else {
            // For Windows, ensure the file has execute permissions
            executablePath.toFile().setExecutable(true, false);
        }
        
        // Clean up the zip file
        Files.deleteIfExists(zipPath);
        
        System.out.println("Downloaded and extracted driver to: " + executablePath.toString());
        return true;
    }
    
    /**
     * Main method for testing the BrowserDriverManager
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Checking browser versions...");
        
        String chromeVersion = getChromeVersion();
        if (chromeVersion != null) {
            System.out.println("Chrome version: " + chromeVersion);
        } else {
            System.out.println("Chrome not found or error occurred");
        }
        
        String edgeVersion = getEdgeVersion();
        if (edgeVersion != null) {
            System.out.println("Edge version: " + edgeVersion);
        } else {
            System.out.println("Edge not found or error occurred");
        }
        
        // Example usage:
        // downloadChromeDriver(chromeVersion, "/path/to/save/driver");
        downloadEdgeDriver(edgeVersion, "/Users/jack/software/webdrivers/");
    }
}
