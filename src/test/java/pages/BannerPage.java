package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class BannerPage {
	
	WebDriver driver;
	
	public BannerPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//a[contains(@href,'banner_management')]")
	WebElement bannerMenu;
	
	@FindBy(xpath="//button[@class='btn btn-xs mr-2']")
	WebElement addBtn;
	
	@FindBy(id ="btypeid")
	WebElement bannerType;
	
	@FindBy(id="banner_location")
	WebElement location;
	
	@FindBy(id="banner_title")
	WebElement title;
	
	@FindBy(xpath="//input[@type='file']")
	WebElement fileUpload;
	
	@FindBy(id="btnSubmit")
	WebElement submit;
	
	public void openBannerPage() throws InterruptedException {
		Thread.sleep(5000);
		bannerMenu.click();
	}
	
	public void createBanner(String bannerTitle, String filePath) throws InterruptedException {
		
		Thread.sleep(5000);
		addBtn.click();
		Thread.sleep(5000);
		 new Select(bannerType).selectByVisibleText("Application");
		 new Select(location).selectByValue("1");
		 
		 title.sendKeys(bannerTitle);
		 fileUpload.sendKeys(filePath);
		 
		 submit.click();
		 
	}
	
	

}
