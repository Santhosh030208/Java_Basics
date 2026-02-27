package sampleonepackage;

public class Constructor {
	
//	Constructor(){
//		System.out.println("Default Constructor");
//	}
//	
//	public static void main (String [] args) {
//		Constructor o = new Constructor();
//	}
	
	
	
	
	// Parameterized Constructor
//	String name;
//	int age;
//		
//	Constructor(String n, int a){
//		name = n;
//		age = a;
//	}
//	
//	public static void main (String [] args) {
//		Constructor o = new Constructor("San", 22);
//		System.out.println(o.name);
//		System.out.println(o.age);
//	}
	
	
	
	
	//Copy Constructor
	String name;
	
	Constructor (String s){
		name = s;
	}
	Constructor (Constructor s){
		name = s.name;
	}
	
	public static void main (String [] args) {
		Constructor s1 = new Constructor ("San");
		Constructor s2 = new Constructor (s1);
		System.out.println(s2.name);
		
	}

}
