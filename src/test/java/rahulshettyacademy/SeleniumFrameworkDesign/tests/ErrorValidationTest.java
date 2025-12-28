package rahulshettyacademy.SeleniumFrameworkDesign.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;


import rahulshettyacademy.SeleniumFrameworkDesign.TestComponenet.BaseTest;
import rahulshettyacademy.SeleniumFrameworkDesign.pageobject.CartPage;
import rahulshettyacademy.SeleniumFrameworkDesign.pageobject.CheckOutPage;
import rahulshettyacademy.SeleniumFrameworkDesign.pageobject.ConfirmationPage;
import rahulshettyacademy.SeleniumFrameworkDesign.pageobject.ProductCatalogue;
import rahulshettyacademy.SeleniumFrameworkDesign.TestComponenet.Retry;

public class ErrorValidationTest extends BaseTest {
	@Test(groups={"ErrorHandling"},retryAnalyzer=Retry.class)
	public void loginErrorValidation() throws IOException {

		// TODO Auto-generated method stub
		String productName = "ZARA COAT 3";
		landingpage.getErrorMessage();
		Assert.assertEquals("Incorrect email or password",landingpage.getErrorMessage());
	}
	@Test
	public void productErrorValidation() throws IOException {

		// TODO Auto-generated method stub
		String productName = "ZARA COAT 3";
		
		
		ProductCatalogue productCatalogue = landingpage.loginApplication("gunu@gmail.com","Gunu@123");

		List<WebElement> products = productCatalogue.getProductList();

		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCart();

		boolean match = cartPage.verifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		
		
	}
} 
