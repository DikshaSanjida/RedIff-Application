package objectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Mail {
	
	
	WebDriver driver;
	
	
	
	public Mail(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	
	@FindBy(id = "Mail-Write-New-Email")
	private WebElement composeBtn;


	@FindBy(xpath = "//input[@id='newMail-to']")
	private WebElement Totf;
	
	@FindBy(xpath = "//input[@placeholder='Subject']")
	private WebElement subjectTf;
	
	
	@FindBy(xpath = "//iframe[@class='cke_wysiwyg_frame cke_reset']")
	private WebElement messageTf;
	
	
	@FindBy(xpath = "//body[@class='cke_editable cke_editable_themed cke_contents_ltr ckeditor4VayuUi']")
	private WebElement messageBody;
	
	
	@FindBy(xpath = "//div[@aria-label='Send Mail']/parent::div")
	private WebElement sendBtn;
	
	@FindBy(xpath = "//button[contains(.,'Attach File')]")
	private WebElement attachFileBtn;
	
	@FindBy(xpath = "//span[@class='cke_button_icon cke_button__bold_icon']")
	private WebElement boldBtn;
	
	
	@FindBy(id = "cke_11")
	private WebElement textStyle;
	
	@FindBy(xpath = "//div[text()='Drafts']")
	private WebElement draftBtn;
	
	//@FindBy(xpath = "(//input[@type='checkbox'])[1]")
//	@FindBy(xpath = "//input[@class='PrivateSwitchBase-input css-1m9pwf3']")
//	private WebElement checkBox;
//	
//	@FindBy(xpath = "//div[@class='MuiGrid-root MuiGrid-item MuiGrid-grid-xs-true jss7806 jss7835 css-kxu0dz']")
//	private WebElement sendBtn; 
//	
//	
	
	@FindBy(xpath = "//div[text()='Sent']")
	private WebElement sent;
	
	
	@FindBy(xpath = "(//input[@class='PrivateSwitchBase-input css-1m9pwf3'])[2]")
	private WebElement particularMail;
	
	@FindBy(xpath = "//input[@aria-label='select all desserts']")
    private WebElement selectAll;
	
	
@FindBy(xpath = "//label[text()='Save as ']")
private WebElement keepDraft;

@FindBy(xpath = "//div[@aria-label='Delete']")
private WebElement deleteBtn;

@FindBy(xpath = "//div[text()='Trash']")
private WebElement trash;

@FindBy(xpath = "(//input[@class='PrivateSwitchBase-input css-1m9pwf3'])[2]")
private WebElement sentCheckBox;

@FindBy(xpath = "//div[@aria-label='Move']")
private WebElement restore;

@FindBy(xpath = "(//div[@id='Inbox'])[2]")
private WebElement restoreInbox;


@FindBy(xpath = "//div[text()='US']")
private WebElement userIcon;

@FindBy(xpath = "(//input[@class='PrivateSwitchBase-input css-1m9pwf3'])[7]")
private WebElement colourIcon;

@FindBy(xpath = "//div[text()=' Sign Out']")
private WebElement logoutBtn;


@FindBy(id = "cke_11_text")
private WebElement font;

@FindBy(xpath = "(//div[text()='Inbox'])[1]")
private WebElement inboxSideBar;






	public WebElement getInboxSideBar() {
	return inboxSideBar;
}


	public WebElement getFont() {
	return font;
}


	public WebElement getUserIcon() {
	return userIcon;
}


public WebElement getColourIcon() {
	return colourIcon;
}


public WebElement getLogoutBtn() {
	return logoutBtn;
}


	public WebElement getTrash() {
	return trash;
}


public WebElement getSentCheckBox() {
	return sentCheckBox;
}


public WebElement getRestore() {
	return restore;
}


public WebElement getRestoreInbox() {
	return restoreInbox;
}


	public WebElement getDeleteBtn() {
	return deleteBtn;
}


	public WebElement getKeepDraft() {
	return keepDraft;
}


	public WebElement getSelectAll() {
		return selectAll;
	}


	public WebElement getParticularMail() {
		return particularMail;
	}


	public WebElement getSent() {
		return sent;
	}


	public WebElement getTextStyle() {
		return textStyle;
	}


	public WebElement getDraftBtn() {
		return draftBtn;
	}


//	public WebElement getCheckBox() {
//		return checkBox;
//	}
//

	public WebElement getSendBtn() {
		return sendBtn;
	}


	public WebElement getBoldBtn() {
		return boldBtn;
	}


	public WebElement getAttachFileBtn() {
		return attachFileBtn;
	}


	@FindBy(xpath = "//*[name()='svg' and @id='HomeMenuProduct']")
	private WebElement homeicon;
	
	
	


	public WebElement getComposeBtn() {
		return composeBtn;
	}


	public WebElement getHomeicon() {
		return homeicon;
	}


	public WebElement getTotf() {
		return Totf;
	}


	public WebElement getSubjectTf() {
		return subjectTf;
	}


	public WebElement getMessageTf() {
		return messageTf;
	}


	
	
	public void enterMessage(String message) {
	    driver.switchTo().frame(messageTf);  // switch into the iframe
	  
	      messageBody.sendKeys(message);
	   
	    driver.switchTo().defaultContent();  // switch back to main page
	}

	

}
