package redIff;

import java.io.IOException;
import java.lang.classfile.attribute.StackMapFrameInfo.VerificationTypeInfo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertiesUtility;
import genericUtility.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.Mail;
import objectRepository.SignUp;
import objectRepository.VerificatioNMob;

//@Listeners(ListnerUtility.ListinerImplClass.class)
public class CreateAcountAndSndMailTest extends BaseClass {
	
	@Test
	public void performsignUpTest() throws IOException, InterruptedException {
		
		

		Thread.sleep(4000);
		JavaUtility j=new JavaUtility();
		int ran = j.generateRandom();
		
		HomePage hp=new HomePage(driver);
		try {
		  hp.getCreateAccount().click();
		}
		catch (Exception e) {
			driver.findElement(By.linkText("Create Account")).click();
		}
		
		PropertiesUtility prop=new PropertiesUtility();
		WebDriverUtility wdu=new WebDriverUtility();
		//SignUp su=new SignUp(driver);
		//CREATING ACCOUNT BY READING DATA FROM EXCEL
		SignUp sp=new SignUp(driver);
		String FullName = prop.properties("FullName");
		sp.getFullNameTf().sendKeys(FullName);
		Thread.sleep(2000);
		
		String ChooseRedIffMail = prop.properties("ChooseRedIffMail");
		sp.getRedIffMailIdTf().sendKeys(ChooseRedIffMail+ran);
		Thread.sleep(2000);
		
		String password = prop.properties("password");
		sp.getPasswordTf().sendKeys(password);
		Thread.sleep(2000);
		String retypePassword = prop.properties("retypePassword");
		sp.getRetypePasswordTf().sendKeys(retypePassword);
		Thread.sleep(2000);
		
		
		
		String day = prop.properties("day");
		wdu.dropDownVisibleText(sp.getDayDD(),day );
		Thread.sleep(2000);
		
		String month = prop.properties("month");
		wdu.dropDownVisibleText(sp.getMonthDD(),month );
		Thread.sleep(2000);
		
		String year = prop.properties("Year");

		wdu.dropDownVisibleText(sp.getYearDD(),year);
		Thread.sleep(2000);
		
		//String Gender = prop.properties("Gender");
		sp.getGenderRadioBtn().click();
		Thread.sleep(2000);
		
		String live = prop.properties("Ilive");
		wdu.dropDownVisibleText(sp.getLiveDD(), live);
		Thread.sleep(2000);
		
		String city = prop.properties("City");
		wdu.dropDownVisibleText(sp.getCityDD(), city);
		Thread.sleep(2000);
		
		String RecEmail = prop.properties("RecEmail");
		sp.getRecoveryEmail().sendKeys(RecEmail);
		Thread.sleep(2000);
		
		String MobNo = prop.properties("MobNo");
		sp.getMobNO().sendKeys(MobNo);
		Thread.sleep(6000);
		
		sp.getRegisterBtn().click();
		Thread.sleep(15000);
		
		
		VerificatioNMob vm=new VerificatioNMob(driver);
		vm.getVerifybtn().click();
		
		Thread.sleep(3000);
		
		
		vm.getGoToInboxBtn().click();
		Thread.sleep(6000);
		sp.getGetStarted().click();
		Thread.sleep(6000);
		sp.getSkip().click();
		

		
		Mail mail=new Mail(driver);
		mail.getComposeBtn().click();
		
		ExcelUtility util=new ExcelUtility();
		String To = util.excelUtil("Create Account", 3, 0);
		mail.getTotf().sendKeys(To);
		
		String Subject = util.excelUtil("Create Account", 3, 1);
		mail.getSubjectTf().sendKeys(Subject);
		
		String Message = util.excelUtil("Create Account", 3, 2);
		mail.enterMessage(Message);
		
		Thread.sleep(5000);
		
		mail.getSendBtn().click();
		Thread.sleep(5000);
		
		
		//mail.getUserIcon().click();
		String expectedMsg = "Inbox";
		
		WebElement inbox = driver.findElement(By.xpath("(//div[text()='Inbox'])[2]"));
		
	   String actualMsg = inbox.getText();
	   
	   Assert.assertEquals(actualMsg, expectedMsg,"Message not sent" );
	   Reporter.log("Message sent");
		 
		
		
		
		
		
		
		
		
		
	}

}
