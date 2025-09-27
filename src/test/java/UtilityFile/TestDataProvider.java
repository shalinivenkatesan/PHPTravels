package UtilityFile;
import java.io.File;

import org.testng.annotations.DataProvider;
public class TestDataProvider {

	 @DataProvider(name = "empData")
	    public Object[][] getData() throws Exception {
	        String path = "C:\\Users\\Shalini\\eclipse-workspace_project\\PHP_TRAVELS\\src\\test\\resources\\PersonalInformation.xlsx";
	        ExcelUtility excel = new ExcelUtility(path, "Sheet1");
	        return excel.getSheetData(6);
	    }
}
