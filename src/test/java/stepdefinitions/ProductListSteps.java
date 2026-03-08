package stepdefinitions;
import io.cucumber.java.en.*;
import pages.ProductListPage;

public class ProductListSteps {

    public ProductListSteps() {

    }

    @And("Product List Page is displayed")
    public void productListPageIsDisplayed() {
        ProductListPage productListPage = new ProductListPage();
        productListPage.productListPageIsDisplayed();
    }

    @And("The user selects product")
    public void clickProductCard() {
        ProductListPage productListPage = new ProductListPage();
        productListPage.selectProduct();
    }

    @When("The user clicks sorting icon")
    public void clickSortingIcon() {
        ProductListPage productListPage = new ProductListPage();
        productListPage.clickSortingIcon();
    }

    @And("The user selects sort by name descending")
    public void selectSortByNameDescending() {
        ProductListPage productListPage = new ProductListPage();
        productListPage.clickSortByNameDescending();
    }

    @And("The user selects sort by cheapest price")
    public void selectSortByCheapestPrice() {
        ProductListPage productListPage = new ProductListPage();
        productListPage.clickSortByCheapestPrice();
    }

    @Then("The product list is sorted by name descending")
    public void assertSortingByNameDescending() {
        ProductListPage productListPage = new ProductListPage();
        productListPage.assertSortByNameDescending();
    }

    @Then("The product list is sorted by cheapest price")
    public void assertSortingByCheapestPrice() {
        ProductListPage productListPage = new ProductListPage();
        productListPage.assertSortByCheapestPrice();
    }
}
