package pages;
import hooks.Hooks;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailsPage {

    public void productDetailsPageIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement productDetailsPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/productTV")));
        Assert.assertTrue(productDetailsPage.isDisplayed());
    }

    public void selectBlueColor() {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/colorIV")).click();
        System.out.println("Blue variant is selected");
    }

    public void addQuantity(Integer numOfQuantity) {
        for (int i = 0 ; i < numOfQuantity ; i++) {
            Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/plusIV")).click();
        }
        System.out.println("Quantity added");
    }

    public void clickAddToCart() {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/cartBt")).click();
        System.out.println("Add to cart button is clicked");
    }

    public void clickCartMenu() {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/cartIV")).click();
        System.out.println("Cart Menu is clicked");
    }
}
