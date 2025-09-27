package POM;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BaseClass {

	 public HomePage(WebDriver driver) {
	        super(driver);
	    }

	    // locators
	    @FindBy(xpath = "//a[contains(@class, 'rounded-4') and contains(@class, 'nav-link') and contains(@class, 'dropdown-toggle') and contains(@class, 'btn-outline-secondary')]")
	    private WebElement Agent;

	    public String phptitle() {
	        WebElement header = driver.findElement(By.xpath("//*[contains(text(),'Your Trip Starts Here')]"));
	        wait.VisibilityofElement(header);
	        return header.getText();
	    }

	   
	    public String agent() {
	        Agent.click();
	        By optionsLocator = By.xpath("(//li[contains(@class,'nav-item dropdown')])[3]//ul[contains(@class,'dropdown-menu')]//li//a");

	        try {
	            List<WebElement> agentOptions = wait.waitForVisibilityOfAllElementsLocatedBy(optionsLocator);
	            for (WebElement option : agentOptions) {
	                String text = option.getText().trim();
	                if (text.equalsIgnoreCase("Dashboard")) {
	                    option.click();
	                    return text;
	                }
	            }
	        } catch (TimeoutException te) {
	           
	            WebElement dashboard = driver.findElement(By.xpath("//a[normalize-space()='Dashboard' and contains(@class,'dropdown-item')]"));
	            wait.waitForClickable(dashboard);
	            dashboard.click();
	            return "Dashboard";
	        } 
	        catch (StaleElementReferenceException ser) {
	           
	            List<WebElement> agentOption2 = wait.waitForVisibilityOfAllElementsLocatedBy(optionsLocator);
	            for (WebElement opt : agentOption2) {
	                String t = opt.getText().trim();
	                if (t.equalsIgnoreCase("Dashboard")) {
	                    opt.click();
	                    return t;
	                }
	            }
	        }
	        return null;
	    }
}
