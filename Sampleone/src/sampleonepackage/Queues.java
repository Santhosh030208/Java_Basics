package sampleonepackage;

import java.util.LinkedList;
import java.util.Queue;

public class Queues {
	
	public static void main(String[] args) {
		
		Queue<Integer> obj = new LinkedList<Integer>();
		
		obj.add(35456);
		obj.add(346536);
		obj.add(235425);
		obj.add(8758647);
		obj.add(8556767);
		
		obj.poll();
		
		System.out.println(obj);
		System.out.println(obj.isEmpty());
		System.out.println(obj.peek());
		
	}

}
