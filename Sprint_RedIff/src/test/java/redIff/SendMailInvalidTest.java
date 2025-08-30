package redIff;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass;
import baseClassUtility.BaseClassLogin;
import genericUtility.ExcelUtility;
import genericUtility.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.Mail;

public class SendMailInvalidTest extends BaseClassLogin {
	
	@Test
	public void negativeTest() throws InterruptedException, EncryptedDocumentException, IOException {
		
		
		
		LoginPage lp=new LoginPage(driver);
		Thread.sleep(8000);
		lp.getSubmitBtn().click();
		Reporter.log("logged in");
		Thread.sleep(7000);
		Mail m=new Mail(driver);
		//m.getHomeicon().click();
		//HomePage hp=new HomePage(driver);
	//	hp.getMovies().click();
	
	
		Thread.sleep(7000);
		WebElement compose = m.getComposeBtn();
		compose.click();
		ExcelUtility e=new ExcelUtility();
		Thread.sleep(3000);
		
		String Subject = e.excelUtil("Create Account", 4, 1);
		WebDriverUtility util=new WebDriverUtility();
		util.waitForElementTobeClickable(driver,compose );
		
		m.getSubjectTf().sendKeys(Subject);
		Thread.sleep(3000);
		String Message = e.excelUtil("Create Account", 4, 2);
		m.enterMessage(Message);
		Thread.sleep(3000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));


            m.getSendBtn().click();	
           // WebElement subject = wait.until(ExpectedConditions.visibilityOfElementLocated(Subject)));
            
           
          //  Thread.sleep(2000);
            //m.getUserIcon().click();

            // Locate error message (banner at top)
//          WebElement errorMsg = driver.findElement(By.xpath("//div[contains(text(),'Please enter To email.')]"));
//            
//            String actualMsg = errorMsg.getText();
//
//           
//            String expectedMsg="mail should be sent";
             //Assert.assertEquals(actualMsg, expectedMsg, "Validation message is not matching!");

          // System.out.println("Validation error displayed correctly: " + actualMsg);
           Assert.assertFalse(true);
    
        }
            
		
		
		
		
	

}
