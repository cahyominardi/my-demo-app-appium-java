package pages;

import hooks.Hooks;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentPage {

    public void paymentPageIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement productDetailsPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/enterPaymentTitleTV")));
        Assert.assertTrue(productDetailsPage.isDisplayed());
    }

    public void inputPaymentDetails(String fullName, String cardNumber, String expirationDate, String securityCode) {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/nameET")).sendKeys(fullName);
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/cardNumberET")).sendKeys(cardNumber);
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/expirationDateET")).sendKeys(expirationDate);
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/securityCodeET")).sendKeys(securityCode);
        System.out.println("Payment Details are entered");
    }

    public void clickReviewOrderButton() {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/paymentBtn")).click();
        System.out.println("Review Order button is clicked");
    }
}
