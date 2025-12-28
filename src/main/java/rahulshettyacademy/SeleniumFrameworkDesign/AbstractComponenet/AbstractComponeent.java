package rahulshettyacademy.SeleniumFrameworkDesign.AbstractComponenet;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.SeleniumFrameworkDesign.pageobject.CartPage;
import rahulshettyacademy.SeleniumFrameworkDesign.pageobject.OrderPage;

public class AbstractComponeent {
	WebDriver driver;
	
	public AbstractComponeent(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
	    PageFactory.initElements(driver, this);
	}
	@FindBy(css="[routerlink='/dashboard/cart']")
	WebElement cartHeader;
	@FindBy(css="[routerlink='/dashboard/myorders']")
	WebElement orderHeader;

	public void waitForElementToAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	public void waitForWebElementToAppear(WebElement findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}
	 
	public void waitForElementToDisappear(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}
	public CartPage goToCart() {
		cartHeader.click();
		CartPage cartPage = new CartPage(driver); 
		return cartPage;
	}
	public OrderPage goToOrder() {
		orderHeader.click();
		OrderPage orderPage = new OrderPage(driver); 
		return orderPage;
	}
}
