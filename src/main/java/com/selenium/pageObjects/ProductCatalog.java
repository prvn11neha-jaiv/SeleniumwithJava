package com.selenium.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.selenium.abstractComponents.AbstractComponent;

public class ProductCatalog extends AbstractComponent{

	WebDriver driver;
	
	public ProductCatalog(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement overlayPopElement;

	By prodSectionBy=By.cssSelector(".mb-3");
	By toastElementBy=By.cssSelector("#toast-container");
	//By overlayElementBy=By.cssSelector(".ng-animating");
	By addToCartBy=By.cssSelector(".card-body button:last-of-type");
	
	public List<WebElement> getProductList() {
		waitForElementToAppear(prodSectionBy);
		return products;
	}
	
	public WebElement getProductName(String productToBuy) {
		WebElement cartProduct=getProductList().stream().filter(p->p.findElement(By.tagName("b")).getText()
				.equals(productToBuy)).findFirst().orElse(null);
		return cartProduct;
	}
	
	public void addToCart(String productToBuy) {
		WebElement singleProduct=getProductName(productToBuy);
		singleProduct.findElement(addToCartBy).click();
		waitForElementToAppear(toastElementBy);
		waitForElementToDisappear(overlayPopElement);
		//cartButton.click();
	}
}
