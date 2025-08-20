package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class SearchPage extends BasePage {

public SearchPage() {
}
@FindBy (xpath ="//header//a[@href='/']" )
    private WebElement homePage;

    @FindBy(xpath = "//input[@type='text' and @placeholder='Yüz minlərlə məhsul içində axtar...']")
    private WebElement searchInput;


@FindBy (xpath = "//h5[normalize-space()='TikTok jeton']")
    private WebElement clickResultingProduct;

@FindBy (xpath = "//h3[@data-v-2315fa5f and text()='TikTok 350 Jeton']")
    private WebElement clickProductTitle;

public void clickHomePage() {
    homePage.click();
}

public void clickSearchInput(String productName) {
    waitAndClick(searchInput);
    searchInput.clear();
    searchInput.sendKeys(productName);
}


    public void clickProduct(){
        try {
            Actions actions = new Actions(driver);
            actions.scrollByAmount(0, 700).perform();
        } catch (Exception e) {
            System.out.println("Scroll mümkün olmadı: " + e.getMessage());
        }        waitAndClick(clickResultingProduct);

    }

    public void clickProductTitle() {
        try {
            Actions actions = new Actions(driver);
            actions.scrollByAmount(0, 700).perform();
        } catch (Exception e) {
            System.out.println("Scroll mümkün olmadı: " + e.getMessage());
        }
        waitAndClick(clickProductTitle);

    }



}











