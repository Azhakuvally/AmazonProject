package Packagename.AmazonProject;

import java.util.Iterator;
import java.util.Set;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import UtilityPackage.ListenerLogic;

@Listeners(ListenerLogic.class)

public class TestCase15 extends BaseClass

//Reach till cart page without login in amazon application
{

	
	@Test
	
	public void cartpagewithoutlogin()
	
	{
		
		SoftAssert s1 = new SoftAssert() ;
		 HomePageofAmazon ob = new HomePageofAmazon (driver) ;
			ob.searchoption("Shoe");
			
			ob.Autosug(5);
			SearchresultPage sr = new SearchresultPage(driver) ;
			sr.listProduct(10);
			Product_page pp = new Product_page(driver) ;
			
			Set<String> str1 = driver.getWindowHandles() ;
			Iterator<String> i1=  str1.iterator() ;
			String Parent  = i1.next() ;
			String Child = i1.next() ;
			driver.switchTo().window(Child) ;
			
			pp.addtoCart();
			
			AddtoCartPage acp = new AddtoCartPage(driver);

			acp.cartcount();
			
			s1.assertEquals(driver.getTitle(), "Amazon.in Shopping Cart");
			
			CartView cv = new CartView(driver) ;
			
			
			
		
		
	}
	
	
}
