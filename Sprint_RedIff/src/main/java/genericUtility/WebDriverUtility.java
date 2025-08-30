package genericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
WebDriver driver;
//public static WebDriver sdriver;
	
	public WebDriver launchBrowser(String Browser) {
	     WebDriver driver;
	    ChromeOptions options=new ChromeOptions();
			options.addArguments("--disable-notifications");
//	    options.addArguments("--incongnito");
	     
	     
		
		if(Browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver(options);
			
		}else if(Browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}else if(Browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}else {
			driver=new ChromeDriver(options);
		}
		
		return driver;
	}
	
	
	public  void waitForPageToLoadAndMaximize(WebDriver driver) {
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	

	
	public void dropDownVisibleText(WebElement ele,String text) {
		Select s=new Select(ele);
		s.selectByVisibleText(text);
	}
	public void dropDownByValue(WebElement ele, String value) {
	    Select s = new Select(ele);
	    s.selectByValue(value);
	}
	
	public void waitForElementTobeClickable(WebDriver driver, WebElement ele) {
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
	}
	//actions.moveToElement(element).click().perform();
	//Actions act=new Actions(driver);
	
	

}
