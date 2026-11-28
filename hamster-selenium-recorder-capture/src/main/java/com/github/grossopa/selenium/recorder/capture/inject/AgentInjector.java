/*
 * Copyright © 2021 the original author or authors.
 *
 * Licensed under the The MIT License (MIT) (the "License");
 *  You may obtain a copy of the License at
 *
 *         https://mit-license.org/
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software
 * and associated documentation files (the "Software"), to deal in the Software without
 * restriction, including without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the
 * Software is furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or
 * substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING
 * BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
 * FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package com.github.grossopa.selenium.recorder.capture.inject;

import com.google.gson.Gson;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chromium.HasCdp;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * Loads and installs the page-level capture agent. The agent script is registered through
 * {@code Page.addScriptToEvaluateOnNewDocument} so that it runs in an isolated world before any
 * page script of every new document.
 *
 * @author Jack Yin
 * @since 1.19
 */
public final class AgentInjector {

    private static final String SCRIPT_RESOURCE = "/com/github/grossopa/selenium/recorder/capture/agent.js";
    private static final String CONFIG_PLACEHOLDER = "__HAMSTER_RECORDER_CONFIG__";
    private static final String WORLD_NAME = "hamster-recorder";
    private static final String ADD_SCRIPT_COMMAND = "Page.addScriptToEvaluateOnNewDocument";
    private static final String BYPASS_CSP_COMMAND = "Page.setBypassCSP";

    private AgentInjector() {
    }

    /**
     * Loads the agent script resource and fills in the collector endpoint and the shared token.
     *
     * @param endpoint the collector endpoint URL
     * @param token    the shared token
     * @return the executable agent script
     * @throws IOException when the packaged agent resource is missing or unreadable
     */
    public static String loadScript(String endpoint, String token) throws IOException {
        try (InputStream input = AgentInjector.class.getResourceAsStream(SCRIPT_RESOURCE)) {
            if (input == null) {
                throw new IOException("Missing agent script resource " + SCRIPT_RESOURCE);
            }
            String template = new String(input.readAllBytes(), StandardCharsets.UTF_8);
            Map<String, String> config = new HashMap<>();
            config.put("endpoint", endpoint);
            config.put("token", token);
            return template.replace(CONFIG_PLACEHOLDER, new Gson().toJson(config));
        }
    }

    /**
     * Disables the page Content Security Policy inside the controlled browser so the agent can
     * always reach the loopback collector, even on sites whose {@code connect-src} directive would
     * block requests to {@code 127.0.0.1}.
     *
     * @param driver the browser driver, must support the Chrome DevTools Protocol
     * @throws IllegalArgumentException when the driver is not Chromium-based
     */
    public static void bypassContentSecurityPolicy(WebDriver driver) {
        requireCdp(driver).executeCdpCommand(BYPASS_CSP_COMMAND, Map.of("enabled", true));
    }

    /**
     * Installs the agent script for every new document of the given driver.
     *
     * @param driver the browser driver, must support the Chrome DevTools Protocol
     * @param source the agent script
     * @throws IllegalArgumentException when the driver is not Chromium-based
     */
    public static void inject(WebDriver driver, String source) {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("source", source);
        parameters.put("worldName", WORLD_NAME);
        parameters.put("runImmediately", true);
        requireCdp(driver).executeCdpCommand(ADD_SCRIPT_COMMAND, parameters);
    }

    private static HasCdp requireCdp(WebDriver driver) {
        if (!(driver instanceof HasCdp hasCdp)) {
            throw new IllegalArgumentException(
                    "The capture agent requires a Chromium-based browser (Chrome or Edge)");
        }
        return hasCdp;
    }
}
