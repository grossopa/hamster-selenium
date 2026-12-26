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
package com.github.grossopa.selenium.recorder.mcp;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.apache.commons.lang3.StringUtils;

/**
 * Prompt templates exposed through the MCP {@code prompts/list} and {@code prompts/get} methods. The capture
 * workflow prompt guides an AI host through planning, confirming, capturing and generating page objects.
 *
 * @author Jack Yin
 * @since 1.19
 */
final class McpPrompts {

    static final String CAPTURE_WORKFLOW = "capture_page_object_workflow";
    private static final String CAPTURE_WORKFLOW_DESCRIPTION =
            "Capture a page inventory (whole page or one element subtree) after user confirmation and generate Java "
                    + "page objects.";

    private static final String PROMPTS_JSON = """
            [
              {
                "name": "capture_page_object_workflow",
                "description": "Capture a page inventory (whole page or one element subtree) after user confirmation and generate Java page objects.",
                "arguments": [
                  {"name": "startUrl", "description": "http(s) page URL to capture", "required": true},
                  {"name": "framework", "description": "Target framework: HTML, MUI, MAT or MAT_NON_MDC (default HTML)", "required": false},
                  {"name": "muiVersion", "description": "MUI version V4 or V5 when framework=MUI (default V4)", "required": false},
                  {"name": "scope", "description": "Optional preferred element locator as JSON, e.g. {\\"type\\":\\"css\\",\\"value\\":\\"#checkout\\"}; omit to let the AI decide", "required": false}
                ]
              }
            ]
            """;

    private static final JsonArray PROMPTS = JsonParser.parseString(PROMPTS_JSON).getAsJsonArray();

    private static final String WORKFLOW_TEMPLATE = """
            你正在使用 hamster-selenium-recorder MCP 工具完成页面抓取并生成 Java Page Object。

            目标页面: %s
            生成框架: %s
            MUI 版本: %s
            用户倾向的采集范围: %s

            按以下步骤执行：
            1. 调用 recorder_start_session 打开目标页面（headless 默认 true）。
            2. 如需到达目标状态（弹窗、菜单、翻页等），使用 recorder_navigate、recorder_click、recorder_type、recorder_select、recorder_wait_for；操作后可用 recorder_wait_for 等待目标元素出现，不要猜测尚未出现的元素。
            3. 决定采集范围：只采集某个元素子树时使用元素 locator（例如 {"type":"css","value":"#checkout"}），不要用坐标或粗略区域；需要整页控件时省略 scope。不要默认先做整页基线采集。
            4. 调用 recorder_plan_inventory 生成计划（scope 可选），把返回的 description、scope 以及是整页还是元素子树展示给用户，等待用户明确确认；未确认前不得调用 recorder_capture_inventory。计划阶段会校验元素 locator 必须恰好匹配一个元素，若提示不匹配，先调整 locator。
            5. 用户确认后，使用上一步返回的 planId 调用 recorder_capture_inventory。若 count 为 0，查看 note 判断是未匹配、多匹配、元素隐藏还是无可见控件，调整 locator 或采集范围后重新生成计划并再次向用户确认。
            6. 用 recorder_read_events 回读并汇总交互与采集事件（控件及状态），必要时用 recorder_capture_snapshot 记录当前页面状态。
            7. 完成后调用 recorder_stop_session 关闭浏览器并获取 JSONL 日志路径，再调用 recorder_generate_page_object 生成页面对象代码（MUI 项目按需传 framework=MUI 与 muiVersion=V4/V5），并返回生成的文件路径与源码。
            8. 除非服务端以 --auto-confirm 启动，每次采集前都必须先展示计划并获得确认；禁止隐式执行整页采集。
            """;

    private McpPrompts() {
    }

    static JsonArray list() {
        return PROMPTS.deepCopy();
    }

    static JsonObject get(String name, JsonObject arguments) {
        if (!CAPTURE_WORKFLOW.equals(name)) {
            throw new IllegalArgumentException("Unknown prompt: " + name);
        }
        String startUrl = requireArgument(arguments, "startUrl");
        String framework = optionalArgument(arguments, "framework", "HTML");
        String muiVersion = optionalArgument(arguments, "muiVersion", "V4");
        String scope = optionalArgument(arguments, "scope", "未指定；由你判断整页采集或元素子树采集，并在计划中说明");

        JsonObject content = new JsonObject();
        content.addProperty("type", "text");
        content.addProperty("text", WORKFLOW_TEMPLATE.formatted(startUrl, framework, muiVersion, scope));
        JsonObject message = new JsonObject();
        message.addProperty("role", "user");
        message.add("content", content);
        JsonArray messages = new JsonArray();
        messages.add(message);

        JsonObject result = new JsonObject();
        result.addProperty("description", CAPTURE_WORKFLOW_DESCRIPTION);
        result.add("messages", messages);
        return result;
    }

    private static String requireArgument(JsonObject arguments, String member) {
        String value = optionalArgument(arguments, member, null);
        if (value == null) {
            throw new IllegalArgumentException("Prompt argument " + member + " is required");
        }
        return value;
    }

    private static String optionalArgument(JsonObject arguments, String member, String fallback) {
        if (arguments == null) {
            return fallback;
        }
        JsonElement element = arguments.get(member);
        if (element == null || element.isJsonNull() || !element.isJsonPrimitive()) {
            return fallback;
        }
        String value = StringUtils.strip(element.getAsString());
        return StringUtils.isBlank(value) ? fallback : value;
    }
}
