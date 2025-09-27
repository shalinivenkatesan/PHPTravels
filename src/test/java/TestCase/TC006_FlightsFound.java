package TestCase;

import java.util.concurrent.TimeoutException;

import org.testng.annotations.Test;

import POM.FlightBookings;
import POM.Flights;
import POM.FlightsFound;

public class TC006_FlightsFound extends BaseTest{

	@Test
	public void Submit() throws TimeoutException
	{
		Flights bookedflights = new Flights(driver);
		String submit = bookedflights.submitbutton();
		System.out.println(submit);
		FlightsFound allflights = new FlightsFound(driver);
		String getflights = allflights.Gettotalflights();
		System.out.println(getflights);
		FlightBookings bookings = new FlightBookings(driver);
		bookings.getTitle();
	}
	
	
	
	
}
