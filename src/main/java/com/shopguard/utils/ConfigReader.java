package com.shopguard.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException e) {
            throw new RuntimeException("Unable to load config.properties", e);
        }
    }

    public static String get(String key, String defaultValue) {
        String env = System.getProperty(key);
        if (env != null && !env.isBlank()) {
            return env;
        }
        String value = properties.getProperty(key);
        return value != null ? value : defaultValue;
    }

    public static String get(String key) {
        return get(key, "");
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = get(key, String.valueOf(defaultValue));
        return Boolean.parseBoolean(value.trim());
    }
}
