package TestCase;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import POM.LoginPage;

public class TC002_Login extends BaseTest {

	LoginPage login;

	@Test
	public void init()
	{
		login = new LoginPage(driver);
		login.Loginclick();
		System.out.println(login.url());
		String title = login.Logintitle();
		Assert.assertEquals(title, "Login");
		login.logindetails("agent@phptravels.com", "demoagent");
	}
}
