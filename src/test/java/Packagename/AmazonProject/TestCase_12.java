package Packagename.AmazonProject;

import java.util.Iterator;
import java.util.Set;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import UtilityPackage.ListenerLogic;
import UtilityPackage.RetryLogic;

@Listeners (ListenerLogic.class)

public class TestCase_12 extends BaseClass

{

	@Test(dataProviderClass = UtilityPackage.DDT.class, dataProvider = "Data", retryAnalyzer = RetryLogic.class)

	public void PaymentMethods(String un, String pw) throws InterruptedException

	{
		SoftAssert s1 = new SoftAssert();

		 HomePageofAmazon ob = new HomePageofAmazon (driver) ;
			ob.HelloSignin(driver) ;
			ob.signin() ;
			
		Login_Page l1 = new Login_Page(driver);

		l1.username(un);
		l1.cont();
		l1.password(pw);
		l1.finalsignin();
		driver.navigate().refresh();

		HomePageofAmazon HA = new HomePageofAmazon(driver);
		HA.searchoption("HandBag");

		Thread.sleep(2000);
		HA.Autosug(0);

		Thread.sleep(4000);
		SearchresultPage sp = new SearchresultPage(driver);

		sp.listProduct(5);

		Product_page pp = new Product_page(driver);

		Set<String> A = driver.getWindowHandles();

		Iterator<String> i1 = A.iterator();
		String parent = i1.next();

		String child = i1.next();

		driver.switchTo().window(child);

		pp.addtoCart();

		AddtoCartPage acp = new AddtoCartPage(driver);

		acp.cartcount();

		CartView cv = new CartView(driver);

		cv.setProceedtopayment(null);

		cv.getProceedtopayment();

		cv.proceedtopayment();

		PaymentMethod pm = new PaymentMethod(driver);

		pm.cardclick();

		s1.assertTrue(pm.getCard().isSelected(), " Card method is not selected");

		pm.NetBanking();

		s1.assertTrue(pm.getNetBanking().isSelected(), "NetBanking method is not selected");

		pm.OtherUpi();

		s1.assertTrue(pm.getOtherUPI().isSelected(), " OtherUPI method is not selected");

		pm.EMI();

		s1.assertTrue(pm.getEMI().isSelected(), " EMI method is not selected");

		if (pm.getCashOnDelivery().isEnabled())

		{

			pm.CashonDelivery();

			s1.assertTrue(pm.getCashOnDelivery().isSelected(), " CashOn Delivery method is not selected");

		}

		s1.assertAll();

		Reporter.log("All the payment methods are selecteble");
	}

	

}
