package Packagename.AmazonProject;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchresultPage {
	
	WebDriver driver ;
	
	@FindBy(xpath ="//div[@class='s-image-padding']/span/a")
	List<WebElement> productlists ;
	
	
	@FindBy(xpath="//a/span/span/span[@class='a-price-whole'")
	List<WebElement> productPrice ;
	List <String> productPrices = new ArrayList<String> () ;
	
	
	List <String> productnames = new ArrayList<String> () ;
	public void listProduct(int i )
	
	{
		
		productlists.get(i).click();
	
	}
	
	public List<String> productprice()
	
	{
		for(int i = 0 ; i <productPrice.size();i++)
		{
			WebElement e1 = productPrice.get(i) ;
		String Procuctprice1 = 	e1.getText() ;
			
		productPrices.add(Procuctprice1) ;
		
		
		}
		return productPrices;
		
		
	}
	
	
	
	public SearchresultPage(WebDriver driver)
	
	{
		PageFactory.initElements(driver, this) ;
	}

}
