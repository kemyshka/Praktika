package edu.upteams.pages;

import edu.upteams.config.TestConfig;
import org.openqa.selenium.WebDriver;

public class RegistrationPage extends BasePage {

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    public RegistrationPage openRegistrationPage() {
        driver.get(TestConfig.BASE_URL + "register");
        return this;
    }
}