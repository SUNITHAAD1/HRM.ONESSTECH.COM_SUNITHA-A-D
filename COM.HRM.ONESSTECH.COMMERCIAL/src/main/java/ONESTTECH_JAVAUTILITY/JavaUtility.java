package ONESTTECH_JAVAUTILITY;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	public int getRandomNumber()
	{
		Random r=new Random();
		 int randomNumber = 1000+r.nextInt(8999);
		 return randomNumber;
	}
	
	public void getAlphaNumericString()
	{
		
	}
	
	
	public String getSystemDateDDMMYYYY()
	{
		Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("ddMMyyyy");
		String startDate = sim.format(date);
		return startDate;
		
	}
	
	public String setSystemDateDDMMYYYY(int days)
	{
		Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("ddMMyyyy");
		Calendar cal=sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,days);
		String endDate = sim.format(cal.getTime());
		return endDate;
	}

}
