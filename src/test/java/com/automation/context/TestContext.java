package com.automation.context;

import com.automation.factory.PlaywrightFactory;
import com.microsoft.playwright.Page;

import java.util.HashMap;
import java.util.Map;

/**
 * Shared per-scenario state. Cucumber PicoContainer creates a fresh instance for every scenario
 * and injects it into hooks and step-definition classes via their constructors.
 */
public class TestContext {

    private final PlaywrightFactory factory = new PlaywrightFactory();
    private final Map<String, Object> scenarioData = new HashMap<>();

    public PlaywrightFactory getFactory() {
        return factory;
    }

    public Page getPage() {
        return factory.getPage();
    }

    public void set(String key, Object value) {
        scenarioData.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        return (T) scenarioData.get(key);
    }
}
