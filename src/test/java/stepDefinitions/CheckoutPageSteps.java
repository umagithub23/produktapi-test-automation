package stepDefinitions;

import io.cucumber.java.en.Then;
import pages.CheckoutPage;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class CheckoutPageSteps {
    private final CheckoutPage checkoutPage;
    private final ProductPageSteps productPageSteps;

    public CheckoutPageSteps(ProductPageSteps productPageSteps) {
        this.checkoutPage = new CheckoutPage();
        this.productPageSteps = productPageSteps;
    }

    @Then("all added products should be visible in the cart")
    public void verifyProductsInCart() {
        checkoutPage.navigateTo();

        List<String> actualProducts = checkoutPage.getNormalizedProductNamesInCart();
        List<String> addedProducts = productPageSteps.getAddedProducts();
        List<String> normalizedExpected = new ArrayList<>();
        for (String name : addedProducts) {
            normalizedExpected.add(name.replace("'", ""));
        }

        assertEquals("Products in cart don't match!", normalizedExpected, actualProducts);
        System.out.println("Verified products in cart: " + actualProducts);
    }
}