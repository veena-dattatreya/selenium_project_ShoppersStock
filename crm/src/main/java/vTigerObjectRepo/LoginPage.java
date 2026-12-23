package vTigerObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import crm.vtiger.genericUtility.FileUtility;

public class LoginPage {
	WebDriver driver;
	@FindBy(name="user_name")
	private WebElement username;
	
	@FindBy(name="user_password")
	private WebElement password;
	
	@FindBy(id="submitButton")
	private WebElement login;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void login() throws Exception
	 {   
		FileUtility f=new FileUtility(driver);
	String	user=f.propertyData("un");
	String	pass=f.propertyData("pw");
  //l.login(f.propertyData("un"),f.propertyData("pw"));
		username.clear();
		username.sendKeys(user);
		password.clear();
		password.sendKeys(pass);
		login.click();
		
	}
	
}
