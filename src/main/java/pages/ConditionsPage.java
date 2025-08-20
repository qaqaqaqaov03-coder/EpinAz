package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ConditionsPage extends BasePage {

    public ConditionsPage() {
    }

    @FindBy (xpath ="//header//a[@href='/']" )
    private WebElement homePage;


    @FindBy(xpath = "//a[@href='/rules']//span[contains(text(),'Şərtlər')]")
    public WebElement conditionClick;

    @FindBy(xpath = "//button[@class='agree-button' and normalize-space()='Anladım']")
    public WebElement agreeButton;

    public void clickHomePage() {
        homePage.click();
    }
    public void clickToCondition() {
        waitAndClick(conditionClick);
    }
    public void clickAgreeButton() {
        waitAndClick(agreeButton);
    }
}

