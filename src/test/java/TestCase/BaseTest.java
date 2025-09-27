package TestCase;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;


public class BaseTest {

	public static WebDriver driver;
	@BeforeSuite
	public void setup()
	{
		
		 Map<String, Object> prefs = new HashMap<>();
	        prefs.put("credentials_enable_service", false);
	        prefs.put("profile.password_manager_enabled", false);
	        prefs.put("safebrowsing.enabled", "false");
	        prefs.put("download.default_directory", "C:\\Users\\Shalini\\Downloads");
	        prefs.put("download.prompt_for_download", false);
	        prefs.put("plugins.always_open_pdf_externally", true);
	        prefs.put("download.open_pdf_in_system_reader", false); 
	        prefs.put("profile.default_content_settings.popups", 0);

	        ChromeOptions options = new ChromeOptions();
	        options.setExperimentalOption("prefs", prefs);
	        options.addArguments("--disable-save-password-bubble");
	        options.addArguments("--disable-popup-blocking");
	        options.addArguments("--disable-notifications");
	        options.addArguments("--incognito");
	        FirefoxProfile profile = new FirefoxProfile();
	        profile.setPreference("signon.rememberSignons", false);
	        profile.setPreference("dom.disable_open_during_load", false);
	        profile.setPreference("dom.webnotifications.enabled", false);
	        profile.setPreference("browser.privatebrowsing.autostart", true);
	        FirefoxOptions firefoxOptions = new FirefoxOptions();
	        firefoxOptions.setProfile(profile);

	          driver = new ChromeDriver(options);
	       
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();

	        // open AUT
	        driver.get("https://phptravels.net"); 
	}
	
	@AfterSuite
	public void teardown()
	{
		driver.quit();
	}
}
