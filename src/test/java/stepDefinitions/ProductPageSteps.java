package stepDefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import pages.ProductPage;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ProductPageSteps {
    private ProductPage productPage;
    private List<String> addedProducts = new ArrayList<>();

    public ProductPageSteps() {
        productPage = new ProductPage();
    }

    @Given("the user is on the product page")
    public void navigateToProductPage() {
        productPage.navigateTo();
    }

    @When("the user adds {string} to the cart")
    public void addProductToCart(String productName) {
        productPage.addProductToCart(productName);
        addedProducts.add(productName);
    }

    @When("the user adds same {string} to the cart")
    public void addSameProductToCart(String productName) {
        productPage.addProductToCart(productName);
        addedProducts.add(productName);
    }

    @When("the user adds the following products to the cart:")
    public void addMultipleProductsToCart(DataTable dataTable) {
        List<String> products = dataTable.asList();
        for (String product : products) {
            productPage.addProductToCart(product);
            addedProducts.add(product);
        }
    }

    @Then("the cart icon should display total count {int}")
    public void verifyCartCount(int expected) {
        int actual = productPage.getCartCountAsInt();
        assertEquals("Cart count mismatch!", expected, actual);
    }

    @When("the user types {string} in the search bar")
    public void the_user_types_in_the_search_bar(String searchText) {
        productPage.searchForProduct(searchText);
    }

    @Then("the user can see the product price")
    public void the_user_can_see_the_product_price() {
        String productName = "WD 2TB Elements Portable External Hard Drive - USB 3.0";

        int price = productPage.getPriceForProductAsInt(productName);
        assertTrue("Product price should be visible to the user", price > 0);
    }

    public List<String> getAddedProducts() {
        return addedProducts;
    }
}