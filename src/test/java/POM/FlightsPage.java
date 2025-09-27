package POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FlightsPage extends BaseClass {

	public FlightsPage(WebDriver driver) {
		super(driver);
	}

	By depature = By.xpath("//input[@id='departure']");
	
	
	
	public String setDate(String Monthyear, String date)
	{
		WebElement Departure = wait.waitForVisibilityOfElementLocatedBy(depature);
		Departure.click();
		
		while(true)
		{
			List<WebElement> calendars = driver.findElements(By.xpath("//div[contains(@class,'datepicker dropdown-menu')]"));
			for(WebElement cal:calendars)
			{
				if(cal.isDisplayed())
				{
					WebElement switchdate = cal.findElement(By.xpath(".//th[@class='switch']"));
					String currentMonthYear = switchdate.getText();
					if(switchdate.getText().equals(Monthyear))
					{
						By dayLocator = By.xpath(
			                    ".//div[@class='datepicker-days']//tbody//td[not(contains(@class,'old')) " +
			                    "and not(contains(@class,'new')) and text()='" + date + "']"
			                );
			                WebElement dayElement = wait.waitForElementToBeClickable(cal.findElement(dayLocator));
			                dayElement.click();
						return currentMonthYear;
					}
					else
					{
						WebElement next = cal.findElement(By.xpath(".//th[@class='next']"));
						next.click();
					}
				}
			}
		}	
}
}
