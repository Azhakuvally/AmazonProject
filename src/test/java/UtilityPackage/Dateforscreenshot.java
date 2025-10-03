package UtilityPackage;

import java.util.Date;

public class Dateforscreenshot {

	
		
		
	static Date d1 = new Date () ;
		
		static long time = d1.getTime() ;
		
		
		static Date d2 = new Date (time ) ;
		
		
		
		static 	String timenow = d2.toString() ;
		
		static String DD = timenow.substring(8,10) ;
		
		static String MMM = timenow.substring(4,7);
		
		static String YYYY = timenow.substring(timenow.length()-4) ;
		
		static String HH = timenow.substring(11, 13) ;
		
		static String MM = timenow.substring(14, 16) ;
		
		static String SS = timenow.substring(17, 19) ;
		
		static String newTime = DD+MMM+YYYY+HH+MM+SS ;
		
	

}