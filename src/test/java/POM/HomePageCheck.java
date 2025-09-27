package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePageCheck extends BaseClass {

	public HomePageCheck(WebDriver driver)
	{
		super(driver);
	}
	
	By logo = By.cssSelector(".logo.p-1.rounded");
	By strongInH4 = By.xpath("//h4/strong");
	By flights = By.xpath("//button[span[text()='Flights']]");
	By Hotels = By.xpath("//button[span[text()='Hotels']]");
	By Tours = By.xpath("//button[span[text()='Tours']]");
	By cars = By.xpath("//button[span[text()='Cars']]");
	By visa = By.xpath("//button[span[text()='Visa']]");
	
	
	public boolean logodisplayed()
	{
		WebElement logodisplay = wait.waitForVisibilityOfElementLocatedBy(logo);
		return logodisplay.isDisplayed();		
	}
	
	public boolean titledisplay()
	{
		WebElement titledisplay = wait.waitForVisibilityOfElementLocatedBy(strongInH4);
		return titledisplay.isDisplayed();
	}
	public boolean flightdisplay()
	{
		WebElement flightdisplay = wait.waitForVisibilityOfElementLocatedBy(flights);
		return flightdisplay.isDisplayed();
	}
	public boolean Hotelsdisplay()
	{
		WebElement Hotelsdisplay = wait.waitForVisibilityOfElementLocatedBy(Hotels);
		return Hotelsdisplay.isDisplayed();
	}
	public boolean Toursdisplay()
	{
		WebElement Toursdisplay = wait.waitForVisibilityOfElementLocatedBy(Tours);
		return Toursdisplay.isDisplayed();
	}
	public boolean carsdisplay()
	{
		WebElement carsdisplay = wait.waitForVisibilityOfElementLocatedBy(cars);
		return carsdisplay.isDisplayed();
	}

   public boolean visadisplay()
   {
	WebElement visadisplay = wait.waitForVisibilityOfElementLocatedBy(visa);
	return visadisplay.isDisplayed();
   }
}
