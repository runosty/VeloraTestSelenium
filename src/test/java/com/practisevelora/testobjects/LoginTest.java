package com.practisevelora.testobjects;

import com.practisevelora.pageobjects.LoginPage;
import com.practisevelora.pageobjects.SuccessfulLoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testPositiveLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.visit();

        SuccessfulLoginPage successfulLoginPage = loginPage.executeLogin("shopper@velora.test", "Velora123!");

        Assert.assertTrue(
                successfulLoginPage.waitForRedirectToCatalog(),
                "Expected redirect to Velora catalog page after login, but current URL is: " + successfulLoginPage.getCurrentUrl()
        );
    }
}
