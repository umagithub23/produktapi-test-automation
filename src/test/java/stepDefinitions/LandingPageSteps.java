package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LandingPage;
import pages.ProductPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LandingPageSteps {
    private LandingPage landingPage;
    private ProductPage productPage;

    public LandingPageSteps() {
        landingPage = new LandingPage();
        productPage = new ProductPage();
    }

    @Given("I navigate to the landing page")
    public void iNavigateToTheLandingPage() {
        landingPage.navigateTo();
        assertTrue(landingPage.isPageLoaded(), "The page should load");
        System.out.println("Landing page loaded successfully");
    }

    @Given("user is on the webshop home page")
    public void userIsOnTheWebshopHomePage() {
        landingPage.navigateTo();
        assertTrue(landingPage.isPageLoaded(), "The page should load");
    }

    @Then("I should see the landing page URL")
    public void iShouldSeeTheLandingPageURL() {
        String currentUrl = landingPage.getCurrentUrl();
        assertTrue(currentUrl.contains("webshop-agil-testautomatiserare.netlify.app"));
        System.out.println("Successfully reached: " + currentUrl);
    }

    @When("I click all products button")
    public void iClickAllProductsButton() {
        landingPage.clickAllProducts();
        System.out.println("Clicked All Products Button");
    }

    @Then("All products are displayed in product page")
    public void allProductsAreDisplayed() {
        int expectedProductCount = 20;
        assertEquals(expectedProductCount, productPage.getProductCount());
        System.out.println("Verified all products are displayed");
    }

    @When("user clicks on Shop tab")
    public void userClicksOnShopTab() {
        landingPage.clickShopTab();
    }

    @Then("user should be on Shop page")
    public void userShouldBeOnShopPage() {
        String currentUrl = landingPage.getCurrentUrl();
        assertTrue(currentUrl.contains("/products"), "Not on Shop page");
    }

    @When("user clicks on About tab")
    public void userClicksOnAboutTab() {
        landingPage.clickAboutTab();
    }

    @Then("user should be on About page")
    public void userShouldBeOnAboutPage() {
        String currentUrl = landingPage.getCurrentUrl();
        assertTrue(currentUrl.contains("/about"), "Not on About page");
    }

    @When("user clicks on Checkout tab")
    public void userClicksOnCheckoutTab() {
        landingPage.clickCheckoutTab();
    }

    @Then("user should be on Checkout page")
    public void userShouldBeOnCheckoutPage() {
        String currentUrl = landingPage.getCurrentUrl();
        assertTrue(currentUrl.contains("/checkout"), "Not on Checkout page");
    }
}