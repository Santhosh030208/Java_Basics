package sampleonepackage;

public class Child1 extends Mom{
	
	public void education () {
		System.out.println("Electronics and Communications Engineering, Cybersecurity");
	}
	
	public static void main (String [] args) {
		Child1 obj = new Child1();
		
		obj.education();
		obj.food();
	}

}
