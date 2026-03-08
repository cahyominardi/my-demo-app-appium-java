package pages;

import hooks.Hooks;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class IssuancePage {

    public void issuancePageIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement productDetailsPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/completeTV")));
        Assert.assertTrue(productDetailsPage.isDisplayed());
    }

    public void assertPurchaseSuccessful() {
        Assert.assertTrue(Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/thankYouTV")).isDisplayed());
    }
}
