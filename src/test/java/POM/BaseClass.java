package POM;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import UtilityFile.WaitUtil;
public class BaseClass{

	  protected WebDriver driver;
	  protected WaitUtil wait;
	  
	 public BaseClass(WebDriver driver)
	 {
		 this.wait = new WaitUtil(driver,20);
		 this.driver = driver;
		 PageFactory.initElements(driver, this);
	 }

	  
}
