package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.BannerPage;
import pages.DashboardPage;
import pages.LoginPage;

public class BnnerTest extends BaseTest{
	
	@Test(priority=1)
	public void loginTest() throws InterruptedException {
		
		LoginPage lp= new LoginPage(driver);
		lp.login("admin@gmail.com", "*!D@dmin80");
		
		Assert.assertTrue(driver.getCurrentUrl().contains("admin/index"), "Login Failed");
		
}
	@Test(priority=2)
	public void selectDrop() throws InterruptedException {
		DashboardPage dp= new DashboardPage(driver);
		dp.selectDropdown("exam vidhi & next ranker (677)");
		
		//Thread.sleep(5000);
	}
	
//	@Test(priority=3)
//	public void addBanner() throws InterruptedException {
//	BannerPage bp= new BannerPage(driver);
//	
//	bp.openBannerPage();
//	
//	String filePath="C:\\Users\\Sarika Yadav\\Pictures\\AU08.png";
//	
//	bp.createBanner("testing data", filePath);
//	
//
//}
}