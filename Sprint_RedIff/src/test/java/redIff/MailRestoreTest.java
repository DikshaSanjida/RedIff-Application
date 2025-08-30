package redIff;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import baseClassUtility.BaseClassLogin;
import genericUtility.ExcelUtility;
import genericUtility.WebDriverUtility;
import objectRepository.LoginPage;
import objectRepository.Mail;

//@Listeners(ListnerUtility.ListinerImplClass.class)
public class MailRestoreTest extends BaseClassLogin {
	
	
	@Test
	public void restoreTest() throws InterruptedException, EncryptedDocumentException, IOException {
		//doing login
		LoginPage lp=new LoginPage(driver);
		Thread.sleep(8000);
		lp.getSubmitBtn().click();
		Thread.sleep(7000);
		//mail object
		Mail m=new Mail(driver);
		m.getInboxSideBar().click();
		Thread.sleep(5000);
		
//  List<WebElement> expectedOutput = driver.findElements(By.xpath("//div[@class='MuiGrid-root jss14567 jss14571 css-rfnosa']"));
//		
//		int expectedMail = expectedOutput.size();
//		System.out.println(expectedMail);
//		
  //going to sent link
		m.getSent().click();
		Thread.sleep(5000);
		//m.getSelectAll().click();
		//click on the checkbox of the particular mail
		m.getParticularMail().click();
		Thread.sleep(5000);
		//click on dlt
		m.getDeleteBtn().click();
		Thread.sleep(5000);
		//go to trash
		m.getTrash().click();
		Thread.sleep(5000);
		//click on a particular mail
		m.getSentCheckBox().click();
		Thread.sleep(5000);
		//click on restore
		m.getRestore().click();
		Thread.sleep(5000);
		//then option shows where to store the mail
		m.getRestoreInbox().click();
		Thread.sleep(5000);
//		m.getInboxSideBar().click();
//		Thread.sleep(5000);
//		
   WebElement actualOutput = driver.findElement(By.xpath("//div[@class='MuiAlert-message css-1xsto0d']"));
  
  String actualMsg = actualOutput.getText();
  String expectedMsg = "1 mails moved to Inbox folder successfully";
		
		
		//System.out.println(actualMail);
		Assert.assertEquals(expectedMsg, actualMsg,"actual and expected is not same");
		Reporter.log("actual and expected is same",true);
		
		
		//m.getUserIcon().click();
		//Thread.sleep(5000);
		//m.getColourIcon().click();
		
		
		//m.getDraftBtn().click();
		
		//m.getCheckBox().click();
		
		
//		 String expectedSubject = "1 mails moved to Inbox folder successfully";  // <-- put actual subject text
//	      //   WebElement actualSubject = driver.findElement(By.xpath("//div[contains(text(),'" + expectedSubject + "')]"));
//		 WebElement actualSubject = driver.findElement(By.xpath("//p[text()='1 mails moved to Inbox folder successfully'])"));
//	         String actual = actualSubject.getText();
//
//	        // Assert
//	        Assert.assertEquals(actual, expectedSubject, "Not matching");
//
//	        System.out.println("Yes restored");
		
		
		
		//actualOutput=
		
		
		
		
		
	}

}
