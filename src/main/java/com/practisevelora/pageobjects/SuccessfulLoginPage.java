package com.practisevelora.pageobjects;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SuccessfulLoginPage extends BasePage {
    private static final String CATALOG_URL = "https://platform-cyan-pi.vercel.app/sandbox/velora";

    public SuccessfulLoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean waitForRedirectToCatalog() {
        try {
            return wait.until(ExpectedConditions.urlToBe(CATALOG_URL));
        } catch (TimeoutException e) {
            return false;
        }
    }
}
