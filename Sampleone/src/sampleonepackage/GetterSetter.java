package sampleonepackage;

public class GetterSetter {
	
	public static void main (String [] args) {
		Encapsulation obj = new Encapsulation();
		
		obj.setId(3542);
		obj.setName("Santhosh");
		
		System.out.println(obj.getName());
		System.out.println(obj.getId());
	}

}
