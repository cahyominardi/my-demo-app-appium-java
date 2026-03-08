package pages;

import hooks.Hooks;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ReviewOrderPage {

    public void reviewOrderPageIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement productDetailsPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/checkoutTitleTV")));
        Assert.assertTrue(productDetailsPage.isDisplayed());
    }

    public void clickReviewOrderButton() {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/paymentBtn")).click();
        System.out.println("Review Order button is clicked");
    }
}
