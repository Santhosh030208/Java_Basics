package sampleonepackage;

public class Assignmentoperator {
	
	public static void main (String [] args) {
		
		int a = 69;
		a += 420;
		System.out.println(a);
		
		int b = 69;
		b -= 420;
		System.out.println(b);
		
		int c = 69;
		c *= 420;
		System.out.println(c);
		
		int d = 69;
		d /= 420;
		System.out.println(d);
		
		int e = 69;
		e %= 420;
		System.out.println(e);
		
		
		int x = 100;
		int y = 50;
		System.out.println(x < y);
		System.out.println(x > y);
		System.out.println(x <= y);
		System.out.println(x >= y);
		System.out.println(x != y);
		System.out.println(x == y);
		
		System.out.println((x < y) && (x == y));
		System.out.println((x > y) || (x == y));
		System.out.println(!!((x < y) || (x == y)));
		System.out.println(!!((x > y) && (x == y)));
	}

}
