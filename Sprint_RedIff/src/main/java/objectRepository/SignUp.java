package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignUp {
	
	WebDriver driver;
	
	
	
	public SignUp(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
	}

	@FindBy(xpath = "//input[@placeholder='Enter your full name']")
	private WebElement fullNameTf;
	
	@FindBy(xpath = "//input[@placeholder='Enter Rediffmail ID']")
	private WebElement redIffMailIdTf;
	
	@FindBy(id = "newpasswd")
	private WebElement passwordTf;
	
	@FindBy(xpath = "//input[@placeholder='Retype password']")
	private WebElement retypePasswordTf;
	
	@FindBy(className = "day")
	private WebElement dayDD;
	
	@FindBy(xpath = "//select[@class='middle month']")
	private WebElement monthDD;
	
	@FindBy(xpath = "//select[@class='year']")
	private WebElement yearDD;
	
	@FindBy(xpath = "//label[text()='Female']")
	private WebElement genderRadioBtn;
	
	
	
	
	
	public WebElement getGenderRadioBtn() {
		return genderRadioBtn;
	}

	@FindBy(id = "country")
	private WebElement liveDD;
	
	@FindBy(xpath = "//option[text()='Select']/..")
	private WebElement cityDD;
	
	@FindBy(id = "mobno")
	private WebElement mobNO;
	
	@FindBy(xpath = "//input[@placeholder='Enter recovery email']")
	private WebElement recoveryEmail;
	
	@FindBy(xpath = "//input[@id='Register']")
	private WebElement registerBtn;
	
	@FindBy(xpath = "//button[text()='Get Started']")
	private WebElement getStarted;
	
	@FindBy(xpath = "//button[text()='Skip']")
	private WebElement skip;
	
	

	public WebElement getGetStarted() {
		return getStarted;
	}

	public WebElement getSkip() {
		return skip;
	}

	public WebElement getFullNameTf() {
		return fullNameTf;
	}

	public WebElement getRedIffMailIdTf() {
		return redIffMailIdTf;
	}

	public WebElement getPasswordTf() {
		return passwordTf;
	}

	public WebElement getRetypePasswordTf() {
		return retypePasswordTf;
	}

	public WebElement getDayDD() {
		return dayDD;
	}

	public WebElement getMonthDD() {
		return monthDD;
	}

	public WebElement getYearDD() {
		return yearDD;
	}

	public WebElement getLiveDD() {
		return liveDD;
	}

	public WebElement getCityDD() {
		return cityDD;
	}

	public WebElement getMobNO() {
		return mobNO;
	}

	public WebElement getRecoveryEmail() {
		return recoveryEmail;
	}

	public WebElement getRegisterBtn() {
		return registerBtn;
	}
	
	
	
	

}
