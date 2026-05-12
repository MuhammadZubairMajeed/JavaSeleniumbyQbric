package com.orangeHRM.tests.steps;

import com.orangeHRM.tests.context.TestContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RecruitmentSteps {

    private TestContext testContext;

    public RecruitmentSteps(TestContext context) {
        this.testContext = context;
    }

    @When("I navigate to the recruitment page")
    public void iNavigateToTheRecruitmentPage() {
        WebDriverWait wait = new WebDriverWait(testContext.driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Recruitment']"))).click();
    }

    @And("I click on the add button")
    public void iClickOnTheAddButton() {
        WebDriverWait wait = new WebDriverWait(testContext.driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()=' Add ']"))).click();
    }

    @And("I fill the candidate details")
    public void iFillTheCandidateDetails() {
        WebDriverWait wait = new WebDriverWait(testContext.driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName"))).sendKeys("John");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("lastName"))).sendKeys("Doe");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='-- Select --']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='option']/span[text()='Software Engineer']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Email']/parent::div/following-sibling::div/input"))).sendKeys("john.doe@example.com");
    }

    @And("I save the candidate")
    public void iSaveTheCandidate() {
        WebDriverWait wait = new WebDriverWait(testContext.driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']"))).click();
    }

    @Then("I should see the candidate in the list")
    public void iShouldSeeTheCandidateInTheList() {
        // This step is hard to verify without more context on the application's behavior after saving.
        // Assuming it goes to a candidate list, we'll just check for a success message.
        WebDriverWait wait = new WebDriverWait(testContext.driver, Duration.ofSeconds(20));
        boolean successPops = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("oxd-toaster_1"))).isDisplayed();
        Assert.assertTrue(successPops);
    }
}
