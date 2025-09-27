package TestCase;

import java.util.concurrent.TimeoutException;

import org.testng.annotations.Test;

import POM.FlightBookings;
import POM.Flights;
import POM.FlightsFound;
import POM.FlightsPage;

public class TC005_Flights extends BaseTest{

	@Test
	public void flights() throws TimeoutException
	{
		Flights flights = new Flights(driver);
		String from = "Cagayan de Oro City";
		flights.setfromplace(from);
		String to = "Istanbul";
		flights.setToplace(to);
		FlightsPage flight = new FlightsPage(driver);
		String day = "October 2025";
		String date = "19";
		
		String datepicker = flight.setDate(day,date);
		System.out.println(datepicker);
		int adult = 1;
		flights.setTravellercount(adult);
	    String value =flights.submitbutton();
	    System.out.println(value);
		
		FlightsFound totalflights = new FlightsFound(driver);
		String flightsfound = totalflights.Gettotalflights();
		System.out.println(flightsfound);
		String airlane = "Philippine Airlines";
		String time = "06:30 am";
	    String timing = "early-morning";
	    String routeinfo = "1520 • CGY-MNL";
		boolean airways = totalflights.Airlanes(airlane, time,timing,routeinfo);
		System.out.println(airways);

	}
}
