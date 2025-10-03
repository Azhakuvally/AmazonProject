package Packagename.AmazonProject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaymentMethod 

{
	
	
	
	@FindBy(xpath="//form[@method='post']") 
	WebElement FrameID ;
	
	WebDriver driver ;
	@FindBy(xpath="(//input[@name='ppw-instrumentRowSelection'])[1]")
	private WebElement Card ;
	
	@FindBy(xpath="(//input[@name='ppw-instrumentRowSelection'])[2]")
	private WebElement NetBanking ;
	
	@FindBy(xpath="(//input[@name='ppw-instrumentRowSelection'])[3]")
	private WebElement OtherUpi ;
	
	@FindBy(xpath="(//input[@name='ppw-instrumentRowSelection'])[4]")
	private WebElement EMI;
	
	@FindBy(xpath="(//input[@name='ppw-instrumentRowSelection'])[5]")
	private WebElement CashonDelivery;
	
	@FindBy(xpath="//span[@id='checkout-primary-continue-button-id']")
	private WebElement UsethisPM ;	
	
	
	
	
	
	
	
	public PaymentMethod(WebDriver driver)

	{
		PageFactory.initElements(driver, this) ;
	}
	
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)) ;
	
	
public void cardclick()
	
	{
	
	    wait.until(ExpectedConditions.visibilityOf(Card)) ;
		Card.click();
	}

	public WebElement getCard()

	{
		return Card;

	}
	
public void NetBanking()
	
	{
	wait.until(ExpectedConditions.visibilityOf(NetBanking)) ;
	NetBanking.click();
	}

public WebElement getNetBanking()

{
	return NetBanking;
	
}
	
public void OtherUpi()

{
	wait.until(ExpectedConditions.visibilityOf(OtherUpi)) ;
	OtherUpi.click();
}


public WebElement getOtherUPI()

{
	return OtherUpi;
	
}

public void EMI()

{
	wait.until(ExpectedConditions.visibilityOf(EMI)) ;
	EMI.click();
}


public WebElement getEMI()

{
	return EMI;
	
}

public void CashonDelivery()

{
	wait.until(ExpectedConditions.visibilityOf(CashonDelivery)) ;
	CashonDelivery.click();
}

public WebElement getCashOnDelivery()

{
	return CashonDelivery;
	
}



}
