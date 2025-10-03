package Packagename.AmazonProject;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestCase_1 extends BaseClass

{
	
	@Test(dataProvider = "InvalidCred")
	public void invalidcredlogin(String un, String pw) throws InterruptedException
	
	{
		
		 HomePageofAmazon ob = new HomePageofAmazon (driver) ;
			ob.HelloSignin(driver) ;
			ob.signin() ;
			
	Login_Page lp = new Login_Page (driver) ;
	
	lp.username(un);
	
	lp.cont();
	
	Thread.sleep(2000);
	
	lp.password(pw);
	
	lp.finalsignin();
	
	Assert.assertEquals(lp.passerror().contains("There was a problem"), true, "Not working asexpected");
	
	org.testng.Reporter.log("Login to Amazon fails when giving invalid password");
	
	logoutAmazon() ;
	
	LaunchAmazon() ;
	
	}
	
	
	@DataProvider

	public Object[][] InvalidCred() throws EncryptedDocumentException, IOException

	{
		Object[][] ob = new Object[3][2];

		FileInputStream F1 = new FileInputStream("C:\\Users\\chock\\Desktop\\Amazon_Credentials_invalid.xlsx");

		Workbook WB = WorkbookFactory.create(F1);

		for (int i = 0; i <= 2; i++)

		{

			String un = NumberToTextConverter
					.toText((WB.getSheet("Sheet1").getRow(i).getCell(0).getNumericCellValue()));

			String pw = WB.getSheet("Sheet1").getRow(i).getCell(1).getStringCellValue();

			ob[i][0] = un;

			ob[i][1] = pw;

		}
		return ob;

	}
	

}
