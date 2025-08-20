package stepDefinition;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SearchPage;

public class SearchStep {
    private SearchPage searchPage;

    public SearchStep() {
        this.searchPage = new SearchPage();
    }

    @Given("The user is on the homepage")
    public void userClickhomepage() {
        searchPage.clickHomePage();
        searchPage.waitForPageLoad();
        ExtentManager.getTest().log(Status.INFO,"The user is on the homepage");

    }
    @When("The User clicks on search bar and user types {string} instead of search")
    public void userClickSearchBar(String keyword) {
        searchPage.clickSearchInput(keyword);
        searchPage.waitForPageLoad();
        ExtentManager.getTest().log(Status.INFO,"The User clicks on search bar and user types {string} instead of search");

    }
    @Then("Click on the product that appears in the search results")
    public void clickOnSearchResults() {
        searchPage.clickProduct();
        ExtentManager.getTest().log(Status.INFO,"Click on the product that appears in the search results");

    }
    @And("350 jeton product click")
    public void jetonProductClick() {
        searchPage.clickProductTitle();
        ExtentManager.getTest().log(Status.INFO,"350 jeton product click");

    }





}
