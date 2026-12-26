# Hamster Selenium — Developer Guide

> Internal development guide for AI agents and project contributors. For user documentation, see [README.md](README.md).

## Project Overview

A Java component-based web automation testing framework supporting both Selenium WebDriver and Playwright engines. Provides type-safe component abstractions for Material UI (React v4/v5), Angular Material, Ant Design, and plain HTML.

## Tech Stack

- **Language**: Java 17 (source/target)
- **Build**: Maven multi-module (17 sub-modules)
- **Core Dependencies**: Selenium WebDriver 4.53.0, Playwright 1.65.1, Apache Commons Lang3 3.22.0
- **Testing**: JUnit Jupiter 6.1.3, Mockito 5.24.0, OpenPojo 0.9.1, Byte Buddy 1.18.17
- **Quality**: JaCoCo 0.8.16, PITest 1.30.2 (mutation testing), SonarCloud
- **Publishing**: Maven Central (central-publishing-maven-plugin)
- **License**: MIT + NO CLAUDE License (MITNC-1.0)

## JDK Constraints

**MUST use JDK 17 for compilation and testing.**

- `maven.compiler.source` and `maven.compiler.target` are both `17`
- `maven-javadoc-plugin` uses `<source>17</source>`
- Local test command example:
  ```bash
  mvn test -pl <module> -f /Users/jack/source/hamster-selenium/pom.xml
  ```

## Project Structure

```
hamster-selenium/                          # Root POM (aggregator)
├── hamster-utils/                         # General utilities (com.github.grossopa.utils)
├── hamster-selenium-core/                 # Selenium core: ComponentWebDriver, WebComponent, intercepting, driver factory
├── hamster-selenium-component-html/       # HTML component library (HtmlSelect, HtmlTable, HtmlFormField)
├── hamster-selenium-component-materialui/ # Material UI v4/v5 components (MuiSelect, MuiButton, MuiDialog, etc.)
├── hamster-selenium-component-mat/        # Angular Material components (MatSelect, MatAutocomplete, MatDialog, etc.)
├── hamster-selenium-component-antdesign/  # Ant Design components (AntdButton, etc.) — early stage
├── hamster-selenium-examples/             # Selenium integration/E2E examples (test scope)
├── hamster-selenium-recorder-core/        # Records user interactions, generates Hamster component code, replays capture logs
├── hamster-selenium-recorder-cli/         # Command-line entry point for the recorder
├── hamster-selenium-recorder-capture/     # Runtime capture: CDP-injected JS agent, state anchors, loopback JSONL collector
├── hamster-selenium-recorder-observer/    # Swing observer + loopback hub + recorder agent CLI; many recorder processes, one viewer
├── hamster-selenium-recorder-mcp/         # Stdio MCP server: capture sessions, interaction tools, prompts, page-object generation
├── hamster-playwright-core/               # Playwright core: ComponentDriver, WebComponent, intercepting
├── hamster-playwright-component-html/     # Playwright HTML components
├── hamster-playwright-component-materialui/ # Playwright Material UI v4 components
├── hamster-playwright-component-mat/      # Playwright Angular Material components
└── hamster-playwright-examples/           # Playwright integration/E2E examples
```

## Module Dependency Chain

```
hamster-utils
  └── hamster-selenium-core
        ├── hamster-selenium-component-html
        ├── hamster-selenium-component-materialui
        ├── hamster-selenium-component-mat
        ├── hamster-selenium-component-antdesign
        ├── hamster-selenium-examples
        └── hamster-selenium-recorder-core
              └── hamster-selenium-recorder-cli
  └── hamster-playwright-core
        ├── hamster-playwright-component-html
        ├── hamster-playwright-component-materialui
        ├── hamster-playwright-component-mat
        └── hamster-playwright-examples

hamster-selenium-recorder-capture (standalone: selenium-java, gson, commons-lang3 only;
    recorder-core depends on it in test scope for the capture -> page object and capture -> replay E2Es)
  └── hamster-selenium-recorder-observer (Swing viewer + loopback hub + recorder agent)
  └── hamster-selenium-recorder-mcp (depends on capture + core; shaded stdio server)
```

## Architecture Patterns

### Core Abstraction Layers

| Concept | Selenium | Playwright |
|---|---|---|
| Driver | `ComponentWebDriver` (extends `WebDriver`) | `ComponentDriver` (wraps `Playwright`) |
| Element | `WebComponent` (extends `WebElement`) | `WebComponent` (wraps `Locator`) |
| Components | `Components` / `AbstractComponents` | `Components` / `AbstractComponents` |
| Intercepting | `InterceptingWebDriver`, `InterceptingWebElement` | `InterceptingPlaywright`, `InterceptingLocator` |

### Component Design Pattern

Every UI component library follows this pattern:
1. **Interface** (e.g., `MuiComponent`) — defines the component contract
2. **Abstract base** (e.g., `AbstractMuiComponent`) — shared behavior, wraps `WebComponent` + `ComponentWebDriver`
3. **Concrete components** (e.g., `MuiButton`, `MuiSelect`) — specific UI component implementations
4. **Components factory** (e.g., `MuiComponents`) — provides `toXxx()` factory methods using `create()` pattern with version-specific suppliers
5. **Config** (e.g., `MuiConfig`) — configurable behavior (version, locators, timeouts)

### Version Support Pattern (Material UI)

Components use a dual-supplier `create()` pattern to support multiple MUI versions:
```java
public MuiCheckbox toCheckbox() {
    return create(
        () -> new MuiCheckbox(component, driver, config),      // V4 supplier
        () -> new MuiCheckboxV5(component, driver, config)      // V5 supplier
    );
}
```

### Component Categories (Material UI)

Components are organized following the Material UI documentation structure:
- `inputs/` — Button, ButtonGroup, Checkbox, Fab, Radio, RadioGroup, Rating, Select, Slider, Switch, TextField
- `datadisplay/` — Avatar, Badge, Chip, Divider, List, ListItem, Tooltip
- `feedback/` — Alert, Backdrop, Dialog, Skeleton, Snackbar, SnackbarContent
- `navigation/` — Accordion (+Actions/Details/Summary), BottomNavigation, Breadcrumbs, Drawer, Link, Menu, MenuItem, Stepper, Tab, Tabs
- `surfaces/` — AppBar, Card, Pager, Toolbar
- `core/` — Grid, Modal, Popover (Selenium) / Box, Container, Grid (Playwright)
- `lab/` — Autocomplete, Pagination (Selenium only)
- `v5/datetime/` — CalendarPicker, DatePickerFormField, MonthPicker, YearPicker (V5 only)

## Build Commands

```bash
# Full build with tests
mvn clean verify

# Build with coverage report (JaCoCo XML)
mvn clean verify -Pcoverage

# Build single module
mvn test -pl hamster-selenium-core

# Build single module with dependencies
mvn test -pl hamster-selenium-component-materialui -am

# Browser smoke test for the recorder capture (local page, Chrome + Edge, headless)
HAMSTER_RECORDER_BROWSER_TESTS=true mvn test -pl hamster-selenium-recorder-capture -Dtest=CaptureSessionSmokeTest

# Real-page E2E for the recorder capture (needs internet; Bing China edition)
HAMSTER_RECORDER_REAL_PAGE_TESTS=true mvn test -pl hamster-selenium-recorder-capture -Dtest=CaptureSessionRealPageTest

# Capture -> page object E2E with a dialog state (Chrome, headless; install the capture module first)
mvn install -pl hamster-selenium-recorder-capture -DskipTests
HAMSTER_RECORDER_BROWSER_TESTS=true mvn test -pl hamster-selenium-recorder-core -Dtest=CaptureToPageObjectE2ETest

# Capture -> replay E2E: record a dialog flow, replay it in a fresh Chrome (headless; install the capture module first)
HAMSTER_RECORDER_BROWSER_TESTS=true mvn test -pl hamster-selenium-recorder-core -Dtest=CaptureReplayE2ETest

# Observer: install once so the observer module can resolve the capture artifact, then start the Swing viewer
mvn -q install -DskipTests
mvn -q -f hamster-selenium-recorder-observer/pom.xml compile exec:java \
    -Dexec.mainClass=com.github.grossopa.selenium.recorder.observer.ObserverApplication \
    -Dexec.args="--port 8765"

# Observer: start one recorder agent per independent browser process (repeat in other terminals; use the printed token)
mvn -q -f hamster-selenium-recorder-observer/pom.xml compile exec:java \
    -Dexec.mainClass=com.github.grossopa.selenium.recorder.observer.client.RecorderAgentApplication \
    -Dexec.args="--observer http://127.0.0.1:8765 --token <token> --name login --url https://example.com"

# Observer UI wiring test (opens a window; Pause -> Capture -> Resume against a fake session)
HAMSTER_RECORDER_UI_TESTS=true mvn test -pl hamster-selenium-recorder-observer \
    -Dtest=ObserverFrameTest -Djava.awt.headless=false

# Recorder MCP server: unit tests, browser E2E and shaded runnable jar
mvn test -pl hamster-selenium-recorder-mcp -Dtest=McpServerTest
HAMSTER_RECORDER_BROWSER_TESTS=true mvn test -pl hamster-selenium-recorder-mcp -Dtest=McpServerBrowserTest
mvn -pl hamster-selenium-recorder-mcp package

# Release (includes source JAR, Javadoc JAR, GPG signing)
mvn release:prepare release:perform

# Mutation testing (PITest)
mvn org.pitest:pitest-maven:mutationCoverage -pl <module>

# SonarCloud analysis
mvn verify org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Pcoverage
```

## Code Conventions

### License Header

Every `.java` file MUST start with the MIT + NO CLAUDE License (MITNC-1.0) header:
```java
/*
 * Copyright © 2021 the original author or authors.
 *
 * Licensed under the MIT + NO CLAUDE License (MITNC-1.0) (the "License");
 *  You may obtain a copy of the License at
 *
 *         https://github.com/the-shop/mitnc/blob/main/LICENSE
 *
 * SPDX-License-Identifier: LicenseRef-MITNC-1.0
 * ...
 */
```

### Javadoc

- All public interfaces, classes, and methods MUST have Javadoc
- Javadoc includes `@author Jack Yin` and `@since` tags
- Include `{@link}` references to related types
- Include code examples in `{@code ...}` blocks within `<pre>` tags
- Each `package-info.java` should describe the package purpose

### Naming Conventions

- **Module names**: `hamster-{framework}-component-{ui-framework}` using full names (e.g., `materialui` NOT `mui`)
- **Package names**: `com.github.grossopa.{framework}.component.{short-name}` (e.g., `mui`, `mat`, `antd`, `html`)
- **Component prefix**: Matches the UI framework — `Mui` for Material UI, `Mat` for Angular Material, `Html` for HTML, `Antd` for Ant Design
- **Factory methods**: `toXxx()` pattern (e.g., `toButton()`, `toSelect()`, `toDialog()`)
- **Static factory**: `XxxComponents.xxx()` (e.g., `MuiComponents.mui()`, `HtmlComponents.html()`)

### Component Implementation Rules

- Components MUST extend the framework-specific base interface (e.g., `MuiComponent`, `MatComponent`)
- Components MUST extend `AbstractMuiComponent` / `AbstractMatComponent` etc. for shared behavior
- Factory methods in `XxxComponents` MUST use the `create(supplierV4, supplierV5)` pattern for version-aware components
- Components identify their target DOM element by CSS class (e.g., `MuiButton-root`, `MatSelect-root`)
- Config classes use Builder pattern where appropriate (e.g., `MuiSelectConfig.builder()`)

### String Utility Rules

All string operations MUST use Apache Commons Lang3 utilities instead of manual implementations.

- **Null-insensitive comparison**: Use `Strings.CS` (case-sensitive) or `Strings.CI` (case-insensitive) from `org.apache.commons.lang3.Strings`. Both handle `null` arguments gracefully without throwing `NullPointerException`.
  - `CS.equals(a, b)` instead of `Objects.equals(a, b)` or manual null checks
  - `CS.contains(str, search)` instead of `str != null && str.contains(search)`
  - `CI.equals(a, b)` for case-insensitive null-safe equality
  - `CI.contains(str, search)` for case-insensitive null-safe containment check
  - Import as static: `import static org.apache.commons.lang3.Strings.CS;` or `import static org.apache.commons.lang3.Strings.CI;`
- **Blank-insensitive check**: Use `StringUtils.isBlank()` / `StringUtils.isNotBlank()` from `org.apache.commons.lang3.StringUtils` when checking whether a string is null, empty, or contains only whitespace.
  - `StringUtils.isBlank(str)` instead of `str == null || str.trim().isEmpty()`
  - `StringUtils.isNotBlank(str)` instead of `str != null && !str.trim().isEmpty()`
- **Other common utilities**: Use `StringUtils.defaultString()`, `StringUtils.capitalize()`, `StringUtils.removeStart()`, `StringUtils.substringAfterLast()` etc. instead of manual implementations.
- **Prefer `strip()` over `trim()`**: Use `String.strip()` (JDK 11+) or `StringUtils.strip()` instead of `String.trim()`. The `strip()` method is Unicode-aware and correctly handles all Unicode whitespace characters, whereas `trim()` only removes ASCII characters <= U+0020. When null safety is needed, use `StringUtils.strip()`.

### Testing Rules

- Use JUnit Jupiter 6 (`@Test` from `org.junit.jupiter.api.Test`)
- Use Mockito for mocking (`mock()`, `when()`, `verify()`)
- Use OpenPojo for POJO/bean validation tests
- Tests MUST run on JDK 17
- Each component class should have a corresponding test class (e.g., `MuiButton` → `MuiButtonTest`)
- Test class naming: `{ClassName}Test.java`

### Package Structure per Module

```
src/main/java/.../
├── {Prefix}Component.java          # Component interface
├── {Prefix}Components.java         # Factory/entry point class
├── Abstract{Prefix}Component.java  # Abstract base implementation
├── config/                         # Configuration classes
├── exception/                      # Custom exceptions
├── action/                         # Action strategies (open/close options)
├── finder/                         # Specialized locators/finders
├── v4/                             # Version-specific implementations
│   ├── inputs/
│   ├── datadisplay/
│   ├── feedback/
│   ├── navigation/
│   ├── surfaces/
│   ├── core/
│   └── lab/
└── v5/                             # V5-specific implementations (if applicable)
```

## CI/CD

- **Platform**: GitHub Actions (`.github/workflows/build.yml`)
- **Triggers**: push to `main`, `develop`, `playwright-ai`; PRs
- **Runtime**: Ubuntu latest, JDK 17 (Temurin)
- **Pipeline**: `mvn -B verify org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Pcoverage`
- **SonarCloud**: Organization `grossopa`, project key `grossopa_hamster-selenium`
- **Publishing**: Maven Central via `central-publishing-maven-plugin`

## Key Constraints for AI Agents

1. **Use JDK 17** for compilation and testing
2. **Never use `mui` as module name suffix** — always use `materialui` (full name)
3. **Always add MIT + NO CLAUDE License (MITNC-1.0) header** to new Java files
4. **Always add Javadoc** to public APIs (interfaces, classes, methods)
5. **Always follow the `create()` dual-supplier pattern** when adding version-specific MUI components
6. **Always maintain the component category package structure** (inputs, datadisplay, feedback, navigation, surfaces, core, lab)
7. **Examples modules** (`hamster-selenium-examples`, `hamster-playwright-examples`) are excluded from Sonar analysis and coverage
8. **Selenium and Playwright are parallel implementations** — maintain API symmetry between them where possible
9. **Recorder state anchors are semantic only** — the capture agent records dialogs, menus and listboxes by `role` (`dialog`, `alertdialog`, `menu`, `listbox`), `aria-modal`/`dialog[open]` plus business attributes (`id`, `aria-label`, `data-testid`). Framework presentation wrappers (e.g. MUI `.MuiDialog-root` / `role="presentation"`) are transparent to tests and must never be captured as state anchors; nested overlays group to the outermost semantic root, and overlays without semantic identity are ignored. Framework internals are located by the component libraries (e.g. `MuiModalFinder`), not by the recorder. Multiple plain `role="dialog"` anchors stay distinct states by their business identity and container path (`id|aria-label|testId?|role|cssPath`), never by role alone. State anchors are chosen per page and must be unique among the page's states: a candidate shared by two states (e.g. a generic `div[role="dialog"]`) is skipped in favor of a unique candidate such as the captured css path
10. **Capture logs carry component class attributes, locatable ancestors and test ids** — schema v4 records each element's own and ancestor class attributes (`classes`, self first, up to 6 levels, mirroring `AbstractComponentDetector.MAX_ANCESTOR_DEPTH`) plus the locator candidates of those ancestors (`ancestors`, aligned after the element itself); schema v5 adds the optional `testId` of elements and state roots, used for unique field and state naming. The page-object mapper matches the classes offline against the component definitions (`ComponentClassMatcher`, e.g. `MuiButton-root` → `MuiButton`) of the configured framework — MUI, MAT (MDC) and MAT_NON_MDC (legacy) — while other frameworks keep plain `WebComponent` accessors. A component detected from an ancestor is located at that ancestor so typed accessors wrap the component root, never the clicked leaf; schema v3 logs without `ancestors` only type components whose root class is on the element itself. Logs without `classes` also keep plain accessors. Never open a browser during code generation to detect components
11. **Capture codegen prefers text XPath over positional css paths** — the mapper consumes captured `text` candidates (buttons, links, labels) and emits `By.xpath("//tag[normalize-space()=...]")` in the same form as the manual recorder's `TextLocatorCandidateStrategy`; the quote mixing the enrichment cannot represent is skipped, as is text at the 80 character capture limit because it may be truncated (an exact XPath cannot match truncated text). The positional `cssPath` candidate (nth-of-type chains, React runtime ids) is only the last resort
12. **Observer and recorders are separate processes** — `hamster-selenium-recorder-observer` hosts one loopback HTTP hub plus the Swing viewer; any number of `RecorderAgentApplication` processes register with a unique session id, push event batches and poll long-lived commands. The hub requires the shared token header on every request, binds `127.0.0.1` only, and keeps a bounded in-memory history (2000 events per session); the recorder-side JSONL remains the durable log
13. **Manual mode pauses capture, it does not stop the browser** — `PAUSE` makes the collector drop automatic events, `CAPTURE` writes a `snapshot` event with URL, frameUrl, title and semantic overlay state, `INVENTORY` writes the inventory, and `RESUME` restores automatic capture. An `INVENTORY` command may carry an optional serializable `CaptureLocator` (`{"type":"css","value":"#checkout"}`) limiting the capture to one element subtree; the command stays scope-free for a whole-page inventory. Inventory plans are confirmed before the observer queues them, and a whole-page baseline is never captured implicitly; the viewer's "Confirm each capture" toggle skips the confirmation for unattended runs (enabled by default). Manual events bypass the pause gate; paused auto events never reach the JSONL or the observer. The viewer enables manual capture and inventory only in `PAUSED` state
14. **Page inventory is explicit and visible-only** — `CaptureSession.captureInventory()` scans the same key interactive selector as `DefaultElementScanner` (`button`, `a`, form controls and ARIA roles) and writes one schema v5 `inventory` event per visible control, grouped by the outermost visible overlay state. `captureInventory(CaptureLocator)` limits the same scan to the subtree of exactly one matched element; a visible overlay containing the scope element is still emitted as a state shell, while unrelated overlays and controls outside the scope are excluded. A visible overlay with no used controls emits an empty state-shell inventory event so codegen still models its state. Hidden/closed controls are not included, the scan is capped at 500 elements, and inventory events can be generated without any click or input; the mapper consumes them exactly like interaction events
15. **MCP exposes capture over stdio** — `hamster-selenium-recorder-mcp` implements newline-delimited JSON-RPC 2.0 for MCP protocol versions 2025-06-18, 2025-03-26 and 2024-11-05, with tools `recorder_start_session`, `recorder_list_sessions`, `recorder_navigate`, `recorder_click`, `recorder_type`, `recorder_select`, `recorder_wait_for`, `recorder_plan_inventory`, `recorder_capture_inventory`, `recorder_capture_snapshot`, `recorder_read_events`, `recorder_pause`, `recorder_resume`, `recorder_stop_session` and `recorder_generate_page_object`. Every tool carries a `title` and MCP `annotations` (`readOnlyHint`, `destructiveHint`, `idempotentHint`, `openWorldHint`); unknown tools return JSON-RPC `-32602 Invalid params`, non-object `params` are rejected the same way, and the server version comes from the filtered `version.properties` resource. Interaction tools take the same element locator shape as inventory scopes and require exactly one matching element; `recorder_wait_for` waits until exactly one match is present, visible or clickable (default 10 s, max 120 s), and `recorder_navigate` accepts http(s) URLs only. `recorder_plan_inventory` validates a scope locator immediately and rejects zero or multiple matches (`must match exactly one element`); `recorder_capture_inventory` requires a single-use `planId` from `recorder_plan_inventory` (10 minute TTL), the MCP host must show the plan to the user before capturing, and `--auto-confirm` disables the gate for unattended runs (direct sessionId + scope capture). Scoped locators keep the exact-one-match semantics, whole-page inventory is never implicit, and empty capture results carry a `note` distinguishing no match, multiple matches, hidden element, no visible controls or a stale/unreachable scope. `recorder_capture_inventory` accepts `limit` (default 200, max 500) and returns `count`, `returned`, `truncated` and `summary` (`controls`, `states`). `recorder_read_events` reads a capture JSONL by `logFile` or active `sessionId`, filters by `types`, paginates with `offset`/`limit`, and reports `total`, `matched`, `malformed` and per-type `counts`. `recorder_generate_page_object` validates `framework` (HTML, MUI, MAT, MAT_NON_MDC; ANTD is reserved and rejected), `muiVersion` (V4 or V5, default V4, used with `framework=MUI`) and `basePackage` as a Java package name. The server advertises the MCP `prompts` capability with the `capture_page_object_workflow` prompt (`startUrl` required; `framework` and `scope` optional), which spells out the plan-confirm-capture-read-generate workflow. Stdout carries only protocol messages; diagnostics go to stderr. `mvn -pl hamster-selenium-recorder-mcp package` produces the shaded runnable jar
