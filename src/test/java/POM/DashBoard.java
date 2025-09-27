package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashBoard extends BaseClass {

	public DashBoard(WebDriver driver)
	{
		super(driver);
	}

	
	public String Title()
	{
		wait.title("Dashboard");
		return driver.getTitle();
	}
	public String Url()
	{
		return driver.getCurrentUrl();
	}
	
}
