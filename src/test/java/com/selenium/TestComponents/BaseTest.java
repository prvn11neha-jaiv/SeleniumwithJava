package com.selenium.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.selenium.pageObjects.LandingPage;

import io.github.bonigarcia.wdm.WebDriverManager;



public class BaseTest {

	public WebDriver driver;
	public LandingPage lp;
	public WebDriver initialize() throws IOException {
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"//src//main//java//com//selenium//resources//GlobalData.properties");
		prop.load(fis);
		String browserName=prop.getProperty("browser");
		if(browserName.equalsIgnoreCase("Chrome")) {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		}
		else if(browserName.equalsIgnoreCase("FireFox")) {
			
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		return driver;
	}
	@BeforeMethod(alwaysRun=true)
	public void startup() throws IOException {
		driver=initialize();
		lp=new LandingPage(driver);
		lp.goToURL();
		//return lp;
	}
	@AfterMethod(alwaysRun=true)
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}
	
	public List<HashMap<String, String>> readJsonData(String filePath) throws IOException {
		
		String jsonDataContent = FileUtils.readFileToString(
		        new File(filePath),
		        StandardCharsets.UTF_8
		    );
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(
		        jsonDataContent,
		        new TypeReference<List<HashMap<String, String>>>() {}
		    );
		return data;
	}
	
	public String getScreenshot(String testCaseName,WebDriver driver) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
		FileUtils.copyFile(src,dest);
		return System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
	}
}
