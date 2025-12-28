package rahulshettyacademy.SeleniumFrameworkDesign.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import rahulshettyacademy.SeleniumFrameworkDesign.AbstractComponenet.AbstractComponeent;

public class OrderPage extends AbstractComponeent{
	 WebDriver driver;
     public OrderPage(WebDriver driver) {
    	 super(driver);
    	 this.driver=driver;
    	 PageFactory.initElements(driver, this);
     }
     @FindBy(css="tr td:nth-child(3)")
     List<WebElement> productNames;
     
     @FindBy(css=".totalRow button")
     WebElement checkoutele;
     public boolean verifyOrderDisplay(String productName) {
   
		boolean match = productNames.stream()
				.anyMatch(product -> product.getText().equalsIgnoreCase(productName));
		return match;
     }
   
}
