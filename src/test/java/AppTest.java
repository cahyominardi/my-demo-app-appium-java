import hooks.Hooks;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AppTest {

    static AndroidDriver driver;

    public static void main(String[] args) throws MalformedURLException, URISyntaxException, InterruptedException {
        openMobileApp();
    }

    public static void openMobileApp() throws MalformedURLException, URISyntaxException, InterruptedException {

        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("sdk_gphone64_arm64")
                .setUdid("emulator-5554")
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setAppPackage("com.saucelabs.mydemoapp.android")
                .setAppActivity("com.saucelabs.mydemoapp.android.view.activities.SplashActivity");

        URI serverUri = new URI("http://127.0.0.1:4723/");
        URL url = serverUri.toURL();

        // Initialize the AndroidDriver
        driver = new AndroidDriver(url, options);

        System.out.println("Application Started Successfully!");

        Thread.sleep(2000);

        driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/productIV")).click();
        System.out.println("Product card is clicked");
    }
}