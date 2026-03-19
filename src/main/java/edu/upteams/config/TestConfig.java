package edu.upteams.config;

public class TestConfig {

    public static final String BASE_URL = ConfigReader.get("URI") + "/#/";
    public static final String BROWSER = System.getProperty("browser", "chrome");
    public static final int IMPLICIT_WAIT = 5;
    public static final int EXPLICIT_WAIT = 10;

    private TestConfig() {
    }
}