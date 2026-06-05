package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DriverManager;

public class Hooks {

    @Before
    public void setUp() {
        System.out.println("Starting test...");
        DriverManager.getDriver();
    }

    @After
    public void tearDown() {
        System.out.println("Ending test...");
        DriverManager.quitDriver();
    }
}