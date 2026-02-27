package sampleonepackage;

public class Overloading {
	public void student(int rollnumber) {
		System.out.println(rollnumber);		
	}
	public void student(String name) {
		System.out.println(name);
	}
	public void student(short salary) {
		System.out.println(salary);
	}
	
	public static void main (String [] args) {
		Overloading obj = new Overloading();
		obj.student(3542);
		obj.student("Santhosh");
		obj.student(20000000);
	}

}
