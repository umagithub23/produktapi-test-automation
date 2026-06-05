package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import utils.DriverManager;
import java.time.Duration;

public class LandingPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By mainHeading = By.xpath("//h2[contains(text(), 'This shop is all you need')]");
    private final By allProductsButton = By.xpath("//button[normalize-space()='All products']");
    private final By shopTab = By.cssSelector("a.nav-link[href='/products']");
    private final By aboutTab = By.cssSelector("a.nav-link[href='/about']");
    private final By checkoutTab = By.cssSelector("a.nav-link[href='/checkout']");

    public LandingPage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigateTo() {
        String baseUrl = ConfigReader.getProperty("base.url");
        driver.get(baseUrl);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isPageLoaded() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(mainHeading));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickAllProducts() {
        WebElement buttonElement = wait.until(ExpectedConditions.elementToBeClickable(allProductsButton));
        buttonElement.click();
    }

    public void clickShopTab() {
        WebElement shopElement = wait.until(ExpectedConditions.elementToBeClickable(shopTab));
        shopElement.click();
    }

    public void clickAboutTab() {
        WebElement aboutElement = wait.until(ExpectedConditions.elementToBeClickable(aboutTab));
        aboutElement.click();
    }

    public void clickCheckoutTab() {
        WebElement checkoutElement = wait.until(ExpectedConditions.elementToBeClickable(checkoutTab));
        checkoutElement.click();
    }
}