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
import java.util.List;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final String productsUrl = ConfigReader.getProperty("base.url") + "/products";

    // Locators
    private By productCard = By.cssSelector("main .col .card");
    private By productName = By.cssSelector(".card-title");
    private By addToCartButton = By.cssSelector("button.btn-primary");
    private By cartCount = By.cssSelector("#buttonSize");

    private By searchInput = By.cssSelector("input[type='search'], input[placeholder*='Search']");
    private By productPrice = By.cssSelector(".card-text");


    public ProductPage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigateTo() {
        driver.get(productsUrl);
        wait.until(ExpectedConditions.presenceOfElementLocated(productCard));
    }

    public void addProductToCart(String productNameText) {
        List<WebElement> products = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(productCard));

        for (WebElement product : products) {
            String name = product.findElement(this.productName).getText();

            if (name.equals(productNameText)) {
                WebElement button = product.findElement(addToCartButton);

                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView({block: 'center'});", button);
                wait.until(ExpectedConditions.elementToBeClickable(button));
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

                wait.until(ExpectedConditions.attributeToBeNotEmpty(
                        driver.findElement(cartCount), "textContent"));
                return;
            }
        }
        throw new RuntimeException("The product was not found: " + productNameText);
    }

    public String getCartCount() {
        WebElement countElement = wait.until(
                ExpectedConditions.presenceOfElementLocated(cartCount));
        return countElement.getText();
    }

    public int getCartCountAsInt() {
        String text = getCartCount();
        String numberOnly = text.replaceAll("[^0-9]", "");
        return Integer.parseInt(numberOnly);
    }

    public int getProductCount() {
        wait.until(ExpectedConditions.presenceOfElementLocated(productCard));
        List<WebElement> elementList = driver.findElements(productCard);
        return elementList.size();
    }

    public void searchForProduct(String searchText) {
        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        search.clear();
        search.sendKeys(searchText);

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(productCard,0));
    }

    public int getPriceForProductAsInt(String productNameText) {
        String searchTerm = productNameText.toLowerCase().trim();

        List<WebElement> products = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(productCard));

        for (WebElement product : products) {
            String name = product.findElement(productName).getText().trim();

            if (name.toLowerCase().contains(searchTerm)) {
                String priceText = product.findElement(productPrice).getText().trim();
                String digits = priceText.replaceAll("[^0-9]", "");

                if (digits.isEmpty()) {
                    throw new RuntimeException("Price found but could not parse digits: " + priceText);
                }
                return Integer.parseInt(digits);
            }
        }
        throw new RuntimeException("The product was not found: " + searchTerm);
    }
}