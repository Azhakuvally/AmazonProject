package Packagename.AmazonProject;
import java.time.Duration;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class BaseClass {

 WebDriver driver  ;
	
	@BeforeMethod
	public void LaunchAmazon() throws InterruptedException 
	
	
	
	
	{
		driver =  new ChromeDriver() ;
		 
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize() ;

driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.navigate().refresh() ;
		driver.navigate().refresh() ;
		
		
		 HomePageofAmazon ob = new HomePageofAmazon (driver) ;
		ob.HelloSignin(driver) ;
		ob.signin() ;
		
		
		
		
	}
	
	//@AfterMethod
	public void logoutAmazon()
	
	{
		driver.quit();
	}

}

