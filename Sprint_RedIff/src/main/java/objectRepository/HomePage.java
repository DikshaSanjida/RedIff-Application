package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	
	
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}

	@FindBy(linkText = "Create Account")
	private WebElement createAccount;
	
	@FindBy(linkText = "Sign in")
   private WebElement login;
	
	
	@FindBy(xpath = "(//span[@class=\"navlink\"])[2]")
	private WebElement newslink;
	
	
	
	@FindBy(xpath = "//div[@class='homesprite menuicon']")
	private WebElement menuIcon;
	
	@FindBy(linkText = "MOVIES")
	private WebElement movies;
	
	@FindBy(linkText = "SPORTS")
	private WebElement sports;
	
	@FindBy(xpath = "//p[text()='MOVIES']")
	private WebElement moviesSection;
	
	@FindBy(linkText = "Headlines")
	private WebElement moviesHeadlines;
	
	
	@FindBy(linkText = "Shreya Sings, Janhvi-Sid Dance!")
	private WebElement particularNews;
	
	
	
	public WebElement getParticularNews() {
		return particularNews;
	}



	public WebElement getMoviesHeadlines() {
		return moviesHeadlines;
	}



	public WebElement getMoviesSection() {
		return moviesSection;
	}



	public WebElement getSports() {
		return sports;
	}
	
	

	public WebElement getMovies() {
		return movies;
	}




	public WebElement getMenuIcon() {
		return menuIcon;
	}




	public WebElement getNewslink() {
		return newslink;
	}




	public WebElement getLogin() {
		return login;
	}




	public WebElement getCreateAccount() {
		return createAccount;
	}
	
	

}
