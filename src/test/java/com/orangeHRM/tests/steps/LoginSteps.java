package com.orangeHRM.tests.steps;

import com.orangeHRM.tests.context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public class LoginSteps {

    private TestContext testContext;

    public LoginSteps(TestContext context) {
        this.testContext = context;
    }

    @Given("I am on the OrangeHRM login page")
    public void iAmOnTheOrangeHRMLoginPage() {
        testContext.driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @When("I login with username {string} and password {string}")
    public void iLoginWithUsernameAndPassword(String username, String password) {
        WebDriverWait wait = new WebDriverWait(testContext.driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys(username);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys(password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']"))).click();
    }

    @Then("I should be on the dashboard page")
    public void iShouldBeOnTheDashboardPage() {
        WebDriverWait wait = new WebDriverWait(testContext.driver, Duration.ofSeconds(10));
        boolean dashboardPresent = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']"))).isDisplayed();
        Assert.assertTrue(dashboardPresent);
    }

    @Given("I am logged in as an admin")
    public void iAmLoggedInAsAnAdmin() {
        iAmOnTheOrangeHRMLoginPage();
        iLoginWithUsernameAndPassword("Admin", "admin123");
        iShouldBeOnTheDashboardPage();
    }

    @Then("I should see an error message {string}")
    public void iShouldSeeAnErrorMessage(String errorMessage) {
        WebDriverWait wait = new WebDriverWait(testContext.driver, Duration.ofSeconds(10));
        By errorLocator;
        if (errorMessage.equals("Invalid credentials")) {
            errorLocator = By.xpath("//p[contains(@class, 'oxd-alert-content-text')]");
        } else { // Required
            errorLocator = By.xpath("//span[contains(@class, 'oxd-input-field-error-message')]");
        }
        WebElement errorMessageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(errorLocator));
        Assert.assertEquals(errorMessage, errorMessageElement.getText());
    }
}
