package stepdefinitions;
import io.cucumber.java.en.*;
import pages.ProductDetailsPage;

public class ProductDetailsSteps {

    public ProductDetailsSteps() {

    }

    @And("Product Details page is displayed")
    public void productDetailsPageIsDisplayed() {
        ProductDetailsPage productDetailsPage = new ProductDetailsPage();
        productDetailsPage.productDetailsPageIsDisplayed();
    }

    @And("The user selects blue color")
    public void selectBlueColor() {
        ProductDetailsPage productDetailsPage = new ProductDetailsPage();
        productDetailsPage.selectBlueColor();
    }

    @And("The user clicks add quantity")
    public void clickAddQuantity() {
        ProductDetailsPage productDetailsPage = new ProductDetailsPage();
        productDetailsPage.addQuantity(1);
    }

    @And("The user clicks add to cart button")
    public void clickAddToCart() {
        ProductDetailsPage productDetailsPage = new ProductDetailsPage();
        productDetailsPage.clickAddToCart();
    }

    @And("The user clicks Cart menu")
    public void clickCartMenu() {
        ProductDetailsPage productDetailsPage = new ProductDetailsPage();
        productDetailsPage.clickCartMenu();
    }
}
