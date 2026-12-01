package com.keskinoglu.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

public class ControlsPage extends BasePage {
    private static final By DROPDOWN = By.id("dropdown");
    private static final By JS_CONFIRM_BUTTON = By.xpath("//button[text()='Click for JS Confirm']");
    private static final By JS_RESULT = By.id("result");

    public void openDropdownPage() {
        openPath("/dropdown");
    }

    public void selectDropdownOption(String visibleText) {
        Select select = new Select(waitForVisible(DROPDOWN));
        select.selectByVisibleText(visibleText);
    }

    public String getSelectedDropdownOption() {
        Select select = new Select(waitForVisible(DROPDOWN));
        return select.getFirstSelectedOption().getText().trim();
    }

    public void openAlertsPage() {
        openPath("/javascript_alerts");
    }

    public void triggerConfirmAlertAndAccept() {
        click(JS_CONFIRM_BUTTON);
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    public String getAlertResultText() {
        return getText(JS_RESULT);
    }
}
