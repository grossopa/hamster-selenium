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
package com.github.grossopa.selenium.recorder.codegen;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests for {@link PageObjectNaming}
 *
 * @author Jack Yin
 * @since 1.15
 */
class PageObjectNamingTest {

    @Test
    void constructor() throws Exception {
        Constructor<PageObjectNaming> constructor = PageObjectNaming.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        assertThrows(java.lang.reflect.InvocationTargetException.class, constructor::newInstance);
    }

    @Test
    void testToClassName() {
        assertEquals("UserLoginPage", PageObjectNaming.toClassName("user login"));
        assertEquals("UserLoginPage", PageObjectNaming.toClassName("User Login"));
        assertEquals("LoginPage", PageObjectNaming.toClassName("Login"));
        assertEquals("UserLoginPage", PageObjectNaming.toClassName("UserLoginPage"));
        assertEquals("HomePage", PageObjectNaming.toClassName("Home Page"));
        assertEquals("Page", PageObjectNaming.toClassName(""));
        assertEquals("Page", PageObjectNaming.toClassName("///"));
    }

    @Test
    void testToClassNameStartsWithDigit() {
        assertEquals("Page9abcPage", PageObjectNaming.toClassName("9abc"));
    }

    @Test
    void testToMethodName() {
        assertEquals("submitButton", PageObjectNaming.toMethodName("Submit Button"));
        assertEquals("login", PageObjectNaming.toMethodName("Login"));
        assertEquals("username", PageObjectNaming.toMethodName("username"));
    }

    @Test
    void testToStateClassName() {
        assertEquals("SmokeDialog", PageObjectNaming.toStateClassName("smokeDialog"));
        assertEquals("SmokeDialog", PageObjectNaming.toStateClassName("smoke-dialog"));
        assertEquals("Dialog", PageObjectNaming.toStateClassName("dialog"));
    }
}
