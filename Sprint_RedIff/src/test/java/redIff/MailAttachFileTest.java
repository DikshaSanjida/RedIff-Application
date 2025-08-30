package redIff;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClassUtility.BaseClassLogin;
import genericUtility.ExcelUtility;
import genericUtility.WebDriverUtility;
import objectRepository.LoginPage;
import objectRepository.Mail;

//@Listeners(ListnerUtility.ListinerImplClass.class)
public class MailAttachFileTest extends BaseClassLogin {
	
	
	@Test
	public void attachFileTest() throws InterruptedException, EncryptedDocumentException, IOException, AWTException {
		//login
		LoginPage lp=new LoginPage(driver);
		Thread.sleep(8000);
		lp.getSubmitBtn().click();
		Thread.sleep(20000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		//click on compose
		Mail m=new Mail(driver);
		WebElement compose = m.getComposeBtn();
		compose.click();
		WebDriverUtility wtil=new WebDriverUtility();
		wtil.waitForElementTobeClickable(driver,compose );
		//fetch data from excel file
		ExcelUtility util=new ExcelUtility();
		String To = util.excelUtil("Create Account", 2, 0);
		m.getTotf().sendKeys(To);
		Thread.sleep(5000);
		String Subject = util.excelUtil("Create Account", 2, 1);
		m.getSubjectTf().sendKeys(Subject);
		Thread.sleep(5000);
		
		
		m.getBoldBtn().click();
		Thread.sleep(5000);
		
//		String FontStyle = util.excelUtil("TEXT STYLE", 1, 0);
//		m.getFont().sendKeys(FontStyle);
//		
//		Thread.sleep(5000);
		String Message = util.excelUtil("Create Account", 2, 2);
		m.enterMessage(Message);
		//attach 
		m.getAttachFileBtn().click();
		
		Thread.sleep(5000);
		
		//Robot class
		StringSelection ss = new StringSelection("C:\\Users\\HP\\Pictures\\Screenshots\\photo.jpg");
		Thread.sleep(5000);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		
		Thread.sleep(6000);
		m.getKeepDraft().click();
		
		
		
		 WebElement actualOutput = driver.findElement(By.xpath("//div[text()='Mail has been saved in Draft.']"));
		  
		  String actualMsg = actualOutput.getText();
		  String expectedMsg = "Mail has been saved in Draft.";
				
				
				//System.out.println(actualMail);
				Assert.assertEquals(expectedMsg, actualMsg,"actual and expected is not same");
				Reporter.log("actual and expected is same",true);
				
	//	Thread.sleep(6000);
	//	m.getUserIcon().click();
		
		
	}

}
