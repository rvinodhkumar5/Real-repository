package Hardcoding;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class ExpectedDate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
				Date d=new Date();
				System.out.println(d);	
				SimpleDateFormat sim= new SimpleDateFormat("dd-MM-yyyy");
				String currentdate = sim.format(d);
				System.out.println("currentdate");
				Calendar cal=sim.getCalendar();
				cal.add(cal.DAY_OF_MONTH, 15);
				String expecteddate = sim.format(cal.getTime());
				System.out.println(expecteddate);
				
			}

	}


