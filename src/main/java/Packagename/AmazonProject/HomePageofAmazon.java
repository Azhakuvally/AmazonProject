package Packagename.AmazonProject;




import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePageofAmazon {
	
	
	WebDriver driver ;
	
	
	
	@FindBy(xpath = "//span[@id='nav-link-accountList-nav-line-1']") 
	
	private WebElement  HelloSignin ;
	
	@FindBy(xpath="//div[@class='nav-line-1-container']/span")
	WebElement Hellouser ;
	
	@FindBy(xpath ="//span[@class='nav-action-inner']")
	private WebElement signin ;
	
	@FindBy(id="nav-link-accountList-nav-line-1")
	
	private WebElement HelloUser ; //HelloUserAfter successful login 
	
	
	@FindBy(xpath="//input[@id='twotabsearchtextbox']")
	
	private WebElement Searchfield ;
	
	@FindBy(xpath = "//div[@role='rowgroup']/div/div")
	
	
	private List	<WebElement> Autosuggetnofsearch ;
	
	
	
	
public HomePageofAmazon (WebDriver driver)
	
	{
		PageFactory.initElements(driver,this);
	}


WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10)) ;

	public void HelloSignin(WebDriver driver)
	
	{
		
		wait.until(ExpectedConditions.visibilityOf(HelloSignin)) ;
		Actions a1 = new Actions(driver) ;
		a1.moveToElement(HelloSignin).perform();
		
	}
	
	public String Hello()
	
	{
		wait.until(ExpectedConditions.visibilityOf(HelloUser)) ;
		
		return HelloUser.getText();
	}
	
    public void signin()
	
	{
    	wait.until(ExpectedConditions.visibilityOf(signin)) ;
    	signin.click();
	}
	
	
	public String HelloUser()
	
	{
		return HelloUser.getText();
	}
	
	public void searchoption (String product) 
	
	{
    	wait.until(ExpectedConditions.visibilityOf(Searchfield)) ;

		Searchfield.sendKeys(product);
	}
	
	
	public void Autosug(int i)
	
	{
		wait.until(ExpectedConditions.visibilityOfAllElements(Autosuggetnofsearch)) ;
		Autosuggetnofsearch.get(i).click();
	}
	
	





}
