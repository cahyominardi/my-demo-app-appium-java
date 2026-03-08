package stepdefinitions;
import io.cucumber.java.en.*;
import pages.CartPage;

public class CartSteps {

    public CartSteps() {

    }

    @And("Cart Page is displayed")
    public void cartPageIsDisplayed() {
        CartPage cartPage = new CartPage();
        cartPage.cartPageIsDisplayed();
    }

    @And("The user clicks Proceed To Checkout button")
    public void clickProceedToCheckoutButton() {
        CartPage cartPage = new CartPage();
        cartPage.clickProceedToCheckoutButton();
    }
}
