package edu.upteams.pages;

import edu.upteams.config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By signInButton = By.xpath("//a[contains(text(),'Sign in')]");

    private final By emailField = By.xpath("//input[@type='email']");
    private final By passwordField = By.xpath("//input[@type='password']");

    private final By loginButton = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage openLoginPage() {
        driver.get(TestConfig.BASE_URL);
        return this;
    }

    public LoginPage clickSignIn() {
        click(signInButton);
        return this;
    }

    public LoginPage enterEmail(String email) {
        type(emailField, email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(passwordField, password);
        return this;
    }

    public LoginPage clickLoginButton() {
        click(loginButton);
        return this;
    }

    public LoginPage login(String email, String password) {

        openLoginPage();
        clickSignIn();

        enterEmail(email);
        enterPassword(password);

        clickLoginButton();

        return this;
    }
}