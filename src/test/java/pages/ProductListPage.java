package pages;

import hooks.Hooks;
import io.cucumber.messages.types.Hook;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductListPage {

    public void productListPageIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement productDetailsPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/mTvTitle")));
        Assert.assertTrue(productDetailsPage.isDisplayed());
    }

    public void selectProduct() {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/productIV")).click();
        System.out.println("Product card is clicked");
    }

    public void clickSortingIcon() {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/sortIV")).click();
        System.out.println("Sorting Icon is clicked");
        sortingModalIsDisplayed();
    }

    private void sortingModalIsDisplayed() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement sortingModal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/sortTV")));
        Assert.assertTrue(sortingModal.isDisplayed());
    }

    public void clickSortByNameDescending() {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/nameDesCL")).click();
        System.out.println("Sort by name descending is clicked");
    }

    public void clickSortByCheapestPrice() {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/priceAscCL")).click();
        System.out.println("Sort by cheapest price is clicked");
    }

    public void assertSortByNameDescending() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement productName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/titleTV")));
        Assert.assertTrue(productName.isDisplayed());

        List<WebElement> productElements = Hooks.driver.findElements(By.id("com.saucelabs.mydemoapp.android:id/titleTV"));

        List<String> actualProductNames = new ArrayList<>();
        for (WebElement element : productElements) {
            actualProductNames.add(element.getText());
        }

        List<String> expectedProductNames = new ArrayList<>(actualProductNames);
        expectedProductNames.sort(Collections.reverseOrder());

        Assert.assertEquals("The product list is NOT sorted in descending order!", expectedProductNames, actualProductNames);
    }

    public void assertSortByCheapestPrice() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement productName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/priceTV")));
        Assert.assertTrue(productName.isDisplayed());

        List<WebElement> priceElements = Hooks.driver.findElements(By.id("com.saucelabs.mydemoapp.android:id/priceTV"));

        List<Double> actualPrices = new ArrayList<>();
        for (WebElement element : priceElements) {
            String rawPrice = element.getText();
            Double priceValue = Double.parseDouble(rawPrice.replace("$", ""));
            actualPrices.add(priceValue);
        }

        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);

        Assert.assertEquals("The products are not sorted by cheapest price!", expectedPrices, actualPrices);
    }
}
