package Packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartView {
	
	WebDriver driver ;
	
	@FindBy (xpath="//span[@class='a-button a-button-normal a-button-span12 a-button-primary sc-buy-box-ptc-button']")
	private WebElement proceedtopayment ;
	
    public CartView(WebDriver driver)
	
	{
		PageFactory.initElements(driver, this) ;
	}
	
	public WebElement getProceedtopayment() {
		return proceedtopayment ;                  
	}

	public void setProceedtopayment(WebElement webelement)
	{
		webelement= this.proceedtopayment  ;
	}

	
	
	public void proceedtopayment()
	
	{
		proceedtopayment.click();
	}

}
