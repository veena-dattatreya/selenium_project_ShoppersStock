package crm.vtiger.genericUtility;

import java.util.Date;
import java.util.Random;

public class JavaUtility {

	public int randomNumber() {
		Random ran = new Random();
		return ran.nextInt(2000);
	}

	public String date() {
		return new Date().toString().replace(" ", "_").replace(":", "_");
	}
}
