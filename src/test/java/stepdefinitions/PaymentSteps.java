package stepdefinitions;
import io.cucumber.java.en.*;
import pages.PaymentPage;

import static utils.GlobalVariables.*;

public class PaymentSteps {

    public PaymentSteps() {

    }

    @And("Payment Page is displayed")
    public void paymentPageIsDisplayed() {
        PaymentPage paymentPage = new PaymentPage();
        paymentPage.paymentPageIsDisplayed();
    }

    @And("The user input Payment Details")
    public void fillInPaymentDetails() {
        PaymentPage paymentPage = new PaymentPage();
        paymentPage.inputPaymentDetails(fullName, cardNumber, expirationDate, securityCode);
    }

    @And("The user clicks Review Order button")
    public void clickReviewOrderButton() {
        PaymentPage paymentPage = new PaymentPage();
        paymentPage.clickReviewOrderButton();
    }
}
