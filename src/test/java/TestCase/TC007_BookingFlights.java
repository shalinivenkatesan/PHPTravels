package TestCase;

import org.testng.annotations.Test;

import POM.FlightBookings;
import POM.TravellersInformation;
import UtilityFile.TestDataProvider;

public class TC007_BookingFlights extends BaseTest{

	@Test(dataProvider = "empData",dataProviderClass=TestDataProvider.class)
	public void PublicInformation(String FirstName, String LastName, String Email, String Phone,String address,String Nationality)
	{
		FlightBookings bookings = new FlightBookings(driver);
		String countryname = bookings.personalInformation(FirstName, LastName, Email, Phone, address,Nationality);
		System.out.println(countryname);
	}
	
	
	TravellersInformation travel;
	@Test(dependsOnMethods="PublicInformation")
	public void TravellersInformation()
	{
		travel = new TravellersInformation(driver);
		String title1 = "Miss";
		String country = "India";
		String firstname = "shalini";
		String Lastname ="krish";
		String passportno = "4786890043";
		String emailaddress ="shalini@gmail.com";
		String number = "63758699205";
		String month ="09 Sep";
		String day="19";
		String year="2005";
		String url = travel.selectTitle(title1,firstname,Lastname,country,month,day,year,passportno,emailaddress,number);
		System.out.println(url);
	}
		
	/*@Test(dependsOnMethods="TravellersInformation")
	public void BookingInvoice()
	{
		travel = new TravellersInformation(driver);
		//travel.Bookinginvoice();
	}*/
		
	
	
}
