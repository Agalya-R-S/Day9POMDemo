package testScripts;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.TestBase;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductListPage;


//TestNG class
public class PlaceOrderTest {
  
  	WebDriver driver;
	LoginPage loginPage;
	ProductListPage productListPage;
	CartPage cartPage;
	CheckoutPage chkOutPage;
	
	@BeforeTest
	public void setup()
	{
		TestBase.initDriver();
		driver = TestBase.getDriver();
		TestBase.openUrl("https://www.saucedemo.com/");
		loginPage = new LoginPage(driver);
		productListPage = new ProductListPage(driver);
		cartPage = new CartPage(driver);
		chkOutPage = new CheckoutPage(driver);
	}
	
	@Test(priority=1)
	public void validLoginTest()
	{
		loginPage.loginIntoApp("standard_user", "secret_sauce");
		Assert.assertTrue(productListPage.isHeaderDisplayed());
	}
	
	@Test(priority=2)
	public void addItemTest() throws InterruptedException
	{
		productListPage.addItems("Sauce Labs Onesie", "Sauce Labs Fleece Jacket");
		productListPage.navigateToCartPage();
		
	}

	@Test(priority=3)
	public void itemsAddedTest() throws InterruptedException
	{
		cartPage.chkOutOrder();
	}
	
	@Test(priority=4)
	public void addressPage()
	{
		System.out.println("In Address Page");
		chkOutPage.addressPage("Agalya", "Alagu", "600126");
		chkOutPage.orderInfor();
	}
}
