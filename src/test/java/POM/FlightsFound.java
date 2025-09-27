package POM;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlightsFound extends BaseClass{

	public FlightsFound(WebDriver driver)
	{
		super(driver);
	}
	
	By totalresults = By.xpath("//div[contains(@class, 'travel-restriction-wrapper')]//strong[contains(@class, 'ng-binding')]");
	By Airlanes = By.xpath("//ul[@id='flight-list']/li");
	By earlymorning = By.id("departure-morning");
	public String Gettotalflights() {
		
	   WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(40));
	   WebElement results =  waits.until(ExpectedConditions.visibilityOfElementLocated(totalresults));
	   return results.getText();
	}
	
	public boolean Airlanes(String airline, String time,String timing,String Routeinfo) {
		
		WebElement timings = wait.waitForVisibilityOfElementLocatedBy(earlymorning);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", timings);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", timings);
		
	    List<WebElement> allAirlines = wait.waitForVisibilityOfAllElementsLocatedBy(Airlanes);

	    for (WebElement lanes : allAirlines) {
	        String airlineName = lanes.findElement(By.cssSelector("div.fw-medium.text-dark.lh-1.ng-binding")).getText().trim();
	        System.out.println("Found airline: " + airlineName);
	        String routeInfo = lanes.findElement(
	        	    By.xpath(".//div[@class='text-muted lh-1 ng-binding']")
	        	).getText().trim();
	        System.out.println("RouteInfo:" +routeInfo);
	        if (airlineName.contains(airline)&& routeInfo.contains(Routeinfo)) {   // use contains instead of equals
	            try {
	            	String depart = lanes.findElement(By.xpath(".//div[contains(text(),'Depart')]/following-sibling::div")).getText().trim();
     
                    	 if (depart.equals(time)) {
                    		 System.out.println("Found time: " + depart);
     	                    WebElement submit = lanes.findElement(By.xpath(".//button[@type='submit']"));
     	                   ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
     	                    System.out.println("Clicked submit for: " + airline + " at " + time);
     	                    return true;
     	                }
                     
	               
	            } catch (NoSuchElementException e) {
	                System.out.println("Time not found for airline: " + airline);
	            }
	        }
	    }
	    return false;
	}

}
