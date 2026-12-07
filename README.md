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

## CI/CD (GitHub Actions)
Workflow: `.github/workflows/ui-tests.yml`. It runs on every push and pull request to `main`, daily at 10:00 AM Sri Lanka time (04:30 UTC), and on demand.

- **Manual run**: Actions tab → *UI Tests* → *Run workflow*. You can pick a browser and a tag expression such as `@smoke`.
- **Reports**: every run uploads a `test-reports-<browser>` artifact with the Allure report, Cucumber HTML, JUnit XML and traces. Download it from the run's summary page.
- **Email report**: after each run (not pull requests) a summary email with the Cucumber HTML report attached is sent to the address in the `MAIL_TO` secret. Set these repo secrets under **Settings → Secrets and variables → Actions**: `MAIL_USERNAME` (Gmail address used to send), `MAIL_PASSWORD` (a Gmail App Password), `MAIL_TO` (recipient). The step is skipped if they are not set.
