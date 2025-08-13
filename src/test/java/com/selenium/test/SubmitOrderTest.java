package com.selenium.test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.selenium.TestComponents.BaseTest;
import com.selenium.pageObjects.CheckOutPage;
import com.selenium.pageObjects.ConfirmationPage;
import com.selenium.pageObjects.OrderPage;
import com.selenium.pageObjects.PaymentPage;
import com.selenium.pageObjects.ProductCatalog;

public class SubmitOrderTest extends BaseTest {

	@Test(dataProvider="getData")
	public void submitOrder(HashMap<String,String> input) throws IOException {
	//	
		
		ProductCatalog pc=lp.login(input.get("email"), input.get("password"));
		pc.addToCart(input.get("product"));
		CheckOutPage chckpg=pc.getCartButton();

		Boolean matchValue=chckpg.checkOutItem(input.get("product"));
		Assert.assertTrue(matchValue);
		PaymentPage pp=chckpg.checkOutButton();

		ConfirmationPage cp=pp.confirmation(input.get("country"));

		String msg=cp.getSuccessMsg();
		Assert.assertTrue(msg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
	}
	
	@Test(dependsOnMethods= {"submitOrder"},dataProvider="getData")
	public void orderHistory(HashMap<String,String> input) {
		ProductCatalog pc=lp.login(input.get("email"), input.get("password"));
		OrderPage op=pc.getOrderButton();
		Boolean match=op.checkItemHistory(input.get("product"));
		System.out.println(match);
		Assert.assertTrue(match);
	}

	@DataProvider
	public Object[][] getData() throws IOException {
		try {
		List<HashMap<String,String>> data=readJsonData(System.getProperty("user.dir") + "//src//main//java//com//selenium//resources//JsonData.json");
		 if(data == null || data.size() < 2) {
	            throw new RuntimeException("JSON data is incomplete or null");
	        }
		return new Object[][] {{data.get(0)},{data.get(1)}};
		}
		catch (Exception e) {
			System.out.println("❌ Exception in getData(): " + e.getMessage());
	        e.printStackTrace(); // print actual error
	        throw new RuntimeException("Failed to load test data", e);
	    }
	}
	
	
	
}
