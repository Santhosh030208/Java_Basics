package sampleonepackage;

public class Overridingcat {
	
	public void vocalisation () {
		System.out.println("cat MEWS");
	}
	
	public static void main (String [] args) {
		
		Overridingdog dog = new Overridingdog();
		dog.vocalisation();
		
		Overridingcat cat = new Overridingcat();
		cat.vocalisation();
	}

}
