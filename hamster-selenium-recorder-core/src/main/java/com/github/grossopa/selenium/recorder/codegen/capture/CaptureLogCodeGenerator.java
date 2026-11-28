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

import com.github.grossopa.selenium.recorder.codegen.HamsterPageObjectGenerator;
import com.github.grossopa.selenium.recorder.codegen.PageObjectGenerator;
import com.github.grossopa.selenium.recorder.config.RecorderConfig;
import com.github.grossopa.selenium.recorder.model.PageModel;
import com.github.grossopa.selenium.recorder.page.PageIdentificationStrategy;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static java.util.Objects.requireNonNull;

/**
 * Generates Hamster style page object source code from a capture log written by the
 * {@code hamster-selenium-recorder-capture} module. The capture events are mapped into the existing page models and
 * rendered with the configured {@link PageObjectGenerator}.
 *
 * <p>Example usage:
 * <pre>{@code
 * CaptureLogCodeGenerator generator = new CaptureLogCodeGenerator();
 * List<Path> files = generator.generate(
 *         Path.of("target/recording.jsonl"),
 *         RecorderConfig.builder().outputDir(Path.of("generated-pageobjects")).build());
 * }</pre>
 *
 * @author Jack Yin
 * @since 1.19
 * @see CaptureLogPageMapper
 * @see HamsterPageObjectGenerator
 */
public class CaptureLogCodeGenerator {

    private final PageObjectGenerator generator;
    private final CaptureLogPageMapper mapper = new CaptureLogPageMapper();

    /**
     * Constructs an instance with the default {@link HamsterPageObjectGenerator}.
     */
    public CaptureLogCodeGenerator() {
        this(new HamsterPageObjectGenerator());
    }

    /**
     * Constructs an instance with the given page object generator.
     *
     * @param generator the generator rendering the page object source code, must not be null
     */
    public CaptureLogCodeGenerator(PageObjectGenerator generator) {
        this.generator = requireNonNull(generator);
    }

    /**
     * Reads the capture log and maps it into page models without generating source code.
     *
     * @param captureLogFile the JSONL capture log file
     * @param strategy the strategy resolving which page a captured url belongs to
     * @return the collected page models
     * @throws IOException when the capture log cannot be read
     */
    public List<PageModel> map(Path captureLogFile, PageIdentificationStrategy strategy) throws IOException {
        return mapper.map(CaptureLogReader.read(captureLogFile), strategy);
    }

    /**
     * Reads the capture log, maps it into page models and writes the generated page object source code into the
     * configured output directory.
     *
     * @param captureLogFile the JSONL capture log file
     * @param config the recorder configuration providing the page strategy, framework and output settings
     * @return the paths of the written source files
     * @throws IOException when the capture log cannot be read
     */
    public List<Path> generate(Path captureLogFile, RecorderConfig config) throws IOException {
        requireNonNull(config, "config is required");
        return generator.generate(map(captureLogFile, config.getPageStrategy()), config);
    }
}
