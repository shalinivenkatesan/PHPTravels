package UtilityFile;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtil {

	private WebDriverWait wait;
	public WaitUtil(WebDriver driver, int timeout)
	{
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
	}
	
	public WebElement VisibilityofElement(WebElement element){
		return wait.until(ExpectedConditions.visibilityOf(element)); 
	   }
	
	public List<WebElement> waitForVisibilityOfAllElements(List<WebElement> elements) {
	    return wait.until(ExpectedConditions.visibilityOfAllElements(elements));
	    }
	 public WebElement waitForClickable(WebElement element) {
	        return wait.until(ExpectedConditions.elementToBeClickable(element));
	    }
	 public boolean waitForInvisibility(WebElement element) {
	        return wait.until(ExpectedConditions.invisibilityOf(element));
	    }

	
	    public boolean waitForElementToBeSelected(WebElement element) {
	        return wait.until(ExpectedConditions.elementToBeSelected(element));
	    }

	    
	    public boolean waitForElementToBeDeselected(WebElement element) {
	        return wait.until(ExpectedConditions.elementSelectionStateToBe(element, false));
	    }

	   
	    public boolean waitForTextToBePresent(WebElement element, String text) {
	        return wait.until(ExpectedConditions.textToBePresentInElement(element, text));
	    }

	 
	    public boolean waitForAttributeToBe(WebElement element, String attribute, String value) {
	        return wait.until(ExpectedConditions.attributeToBe(element, attribute, value));
	    }

	  
	    public boolean waitForAttributeContains(WebElement element, String attribute, String value) {
	        return wait.until(ExpectedConditions.attributeContains(element, attribute, value));
	    }

	  
	    public boolean waitForStaleness(WebElement element) {
	        return wait.until(ExpectedConditions.stalenessOf(element));    
        }
	    public Boolean title(String title)
	    {
	    	return wait.until(ExpectedConditions.titleContains(title));
	    }

	    public List<WebElement> waitForVisibilityOfAllElementsLocatedBy(By locator) {
	        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	    }
	    
	    public WebElement waitForVisibilityOfElementLocatedBy(By locator)
	    {
	    	return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }
	    public WebElement waitForElementToBeClickable(WebElement element) {
	        return wait.until(ExpectedConditions.elementToBeClickable(element));
	    }
	    public boolean waitForUrlToChange(String oldUrl) {
	       
	        return wait.until(d -> !d.getCurrentUrl().equals(oldUrl));
	    }
	    public WebElement waitForElementToBeClickableBy(By locator) {
	        return wait.until(ExpectedConditions.elementToBeClickable(locator));
	    }
	    
	    
}

