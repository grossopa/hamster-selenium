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
package com.github.grossopa.selenium.recorder.observer.ui;

import com.github.grossopa.selenium.recorder.observer.hub.ObserverHub;
import com.github.grossopa.selenium.recorder.observer.protocol.InventoryPlan;
import com.github.grossopa.selenium.recorder.observer.protocol.ObserverProtocol;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.awt.Component;
import java.awt.Container;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.image.BufferedImage;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BooleanSupplier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Verifies the Swing viewer wiring for the manual observer mode: the buttons must queue
 * {@code PAUSE}, {@code CAPTURE}, {@code INVENTORY} and {@code RESUME} commands in order, and
 * manual capture must only be offered while the recorder is paused.
 *
 * <p>The test opens a real window and therefore only runs when
 * {@code HAMSTER_RECORDER_UI_TESTS} is set to {@code true} and a display is available. It writes
 * a rendered frame image to the module {@code target} directory for visual inspection.
 *
 * @author Jack Yin
 * @since 1.19
 */
@EnabledIfEnvironmentVariable(named = "HAMSTER_RECORDER_UI_TESTS", matches = "true")
class ObserverFrameTest {

    private static final String TOKEN = "ui-test-token";
    private static final String SESSION_ID = "ui-session";

    private final HttpClient client = HttpClient.newHttpClient();
    private ObserverHub hub;

    @AfterEach
    void tearDown() {
        if (hub != null) {
            hub.close();
        }
    }

    @Test
    void manualModeButtonsQueuePauseCaptureInventoryAndResume() throws Exception {
        Assumptions.assumeFalse(GraphicsEnvironment.isHeadless(), "the viewer needs a display");
        hub = ObserverHub.start(0, TOKEN);
        registerSession();
        post(ObserverProtocol.EVENTS_PATH, """
                {"sessionId":"ui-session","events":[
                  {"type":"navigate","url":"https://example.com/login","value":"https://example.com/login",
                   "title":"Example login","frameUrl":"https://example.com/login"}
                ]}
                """);

        AtomicReference<InventoryPlan> confirmedPlan = new AtomicReference<>();
        AtomicInteger confirmationCount = new AtomicInteger();
        AtomicBoolean allowPlan = new AtomicBoolean(true);
        AtomicReference<ObserverFrame> frameRef = new AtomicReference<>();
        SwingUtilities.invokeAndWait(() -> {
            ObserverFrame frame = new ObserverFrame(hub, plan -> {
                confirmedPlan.set(plan);
                confirmationCount.incrementAndGet();
                return allowPlan.get();
            });
            frame.setVisible(true);
            frameRef.set(frame);
        });
        ObserverFrame frame = frameRef.get();
        try {
            assertTrue(checkBox(frame, "confirmInventoryToggle").isSelected(),
                    "per-capture confirmation must default to enabled");
            awaitSwing(() -> button(frame, "Pause auto").isEnabled());
            assertFalse(button(frame, "Capture now").isEnabled(), "manual capture needs a paused recorder");
            assertFalse(button(frame, "Capture inventory").isEnabled(),
                    "page inventory needs a paused recorder");

            click(frame, "Pause auto");
            assertEquals("PAUSE", nextCommandType());
            awaitSwing(() -> button(frame, "Capture now").isEnabled());
            assertTrue(button(frame, "Capture inventory").isEnabled(),
                    "page inventory must be offered while paused");
            assertFalse(button(frame, "Pause auto").isEnabled(), "pause is not repeatable while paused");
            assertTrue(button(frame, "Resume").isEnabled(), "resume must be offered while paused");

            Path image = render(frame, Path.of("target", "observer-frame-paused.png"));
            assertTrue(Files.size(image) > 10_000L, "rendered frame expected at " + image);

            click(frame, "Capture now");
            assertEquals("CAPTURE", nextCommandType());

            click(frame, "Capture inventory");
            JsonObject pageInventory = nextCommand();
            assertEquals("INVENTORY", pageInventory.get("type").getAsString());
            assertFalse(pageInventory.has("scope"), "whole-page plans must not carry a scope");
            assertTrue(confirmedPlan.get().isWholePage(), "the whole-page plan must be confirmed");

            setInventoryScope(frame, "CSS selector", "#checkout-region");
            click(frame, "Capture inventory");
            JsonObject scopedInventory = nextCommand();
            assertEquals("INVENTORY", scopedInventory.get("type").getAsString());
            assertEquals("css", scopedInventory.getAsJsonObject("scope").get("type").getAsString());
            assertEquals("#checkout-region",
                    scopedInventory.getAsJsonObject("scope").get("value").getAsString());
            assertFalse(confirmedPlan.get().isWholePage(), "the scoped plan must be confirmed");

            allowPlan.set(false);
            click(frame, "Capture inventory");
            assertNull(pollCommand(300), "a rejected plan must not queue an inventory command");

            int confirmations = confirmationCount.get();
            SwingUtilities.invokeAndWait(() -> checkBox(frame, "confirmInventoryToggle").setSelected(false));
            click(frame, "Capture inventory");
            JsonObject unattendedInventory = nextCommand();
            assertEquals("INVENTORY", unattendedInventory.get("type").getAsString());
            assertEquals("#checkout-region",
                    unattendedInventory.getAsJsonObject("scope").get("value").getAsString());
            assertEquals(confirmations, confirmationCount.get(),
                    "with the toggle off the confirmation callback must be skipped");

            click(frame, "Resume");
            assertEquals("RESUME", nextCommandType());
            awaitSwing(() -> button(frame, "Pause auto").isEnabled());
        } finally {
            SwingUtilities.invokeAndWait(frame::dispose);
        }
    }

    private void registerSession() throws Exception {
        post(ObserverProtocol.REGISTER_PATH, """
                {"sessionId":"ui-session","name":"UI login","browser":"chrome",
                 "startUrl":"https://example.com/login","outputFile":"target/ui-login.jsonl",
                 "paused":false}
                """);
    }

    private void post(String path, String json) throws Exception {
        HttpRequest request = HttpRequest.newBuilder(URI.create(hub.getEndpoint() + path))
                .header(ObserverProtocol.TOKEN_HEADER, TOKEN)
                .header("Content-Type", "application/json; charset=utf-8")
                .POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        assertEquals(204, response.statusCode(), "unexpected response: " + response.body());
    }

    private JsonObject nextCommand() throws Exception {
        JsonObject command = pollCommand(2000);
        assertTrue(command != null, "command expected");
        return command;
    }

    private JsonObject pollCommand(int waitMillis) throws Exception {
        String url = hub.getEndpoint() + ObserverProtocol.COMMANDS_PATH
                + "?sessionId=" + URLEncoder.encode(SESSION_ID, StandardCharsets.UTF_8)
                + "&waitMillis=" + waitMillis;
        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                .header(ObserverProtocol.TOKEN_HEADER, TOKEN)
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        assertEquals(200, response.statusCode());
        JsonObject body = JsonParser.parseString(response.body()).getAsJsonObject();
        return body.getAsJsonArray("commands").isEmpty()
                ? null : body.getAsJsonArray("commands").get(0).getAsJsonObject();
    }

    private String nextCommandType() throws Exception {
        return nextCommand().get("type").getAsString();
    }

    private static void click(ObserverFrame frame, String text) throws Exception {
        SwingUtilities.invokeAndWait(() -> button(frame, text).doClick());
        Thread.sleep(100);
    }

    private static void setInventoryScope(ObserverFrame frame, String type, String value) throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            JComboBox<?> scopeType = (JComboBox<?>) component(frame, "inventoryScopeType");
            for (int index = 0; index < scopeType.getItemCount(); index++) {
                if (type.equals(String.valueOf(scopeType.getItemAt(index)))) {
                    scopeType.setSelectedIndex(index);
                    break;
                }
            }
            ((JTextField) component(frame, "inventoryScopeValue")).setText(value);
        });
    }

    private static Component component(Container root, String name) {
        for (Component child : root.getComponents()) {
            if (name.equals(child.getName())) {
                return child;
            }
            if (child instanceof Container container) {
                Component nested = component(container, name);
                if (nested != null) {
                    return nested;
                }
            }
        }
        return null;
    }

    private static JCheckBox checkBox(Container root, String name) {
        Component found = component(root, name);
        if (!(found instanceof JCheckBox checkBox)) {
            throw new AssertionError("check box not found: " + name);
        }
        return checkBox;
    }

    private static JButton button(Container root, String text) {
        JButton found = findButton(root, text);
        if (found == null) {
            throw new AssertionError("button not found: " + text);
        }
        return found;
    }

    private static JButton findButton(Container root, String text) {
        for (Component component : root.getComponents()) {
            if (component instanceof JButton button && text.equals(button.getText())) {
                return button;
            }
            if (component instanceof Container container) {
                JButton nested = findButton(container, text);
                if (nested != null) {
                    return nested;
                }
            }
        }
        return null;
    }

    private static void awaitSwing(BooleanSupplier condition) throws Exception {
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(5);
        while (System.nanoTime() < deadline) {
            AtomicBoolean met = new AtomicBoolean();
            SwingUtilities.invokeAndWait(() -> met.set(condition.getAsBoolean()));
            if (met.get()) {
                return;
            }
            Thread.sleep(50);
        }
        throw new AssertionError("UI condition not met within 5 seconds");
    }

    private static Path render(ObserverFrame frame, Path output) throws Exception {
        Files.createDirectories(output.toAbsolutePath().getParent());
        AtomicReference<BufferedImage> imageRef = new AtomicReference<>();
        SwingUtilities.invokeAndWait(() -> {
            BufferedImage image = new BufferedImage(frame.getWidth(), frame.getHeight(),
                    BufferedImage.TYPE_INT_ARGB);
            Graphics2D graphics = image.createGraphics();
            try {
                frame.paintAll(graphics);
            } finally {
                graphics.dispose();
            }
            imageRef.set(image);
        });
        BufferedImage image = imageRef.get();
        ImageIO.write(image, "png", output.toFile());
        return output;
    }
}
