package stepdefinitions;
import io.cucumber.java.en.*;
import pages.IssuancePage;

public class IssuanceSteps {

    public IssuanceSteps() {

    }

    @And("Issuance Page is displayed")
    public void issuancePageIsDisplayed() {
        IssuancePage issuancePage = new IssuancePage();
        issuancePage.issuancePageIsDisplayed();
    }

    @And("Purchase successful")
    public void assertPurchaseSuccessful() {
        IssuancePage issuancePage = new IssuancePage();
        issuancePage.assertPurchaseSuccessful();
    }
}
