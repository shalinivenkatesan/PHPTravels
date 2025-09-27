package POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FlightBookings extends BaseClass {

	
	public FlightBookings(WebDriver driver)
	{
		super(driver);
	}
	
	//locators
	By FirstName = By.id("p-first-name");
	By LastNname = By.id("p-last-name");
	By EmailAddress = By.id("p-email");
	By PhoneNumber = By.id("p-phone");
	By PersonalAddress = By.id("p-address");
	By Nationalitybutton = By.xpath("//button[@aria-owns='bs-select-1']");
	By NationalityInput = By.xpath("//label[text()='Nationality']/following::input[1]");
	By NationalityDropdown = By.id("bs-select-1");
	
	By CurrentCountry = By.xpath("//button[@aria-owns='bs-select-2']");
	By CurrentCountryInput = By.xpath("//label[text()=' Current Country']/following::input[1]");
	By CurrentCountryyDropdown = By.id("bs-select-2");
	
	public String getTitle()
	{
		wait.title("Flights Booking");
		return driver.getTitle();
	}
	
	public String personalInformation(String fname, String lname, String Email, String Phone, String Address,String Nationality)
	{
		WebElement firstname = driver.findElement(FirstName);
		firstname.sendKeys(fname);
		WebElement lastname = driver.findElement(LastNname);
		lastname.sendKeys(lname);
		WebElement email = driver.findElement(EmailAddress);
		email.sendKeys(Email);
		WebElement phonenumber = driver.findElement(PhoneNumber);
		phonenumber.sendKeys(Phone);
		WebElement address = driver.findElement(PersonalAddress);
		address.sendKeys(Address);
		WebElement nationalitybutton = driver.findElement(Nationalitybutton);
		nationalitybutton.click();
		WebElement nationalityinput = driver.findElement(NationalityInput);
		wait.VisibilityofElement(nationalityinput);
		nationalityinput.sendKeys(Nationality);
		
		List<WebElement> Dropdown = driver.findElements(NationalityDropdown);
		for(WebElement element : Dropdown)
		{
			List <WebElement> Country = element.findElements(By.xpath(".//ul[@class='dropdown-menu inner show']//li//a"));
			
			for(WebElement country : Country )
			{
				String countryname = country.getText().trim();
				if(countryname.equals(Nationality))
				{
					((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);",country);
					((JavascriptExecutor) driver).executeScript("arguments[0].click();",country);
					System.out.println(countryname);
					return "successfully selected";
				}
			}
		}		
		
		return null;
	}
	
}
