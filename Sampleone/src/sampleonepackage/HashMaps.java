package sampleonepackage;

import java.util.HashMap;

public class HashMaps {
	
	public static void main(String[] args) {
		
		HashMap <String, String> obj = new HashMap<String, String>();
		
		obj.put("India","Delhi");
		obj.put("Japan","Tokyo");
		obj.put("UK","London");
		obj.put("INDIA","Delhi");
		obj.put("Australia","Canberra");
		
		obj.replace("INDIA", "Delhi", "Chennai");
		obj.remove("INDIA");
		
		System.out.println(obj);
		System.out.println(obj.get("India"));
		
		
	}

}
