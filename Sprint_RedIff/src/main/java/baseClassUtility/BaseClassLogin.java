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
import genericUtility.PropertiesUtilityLogin;
import genericUtility.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.Mail;

public class BaseClassLogin {
	
	
public WebDriver driver;
public static WebDriver sDriver;
	
	PropertiesUtilityLogin login=new PropertiesUtilityLogin();
	
	
 
  @BeforeMethod
  public void beforeMethod() throws IOException {
	  
	
	  
	  String link = login.propertiesLogin("Url");
	  String redIffMail = login.propertiesLogin("redIffMail");
	  String password = login.propertiesLogin("password");
	  
	  driver.get(link);
	  HomePage hp=new HomePage(driver);
		
			//hp.getLogin().click();
			  
			  try {
				  hp.getLogin().click();
				  
			  }catch (Exception e) {
				driver.findElement(By.linkText("Sign in")).click();
			}

	  
	  LoginPage lp=new LoginPage(driver);
	  lp.login(redIffMail, password);
	  Reporter.log("user logged in");
	 
	  
  }

  @AfterMethod
  public void afterMethod() {
	  
	 // Mail mail=new Mail(driver);
	  //mail.getLogoutBtn().click();
	  
  }

  @BeforeClass
  public void beforeClass() throws IOException {
	  //browser
	  
	  WebDriverUtility wutil=new WebDriverUtility();
		 String Browser = login.propertiesLogin("Browser");
		        driver= wutil.launchBrowser(Browser);
		 wutil.waitForPageToLoadAndMaximize(driver);
			Reporter.log("browser launched",true);
			
			String link = login.propertiesLogin("Url");
			driver.get(link);
			sDriver = driver;
			
			
			

  }

  @AfterClass
  public void afterClass() throws InterruptedException {
	  
	  Thread.sleep(3000);
	  driver.quit();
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
	
	


