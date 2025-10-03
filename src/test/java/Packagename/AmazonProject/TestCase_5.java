package Packagename.AmazonProject;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import UtilityPackage.ListenerLogic;

//Test searching for products using its name like shoe

@Listeners(ListenerLogic.class)
public class TestCase_5 extends BaseClass

{
	
	@Test(dataProviderClass =UtilityPackage.DDT.class,dataProvider="Data")
	
	public void searchaproduct(String un,String pw) throws InterruptedException
	
	{
		 HomePageofAmazon ob = new HomePageofAmazon (driver) ;
			ob.HelloSignin(driver) ;
			ob.signin() ;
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
	
	
}

