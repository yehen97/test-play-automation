package com.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Loads config/config.properties (or config/config-{env}.properties when -Denv=xyz is set).
 * Any key can be overridden at runtime with a JVM system property, e.g. -Dbrowser=firefox.
 */
public final class ConfigReader {

    private static final Properties PROPS = load();

    private ConfigReader() {
    }

    private static Properties load() {
        String env = System.getProperty("env");
        String file = (env == null || env.isBlank()) ? "config/config.properties" : "config/config-" + env + ".properties";
        Properties props = new Properties();
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream(file)) {
            if (in == null) {
                throw new IllegalStateException("Config file not found on classpath: " + file);
            }
            props.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read " + file, e);
        }
        return props;
    }

    public static String get(String key) {
        String value = System.getProperty(key, PROPS.getProperty(key));
        if (value == null) {
            throw new IllegalArgumentException("Missing config key: " + key);
        }
        return value.trim();
    }

    public static String get(String key, String defaultValue) {
        String value = System.getProperty(key, PROPS.getProperty(key, defaultValue));
        return value == null ? null : value.trim();
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key, "false"));
    }

    public static int getInt(String key, int defaultValue) {
        return Integer.parseInt(get(key, String.valueOf(defaultValue)));
    }
}
