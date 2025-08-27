package Packagename.AmazonProject;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

//Search a product in Amazon

public class TestCase_1 extends BaseClass

{
	
	@Test(dataProvider="Data")
	
	public void searchaproduct(String un,String pw) throws InterruptedException
	
	{
		
		Login_Page l1 = new Login_Page(driver) ;
		
	
		Thread.sleep(2000);
		
		l1.username(un);
		l1.cont();
		Thread.sleep(2000);
		l1.password(pw);
		
		l1.finalsignin();
		driver.navigate().refresh();
		
		HomePageofAmazon HA = new HomePageofAmazon(driver) ;
		
		HA.searchoption("HandBag");
		Thread.sleep(2000);
		HA.Autosug(2);
		
		Thread.sleep(2000);
		
	}
	
	@DataProvider
	public Object[][] Data() throws EncryptedDocumentException, IOException
	
	{
		Object [][] data = new Object[1][2] ;
		
		FileInputStream F1 = new FileInputStream("C:\\Users\\chock\\Desktop\\Amazon_Credentials.xlsx") ;
		
		Workbook WB = WorkbookFactory.create(F1) ;
		
		
		
		String username = NumberToTextConverter.toText((WB.getSheet("Sheet1").getRow(0).getCell(0).getNumericCellValue()));
		
		String password = WB.getSheet("Sheet1").getRow(0).getCell(1).getStringCellValue() ;
		
		data[0][0]=username ;
		
		data[0][1]=password ;
		return data;
		
		
		
		
		
	}
	
	

}

