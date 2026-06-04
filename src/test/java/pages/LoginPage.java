package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="login_username")
	WebElement username;
	
	@FindBy(id="login_pwd")
	WebElement password;
	
	@FindBy(xpath="//button[text()='Sign in']")
	WebElement loginBtn;
	
	public void login(String user, String pass) throws InterruptedException {
		username.sendKeys(user);
		password.sendKeys(pass);
		
        Thread.sleep(6000);
		loginBtn.click();
	}
	
}
