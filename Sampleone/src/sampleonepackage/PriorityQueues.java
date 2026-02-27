package sampleonepackage;

import java.util.PriorityQueue;

public class PriorityQueues {
	
	public static void main (String [] args) {
		
		PriorityQueue<Integer> obj = new PriorityQueue<Integer>();
		
		obj.add(43544645);
		obj.add(23423);
		obj.add(1343242);
		obj.add(2342254);
		obj.add(68756758);
		obj.add(547567657);
		
		System.out.println(obj);
		
		obj.poll();
		
		System.out.println(obj);
		
		obj.poll();
		
		System.out.println(obj);
		
	}

}
