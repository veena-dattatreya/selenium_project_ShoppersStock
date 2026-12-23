package vTigerObjectRepo;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import crm.vtiger.genericUtility.WebDriverUtility;

public class HomePage {
	WebDriver driver;

    @FindBy(linkText="Organizations")
    private WebElement organization;
    
    @FindBy(linkText="Products")
    private WebElement products;
    
    @FindBy(linkText="Leads")
    private WebElement Leads;
	
    public HomePage(WebDriver driver)
    {
         this.driver=driver;
		PageFactory.initElements(driver,this);
	}
    
    

	public WebElement getOrganization()
	{
		return organization;
	}


	public WebElement getProducts()
	{
		return products;
	}

	
	public WebElement getLeads() {
		return Leads;
	}
	


	
    
}
