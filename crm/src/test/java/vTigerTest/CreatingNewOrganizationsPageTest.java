package vTigerTest;

import java.awt.AWTException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import base.BaseClass;
import crm.vtiger.genericUtility.ExcelUtility;
import crm.vtiger.genericUtility.JavaUtility;
import crm.vtiger.genericUtility.ListenersUtility;
import crm.vtiger.genericUtility.ThreadLocalClassObject;
import vTigerObjectRepo.CreatingNewOrganizationsPage;
import vTigerObjectRepo.HomePage;

public class CreatingNewOrganizationsPageTest extends BaseClass {
	JavaUtility j=new JavaUtility();
	ExcelUtility e=new ExcelUtility();
	
	@Test(priority=1)
	public void createOrg() 
	{  HomePage h=new HomePage(driver);

        h.getOrganization().click();
        
		CreatingNewOrganizationsPage co=new CreatingNewOrganizationsPage(driver);
		co.enterOrgName("xyxz"+j.randomNumber());
		
		String s1 = co.getOrgnameinfo().getText();
		String s2 = co.getOrgTitleinfo().getText();
		
		Assert.assertTrue(s2.contains(s1));

		// ThreadLocalClassObject.getTest().log(Status.INFO, "organization created and varified");
		//ThreadLocalClassObject.getTest().log(Status.INFO, "Organization created");
		
		
	}
	
	@Test(priority=2)
	public void searchOrg() throws InterruptedException, AWTException
	{
		HomePage h=new HomePage(driver);
      //  h.getOrganization().click();--->failed to get screenshot
		CreatingNewOrganizationsPage co=new CreatingNewOrganizationsPage(driver);
		co.searchOrgnization("xyz"+j.randomNumber());
		
	}
	@Test(priority=3)
	public void searchOrg1() throws Exception
	{
	   
		HomePage h=new HomePage(driver);
        h.getOrganization().click();
		CreatingNewOrganizationsPage co=new CreatingNewOrganizationsPage(driver);
		co.searchOrgnization1(e.excelData("org_name", 3, 0),2);
		ThreadLocalClassObject.getTest().log(Status.INFO,"organisation searched");
	}
	

}
