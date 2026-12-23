package vTigerObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import crm.vtiger.genericUtility.JavaUtility;
import crm.vtiger.genericUtility.WebDriverUtility;

public class CreatingNewOrganizationsPage {
	 WebDriver driver;
	 JavaUtility j=new JavaUtility();
	
	//create icon
	@FindBy(xpath="//img[@title='Create Organization...']")
	private WebElement create;
	
	
	 public CreatingNewOrganizationsPage(WebDriver driver)
	    {
	         this.driver=driver;
			PageFactory.initElements(driver,this);
		}

	public WebElement getCreate() {
		return create;
	}
	//organization1 text field
	@FindBy(name="accountname")
	private WebElement name;


	public WebElement getName()
	{
		return name;
	}
	
	//save button
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement save;
	
	public WebElement getSave() {
		return save;
	}

	public void enterOrgName(String s)
	{ getCreate().click();
		getName().click();
		getName().sendKeys(s);
		getSave().click();
	}
	
	
	@FindBy(xpath="//input[@name='search_text' and @class='txtBox']")
	private WebElement searchbox;


	public WebElement getSearchbox() {
		return searchbox;
	}
	WebDriverUtility wb=new WebDriverUtility();
	//in dd
	
	@FindBy(id="bas_searchfield")
	private WebElement ddin;
	
	@FindBy(name="submit")
	private WebElement searchnow;
	
	public WebElement getSearchnow(){
		return searchnow;
	}
  
	public void searchOrgnization(String s) throws InterruptedException 
	{
		getSearchbox().click();
		getSearchbox().sendKeys(s);
		wb.dropDown(ddin, 2);
         getSearchnow().click();
		
	}
	
	public void searchOrgnization1(String s,int index) throws Exception 
	{
		getSearchbox().click();
		getSearchbox().sendKeys(s);
	    wb.dropDown(ddin, index);
        getSearchnow().click();
    }
	
	
	//assertion
	@FindBy(id="dtlview_Organization Name")
	private WebElement Orgnameinfo;
	
	@FindBy(xpath="//span[contains(text(),'Organization Information')]")
	private WebElement orgTitleinfo;


	public WebElement getOrgnameinfo() {
		return Orgnameinfo;
	}

	public WebElement getOrgTitleinfo() {
		return orgTitleinfo;
	}
	
	
	
	
}
