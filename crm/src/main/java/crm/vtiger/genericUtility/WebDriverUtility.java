package crm.vtiger.genericUtility;

import java.awt.AWTException;
import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility {

public WebDriver launchBrowser(String browser) throws Exception {
		WebDriver driver = null;
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		return driver;

	}

	public void dropDown(WebElement ele, int i) {
		Select s = new Select(ele);
		s.selectByIndex(i);
	}

	public void dropDown(WebElement ele, String value) {
		Select s = new Select(ele);
		s.selectByValue(value);
	}

	/*
	 * public void logOut() throws AWTException { Actions a=new Actions(driver);
	 * a.moveToElement(driver.findElement(By.xpath(
	 * "//img[@src='themes/softed/images/user.PNG']"))).perform();
	 * a.moveToElement(driver.findElement(By.xpath("//a[text()='Sign Out']"))).click
	 * ().perform();
	 * 
	 * 
	 * }
	 */

}
