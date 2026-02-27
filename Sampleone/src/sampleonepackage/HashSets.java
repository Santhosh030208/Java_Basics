package sampleonepackage;

import java.util.HashSet;

public class HashSets {
	
	public static void main (String [] args) {
		
		HashSet<String> obj = new HashSet<String>();
		
		obj.add("Red");
		obj.add("Pink");
		obj.add("Yellow");
		obj.add("Blue");
		obj.add("Green");
		obj.add("Black");
		obj.add("Purple");
		obj.add("Purple");
		obj.remove("Purple");
		
		System.out.println(obj);
		System.out.println(obj.contains("blue"));
		System.out.println(obj.contains("Blue"));
		System.out.println(obj.isEmpty());
		System.out.println(obj.size());
	}

}
