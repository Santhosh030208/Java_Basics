package sampleonepackage;
import java.util.Stack;

public class Stacks {

	public static void main (String [] args) {
		
		Stack<Integer> obj = new Stack();
		
		obj.push(56);
		obj.push(37);
		obj.push(35654);
		obj.push(2345);
		
		obj.pop();
		
		
		System.out.println(obj);
		System.out.println(obj.peek());
		System.out.println(obj.isEmpty());
		
	}
}
