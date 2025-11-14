package Base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class MobileBase {
    public static AndroidDriver getAndroidDriver(String deviceName, String appPackage, String appActivity) throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName(deviceName);
        options.setAutomationName("UiAutomator2");
        options.setAppPackage(appPackage);
        options.setAppActivity(appActivity);
        options.setNoReset(true);
        options.setCapability("noReset", false);
        options.setCapability("fullReset", false);


        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4724"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        return driver;
    }
}

