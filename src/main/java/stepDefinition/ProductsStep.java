package stepDefinition;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductsPage;

public class ProductsStep {

    private ProductsPage productsPage;

    public ProductsStep() {
        this.productsPage = new ProductsPage();
    }
@Given(" The user is on the homepage")
    public void userGoToHomepage() {
        productsPage.cilckHomePages();
        productsPage.waitForPageLoad();
    ExtentManager.getTest().log(Status.INFO,"The user is on the homepage");

}
@When("The user clicks on Məhsullar menu")
    public void userClicksOnMahsullarMenu() {
        productsPage.cilckProductsCategory();
        productsPage.waitForPageLoad();
    ExtentManager.getTest().log(Status.INFO,"The user clicks on Məhsullar menu");
}
@Then("The user looks at ChatGPT product")
    public void userLooksAtChatGptProduct() {
        productsPage.cilckChatGptCilck();
        productsPage.waitForPageLoad();
    ExtentManager.getTest().log(Status.INFO,"The user looks at ChatGPT product");
}
@And("User navigates back")
    public void userNavigatesBack() {
        productsPage.navigateBack();
        productsPage.waitForPageLoad();
    ExtentManager.getTest().log(Status.INFO,"User navigates back");
}
@And("The user views Amazon Prime Video product")
    public void userViewsAmazonPrimeVideoProduct() {
        productsPage.cilckAmazonPrimeVideoCilck();
        productsPage.waitForPageLoad();
        ExtentManager.getTest().log(Status.INFO,"The user views Amazon Prime Video product");
}

}

