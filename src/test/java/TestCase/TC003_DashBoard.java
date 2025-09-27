package TestCase;

import org.testng.Assert;
import org.testng.annotations.Test;
import POM.DashBoard;

public class TC003_DashBoard extends BaseTest{

	
	
	@Test
	public void Dashboardtitle()
	{
		DashBoard board = new DashBoard(driver);
		System.out.println(board.Title());
		System.out.println(board.Url());
	}
}
