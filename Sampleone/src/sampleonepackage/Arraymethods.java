package sampleonepackage;

import java.util.Arrays;

public class Arraymethods {
	
	public static void main (String [] args) {
		
//		String [] a = {"Green", "Blue", "Red", "Cyan"};
//		System.out.println(a.length);
//		
//		Arrays.sort(a);
//		System.out.println(Arrays.toString(a));
		
		
		
		StringBuffer o = new StringBuffer("Hello");
		o.append(" World");
		System.out.println(o);
		
		StringBuffer o2 = new StringBuffer("Hllo");
		o2.insert(1, "e");
		System.out.println(o2);
		
		StringBuffer o3 = new StringBuffer("Heello");
		o3.delete(2, 3);
		System.out.println(o3);
		
		StringBuffer o4 = new StringBuffer("Hollo");
		o4.replace(1, 2, "e");
		System.out.println(o4);
		
		StringBuffer o5 = new StringBuffer("Hello");
		o5.reverse();
		System.out.println(o5);
		
	}

}
