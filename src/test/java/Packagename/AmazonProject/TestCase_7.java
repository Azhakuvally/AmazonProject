package Packagename.AmazonProject;


import java.util.Iterator;
import java.util.Set;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import UtilityPackage.RetryLogic;
import UtilityPackage.ListenerLogic;

@Listeners (ListenerLogic.class)

//Ensure that the product detail page displays all necessary information (price, reviews, description).
public class TestCase_7 extends BaseClass

{
	@Test(dataProviderClass = UtilityPackage.DDT.class,dataProvider="Data",retryAnalyzer = RetryLogic.class)
	
	
	public void productDetails(String un , String pw) throws InterruptedException
	
	{
		 HomePageofAmazon ob = new HomePageofAmazon (driver) ;
			ob.HelloSignin(driver) ;
			ob.signin() ;
		
Login_Page l1 = new Login_Page(driver) ;
		
SoftAssert s1 = new SoftAssert() ;
		l1.username(un);
		l1.cont();
		l1.password(pw);
		l1.finalsignin();
		driver.navigate().refresh();
		
		HomePageofAmazon HA = new HomePageofAmazon(driver) ;
		HA.searchoption("HandBag");
		
		Thread.sleep(2000);
		HA.Autosug(5);
		
	SearchresultPage sp = new SearchresultPage(driver) ;
	Thread.sleep(2000);
	      sp.listProduct(5);
	      
	     Set <String> set=  driver.getWindowHandles() ;
	     
	    Iterator <String> i1 = set.iterator() ;
	    
	    String parent = i1.next() ;
	    
	    String child = i1.next() ;
	    
	    driver.switchTo().window(child) ;
	     
	Product_page pp = new Product_page(driver) ;
		
		
		pp.CustReview() ;
		
		
		s1.assertTrue(pp.getproducttitle().isDisplayed(),"Product tile is not displaying");
		
		Reporter.log("Product Name is : "+pp.ProductName());
		
      s1.assertTrue(pp.getProductPrice().isDisplayed(),"Product Price is not Displaying");
		
		Reporter.log("Product Price is "+pp.getProductPrice().getText());
	
		
		s1.assertTrue(pp.getavgRating().isDisplayed(),"Cusomer Review is Displaying");
		
		
		Reporter.log("Customer Rating is "+pp.AvgRating());
		
		
		
		s1.assertTrue(pp.getProdtdetails().isDisplayed(),"Product details are not displaying") ;
		
		
						
		s1.assertTrue(pp.getAboutthisItem().isDisplayed(),"About the product is not Displaying");
		
		
		s1.assertAll(); 
		
		
		
	}


		
}
