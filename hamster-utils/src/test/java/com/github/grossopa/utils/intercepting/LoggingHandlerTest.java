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
package com.github.grossopa.utils.intercepting;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests for {@link LoggingHandler}
 *
 * @author Jack Yin
 * @since 1.4
 */
@SuppressWarnings("unchecked")
class LoggingHandlerTest {

    LoggingHandler testSubject;
    long thresholdInMillis = 10L;
    Logger log = mock(Logger.class);
    MethodInfo<String> info = MethodInfo.create("source-object", "someMethodName", "paramsA", "paramsB");

    @BeforeEach
    void setUp() {
        testSubject = new LoggingHandler(thresholdInMillis, log);
    }

    @Test
    void constructor() {
        assertEquals(Logger.getLogger(LoggingHandler.class.getName()), new LoggingHandler(thresholdInMillis).getLog());
    }

    @Test
    void constructorWithLogger() {
        assertEquals(log, new LoggingHandler(thresholdInMillis, log).getLog());
    }

    @Test
    void onBefore() {
        testSubject.onBefore(info);
        verify(log, times(1)).fine((Supplier<String>) argThat(arg -> {
            Supplier<String> supplier = (Supplier<String>) arg;
            assertEquals("someMethodName(paramsA, paramsB)\n      Source: source-object\n", supplier.get());
            return true;
        }));
    }

    @Test
    void onAfter() {
        MethodInfo<String> methodInfo = createMethodInfoWithElapsed(50L);
        testSubject.onAfter(methodInfo, "some-result");
        verify(log, times(1)).info((Supplier<String>) argThat(arg -> {
            Supplier<String> supplier = (Supplier<String>) arg;
            assertEquals(
                    "someMethodName(paramsA, paramsB)      Time spent ms.\n      Source: source-object\n      Result: some-result\n",
                    supplier.get().replaceAll("[0-9]", ""));
            return true;
        }));
    }

    @Test
    void onAfterNullResult() {
        MethodInfo<String> methodInfo = createMethodInfoWithElapsed(50L);
        testSubject.onAfter(methodInfo, null);
        verify(log, times(1)).info((Supplier<String>) argThat(arg -> {
            Supplier<String> supplier = (Supplier<String>) arg;
            assertEquals(
                    "someMethodName(paramsA, paramsB)      Time spent ms.\n      Source: source-object\n      Result: null\n",
                    supplier.get().replaceAll("[0-9]", ""));
            return true;
        }));
    }

    @Test
    void onAfterMapResult() {
        MethodInfo<String> methodInfo = createMethodInfoWithElapsed(50L);
        Map<String, String> result = new LinkedHashMap<>();
        result.put("aaa", "bbb");
        result.put("ccc", "ddd");
        testSubject.onAfter(methodInfo, result);

        verify(log, times(1)).info((Supplier<String>) argThat(arg -> {
            Supplier<String> supplier = (Supplier<String>) arg;
            assertEquals(
                    "someMethodName(paramsA, paramsB)      Time spent ms.\n      Source: source-object\n      Result: count: , {aaa=bbb, ccc=ddd}\n",
                    supplier.get().replaceAll("[0-9]", ""));
            return true;
        }));
    }

    @Test
    void onAfterListResult() {
        MethodInfo<String> methodInfo = createMethodInfoWithElapsed(50L);
        List<String> array = new ArrayList<>();
        array.add("aaa");
        array.add("bbb");
        testSubject.onAfter(methodInfo, array);

        verify(log, times(1)).info((Supplier<String>) argThat(arg -> {
            Supplier<String> supplier = (Supplier<String>) arg;
            assertEquals(
                    "someMethodName(paramsA, paramsB)      Time spent ms.\n      Source: source-object\n      Result: count: , [aaa, bbb]\n",
                    supplier.get().replaceAll("[0-9]", ""));
            return true;
        }));
    }

    @Test
    void onAfterAlreadyEnds() {
        MethodInfo<String> methodInfo = createMethodInfoWithElapsed(50L);
        testSubject.onAfter(methodInfo, "some-result");
        assertTrue(10L <= methodInfo.getTimeElapsedInMillis());
        verify(log, times(1)).info((Supplier<String>) argThat(arg -> {
            Supplier<String> supplier = (Supplier<String>) arg;
            assertEquals(
                    "someMethodName(paramsA, paramsB)      Time spent ms.\n      Source: source-object\n      Result: some-result\n",
                    supplier.get().replaceAll("[0-9]", ""));
            return true;
        }));
    }

    @Test
    void onAfterThresholdNoLog() {
        MethodInfo<String> methodInfo = createMethodInfoWithElapsed(5L);
        testSubject.onAfter(methodInfo, "some-result");
        assertTrue(10L > methodInfo.getTimeElapsedInMillis());
        verify(log, times(0)).info(any(Supplier.class));
    }

    @Test
    void onAfterNullElapsedTime() {
        MethodInfo<Object> nullTimeInfo = MethodInfo.create(new Object(), "test");
        LoggingHandler zeroThresholdHandler = new LoggingHandler(0L, log);
        assertDoesNotThrow(() -> zeroThresholdHandler.onAfter(nullTimeInfo, "result"));
        verify(log, times(1)).info(any(Supplier.class));
    }

    @Test
    void onException() {
        RuntimeException exception = new RuntimeException("Test exception.");
        testSubject.onException(info, exception);
        verify(log, times(1)).log(eq(Level.WARNING), eq(exception), argThat(arg -> {
            assertEquals("someMethodName(paramsA, paramsB)      Time spent ms.\n      Source: source-object\n",
                    arg.get().replaceAll("[0-9]", ""));
            return true;
        }));
    }

    @Test
    void onExceptionAlreadyEnds() {
        RuntimeException exception = new RuntimeException("Test exception.");
        info.executionDone();
        testSubject.onException(info, exception);
        verify(log, times(1)).log(eq(Level.WARNING), eq(exception), argThat(arg -> {
            assertEquals("someMethodName(paramsA, paramsB)      Time spent ms.\n      Source: source-object\n",
                    arg.get().replaceAll("[0-9]", ""));
            return true;
        }));
    }

    @Test
    void onExceptionNullElapsedTime() {
        MethodInfo<Object> nullTimeInfo = MethodInfo.create(new Object(), "test");
        Exception exception = new RuntimeException("test error");
        LoggingHandler zeroThresholdHandler = new LoggingHandler(0L, log);
        assertDoesNotThrow(() -> zeroThresholdHandler.onException(nullTimeInfo, exception));
        verify(log, times(1)).log(eq(Level.WARNING), eq(exception), any(Supplier.class));
    }

    @Test
    void getThresholdInMillis() {
        assertEquals(thresholdInMillis, testSubject.getThresholdInMillis());
    }

    @Test
    void getLog() {
        assertEquals(log, testSubject.getLog());
    }

    @Test
    void implementsInterceptingHandler() {
        assertInstanceOf(InterceptingHandler.class, testSubject);
    }

    /**
     * Creates a MethodInfo with a controlled elapsed time to avoid Thread.sleep in tests.
     *
     * @param elapsedMillis the desired elapsed time in milliseconds
     * @return the created MethodInfo with the specified elapsed time
     */
    private MethodInfo<String> createMethodInfoWithElapsed(long elapsedMillis) {
        long now = System.currentTimeMillis();
        return new MethodInfo<>("source-object", "someMethodName", new Object[]{"paramsA", "paramsB"}, now,
                now + elapsedMillis);
    }
}
