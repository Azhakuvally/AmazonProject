
package Packagename.AmazonProject;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Product_page {
	WebDriver driver ;
	
	@FindBy(xpath = "//input[@title='Add to Shopping Cart']")
	private WebElement addtocart ;
	
	@FindBy(xpath="//h1[@id='title']/span[@id='productTitle']")
	private WebElement producttitle ;
	
	@FindBy(xpath="(//a/span[@class='a-size-small a-color-base'])[1]")
	private WebElement review ;
	
	@FindBy(xpath="//ul[@id='histogramTable']/li[@class='a-align-center a-spacing-none']")
	private List <WebElement> reviewtable ;
	
	@FindBy(xpath="//h2[@class='a-size-medium a-spacing-none a-color-base a-text-beside-button']")
	private WebElement avgrating ;
	
	@FindBy(xpath="(//span[@class='a-price-whole'])[1]")
	
	private WebElement ProductPrice ;
	
	
	@FindBy(xpath="(//div[@id='productFactsDesktopExpander']/div//h3[@class='product-facts-title'])[1]")
	
	private WebElement Prodtdetails ;
	
	@FindBy(xpath="(//div[@id='productFactsDesktopExpander']/div//h3[@class='product-facts-title'])[2]")
	private WebElement AboutthisItem ;
	
	@FindBy(xpath="(//div[@id='productFactsDesktopExpander']/div//h3[@class='product-facts-title'])[3]")
	private WebElement AdditionalInfo ;
	
	public Product_page(WebDriver driver)
	{
		PageFactory.initElements(driver,this) ;
	}

	
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10)) ;

	
	
	public String ProductName()
	
	{
		wait.until(ExpectedConditions.visibilityOf(producttitle)) ;
		String ProductName = producttitle.getText() ;
		return ProductName;
	}
	
	public WebElement getProductPrice()
	
	{
		return ProductPrice;
		
	}
	
public WebElement getProdtdetails()
	
	{
		return Prodtdetails;
		
	}

public WebElement getproducttitle()

{
	return producttitle;
	
}

public WebElement getAboutthisItem()

{
	return AboutthisItem;
	
}
	
	
	
	public void scrolldown()
	
	{
		
		JavascriptExecutor js = (JavascriptExecutor) driver ;
		
		Point p1 = AdditionalInfo.getLocation() ;
		
		int Y = p1.getY() ;
		
		js.executeScript("window.scrollBy(0,arguments[0]);", Y) ;
	}

	public void addtoCart()
	
	{
		wait.until(ExpectedConditions.visibilityOf(addtocart)) ;
		addtocart.click();
	}
	
	
	public WebElement getaddtocart()
	
	{
		return addtocart;
		
	}
	
	public String AvgRating()
	
	{
		wait.until(ExpectedConditions.visibilityOf(avgrating)) ;

		 String A = avgrating.getText() ;
		return A;
		
		
		 
		
	}
	
public WebElement getavgRating()
	
	{
		return avgrating;
		
	}
	
	
		
	public void CustReview()
	
	{
		wait.until(ExpectedConditions.visibilityOf(review)) ;

		review.click();
		
	}
	
	public WebElement getCustReview()
	
	{
		return review;
		
	}
	
	
}
 