package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{


    public LoginPage() {
    }

    @FindBy(xpath = "//i[@class='fa-light fa-sign-in' and @data-v-5a00fb47]")
    private WebElement loginButton;



    @FindBy(id = "email")
    private WebElement emailInput;



    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(xpath = "//i[@class='fas fa-sign-in-alt' and @data-v-43a4787b]")
    private WebElement submitButton;

    @FindBy(xpath = "//jdiv[@id='jivo_close_button']")
    private WebElement closeButton;

    @FindBy(xpath = "//a[@href='/' and @class='nuxt-link-active']/img[@class='w-100' and contains(@src, 'qhVnYBntf28aWoGT4JBx7l65e4xseQN57jvwkhWw')]")
    private WebElement homePage;

    public void clickLoginButton() {

        loginButton.click();
    }

    public void enterEmail(String email) {
        waitAndClick(emailInput);
        waitAndSendKeys(emailInput, email);
    }

    public void enterPassword(String password) {
        passwordInput.sendKeys(password);
    }

    public void clickSubmitButton() {

        submitButton.click();
    }
    public void clickCloseButton() {

        closeButton.click();
    }
    public void clickHomePage() {
        homePage.click();
    }
}