package base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;

import crm.vtiger.genericUtility.FileUtility;
import crm.vtiger.genericUtility.ListenersUtility;
import crm.vtiger.genericUtility.ThreadLocalClassObject;
import crm.vtiger.genericUtility.WebDriverUtility;
import vTigerObjectRepo.LoginPage;

@Listeners(ListenersUtility.class)
public class BaseClass {


	public WebDriver driver;

	WebDriverUtility wb = new WebDriverUtility();

	@BeforeSuite
	public void beforeConfigure() {

		System.out.println("BS");
	}

	@AfterSuite
	public void afterConfigur() {
		System.out.println("AS");
	}

	/*public void beforeClass() throws Exception {

	driver = wb.launchBrowser("chrome");
		FileUtility f = new FileUtility(driver);
		driver.get(f.propertyData("url"));
		ThreadLocalClassObject.setDriver(driver);*/
		


	@BeforeClass
	public void browserConfig() throws Exception
	{
	driver = wb.launchBrowser("chrome");
		FileUtility f = new FileUtility(driver);
		driver.get(f.propertyData("url"));
		ThreadLocalClassObject.setDriver(driver);
	}
	

	@BeforeMethod
	public void beforeMethod() throws Exception {
		LoginPage l = new LoginPage(driver);
		l.login();

	}

	@AfterMethod
	public void logout() throws InterruptedException {
		Actions a = new Actions(driver);
		Thread.sleep(1000);
		WebElement logout = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		a.moveToElement(logout).perform();
		Thread.sleep(3000);
		WebElement signout = driver.findElement(By.partialLinkText("Sign Out"));
		a.moveToElement(signout).click().perform();
	}

	@AfterClass
	public void afterClass() {
		ThreadLocalClassObject.getDriver().quit();
	}

}
