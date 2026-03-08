package hooks;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import java.net.URI;
import static utils.GlobalVariables.*;

public class Hooks {
    // Must be static to be accessed across files
    public static AndroidDriver driver;

    @Before
    public void setup() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(setDeviceName)
                .setPlatformName(setPlatformName)
                .setAutomationName(setAutomationName)
                .setAppPackage(setAppPackage)
                .setAppActivity(setAppActivity);

        URI serverUri = new URI("http://127.0.0.1:4723/");
        driver = new AndroidDriver(serverUri.toURL(), options);

        // Give it a moment to stabilize
        Thread.sleep(5000);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}