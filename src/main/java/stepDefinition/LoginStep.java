package stepDefinition;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.*;
import pages.LoginPage;

public class LoginStep {
    private LoginPage loginPage;

    public LoginStep() {
        this.loginPage = new LoginPage();
    }

    @Given("The user navigates to the homepage")
    public void navigateToHomepage() {
        loginPage.driver.get("https://epin.az/");
        loginPage.driver.manage().window().maximize();
        loginPage.waitForPageLoad();
        ExtentManager.getTest().log(Status.INFO,"The user navigates to the homepage");
    }

    @When("The user clicks on the login button")
    public void clickingOnLoginButton() {
        loginPage.clickLoginButton();
        loginPage.waitForPageLoad();
        ExtentManager.getTest().log(Status.INFO,"The user clicks on the login button");
    }

    @Then("The user enters {string} and {string}")
    public void enterCredentials(String email, String password) {
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        ExtentManager.getTest().log(Status.INFO, "The user enters {string} and {string}");
    }
    @And("Clicks on the Daxil ol button")
    public void clickingOnSubmit() {
        loginPage.clickSubmitButton();
        loginPage.waitForPageLoad();
        ExtentManager.getTest().log(Status.INFO,"Clicks on the Daxil ol button");
    }
    @And("Click and close the message shown by the admin")
    public void closingMessageShown() {
        loginPage.clickCloseButton();
        loginPage.waitForPageLoad();
        ExtentManager.getTest().log(Status.INFO,"Click and close the message shown by the admin");
    }
    @And("Go to homepage click")
    public void goToHomepage() {
        loginPage.clickHomePage();
        ExtentManager.getTest().log(Status.INFO, " Go to homepage click");

    }

}