package redIff;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass;
import baseClassUtility.BaseClassLogin;
import genericUtility.ExcelUtility;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.Mail;
import objectRepository.SearchNews;

public class SearchNewsTest extends BaseClass {
	
	
	
	@Test
	public void searchNewsTest() throws InterruptedException, EncryptedDocumentException, IOException {
		
	
		Reporter.log("search a news ");
			
		
		HomePage hp=new HomePage(driver);
	//	clicking on the hamburger
		   hp.getMenuIcon().click();
		  //click on news 
		   SearchNews news=new SearchNews(driver);
		   //type the data what you want to search
		   ExcelUtility ex=new ExcelUtility();
		    String data=ex.excelUtil("Search News", 1, 0);
		   
		   news.getSearchBar().sendKeys(data);
		   news.getSearchBtn().click();
		   //this is for scrolling the page
		   JavascriptExecutor js = (JavascriptExecutor) driver;
		   js.executeScript("window.scrollBy(0, 6000)"); 

		   Thread.sleep(4000);
		   js.executeScript("window.scrollTo(0, 0)");
		   Thread.sleep(3000);
		   
		   WebElement searchHeading = driver.findElement(By.xpath("//h1[@class='sechd']"));

		// Get the actual text
		String actualText = searchHeading.getText();

		// Expected text
		String expectedText = "Search results for 'Olympics'";

		// Assertion
		Assert.assertEquals(actualText, expectedText, "Search results heading text did not match!");
		Reporter.log("Search results heading matched for Olympics",true);
	
	
		
		   //locate the searchbar
		   news.getSearchBarInNews().click();
		   //clear the previous searched data
		   news.getSearchBarInNews().clear();
		   //search for another data what you want to search
       String data2=ex.excelUtil("Search News", 2 , 0);
		   
		   news.getSearchBarInNews().sendKeys(data2);
		   news.getSearchBtnNews().click();
		   
		   WebElement searchHeading2 = driver.findElement(By.xpath("(//h1[@class='sechd'])[1]"));

			// Get the actual text
			String actualText2 = searchHeading2.getText();

			// Expected text
			String expectedText2 = "Search results for 'Entertainment'";

			// Assertion
			Assert.assertEquals(actualText2, expectedText2, "Search results heading text did not match!");
			Reporter.log("Search results heading matched for Entertainment",true);
			
		
	
		   Thread.sleep(5000);
		   //navigate to back screen
		   driver.navigate().back();
		   Thread.sleep(5000);
		   //again navigate to back screen
		   driver.navigate().back();
		   Thread.sleep(5000);
           //again click on hamburger icon
		   hp.getMenuIcon().click();
		   Thread.sleep(2000);
		   //click on movies
		   hp.getMoviesSection().click();
		   Thread.sleep(2000);
		   //click on headlines the page will be displayed
		   hp.getMoviesHeadlines().click();
		   Thread.sleep(2000);
		   
		   WebElement searchMsg3 = driver.findElement(By.linkText("Movies News"));
		   String actualMsg3 = searchMsg3.getText();
		   
		   String expextedMsg3 = "Movies News";
		   Assert.assertEquals(actualMsg3, expextedMsg3,"Search results heading text did not match!");
		   Reporter.log("Search results heading matched for Movies",true);
			
		  
		   //click on a particular news
		  // news.getParticularNews().click();
		   //hp.getParticularNews().click();
		   //hp.getMovies().click();
		   
		  
	}
		   
		
			
		
	}


