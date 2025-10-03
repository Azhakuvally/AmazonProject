package Packagename.AmazonProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login_Page {
	
	WebDriver driver ;
	
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10)) ;
	
	@FindBy(xpath="//input[@id = 'ap_email_login']")
	private WebElement un ; // username
	
	@FindBy(xpath="//span[@id='continue']")
	private WebElement cont ; //continue button
	
	@FindBy(xpath = "//input[@type='password']")
	
	private WebElement pass ; // password
	
	@FindBy(id ="signInSubmit")
	private WebElement finalsignin ;  //signin after password
	
	
	@FindBy(xpath="//h4[@class='a-alert-heading']")
	
	private WebElement passwordError ; // password error message
	
	
	
	@FindBy(xpath ="//span[@id='auth-create-account-button']")
	
	private WebElement createaccount ; // to create a account
	
	@FindBy (xpath="//span[@id='intention-submit-button']") 
	
	
	private WebElement proceedtocreateaccount ;
	
	@FindBy(xpath="//input[@name='customerName']")
	private WebElement name ; // to set new user name for account creation
	
	@FindBy(xpath = "//input[@type='password']") 
	
	private WebElement password ; // to set password for account creation
	
	@FindBy(className="a-button-input")
	
	private WebElement verifymobilenumber ;
	
	@FindBy(xpath = "//button[@class='a-button-text']")
	private WebElement ContinueShoping ;
	
	
	public void ContinueShop()
	
	{
			ContinueShoping.click();
	
		
		
		
		
	}
	
	
	public Login_Page(WebDriver driver)
	
	{
		PageFactory.initElements(driver, this) ;
		
	}
	
	
	
public void username(String Username)
	
	{
	wait.until(ExpectedConditions.visibilityOf(un)) ;
		un.sendKeys(Username);
	}

public WebElement getusername()

{
	return un;
	
}
	
	
	public void cont()
	
	{
		wait.until(ExpectedConditions.visibilityOf(cont)) ;
		cont.click();
	}

	public void password(String Password)
	
	{
		
		
		wait.until(ExpectedConditions.visibilityOf(pass)) ;
		pass.sendKeys(Password);
	}
	
	
	public void createaccount()
	
	{
		createaccount.click();
	}
	
	public void finalsignin()
	
	{
		wait.until(ExpectedConditions.visibilityOf(finalsignin)) ;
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
