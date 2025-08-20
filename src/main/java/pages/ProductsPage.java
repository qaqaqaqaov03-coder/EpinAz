package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductsPage extends BasePage {

    public ProductsPage() {
    }

    @FindBy(xpath ="//header//a[@href='/']" )
    private WebElement homePages;

    @FindBy(xpath = "//a[@href='/games']//span[normalize-space()='Məhsullar']")
    private WebElement productsCategory;

    @FindBy(xpath = "//a[@href='/games/chatgpt']//h3[normalize-space()='ChatGpt']")
    private WebElement chatGptCilck;

    @FindBy(xpath = "//h3[normalize-space()='Amazon Prime Video']")
    private WebElement amazonPrimeVideoCilck;

    public void cilckHomePages() {
        homePages.click();
    }
    public void cilckProductsCategory() {
       waitAndClick(productsCategory);
    }
    public void cilckChatGptCilck() {
        waitAndClick(chatGptCilck);
    }
    public void cilckAmazonPrimeVideoCilck() {
        waitAndClick(amazonPrimeVideoCilck);
    }
    public void navigateBack() {
        driver.navigate().back();
    }

}
