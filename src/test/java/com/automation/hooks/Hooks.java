package com.automation.hooks;

import com.automation.config.ConfigReader;
import com.automation.context.TestContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Tracing;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Hooks {

    private final TestContext ctx;

    public Hooks(TestContext ctx) {
        this.ctx = ctx;
    }

    @Before(order = 0)
    public void launchBrowser() {
        ctx.getFactory().start();
    }

    @After(order = 1)
    public void captureOnFailure(Scenario scenario) {
        Page page = ctx.getPage();
        if (page == null) return;

        boolean screenshotAlways = ConfigReader.getBoolean("screenshot.always");
        if (scenario.isFailed() || screenshotAlways) {
            byte[] png = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
            scenario.attach(png, "image/png", scenario.getName());
        }

        if (ConfigReader.getBoolean("tracing")) {
            String safeName = scenario.getName().replaceAll("[^a-zA-Z0-9-_]", "_");
            Path trace = Paths.get("target", "traces", safeName + "_line" + scenario.getLine() + ".zip");
            ctx.getFactory().getContext().tracing().stop(new Tracing.StopOptions().setPath(trace));
            try {
                scenario.attach(Files.readAllBytes(trace), "application/zip", "playwright-trace.zip");
            } catch (IOException e) {
                throw new UncheckedIOException("Could not attach trace " + trace, e);
            }
        }
    }

    @After(order = 0)
    public void closeBrowser() {
        ctx.getFactory().stop();
    }
}
