package POM;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Flights extends BaseClass{

	public Flights(WebDriver driver)
	{
		super(driver);
	}
	
	
	By from = By.name("from");
	By allfights = By.xpath("//div[contains(@class,'results-container-from')]//div[contains(@class,'result-option')]");
	By To = By.name("to");
	By alldestinationflights = By.xpath("//div[contains(@class,'results-container-to')]//div[contains(@class,'result-option')]");
	By Adults = By.id("fadults");
	By childs = By.id("fchilds");
	By infants = By.id("finfant");
	private By submit = By.xpath("(//div[contains(@id,'flights')]//button[@type='submit'])[1]"); 
	
	public void setfromplace(String flyingFrom) {
	    WebElement fromPlace = wait.waitForVisibilityOfElementLocatedBy(from);
	    fromPlace.clear();
	    fromPlace.sendKeys(flyingFrom);

	    // retry block in case of stale elements
	    boolean selected = false;
	    int attempts = 0;

	    while (!selected && attempts < 3) {
	        try {
	            List<WebElement> allFlights = wait.waitForVisibilityOfAllElementsLocatedBy(allfights);
	            
	            for (WebElement option : allFlights) {
	                String city = option.findElement(By.tagName("strong")).getText().trim();

	                // Allow both exact & partial match
	                if (city.equalsIgnoreCase(flyingFrom) || city.contains(flyingFrom)) {
	                    WebElement button = option.findElement(By.tagName("button"));
	                    wait.waitForElementToBeClickable(button);
	                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);
	                    button.click();
	                    selected = true;
	                    break;
	                }
	            }
	        } catch (StaleElementReferenceException e) {
	            System.out.println("Stale element, retrying... attempt " + (attempts + 1));
	        }
	        attempts++;
	    }

	    if (!selected) {
	        throw new RuntimeException("Could not select departure city: " + flyingFrom);
	    }
	}

	
	public void setToplace(String flyingTo) {
	    WebElement toPlace = wait.waitForVisibilityOfElementLocatedBy(To);
	    toPlace.clear();
	    toPlace.sendKeys(flyingTo);

	    boolean selected = false;
	    int attempts = 0;

	    while (!selected && attempts < 3) {
	        try {
	            // Wait for suggestions to appear (increase timeout if needed)
	            List<WebElement> allDestFlights = wait.waitForVisibilityOfAllElementsLocatedBy(alldestinationflights);

	            for (WebElement option : allDestFlights) {
	                String cityTo = option.findElement(By.tagName("strong")).getText().trim();

	                // match by exact or contains
	                if (cityTo.equalsIgnoreCase(flyingTo) || cityTo.contains(flyingTo)) {
	                    WebElement button = option.findElement(By.tagName("button"));
	                    wait.waitForElementToBeClickable(button);
	                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", button);
	                    button.click();
	                    selected = true;
	                    break;
	                }
	            }
	        } catch (StaleElementReferenceException e) {
	            System.out.println("Stale element in toPlace, retrying... attempt " + (attempts + 1));
	        }
	        attempts++;
	    }

	    if (!selected) {
	        throw new RuntimeException("Could not select destination city: " + flyingTo);
	    }
	}

	public void setTravellercount(int adults)
	{
		WebElement traveller = driver.findElement(By.xpath("//div[@class='col-lg-2']//a[@role='button']"));
		traveller.click();
		WebElement adultscount = wait.waitForVisibilityOfElementLocatedBy(Adults);
		WebElement childcount = wait.waitForVisibilityOfElementLocatedBy(childs);
		WebElement infantcount = wait.waitForVisibilityOfElementLocatedBy(infants);
		
		int acount = Integer.parseInt(adultscount.getAttribute("value"));
		int ccount = Integer.parseInt(childcount.getAttribute("value"));
		int icount = Integer.parseInt(infantcount.getAttribute("value"));
		
		while(acount<adults)
		{
			driver.findElement(By.className("qtyInc")).click();
			acount++;
		}
		while(acount>adults)
		{
			driver.findElement(By.className("qtyDec")).click();
			acount--;
		}
	}
	
	public String submitbutton() {
	    // 1) Click the submit button after waiting for visibility
	    WebElement submitbtn = wait.waitForVisibilityOfElementLocatedBy(submit);
	    submitbtn.click();
	    String newurl = driver.getCurrentUrl();
	    return newurl;
	}
}
