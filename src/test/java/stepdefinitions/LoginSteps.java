package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.en.*;
import pages.LoginPage;
import static utils.GlobalVariables.*;

public class LoginSteps {

    public LoginSteps() {

    }

    @Given("The user navigates to My Demo App")
    public void navigateToApp() {
        // Hooks.driver is already initialized and ready to use

        System.out.println("App is open: " + Hooks.driver.getSessionId());
    }

    @When("The user clicks Hamburger button on the top left side")
    public void userClicksHamburgerButton() {
        LoginPage loginPage = new LoginPage();
        loginPage.clickHamburger();
    }

    @And("The user clicks Log in")
    public void userClicksLoginLink() {
        LoginPage loginPage = new LoginPage();
        loginPage.clickLoginLink();
    }

    @And("The user input Username and Password")
    public void fillInUsernameAndPassword() {
        LoginPage loginPage = new LoginPage();
        loginPage.inputUsernameAndPassword(username, password);
    }

    @And("The user clicks Login button")
    public void userClicksLoginButton() {
        LoginPage loginPage = new LoginPage();
        loginPage.clickLoginButton();
    }

    @Then("Login successful")
    public void loginSuccessful() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginSuccessful();
    }
}