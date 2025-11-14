package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.HashMap;
import java.util.Map;

public class WebBase {
    public static WebDriver getChromeDriver() {
    	  ChromeOptions co=new ChromeOptions();
          Map<String, Object> prefs = new HashMap<>();
          prefs.put("profile.default_content_setting_values.notifications", 2); 
          prefs.put("credentials_enable_service", false);                       
          prefs.put("profile.password_manager_enabled", false);                 
          prefs.put("safebrowsing.enabled", false);   
          co.setExperimentalOption("prefs", prefs);
         co.setExperimentalOption("excludeSwitches", new String[] { "enable-automation" });
         co.setExperimentalOption("useAutomationExtension", false);
         co.addArguments("--disable-blink-features=AutomationControlled");
         co.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/114.0.0.0 Safari/537.36");

         co.setBrowserVersion("120");
         WebDriver driver=new ChromeDriver(co);
         return driver;
    }
}
