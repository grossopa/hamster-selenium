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

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chromium.HasCdp;

import java.io.IOException;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.withSettings;

/**
 * Tests {@link AgentInjector}.
 *
 * @author Jack Yin
 * @since 1.19
 */
class AgentInjectorTest {

    @Test
    void loadsScriptWithConfiguration() throws IOException {
        String script = AgentInjector.loadScript("http://127.0.0.1:1234/events", "token-1");

        assertFalse(script.contains("__HAMSTER_RECORDER_CONFIG__"));
        assertTrue(script.contains("\"endpoint\":\"http://127.0.0.1:1234/events\""));
        assertTrue(script.contains("\"token\":\"token-1\""));
        assertTrue(script.contains("hamsterRecorderAgent"));
    }

    @Test
    void rejectsNonChromiumDriver() {
        WebDriver driver = mock(WebDriver.class);
        assertThrows(IllegalArgumentException.class, () -> AgentInjector.inject(driver, "source"));
    }

    @Test
    @SuppressWarnings("unchecked")
    void bypassesContentSecurityPolicyThroughCdp() {
        WebDriver driver = mock(WebDriver.class, withSettings().extraInterfaces(HasCdp.class));
        when(((HasCdp) driver).executeCdpCommand(anyString(), anyMap())).thenReturn(Map.of());

        AgentInjector.bypassContentSecurityPolicy(driver);

        ArgumentCaptor<Map<String, Object>> captor = ArgumentCaptor.forClass(Map.class);
        verify((HasCdp) driver).executeCdpCommand(eq("Page.setBypassCSP"), captor.capture());
        assertEquals(true, captor.getValue().get("enabled"));
    }

    @Test
    @SuppressWarnings("unchecked")
    void installsScriptThroughCdp() {
        WebDriver driver = mock(WebDriver.class, withSettings().extraInterfaces(HasCdp.class));
        when(((HasCdp) driver).executeCdpCommand(anyString(), anyMap())).thenReturn(Map.of());

        AgentInjector.inject(driver, "the-source");

        ArgumentCaptor<Map<String, Object>> captor = ArgumentCaptor.forClass(Map.class);
        verify((HasCdp) driver).executeCdpCommand(eq("Page.addScriptToEvaluateOnNewDocument"),
                captor.capture());
        assertEquals("the-source", captor.getValue().get("source"));
        assertEquals("hamster-recorder", captor.getValue().get("worldName"));
        assertEquals(true, captor.getValue().get("runImmediately"));
    }
}