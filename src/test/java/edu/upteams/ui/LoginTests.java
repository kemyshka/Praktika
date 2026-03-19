package edu.upteams.ui;

import edu.upteams.base.BaseTest;
import edu.upteams.config.ConfigReader;
import edu.upteams.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test
    public void openLoginPageTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openLoginPage();

        String currentUrl = loginPage.getCurrentUrl();

        Assert.assertTrue(
                currentUrl.contains("edu-tmpl.upteams.de"),
                "URL does not contain expected domain. Actual URL: " + currentUrl
        );
    }


    @Test
    public void loginWithValidCredentialsTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                ConfigReader.get("default.email"),
                ConfigReader.get("default.password")
        );

    }
}