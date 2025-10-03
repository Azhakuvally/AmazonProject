package Packagename.AmazonProject;


import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import UtilityPackage.RetryLogic;

//Verify login is successful with correct email and password.
public class TestCase2 extends BaseClass

{

	@Test(retryAnalyzer = UtilityPackage.RetryLogic.class)
	
	public void validcred() throws InterruptedException
	{
		
		SoftAssert s1 = new SoftAssert() ;
	 HomePageofAmazon ob = new HomePageofAmazon (driver) ;
		ob.HelloSignin(driver) ;
		ob.signin() ;
		
	Login_Page l1 = new Login_Page(driver);
	l1.username("8301063992");
	l1.cont();
	Thread.sleep(2000);
	l1.password("Ommuruga@2025");


	l1.finalsignin();
	
	s1.assertEquals(ob.Hello().contains("Hello"), true);
	
s1.assertAll();
	
	}
	
}
