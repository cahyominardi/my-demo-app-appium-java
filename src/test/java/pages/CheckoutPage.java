package pages;

import hooks.Hooks;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    public void checkoutPageIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement productDetailsPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/checkoutTitleTV")));
        Assert.assertTrue(productDetailsPage.isDisplayed());
    }

    public void inputShippingAddress(String fullName, String addressLine1, String city, String zipCode, String country) {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/fullNameET")).sendKeys(fullName);
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/address1ET")).sendKeys(addressLine1);
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/cityET")).sendKeys(city);
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/zipET")).sendKeys(zipCode);
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/countryET")).sendKeys(country);
        System.out.println("Shipping Address are entered");
    }

    public void clickContinueToPaymentButton() {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/paymentBtn")).click();
        System.out.println("Continue To Payment button is clicked");
    }
}
