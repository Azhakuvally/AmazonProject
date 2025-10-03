package Packagename.AmazonProject;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchresultPage {
	
	WebDriver driver ;
	
	@FindBy(xpath ="//div[@class='s-image-padding']/span/a")
	private List<WebElement> productlists ;
	
	
	@FindBy(xpath="//a/span/span/span[@class='a-price-whole'")
	private List<WebElement> productPrice ;
	 List <String> productPrices = new ArrayList<String> () ;
	
	 
	 public SearchresultPage(WebDriver driver)
		
		{
			PageFactory.initElements(driver, this) ;
		}
	 
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10)) ;

	
	 List <String> productnames = new ArrayList<String> () ;
	public void listProduct(int i )
	
	{
		//wait.until(ExpectedConditions.visibilityOfAllElements(productlists)) ;

		productlists.get(i).click();
	
	}
	
	public List<String> productprice()
	
	{
		for(int i = 0 ; i <productPrice.size();i++)
		{
			wait.until(ExpectedConditions.visibilityOfAllElements(productPrice)) ;

			WebElement e1 = productPrice.get(i) ;
		String Procuctprice1 = 	e1.getText() ;
			
		productPrices.add(Procuctprice1) ;
		
		
		}
		return productPrices;
		
		
	}
	
	
	
	

}
