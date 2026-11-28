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

import com.github.grossopa.selenium.recorder.config.ComponentFramework;
import com.github.grossopa.selenium.recorder.config.RecorderConfig;
import com.github.grossopa.selenium.recorder.model.PageModel;
import com.github.grossopa.selenium.recorder.page.ContextPathPageStrategy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for {@link CaptureLogCodeGenerator}.
 *
 * @author Jack Yin
 * @since 1.19
 */
class CaptureLogCodeGeneratorTest {

    private static final String LOG = """
            {"type":"session","schemaVersion":1,"browser":"chrome","startUrl":"https://shop.example.com/"}
            {"type":"navigate","timestamp":10000,"url":"https://shop.example.com/","element":null,"seq":1,"frameUrl":"https://shop.example.com/"}
            {"type":"click","timestamp":10001,"url":"https://shop.example.com/","element":{"tag":"input","id":"search-input","name":null,"text":null,"locators":[{"type":"css","value":"#search-input"},{"type":"cssPath","value":"form > input"}]},"seq":2,"frameUrl":"https://shop.example.com/"}
            {"type":"click","timestamp":10002,"url":"https://shop.example.com/search?q=cats","element":{"tag":"h2","name":null,"text":"The first result","locators":[{"type":"css","value":"h2:first-of-type"},{"type":"cssPath","value":"#results > h2"}]},"seq":3,"frameUrl":"https://shop.example.com/search?q=cats"}
            {"type":"navigate","timestamp":10003,"url":"https://shop.example.com/cart","element":null,"seq":4,"frameUrl":"https://shop.example.com/cart"}
            """;

    @TempDir
    Path tempDir;

    private final CaptureLogCodeGenerator testSubject = new CaptureLogCodeGenerator();

    private RecorderConfig config() {
        return RecorderConfig.builder().framework(ComponentFramework.HTML).outputDir(tempDir)
                .basePackage("com.example.pages").build();
    }

    @Test
    void mapsCaptureLogIntoPages() throws Exception {
        List<PageModel> pages = testSubject.map(writeLog(), new ContextPathPageStrategy());

        assertEquals(2, pages.size(), "urls without captured elements must not become pages");
        assertEquals("Home", pages.get(0).getName());
        assertEquals("/", pages.get(0).getPageKey());
        assertEquals("Search", pages.get(1).getName());
        assertEquals("/search", pages.get(1).getPageKey());
    }

    @Test
    void generatesPageObjectsForPagesWithElements() throws Exception {
        List<Path> files = testSubject.generate(writeLog(), config());

        assertEquals(2, files.size(), "one page object per page with captured elements expected");
        Path homePage = tempDir.resolve("com/example/pages/HomePage.java");
        Path searchPage = tempDir.resolve("com/example/pages/SearchPage.java");
        assertEquals(List.of(homePage, searchPage), files);

        String home = Files.readString(homePage);
        assertTrue(home.contains("package com.example.pages;"));
        assertTrue(home.contains("public class HomePage"));
        assertTrue(home.contains("public WebComponent searchInput()"));
        assertTrue(home.contains("driver.findComponent(By.id(\"search-input\"))"));

        String search = Files.readString(searchPage);
        assertTrue(search.contains("public class SearchPage"));
        assertTrue(search.contains("public WebComponent theFirstResult()"));
        assertTrue(search.contains("driver.findComponent(By.cssSelector(\"h2:first-of-type\"))"));
        assertFalse(search.contains("search-input"), "elements must stay on their own page");
    }

    private Path writeLog() throws Exception {
        Path file = tempDir.resolve("capture.jsonl");
        Files.writeString(file, LOG);
        return file;
    }
}
