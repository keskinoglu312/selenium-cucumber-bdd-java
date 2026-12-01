package com.keskinoglu.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    private static final By USERNAME_INPUT = By.id("username");
    private static final By PASSWORD_INPUT = By.id("password");
    private static final By LOGIN_BUTTON = By.cssSelector("button[type='submit']");
    private static final By FLASH_BANNER = By.id("flash");

    public void open() {
        openPath("/login");
    }

    public void login(String username, String password) {
        type(USERNAME_INPUT, username);
        type(PASSWORD_INPUT, password);
        click(LOGIN_BUTTON);
    }

    public String getFlashMessage() {
        return getText(FLASH_BANNER);
    }
}
