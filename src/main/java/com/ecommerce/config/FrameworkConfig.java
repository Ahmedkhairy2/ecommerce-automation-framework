package com.ecommerce.config;

import org.aeonbits.owner.Config;

@Config.Sources({
        "system:properties",
        "file:src/test/resources/config-${env}.properties",
        "file:src/test/resources/config.properties",
        "classpath:config.properties"
})
public interface FrameworkConfig extends Config {

    @Key("base.url")
    @DefaultValue("https://www.saucedemo.com")
    String baseUrl();

    @Key("browser")
    @DefaultValue("chrome")
    String browser();

    @Key("headless")
    @DefaultValue("false")
    boolean headless();

    @Key("implicit.wait")
    @DefaultValue("10")
    int implicitWait();

    @Key("explicit.wait")
    @DefaultValue("15")
    int explicitWait();

    @Key("page.load.timeout")
    @DefaultValue("30")
    int pageLoadTimeout();

    @Key("retry.count")
    @DefaultValue("2")
    int retryCount();

    @Key("standard.username")
    @DefaultValue("standard_user")
    String standardUsername();

    @Key("locked.username")
    @DefaultValue("locked_out_user")
    String lockedUsername();

    @Key("password")
    @DefaultValue("secret_sauce")
    String password();

    @Key("remote.execution")
    @DefaultValue("false")
    boolean remoteExecution();

    @Key("grid.url")
    @DefaultValue("http://localhost:4444/wd/hub")
    String gridUrl();
}
