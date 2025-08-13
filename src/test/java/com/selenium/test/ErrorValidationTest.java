package com.selenium.test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.TestComponents.BaseTest;

public class ErrorValidationTest extends BaseTest {

	WebDriver driver;
	@Test(groups= {"ErrorHandling"})
	public void errorVal() {
	lp.login("users@exampledf.com", "Qwert@123");
	String errorMsg=lp.getErrorMessage();
	Assert.assertEquals("Incorrect @email or password.",errorMsg);
}
}
