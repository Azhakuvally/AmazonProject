
package Packagename.AmazonProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Product_page {
	WebDriver driver ;
	
	@FindBy(xpath = "//input[@name='submit.add-to-cart']")
	WebElement addtocart ;
	
	
	public void addtoCart()
	
	{
		addtocart.click();
	}
	
	public Product_page(WebDriver driver)
	{
		PageFactory.initElements(driver,this) ;
	}

}
