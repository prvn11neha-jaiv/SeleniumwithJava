package com.selenium.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.selenium.abstractComponents.AbstractComponent;

public class PaymentPage extends AbstractComponent {

	WebDriver driver;
	
	public PaymentPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement selectCountry;
	
	@FindBy(css=".ta-item.list-group-item.ng-star-inserted:last-of-type")
	WebElement dropDownItem;
	
	@FindBy(css="a.action__submit")
	WebElement placeOrderBtn;
	
	By dropDownBy=By.cssSelector(".ta-results");
	
	public ConfirmationPage confirmation(String country) {
	Actions a=new Actions(driver);
	a.sendKeys(selectCountry, country).build().perform();
	waitForElementToAppear(dropDownBy);
	dropDownItem.click();
	placeOrderBtn.click();
	ConfirmationPage cp=new ConfirmationPage(driver);
	return cp;
	
	}
	
}
