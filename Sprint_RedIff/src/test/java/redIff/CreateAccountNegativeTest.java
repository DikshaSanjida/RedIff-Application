package redIff;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass;
import genericUtility.PropertiesUtility;
import genericUtility.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.SignUp;

public class CreateAccountNegativeTest extends BaseClass {
	
	
	@Test
	public void createAccntTest() throws IOException, InterruptedException {
		
		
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
		
		SignUp sp=new SignUp(driver);
		String FullName = prop.properties("FullName");
		sp.getFullNameTf().sendKeys(FullName);
		Thread.sleep(2000);
		
		String ChooseRedIffMail = prop.properties("ChooseRedIffMail");
		sp.getRedIffMailIdTf().sendKeys(ChooseRedIffMail);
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
		sp.getMobNO().sendKeys("8765");
		Thread.sleep(6000);
		
		sp.getRegisterBtn().click();
				
//		WebElement errorMsg = driver.findElement(By.xpath("//span[@id='errmsgInfo']"));
//        
//        String actualMsg = errorMsg.getText();
//
//       
//        String expectedMsg="User should be registered";
//         Assert.assertEquals(actualMsg, expectedMsg, "Validation message is not matching!");
//
//       System.out.println("Validation error displayed correctly: " + actualMsg);
       Assert.assertFalse(true);
		
		
		
		
	}

}
