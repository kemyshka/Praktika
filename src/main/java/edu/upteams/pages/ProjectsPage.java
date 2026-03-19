package edu.upteams.pages;

import org.openqa.selenium.WebDriver;

public class ProjectsPage extends BasePage {

    public ProjectsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProjectsPageOpened() {
        return driver.getCurrentUrl().contains("projects");
    }
}