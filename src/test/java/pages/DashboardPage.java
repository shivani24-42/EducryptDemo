package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage {
	WebDriver driver;
	
	public DashboardPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id="select2-select_admin-container")
	WebElement  dropdown;
	
	@FindBy(xpath="//ul[@id='select2-select_admin-results']//li[@class='select2-results__option select2-results__option--selectable']")
	List<WebElement> options;
	
	public void selectDropdown(String name) throws InterruptedException {
		//Thread.sleep(5000);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();
				
		//dropdown.click();
		//Thread.sleep(10000);
		wait.until(ExpectedConditions.visibilityOfAllElements(options));
		for(WebElement item: options) {
			if( item.getText().equals(name)) {
				item.click();
				break;
			}
		}
		
	}
	
	
	

}
