package stepDefinition;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ConditionsPage;

public class ConditionsStep {

    private ConditionsPage conditionsPage;

    public ConditionsStep() {
        this.conditionsPage = new ConditionsPage();
    }

    @Given("The user go to the homepage")
    public void userHomepage() {
        conditionsPage.clickHomePage();
        conditionsPage.waitForPageLoad();
        ExtentManager.getTest().log(Status.INFO,  "The user navigates to the homepage");
    }
    @When("The user clicks on the terms and conditions section")
    public void userClicksConditions() {
        conditionsPage.clickToCondition();
        conditionsPage.waitForPageLoad();
        ExtentManager.getTest().log(Status.INFO,"The user clicks on the terms and conditions section");
    }

    @Then("The user agrees to the terms and conditions")
    public void userAgreeToConditions() {
        conditionsPage.scrollToElement(conditionsPage.agreeButton);
        conditionsPage.clickAgreeButton();
        ExtentManager.getTest().log(Status.INFO,"The user agrees to the terms and conditions");
    }

}
