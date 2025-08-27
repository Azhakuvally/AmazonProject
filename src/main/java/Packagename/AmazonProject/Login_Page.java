package Packagename.AmazonProject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Page {
	
	WebDriver driver ;
	@FindBy(xpath="//input[@id = 'ap_email_login']")
	WebElement un ; // username
	
	@FindBy(xpath="//span[@id='continue']")
	WebElement cont ; //continue button
	
	@FindBy(xpath = "//input[@type='password']")
	
	WebElement pass ; // password
	
	@FindBy(id ="signInSubmit")
	WebElement finalsignin ;  //signin after password
	
	
	@FindBy(xpath="//h4[@class='a-alert-heading']")
	
	WebElement passwordError ; // password error message
	
	
	
	@FindBy(xpath ="//span[@id='auth-create-account-button']")
	
	WebElement createaccount ; // to create a account
	
	@FindBy (xpath="//span[@id='intention-submit-button']") 
	
	
	WebElement proceedtocreateaccount ;
	
	@FindBy(xpath="//input[@name='customerName']")
	WebElement name ; // to set new user name for account creation
	
	@FindBy(xpath = "//input[@type='password']") 
	
	WebElement password ; // to set password for account creation
	
	@FindBy(className="a-button-input")
	
	WebElement verifymobilenumber ;
	
	@FindBy(xpath = "//button[@class=a-button-text]")
	WebElement ContinueShoping ;
	
	public void ContinueShop()
	
	{
		if(ContinueShoping.getText()=="Continue shopping")
			
		{
			ContinueShoping.click();
		}
		
		
	}
	
	public Login_Page(WebDriver driver)
	
	{
		PageFactory.initElements(driver, this) ;
	}
	
public void username(String Username)
	
	{
		un.sendKeys(Username);
	}
	
	
	public void cont()
	
	{
		cont.click();
	}

	public void password(String Password)
	
	{
		pass.sendKeys(Password);
	}
	
	
	public void createaccount()
	
	{
		createaccount.click();
	}
	
	public void finalsignin()
	
	{
		finalsignin.click();
	}
	
	public void proceedtocreateaccount()
	
	{
		proceedtocreateaccount.click();
	}
	
	public void Accountname(String Unname)
	
	{
		name.sendKeys(Unname);
	}
	

	
	public void passwordfield(String pw)
	
	{
		password.sendKeys(pw);
	}
	
	
	public void verifymobilenumber()
	{
		verifymobilenumber.click();
	}
	
	public String passerror()
	
	{
		return passwordError.getText();
	}
	

}
