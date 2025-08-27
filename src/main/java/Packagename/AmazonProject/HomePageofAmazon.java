package Packagename.AmazonProject;




import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageofAmazon {
	
	
	WebDriver driver ;
	
	
	
	@FindBy(xpath = "//span[@id='nav-link-accountList-nav-line-1']") 
	
	WebElement  HelloSignin ;
	
	@FindBy(xpath ="//span[@class='nav-action-inner']")
	WebElement signin ;
	
	@FindBy(id="nav-link-accountList-nav-line-1")
	
	WebElement HelloUser ; //HelloUserAfter successful login 
	
	
	@FindBy(xpath="//input[@id='twotabsearchtextbox']")
	
	WebElement Searchfield ;
	
	@FindBy(xpath = "//div[@class='left-pane-results-container']/div")
	
   List	<WebElement> Autosuggetnofsearch ;
	
	
	
	
public HomePageofAmazon (WebDriver driver)
	
	{
		PageFactory.initElements(driver,this);
	}

	public void HelloSignin(WebDriver driver)
	
	{
		Actions a1 = new Actions(driver) ;
		a1.moveToElement(HelloSignin).perform();
		
	}
	
    public void signin()
	
	{
		signin.click();
	}
	
	
	public String HelloUser()
	
	{
		return HelloUser.getText();
	}
	
	public void searchoption (String product) 
	
	{
		Searchfield.sendKeys(product);
	}
	
	
	public void Autosug(int i)
	
	{
		Autosuggetnofsearch.get(i).click();
	}
	
	
	//without invoking the constructor we can not initialize the web elements, 
	//without this step we will get null pointer exception




}
