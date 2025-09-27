package POM;

import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TravellersInformation extends BaseClass{

	public TravellersInformation(WebDriver driver)
	{
		super(driver);
	}
	
	//locators
	
	By Title = By.name("title_1");
	By Firstname = By.id("t-first-name-1");
	By Lastname = By.id("t-last-name-1");
	By Nationality = By.id("t-nationality-1");
	By DOB = By.name("dob_month_1");
	By daybirth = By.name("dob_day_1");
	By dayyear = By.name("dob_year_1");
	By PassportNumber = By.id("t-passport-1");
	By EmailAddress = By.id("t-email-1");
	By PhoneNumber = By.id("t-phone-1");
	By paymentMethod = By.id("gateway_bank_transfer");
	By checkbox = By.id("agreechb");
	By submitbooking = By.id("booking");
	By BookingInvoice = By.xpath("//button[contains(@onclick,'download_pdf()')]");
	
	public String selectTitle(String titlename,String firstname, String lastname,String country,String date,String day,String year,String pname, String email,String phone)
	{
		WebElement Titles = driver.findElement(Title);
		Select title = new Select(Titles);
		title.selectByVisibleText(titlename);
		
		WebElement fname = driver.findElement(Firstname);
		fname.sendKeys(firstname);
		
		WebElement lname = driver.findElement(Lastname);
		lname.sendKeys(lastname);
		
		WebElement Country = driver.findElement(Nationality);
		Select nationality = new Select(Country);
		nationality.selectByVisibleText(country);
		
		
		WebElement Dob = driver.findElement(DOB);
		wait.waitForElementToBeClickable(Dob);
		Select dateofbirth = new Select(Dob);
		dateofbirth.selectByVisibleText(date);
		
		WebElement Day = driver.findElement(daybirth);
		wait.waitForElementToBeClickable(Day);
		Select birthday = new Select(Day);
		birthday.selectByVisibleText(day);
		
		WebElement Year = driver.findElement(dayyear);
		wait.waitForElementToBeClickable(Year);
		Select birthyear = new Select(Year);
		birthyear.selectByVisibleText(year);
		
		WebElement passportnumber = driver.findElement(PassportNumber);
		passportnumber.sendKeys(pname);
		
		WebElement Email = driver.findElement(EmailAddress);
		Email.sendKeys(email);
		
		WebElement Phone = driver.findElement(PhoneNumber);
		Phone.sendKeys(phone);
		
		/*WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(10));
		waits.until(ExpectedConditions.invisibilityOfElementLocated(By.id("cookie_disclaimer")));
		WebElement bankTransfer = driver.findElement(paymentMethod);
		wait.VisibilityofElement(bankTransfer);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", bankTransfer);*/
		
		By cookieBanner = By.id("cookie-banner"); 
		WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(10));
		waits.until(ExpectedConditions.invisibilityOfElementLocated(cookieBanner));
		WebElement chbox = driver.findElement(checkbox);
		wait.waitForElementToBeClickable(chbox);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", chbox);
		if(!chbox.isSelected())
		{
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", chbox);
		}
		
		WebElement submit = driver.findElement(submitbooking);
		wait.waitForElementToBeClickable(submit);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
		return driver.getCurrentUrl();
		
	}
	public void Bookinginvoice()
	{
	    boolean found=false;	
		WebElement Download = driver.findElement(BookingInvoice);
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Download);
		wait.waitForElementToBeClickable(Download);
		try {
		    Download.click();   
		    System.out.println("normal click");
		} catch (Exception e) {
			try {
				 ((JavascriptExecutor) driver).executeScript("arguments[0].click();", Download); 
				 System.out.println("js click");
			}
			catch(Exception e1)
			{
				((JavascriptExecutor) driver).executeScript("download_pdf();");
			}
		    
		}
		
		String downloadpath ="C:\\Users\\Shalini\\Downloads";
		String fileName = "invoice.pdf";
	    File file = new File(downloadpath);
	    File[] downloads =file.listFiles();
	    for(File files:downloads)
	    {
	    	if(files.getName().toLowerCase().contains(fileName))
	    	{
	    		System.out.println("The file got download");
	    		found = true;
	    		return;
	    	}
	    }
	    if(!found)
	    {
	    	System.out.println("not found");
	    	String pdfUrl = driver.getCurrentUrl(); // invoice opens in new tab
            String savePath = downloadpath + "\\" + fileName;
            downloadInvoice(pdfUrl, savePath);
	    }
		
	}
	private void downloadInvoice(String pdfUrl, String savePath) {
        try (InputStream in = new URL(pdfUrl).openStream()) {
            Files.copy(in, Paths.get(savePath), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("✅ PDF saved directly from URL: " + savePath);
        } catch (Exception e) {
            System.out.println("❌ Direct download failed");
            e.printStackTrace();
        }
    }
	
}
