package genericUtility;

import java.util.Date;
import java.util.Random;

public class JavaUtility {
	
	public int generateRandom() {
		Random ran=new Random();
		int r=ran.nextInt(3000);
		return r;
	}
	
//	public String getSystemDateAndTimeForSS() {
//		Date d= new Date();
//		String currDateAndTime =
//
//		d.toString().replace(" ", "_").replace(":", "_");
//
//		return currDateAndTime;
//		}

	public String dateForScreenshot() {
		Date d= new Date();
		String currDateAndTime =

		d.toString().replace(" ", "_").replace(":", "_");

		return currDateAndTime;
		
	}

}
