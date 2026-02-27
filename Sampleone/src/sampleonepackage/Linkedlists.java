package sampleonepackage;

import java.util.LinkedList;

public class Linkedlists {
	
	public static void main (String [] args) {
			
			LinkedList<String> obj = new LinkedList<String>();
			obj.add("Dawg");
			obj.add("Gyomei");
			obj.add("Rengoku");
			obj.add("Akaza");
			obj.add("Tanjiro");
			
			obj.addFirst("Nezuko");
			obj.addLast("Muzan");
			
			obj.remove(1);
			obj.removeFirst();
			obj.removeLast();
			
			
			obj.set(0, "Nigga");
			
			System.out.println(obj);
			System.out.println(obj.get(3));
			System.out.println(obj.size());
			System.out.println(obj.getFirst());
			System.out.println(obj.getLast());

}
}