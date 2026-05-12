package com.orangeHRM.tests.steps;

import com.orangeHRM.tests.context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hooks {

    private TestContext testContext;

    public Hooks(TestContext context) {
        this.testContext = context;
    }

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        testContext.driver = new ChromeDriver();
        testContext.driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        testContext.driver.quit();
    }
}
