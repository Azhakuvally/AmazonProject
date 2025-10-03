package Packagename.AmazonProject;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import UtilityPackage.RetryLogic;
import UtilityPackage.ListenerLogic;
//Proceeding to Payment

@Listeners (ListenerLogic.class)
public class TestCase3 extends BaseClass

{

	
	@Test(dataProvider="Data",retryAnalyzer = RetryLogic.class)
	
	public void payment(String un,String pw) throws InterruptedException

	{
		 HomePageofAmazon ob = new HomePageofAmazon (driver) ;
			ob.HelloSignin(driver) ;
			ob.signin() ;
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
		HA.Autosug(5);
		
		Thread.sleep(4000);
	SearchresultPage sp = new SearchresultPage(driver) ;

	      sp.listProduct(5);
	     
	Product_page pp = new Product_page(driver) ;



	pp.addtoCart();
	Thread.sleep(3000);

	AddtoCartPage acp = new AddtoCartPage(driver) ;


	acp.cartcount(); 

	CartView cv = new CartView(driver) ;


	cv.setProceedtopayment(null);

	cv.getProceedtopayment() ;


	cv.proceedtopayment();


		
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

