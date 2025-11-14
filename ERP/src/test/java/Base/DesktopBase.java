package Base;

import io.appium.java_client.windows.WindowsDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.URL;

public class DesktopBase {
    public static WindowsDriver getWindowsDriver(String appPath) throws Exception {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Windows");
        caps.setCapability("deviceName", "WindowsPC");
        caps.setCapability("app", appPath);
        caps.setCapability("newCommandTimeout", 300);

        return new WindowsDriver(new URL("http://127.0.0.1:4724/"), caps);
    }
}

