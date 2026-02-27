package sampleonepackage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Datetime {
	
	public static void main (String [] args) {
		
		LocalDate dt = LocalDate.now();
		System.out.println(dt);
		
		LocalTime tt = LocalTime.now();
		System.out.println(tt);
		
		LocalDateTime dtt = LocalDateTime.now();
		System.out.println(dtt);
		
		System.out.println(dtt.getDayOfMonth());
		System.out.println(dtt.getHour());
		System.out.println(dtt.getMinute());
		System.out.println(dtt.getSecond());
		System.out.println(dtt.getYear());
		System.out.println(dtt.getMonthValue());
		System.out.println(dtt.getMonth());
	}

}
