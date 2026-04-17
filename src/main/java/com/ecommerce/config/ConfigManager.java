package com.ecommerce.config;

import org.aeonbits.owner.ConfigFactory;

public final class ConfigManager {

    private static FrameworkConfig config;

    private ConfigManager() {
    }

    public static FrameworkConfig get() {
        if (config == null) {
            synchronized (ConfigManager.class) {
                if (config == null) {
                    config = ConfigFactory.create(FrameworkConfig.class, System.getProperties());
                }
            }
        }
        return config;
    }
}
