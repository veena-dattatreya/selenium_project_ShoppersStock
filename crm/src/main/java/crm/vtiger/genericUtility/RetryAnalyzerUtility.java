package crm.
vtiger.genericUtility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerUtility implements IRetryAnalyzer{
int count=0;
int countlimit=5;

	@Override
	public boolean retry(ITestResult result) {
		if(count<countlimit)
		{
			return true;
			
		}
		
		return false;
	}

	

}
