package vTigerTest;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import base.BaseClass;
import crm.vtiger.genericUtility.WebDriverUtility;
import vTigerObjectRepo.HomePage;

public class HomePageTest extends BaseClass
{
	WebDriverUtility wb=new WebDriverUtility();
	
@Test
public void organization() throws Exception 
{
	HomePage h=new HomePage(driver);
    h.getOrganization().click();
   
    
}

  
}



