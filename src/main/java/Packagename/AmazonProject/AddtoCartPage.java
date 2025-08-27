package Packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddtoCartPage 

{
	
	WebDriver driver ;
	
	
	
	@FindBy(xpath="//form[@id='sw-ptc-form']")
	WebElement proceedtoBuy ;
	
	@FindBy(xpath="//div[@class=' nav-progressive-attribute']")
	WebElement cartcount ;
	
	public AddtoCartPage(WebDriver driver)
	
	{
		PageFactory.initElements(driver, this) ;
	}
	
	public void proceedtobuy()
	
	{
		
		proceedtoBuy.click();
	
	}
	
	public void cartcount()
	
	{
		cartcount.click();
	}

}
