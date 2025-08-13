package com.selenium.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.selenium.abstractComponents.AbstractComponent;

public class OrderPage extends AbstractComponent{

	WebDriver driver;
	public OrderPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(css="tr.ng-star-inserted td:nth-child(3)")
	List<WebElement> productName;
	
	public List<WebElement> getProductName() {
		return productName;
	}
	
	public Boolean checkItemHistory(String productToBuy) {
		
		//List<WebElement> cartProducts=driver.findElements(By.cssSelector(".infoWrap .cartSection h3"));
		Boolean match=getProductName().stream().anyMatch(product->product.getText().equalsIgnoreCase(productToBuy));
		return match;
		
	}
}
