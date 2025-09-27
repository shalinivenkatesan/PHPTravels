package TestCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import POM.HomePageCheck;

public class TC004_HomePageCheck extends BaseTest {

	
	@Test
	public void HomePageCheck()
	{
		HomePageCheck homecheck = new HomePageCheck(driver);
		boolean logo = homecheck.logodisplayed();
		Assert.assertTrue(logo);
		boolean cars = homecheck.carsdisplay();
		Assert.assertTrue(cars);
		boolean flights = homecheck.flightdisplay();
		Assert.assertTrue(flights);
		boolean hotels = homecheck.Hotelsdisplay();
		Assert.assertTrue(hotels);
		boolean title = homecheck.titledisplay();
		Assert.assertTrue(title);
		boolean tours = homecheck.Toursdisplay();
		Assert.assertTrue(tours);
		boolean visa = homecheck.visadisplay();
		Assert.assertTrue(visa);
		
	}
	
    
}
