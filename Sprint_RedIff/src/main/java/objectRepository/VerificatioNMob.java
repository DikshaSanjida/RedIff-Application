package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VerificatioNMob {
	
	
	
	WebDriver driver;
	
	
	public VerificatioNMob(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}

	@FindBy(id = "verificationcodemobvel")
	private WebElement verifycodeTf;
	
	@FindBy(xpath = "//input[@class='submitbtn']")
	private WebElement verifybtn;
//	
//	@FindBy(xpath = "//a[text()='Go to MyPage now >>']")
//	private WebElement goToMyPageLink;
//	
//	
//	
//	
//
//	public WebElement getGoToMyPageLink() {
//		return goToMyPageLink;
//	}
	
	@FindBy(xpath = "//input[@name='Go to Inbox']")
	private WebElement goToInboxBtn;
	
	

	public WebElement getGoToInboxBtn() {
		return goToInboxBtn;
	}

	public WebElement getVerifycodeTf() {
		return verifycodeTf;
	}

	public WebElement getVerifybtn() {
		return verifybtn;
	}
	
	
	

}
