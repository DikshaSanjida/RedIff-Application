package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	
WebDriver driver;
	
	
	
	  public LoginPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	@FindBy(xpath = "//input[@id='login1']")
	private WebElement redIffMail;
	
	@FindBy(xpath = "//input[@id='password']")
	private WebElement password;
	
	@FindBy(xpath = "//button[@name='proceed']")
	private WebElement loginbtn;
	
	
	
	@FindBy(id = "submitBtn")
	private WebElement submitBtn;
	
	
	

	public WebElement getSubmitBtn() {
		return submitBtn;
	}

	public WebElement getRedIffMail() {
		return redIffMail;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}
	
	public void login(String redIffMail,String password) {
		getRedIffMail().sendKeys(redIffMail);
		getPassword().sendKeys(password);
		getLoginbtn().click();
	}

}
