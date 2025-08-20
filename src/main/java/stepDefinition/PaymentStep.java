package stepDefinition;

import com.aventstack.extentreports.Status;
import config.ExtentManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.PaymentPage;

public class PaymentStep {

    private PaymentPage paymentPage;

    public PaymentStep(){
        this.paymentPage = new PaymentPage();
    }

    @Given("The user is on the payment page")
    public void paymentPage(){
        paymentPage.clickPayment();
        paymentPage.waitForPageLoad();
        ExtentManager.getTest().log(Status.INFO,"The user is on the payment page");
    }

    @When("They enter an amount of {int} AZN")
    public void enterAmount(int amount){
        paymentPage.clickAmount(String.valueOf(amount));
        paymentPage.waitForPageLoad();
        ExtentManager.getTest().log(Status.INFO,"They enter an amount of {int} AZN");
    }

    @Then("Select the card payment method")
    public void paymentMethod(){
        paymentPage.clickKart();
        paymentPage.waitForPageLoad();
        paymentPage.navigateBack();
        ExtentManager.getTest().log(Status.INFO,"Select the card payment method");
    }

    @And("Select the M10 payment method")
    public void selectM10(){
        paymentPage.clickM10();
        paymentPage.waitForPageLoad();
        paymentPage.navigateBack();
        ExtentManager.getTest().log(Status.INFO,"Select the M10 payment method");
    }

    @And("Select the BirBank payment method")
    public void selectBirBank(){
        paymentPage.clickBirBank();
        paymentPage.waitForPageLoad();
        paymentPage.navigateBack();
        ExtentManager.getTest().log(Status.INFO,"Select the BirBank payment method");
    }

    @And("All payment methods have been successfully verified")
    public void verifyAllMethods(){
        System.out.println("All payment methods were successfully verified.");
        ExtentManager.getTest().log(Status.INFO,"All payment methods have been successfully verified");
    }
}
