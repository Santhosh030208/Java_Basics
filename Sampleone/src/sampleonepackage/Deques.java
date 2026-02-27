package sampleonepackage;

import java.util.ArrayDeque;
import java.util.Deque;

public class Deques {
	
	public static void main (String [] args) {
		
		Deque<String> obj = new ArrayDeque<String>();
		
		obj.addFirst("Pink");
		obj.addLast("Meow");
		obj.add("Cat");
		obj.addFirst("Pussy");
		
		System.out.println(obj);
		
		obj.removeFirst();
		obj.removeLast();
		
		System.out.println(obj);
		
	}

}
