package com.automation.factory;

import com.automation.config.ConfigReader;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

/**
 * Creates Playwright, Browser, BrowserContext and Page objects based on configuration.
 * One instance per scenario (owned by TestContext), so scenarios are isolated and parallel-safe.
 */
public class PlaywrightFactory {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    public Page start() {
        playwright = Playwright.create();
        browser = launchBrowser(ConfigReader.get("browser", "chromium"));

        context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(ConfigReader.getInt("viewport.width", 1920), ConfigReader.getInt("viewport.height", 1080)));
        context.setDefaultTimeout(ConfigReader.getInt("timeout.default", 30_000));

        if (ConfigReader.getBoolean("tracing")) {
            context.tracing().start(new com.microsoft.playwright.Tracing.StartOptions()
                    .setScreenshots(true).setSnapshots(true).setSources(true));
        }

        page = context.newPage();
        return page;
    }

    private Browser launchBrowser(String name) {
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(ConfigReader.getBoolean("headless"))
                .setSlowMo(ConfigReader.getInt("slowmo", 0));

        return switch (name.toLowerCase()) {
            case "chromium" -> playwright.chromium().launch(options);
            case "chrome" -> playwright.chromium().launch(options.setChannel("chrome"));
            case "edge", "msedge" -> playwright.chromium().launch(options.setChannel("msedge"));
            case "firefox" -> playwright.firefox().launch(options);
            case "webkit", "safari" -> playwright.webkit().launch(options);
            default -> throw new IllegalArgumentException("Unsupported browser: " + name);
        };
    }

    public Page getPage() {
        return page;
    }

    public BrowserContext getContext() {
        return context;
    }

    public void stop() {
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
