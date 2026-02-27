package sampleonepackage;


//Arraylist is better than linked list cuz it's easier to fetch the data

import java.util.ArrayList;

public class Arraylists {
	
	public static void main (String [] args) {
		
		ArrayList<String> obj = new ArrayList<String>();
		obj.add("Dawg");
		obj.add("Gyomei");
		obj.add("Rengoku");
		obj.add("Akaza");
		obj.add("Tanjiro");
		
		obj.remove(1);
		
		obj.set(0, "Nigga");
		
		System.out.println(obj);
		System.out.println(obj.get(3));
		System.out.println(obj.size());
		
	}

}
