# test-play-automation

UI test automation framework: **Playwright for Java + Cucumber (BDD) + JUnit Platform**, Maven build.

## Structure
```
src/test/java/com/automation
├── config/ConfigReader.java        # loads config.properties, -D overrides
├── context/TestContext.java        # per-scenario state, injected by PicoContainer
├── factory/PlaywrightFactory.java  # creates Playwright/Browser/Context/Page
├── hooks/Hooks.java                # browser start/stop, screenshot on failure, tracing
├── pages/                          # Page Objects (BasePage, LoginPage, InventoryPage)
├── steps/                          # Step definitions
└── runners/TestRunner.java         # JUnit Platform Suite runner
src/test/resources
├── config/config.properties        # base.url, browser, headless, timeouts...
├── features/*.feature              # Gherkin scenarios
└── junit-platform.properties       # Cucumber settings (parallel execution toggle)
```

## Running
```bash
mvn test                                         # all scenarios
mvn test -Dcucumber.filter.tags="@smoke"         # by tag
mvn test -Dbrowser=firefox -Dheadless=false      # override any config key
mvn test -Denv=qa                                # uses config/config-qa.properties
mvn test -Dtracing=true                          # Playwright traces -> target/traces
```


View a trace: `mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="show-trace target/traces/<name>.zip"`

## Adding a test
1. Write a scenario in `src/test/resources/features/`.
2. Add a Page Object in `pages/` (locators + actions).
3. Add step definitions in `steps/`; take `TestContext` in the constructor to get the `Page`.
