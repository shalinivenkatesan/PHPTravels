package TestCase;

import org.testng.Assert;
import org.testng.annotations.Test;
import POM.HomePage;

public class TC001_Homepage extends BaseTest {

	@Test
	public void checkhhomepagetitle()
	{
		HomePage home = new HomePage(driver);
		String header = home.phptitle();
		Assert.assertEquals(header, "Your Trip Starts Here!");
		System.out.println(home.agent());
	}
}
