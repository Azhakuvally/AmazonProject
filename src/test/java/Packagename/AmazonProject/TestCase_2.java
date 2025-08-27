package Packagename.AmazonProject;


import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.testng.annotations.DataProvider;

// Adding product to cart

import org.testng.annotations.Test;


public class TestCase_2 extends BaseClass

{

	@Test(dataProvider ="Data")
	
	public void searchproduct(String un,String pw) throws InterruptedException
	
	{
		Login_Page l1 = new Login_Page(driver) ;
		
		l1.username(un);
		l1.cont();
		Thread.sleep(2000);
		l1.password(pw);
		l1.finalsignin();
		driver.navigate().refresh();
		
		HomePageofAmazon HA = new HomePageofAmazon(driver) ;
		HA.searchoption("HandBag");
		
		Thread.sleep(2000);
		
		
		HA.Autosug(3);
		
		Thread.sleep(2000);
	SearchresultPage sp = new SearchresultPage(driver) ;
	
	
	sp.listProduct(6);
	
	
	
	Product_page pp = new Product_page(driver) ;
	

	
	pp.addtoCart();
	
	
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
