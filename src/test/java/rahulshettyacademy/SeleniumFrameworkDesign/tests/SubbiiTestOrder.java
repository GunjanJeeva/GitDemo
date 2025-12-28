package rahulshettyacademy.SeleniumFrameworkDesign.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.hc.core5.util.Asserts;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.SeleniumFrameworkDesign.TestComponenet.BaseTest;
import rahulshettyacademy.SeleniumFrameworkDesign.pageobject.CartPage;
import rahulshettyacademy.SeleniumFrameworkDesign.pageobject.CheckOutPage;
import rahulshettyacademy.SeleniumFrameworkDesign.pageobject.ConfirmationPage;
import rahulshettyacademy.SeleniumFrameworkDesign.pageobject.Landingpage;
import rahulshettyacademy.SeleniumFrameworkDesign.pageobject.OrderPage;
import rahulshettyacademy.SeleniumFrameworkDesign.pageobject.ProductCatalogue;

public class SubbiiTestOrder extends BaseTest {
	String productName = "ZARA COAT 3";

	@Test(dataProvider="getData", groups= {"purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException {

		// TODO Auto-generated method stub
	  
		
		
		ProductCatalogue productCatalogue = landingpage.loginApplication(input.get("email"), input.get("password"));

		List<WebElement> products = productCatalogue.getProductList();

		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCart();

		boolean match = cartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartPage.goToCheckOut();
		checkOutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkOutPage.submitOrder();
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		
	}
	// to verify ZARA COAT 3 is displayed in orders page
	@Test(dependsOnMethods= {"submitOrder"})
	public void orderHistoryTest() {
		ProductCatalogue productCatalogue = landingpage.loginApplication("gunu@gmail.com", "gunu@123");
		OrderPage orderPage=	productCatalogue.goToOrder();
		Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
	}
	
	@DataProvider
	public Object[][] getData() throws IOException {
			List<HashMap<String, String>> data=	getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json");
		
		
	return	new Object[][] {{data.get(0)}, {data.get(1)}};
			
		}
		
	}

