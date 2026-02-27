package sampleonepackage;

public class HDFC implements Interface{
	
	public void current () {
		System.out.println("Current Account");
	}
	public void savings() {
		System.out.println("Savings Account");
	}
	
	public static void main (String [] args) {
		
		HDFC obj = new HDFC();
		obj.current();
		obj.savings();
	}

}
