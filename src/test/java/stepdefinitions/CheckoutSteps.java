package stepdefinitions;
import io.cucumber.java.en.*;
import pages.CheckoutPage;
import static utils.GlobalVariables.*;

public class CheckoutSteps {

    public CheckoutSteps() {

    }

    @And("Checkout Page is displayed")
    public void checkoutPageIsDisplayed() {
        CheckoutPage checkoutPage = new CheckoutPage();
        checkoutPage.checkoutPageIsDisplayed();
    }

    @And("The user input Shipping Address")
    public void fillInShippingAddress() {
        CheckoutPage checkoutPage = new CheckoutPage();
        checkoutPage.inputShippingAddress(fullName, addressLine1, city, zipCode, country);
    }

    @And("The user clicks Continue to Payment button")
    public void clickContinueToPaymentButton() {
        CheckoutPage checkoutPage = new CheckoutPage();
        checkoutPage.clickContinueToPaymentButton();
    }
}
