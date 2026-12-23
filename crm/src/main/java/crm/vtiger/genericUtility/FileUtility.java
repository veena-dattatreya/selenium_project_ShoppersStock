package crm.vtiger.genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;

public class FileUtility {
	

	public FileUtility(WebDriver driver) {
		
	}

	public String propertyData(String key) throws Exception
	{
		 Properties p=new Properties();
		 	FileInputStream fis=new FileInputStream(IPathConstant.property);
			p.load(fis);
			String value=p.getProperty(key);
			return value;
			
	}
	

}
