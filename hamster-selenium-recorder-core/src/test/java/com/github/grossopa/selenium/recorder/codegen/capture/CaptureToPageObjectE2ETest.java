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
package com.github.grossopa.selenium.recorder.codegen.capture;

import com.github.grossopa.selenium.recorder.capture.BrowserType;
import com.github.grossopa.selenium.recorder.capture.CaptureConfig;
import com.github.grossopa.selenium.recorder.capture.CaptureSession;
import com.github.grossopa.selenium.recorder.config.ComponentFramework;
import com.github.grossopa.selenium.recorder.config.RecorderConfig;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.api.io.TempDir;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * End-to-end test of the capture driven page object generation: a real headless Chrome records a dialog interaction
 * from a local page, the JSONL log is mapped and the generated page object with its nested state class is written
 * and compiled. It only runs when the environment variable {@code HAMSTER_RECORDER_BROWSER_TESTS} is set to
 * {@code true} because it requires a locally installed Chrome and driver.
 *
 * @author Jack Yin
 * @since 1.19
 */
@EnabledIfEnvironmentVariable(named = "HAMSTER_RECORDER_BROWSER_TESTS", matches = "true")
class CaptureToPageObjectE2ETest {

    private static final String PAGE = """
            <!doctype html>
            <html lang="en">
            <head><meta charset="utf-8"><title>State E2E</title></head>
            <body>
            <button id="open-dialog">Open</button>
            <div id="smoke-dialog" role="dialog" style="display: none" aria-label="Smoke Dialog">
              <input id="dialog-note" name="note" type="text">
              <button id="dialog-ok">OK</button>
            </div>
            <script>
              document.getElementById('open-dialog').addEventListener('click', function () {
                document.getElementById('smoke-dialog').style.display = 'block';
              });
              document.getElementById('dialog-ok').addEventListener('click', function () {
                document.getElementById('smoke-dialog').style.display = 'none';
              });
            </script>
            </body>
            </html>
            """;

    @TempDir
    Path tempDir;

    @Test
    void generatesStatePageObjectFromBrowserCapture() throws Exception {
        HttpServer pageServer = HttpServer.create(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), 0), 0);
        pageServer.createContext("/", exchange -> {
            byte[] body = PAGE.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        pageServer.start();
        try {
            String pageUrl = "http://127.0.0.1:" + pageServer.getAddress().getPort() + "/";
            Path captureLog = tempDir.resolve("capture.jsonl");
            CaptureConfig captureConfig = CaptureConfig.builder().browser(BrowserType.CHROME).headless(true)
                    .startUrl(pageUrl).outputFile(captureLog).build();
            try (CaptureSession session = CaptureSession.start(captureConfig)) {
                WebDriver driver = session.getDriver();
                driver.findElement(By.id("open-dialog")).click();
                Thread.sleep(300);
                driver.findElement(By.id("dialog-note")).sendKeys("dialog note");
                driver.findElement(By.id("dialog-ok")).click();
                Thread.sleep(1200);
            }

            Path outputDir = tempDir.resolve("po");
            List<Path> files = new CaptureLogCodeGenerator().generate(captureLog,
                    RecorderConfig.builder().framework(ComponentFramework.HTML).outputDir(outputDir)
                            .basePackage("com.example.e2e").build());

            assertEquals(1, files.size());
            Path pageObject = files.get(0);
            assertEquals(outputDir.resolve("com/example/e2e/HomePage.java"), pageObject);
            String code = Files.readString(pageObject);
            assertTrue(code.contains("public WebComponent openDialog()"), code);
            assertTrue(code.contains("public SmokeDialog smokeDialog()"), code);
            assertTrue(code.contains("public class SmokeDialog"), code);
            assertTrue(code.contains("return driver.findComponents(By.id(\"smoke-dialog\")).stream()"
                    + ".anyMatch(WebComponent::isDisplayed);"), code);
            assertTrue(code.contains("public WebComponent dialogNote()"), code);
            assertTrue(code.contains("driver.findComponent(By.id(\"dialog-note\"))"), code);
            assertCompiles(pageObject);
        } finally {
            pageServer.stop(0);
        }
    }

    private static void assertCompiles(Path sourceFile) throws IOException {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        assertTrue(compiler != null, "the JDK compiler is required to verify the generated source");
        String classPath = System.getProperty("surefire.test.class.path", System.getProperty("java.class.path"));
        int result = compiler.run(null, null, null, "-classpath", classPath, "-d",
                sourceFile.getParent().toString(), sourceFile.toString());
        assertEquals(0, result, "the generated page object must compile");
    }
}
