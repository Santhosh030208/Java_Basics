package sampleonepackage;

import java.util.LinkedHashMap;

public class LinkedHashMaps {
	
	public static void main(String[] args) {
			
			LinkedHashMap <String, String> obj = new LinkedHashMap<String, String>();
			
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