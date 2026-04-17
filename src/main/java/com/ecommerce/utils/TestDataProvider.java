package com.ecommerce.utils;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

    @DataProvider(name = "invalidCredentials")
    public static Object[][] invalidCredentials() {
        return new Object[][]{
                {"locked_out_user", "secret_sauce", "Epic sadface: Sorry, this user has been locked out."},
                {"invalid_user", "secret_sauce", "Epic sadface: Username and password do not match"},
                {"standard_user", "wrong_pass", "Epic sadface: Username and password do not match"},
                {"", "secret_sauce", "Epic sadface: Username is required"},
                {"standard_user", "", "Epic sadface: Password is required"}
        };
    }

    @DataProvider(name = "products")
    public static Object[][] products() {
        return new Object[][]{
                {"Sauce Labs Backpack"},
                {"Sauce Labs Bike Light"},
                {"Sauce Labs Bolt T-Shirt"}
        };
    }

    @DataProvider(name = "invalidCheckoutInfo")
    public static Object[][] invalidCheckoutInfo() {
        return new Object[][]{
                {"", "Doe", "12345", "Error: First Name is required"},
                {"John", "", "12345", "Error: Last Name is required"},
                {"John", "Doe", "", "Error: Postal Code is required"}
        };
    }

    @DataProvider(name = "multipleProducts")
    public static Object[][] multipleProducts() {
        return new Object[][]{
                {new String[]{"Sauce Labs Backpack", "Sauce Labs Bike Light"}},
                {new String[]{"Sauce Labs Bolt T-Shirt", "Sauce Labs Fleece Jacket", "Sauce Labs Onesie"}}
        };
    }
}
