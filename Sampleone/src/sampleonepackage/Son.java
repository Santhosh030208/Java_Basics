package sampleonepackage;

public class Son extends Father{
	
	public static void main (String [] args) {
		Son obj = new Son ();
		
		obj.Education();
		obj.property();
		obj.vehicle();
		obj.sotthu();
		
	}
	
	public void Education () {
		System.out.println("Higher Secondary");
		System.out.println("Automation & Robotics");
		System.out.println("Java Full Stack");
	}

}