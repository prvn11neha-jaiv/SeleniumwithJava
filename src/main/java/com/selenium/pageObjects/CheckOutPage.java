package com.selenium.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.selenium.abstractComponents.AbstractComponent;

public class CheckOutPage extends AbstractComponent{

	WebDriver driver;
	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(css=".infoWrap .cartSection h3")
	List<WebElement> cartProducts;
	
	@FindBy(xpath="//button[contains(.,'Checkout')]")
	WebElement checkOutBtn;
	
	By prodListBy=By.cssSelector(".infoWrap");
	
	public List<WebElement> getCartProdList() {
		waitForElementToAppear(prodListBy);
		return cartProducts;
	}
	
	public Boolean checkOutItem(String productToBuy) {
		
		//List<WebElement> cartProducts=driver.findElements(By.cssSelector(".infoWrap .cartSection h3"));
		Boolean match=getCartProdList().stream().anyMatch(product->product.getText().equalsIgnoreCase(productToBuy));
		return match;
		
	}
	
	public PaymentPage checkOutButton() {
		checkOutBtn.click();
		PaymentPage pp=new PaymentPage(driver);
		return pp;
	}
	
}
