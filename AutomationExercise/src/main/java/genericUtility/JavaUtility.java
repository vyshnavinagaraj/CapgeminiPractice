package genericUtility;

import java.util.Date;

public class JavaUtility {
	public String getSystemDateAndTimeForSS() {
		Date d= new Date();
		String currDateAndTime =d.toString().replace(" ", "_").replace(":", "_");

		return currDateAndTime;
		}
}
