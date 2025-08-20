package pages;

import config.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class BasePage {
    public WebDriver driver;
    public JavascriptExecutor js;
    private String mainWindowHandle;

    public BasePage() {
        this.driver = DriverManager.getChromeDriver();
        this.js = (JavascriptExecutor) driver;
        this.mainWindowHandle = driver.getWindowHandle();
        PageFactory.initElements(driver, this);
    }

    public void waitAndSendKeys(WebElement element, String text) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(element));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
            element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
            element.sendKeys(Keys.BACK_SPACE);
            element.sendKeys(text);
        } catch (RuntimeException e) {
            System.out.println("Element tapılmadı və ya doldurula bilmədi: " + e.getMessage());
            throw e;
        }
    }

    public void fillFieldAndEnter(WebElement element, String text) {
        element.clear();
        element.sendKeys(text);
        element.sendKeys(Keys.RETURN);
    }
    public void waitAndClick(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(element));
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
            try {
                element.click();
            } catch (ElementClickInterceptedException ex) {

                js.executeScript("arguments[0].click();", element);
            }
        } catch (RuntimeException e) {
            System.out.println("Element not found/clickable: " + e.getMessage());
            throw e;
        }
    }

    public void waitUntilAtLeastOne(By itemsLocator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(driver -> driver.findElements(itemsLocator).size() > 0);
    }


    public void scrollToElement(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(element));
            js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
        } catch (Exception e) {
            throw e;
        }
    }

    public void switchToNewTab() {
        Set<String> windowHandles = driver.getWindowHandles();
        for (String handle : windowHandles) {
            if (!handle.equals(mainWindowHandle)) {
                driver.switchTo().window(handle);  // Yeni pəncərəyə keçid
                return;
            }
        }
        throw new RuntimeException("Yeni sekme bulunamadı!");
    }

    public void switchToOriginalTab() {
        driver.switchTo().window(mainWindowHandle);  // Əsas pəncərəyə qayıt
    }


    public void closeNewTabAndReturn() {
        Set<String> windowHandles = driver.getWindowHandles();
        for (String handle : windowHandles) {
            if (!handle.equals(mainWindowHandle)) {
                driver.switchTo().window(handle);
                driver.close();
                driver.switchTo().window(mainWindowHandle);
                return;
            }
        }
        throw new RuntimeException("Yeni sekme bulunamadı!");
    }


    public void scrollToBottom() {
        js.executeScript("window.scrollTo(20, document.body.scrollHeight);");
    }

    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                webDriver -> ((JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState").equals("complete"));
    }


    public void closeBrowser() {
        DriverManager.quitDriver();  //
    }

    public void switchToNewTabAndCloseOriginal() {
        String originalHandle = driver.getWindowHandle();
        Set<String> allHandles = driver.getWindowHandles();

        if (allHandles.size() > 1) {
            for (String handle : allHandles) {
                if (!handle.equals(originalHandle)) {
                    driver.switchTo().window(handle);

                    driver.switchTo().window(originalHandle).close();

                    driver.switchTo().window(handle);
                    break;
                }
            }
        } else {
            System.out.println("Yeni tab tapılmadı!");
        }
    }

    public String waitAndGetText(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(element));
            return element.getText();
        } catch (RuntimeException e) {
            System.out.println("Element not found or not visible: " + e.getMessage());
            return null;
        }


    }

}