package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PaymentPage extends BasePage {
  public PaymentPage() {

  }

  @FindBy(xpath = "//span[@class='nav-text' and text()='Ödəniş']")
    private WebElement paymentClick;

  @FindBy(xpath = "//input[@class='amount-field']")
    private WebElement amountClick;

  @FindBy(xpath = "//h4[@class='method-name' and text()='Kart']")
    private WebElement kartClick;

  @FindBy(xpath = "//h4[@class='method-name' and text()='M10']")
    private WebElement m10Click;

  @FindBy(xpath = "//h4[@class='method-name' and text()='BirBank']")
    private WebElement birBankClick;

  public void clickPayment() {
      waitAndClick(paymentClick);
  }
  public void clickAmount(String amount) {
      waitAndClick(amountClick);
      amountClick.clear();
      amountClick.sendKeys(amount);
  }

  public void clickKart() {
      waitAndClick(kartClick);
  }
  public void clickM10() {
      waitAndClick(m10Click);
  }
  public void clickBirBank() {
      waitAndClick(birBankClick);
  }

    public void navigateBack() {
        driver.navigate().back();
    }

}
