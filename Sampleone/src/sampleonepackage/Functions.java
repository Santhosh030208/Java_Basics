package sampleonepackage;

public class Functions {
	
	public static int Addnumber (int a, int b) {
		return a + b;
	}
	public static int Subnumber (int a, int b) {
		return a - b;
	}
	public static int Mulnumber (int a, int b) {
		return a * b;
	}
	public static int Divnumber (int a, int b) {
		return a / b;
	}
	public static int Modnumber (int a, int b) {
		return a % b;
	}
	
	public static void main (String [] args) {
		int add = Addnumber(420,69);
		System.out.println(add);
		
		int sub = Subnumber(420,69);
		System.out.println(sub);
		
		int mul = Mulnumber(420, 69);
		System.out.println(mul);
		
		int div = Divnumber(420,69);
		System.out.println(div);
		
		int mod = Modnumber(420,69);
		System.out.println(mod);
	}

}
