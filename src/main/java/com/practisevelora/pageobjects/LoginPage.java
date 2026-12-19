package com.practisevelora.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private static final String LOGIN_URL = "https://platform-cyan-pi.vercel.app/sandbox/velora/login";

    private final By emailInputLocator = By.cssSelector("[data-testid='auth-email']");
    private final By passwordInputLocator = By.cssSelector("[data-testid='auth-password']");
    private final By submitButtonLocator = By.cssSelector("[data-testid='auth-submit']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void visit() {
        super.visit(LOGIN_URL);
    }

    public void enterEmail(String email) {
        waitForElement(emailInputLocator).sendKeys(email);
    }

    public void enterPassword(String password) {
        waitForElement(passwordInputLocator).sendKeys(password);
    }

    public void clickSubmit() {
        waitForClickable(submitButtonLocator).click();
    }

    public SuccessfulLoginPage executeLogin(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickSubmit();
        return new SuccessfulLoginPage(driver);
    }
}
