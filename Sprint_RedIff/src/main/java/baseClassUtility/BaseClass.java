package baseClassUtility;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import genericUtility.PropertiesUtility;
import genericUtility.WebDriverUtility;
import objectRepository.HomePage;


public class BaseClass {
	public WebDriver driver;
	public static WebDriver sDriver;
	
	PropertiesUtility prop=new PropertiesUtility();
	
	
 
  @BeforeMethod
  public void beforeMethod() {
   Reporter.log("CREATED ACCOUNT");
	  
  }

  @AfterMethod
  public void afterMethod() {
	  
  }

  @BeforeClass
  public void beforeClass() throws IOException {
	  //browser
	  WebDriverUtility wutil=new WebDriverUtility();
		 String Browser = prop.properties("Browser");
		        driver= wutil.launchBrowser(Browser);
		 wutil.waitForPageToLoadAndMaximize(driver);
			Reporter.log("browser launched",true);
			
			String link = prop.properties("Url");
			driver.get(link);
			sDriver = driver;
			Reporter.log("Driver initialized in BaseClass: " + (driver != null), true);
			Reporter.log("sDriver set in BaseClass: " + (sDriver != null), true);

			
			
			
			

  }

  @AfterClass
  public void afterClass() throws InterruptedException {
	  
//	  Thread.sleep(3000);
//	  driver.quit();
//	  
  }

  @BeforeTest
  public void beforeTest() {
	  Reporter.log("Pre-condition",true);
  }

  @AfterTest
  public void afterTest() {
	  Reporter.log("Post-condition",true);
  }

  @BeforeSuite
  public void beforeSuite() {
	  Reporter.log("Database Connectivity",true);
  }

  @AfterSuite
  public void afterSuite() {
	  Reporter.log("Close Database Connectivity",true);
	  
	  
  }
  


}
