package Packagename.AmazonProject;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

 public static WebDriver driver  ;
 
 public static ChromeOptions cp = new ChromeOptions () ;
	
	
	
	@BeforeClass
	
	public void LaunchAmazon() throws InterruptedException 
	
	
	
	
	{
		cp.addArguments("--start-maximized") ;
		
		cp.addArguments("--incognito") ;
		
		cp.addArguments("--disable-notifications") ;
		
		driver =  new ChromeDriver(cp) ;

		 
		driver.get("https://www.amazon.in/");
		

		
		
		
		if(driver.getTitle().equals("Amazon.in"))
			
		{
			Login_Page lp = new Login_Page(driver) ;
			lp.ContinueShop() ;
		}
		

		
		
		
		
		
		
		
		
		
	}
	
	//@AfterClass
	public void logoutAmazon()
	
	{
		driver.quit();
	}

}

