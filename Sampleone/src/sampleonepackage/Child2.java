package sampleonepackage;

public class Child2 extends Mom{
	
	public void education () {
		System.out.println("Automation and Robotics, Full Stack");
	}
	
	public static void main  (String [] args) {
		Child2 obj = new Child2();
		obj.education();
		obj.food();
	}

}
