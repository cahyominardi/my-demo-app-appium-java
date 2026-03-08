package pages;

import hooks.Hooks;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

    public void cartPageIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement productDetailsPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/productTV")));
        Assert.assertTrue(productDetailsPage.isDisplayed());
    }

    public void clickProceedToCheckoutButton() {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/cartBt")).click();
        System.out.println("Proceed To Checkout button is clicked");
    }
}
