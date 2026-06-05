package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import utils.DriverManager;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final String checkoutUrl = ConfigReader.getProperty("base.url") + "/checkout";

    private By productNamesInCart = By.cssSelector("#cartList li h6");
    private By removeButtons = By.cssSelector("button[onclick^='removeItem']");
    private By cartItems = By.cssSelector(".cart-item");
    private By submitButton = By.cssSelector("button[type='submit']");

    public CheckoutPage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigateTo() {
        driver.get(checkoutUrl);
        wait.until(ExpectedConditions.presenceOfElementLocated(submitButton));
    }

    public List<String> getProductNamesInCart() {
        List<WebElement> itemElements = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(productNamesInCart)
        );

        List<String> productNames = new ArrayList<>();
        for (WebElement element : itemElements) {
            productNames.add(element.getText());
        }
        return productNames;
    }

    public List<String> getNormalizedProductNamesInCart() {
        List<String> names = getProductNamesInCart();
        List<String> normalizedNames = new ArrayList<>();
        for (String name : names) {
            normalizedNames.add(name.replace("'", ""));
        }
        return normalizedNames;
    }

    public void clearCart() {
        try {
            driver.get(checkoutUrl);
            wait.until(ExpectedConditions.presenceOfElementLocated(removeButtons));

            List<WebElement> items = driver.findElements(cartItems);
            while (!items.isEmpty()) {
                WebElement firstRemoveButton = wait.until(
                        ExpectedConditions.elementToBeClickable(removeButtons)
                );

                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstRemoveButton);
                wait.until(ExpectedConditions.stalenessOf(items.get(0)));

                items = driver.findElements(cartItems);
            }
            System.out.println("Kundvagnen har rensats framgångsrikt.");
        } catch (Exception e) {
            System.out.println("Kundvagnen kunde inte rensas: " + e.getMessage());
        }
    }
}