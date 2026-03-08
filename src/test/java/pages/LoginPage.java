package pages;

import hooks.Hooks;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LoginPage {

    public void clickHamburger() {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/menuIV")).click();
        System.out.println("Hamburger button is clicked");
    }

    public void clickLoginLink() {
        List<WebElement> menuItems = Hooks.driver.findElements(By.id("com.saucelabs.mydemoapp.android:id/itemTV"));
        if (menuItems.size() >= 10) {
            menuItems.get(10).click();
            System.out.println("Login menu is clicked");
        } else {
            System.out.println("The list doesn't have 10 items!");
        }
    }

    public void inputUsernameAndPassword(String username, String password) {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/nameET")).sendKeys(username);
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/passwordET")).sendKeys(password);
        System.out.println("Username and Password are entered");
    }

    public void clickLoginButton() {
        Hooks.driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/loginBtn")).click();
        System.out.println("Login button is clicked");
    }

    public void loginSuccessful() {
        WebDriverWait wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(10));
        WebElement homepage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/mTvTitle")));
        Assert.assertTrue(homepage.isDisplayed());
    }
}
