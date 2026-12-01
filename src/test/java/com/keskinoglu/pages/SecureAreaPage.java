package com.keskinoglu.pages;

import org.openqa.selenium.By;

public class SecureAreaPage extends BasePage {
    private static final By HEADING = By.cssSelector(".example h2");
    private static final By FLASH_BANNER = By.id("flash");
    private static final By LOGOUT_BUTTON = By.cssSelector("a[href='/logout']");

    public String getHeading() {
        return getText(HEADING);
    }

    public String getFlashMessage() {
        return getText(FLASH_BANNER);
    }

    public void logout() {
        click(LOGOUT_BUTTON);
    }
}
