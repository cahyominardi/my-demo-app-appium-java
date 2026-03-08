package stepdefinitions;
import io.cucumber.java.en.*;
import pages.ReviewOrderPage;

public class ReviewOrderSteps {

    public ReviewOrderSteps() {

    }

    @And("Review Order Page is displayed")
    public void reviewOrderPageIsDisplayed() {
        ReviewOrderPage reviewOrderPage = new ReviewOrderPage();
        reviewOrderPage.reviewOrderPageIsDisplayed();
    }

    @And("The user clicks Place Order button")
    public void clickPlaceOrderButton() {
        ReviewOrderPage reviewOrderPage = new ReviewOrderPage();
        reviewOrderPage.clickReviewOrderButton();
    }
}
