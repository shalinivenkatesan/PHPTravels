package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class LoginPage extends BaseClass {
    
	//Constructor
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}

	//Locators
	@FindBy(xpath="//a[contains(@class, 'rounded-4') and contains(@class, 'nav-link') and contains(@class, 'dropdown-toggle') and contains(@class, 'btn-outline-secondary')]") private WebElement Agent;
	@FindBy(xpath="(//li[contains(@class,'nav-item dropdown')])[3]//ul[contains(@class,'dropdown-menu')]//a[contains(@href,'/login')]") private WebElement loginbutton;
	@FindBy(xpath="//div[contains(@class,'content')]//h4[@class='login-title']")
	private WebElement Logintitle;
	@FindBy(xpath="//input[@id='email']") private WebElement email;
	@FindBy(xpath="//input[@id='password']")private WebElement password;
	@FindBy(xpath="//button[@id='submitBTN']") private WebElement loginbutton1;
	
	
	public void Loginclick()
	{
		Agent.click();
		WebElement login = wait.VisibilityofElement(loginbutton);
		login.click();
	}
	
	public String url()
	{
		return driver.getCurrentUrl();
	}
	
	public String Logintitle()
	{
		return wait.VisibilityofElement(Logintitle).getText();
	}
	
	public void logindetails(String emailid, String passworddetails)
	{
		email.sendKeys(emailid);
		password.sendKeys(passworddetails);
		loginbutton1.click();
	}
	
}
