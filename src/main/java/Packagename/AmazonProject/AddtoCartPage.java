package Packagename.AmazonProject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddtoCartPage 

{
	
	WebDriver driver ;
	
	
	
	@FindBy(xpath="//form[@id='sw-ptc-form']")
	private WebElement proceedtoBuy ;
	
	@FindBy(xpath="//div[@class=' nav-progressive-attribute']")
	private WebElement cartcount ;
	
	public AddtoCartPage(WebDriver driver)
	
	{
		PageFactory.initElements(driver, this) ;
	}
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)) ;
	
	public void proceedtobuy()
	
	{
		wait.until(ExpectedConditions.visibilityOf(proceedtoBuy)) ;
		proceedtoBuy.click();
	
	}
	
	public WebElement getproceedtobuy()
	
	{
		return proceedtoBuy;
		
	}
	
	public void cartcount()
	
	{
		wait.until(ExpectedConditions.visibilityOf(cartcount)) ;
		cartcount.click();
	}
	
	public WebElement getcartcount()
	
	{
		return cartcount;
		
	}

}
