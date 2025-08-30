package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchNews {
	WebDriver driver;
	
public SearchNews(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	
	@FindBy(id = "srchquery_tbox")
	private WebElement searchBar;
	
	
	@FindBy(xpath = "//input[@title='Search']")
	private WebElement searchBtn;
	
	@FindBy(id = "main_srchquery_tbox")
	private WebElement searchBarInNews;
	
	@FindBy(xpath = "//input[@class='newsrchbtn']")
	private WebElement searchBtnNews;
	
	@FindBy(xpath = "(//p[text()='1 min read'])[1]")
	private WebElement particularNews;
	
	
	

	public WebElement getParticularNews() {
		return particularNews;
	}



	public WebElement getSearchBtnNews() {
		return searchBtnNews;
	}



	public WebElement getSearchBarInNews() {
		return searchBarInNews;
	}



	public WebElement getSearchBtn() {
		return searchBtn;
	}



	public WebElement getSearchBar() {
		return searchBar;
	}
	
	
	
	

}
