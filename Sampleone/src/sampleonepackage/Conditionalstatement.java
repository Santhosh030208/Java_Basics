package sampleonepackage;

public class Conditionalstatement {
	
	public static void main (String [] args) {
		
//		int age = 20;
//		
//		if (age > 20) {
//			System.out.println("You are allowed to work");
//		}else if(age == 20) {
//			System.out.println("You will be checked before decision can be made");
//		}else {
//			System.out.println("You are not allowed to work");
//		}
		
		int day = 5;
		
		switch (day) {
		
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("Tuesday");
			break;
		case 3:
			System.out.println("Wednesday");
			break;
		default:
			System.out.println("Invalid");
			break;
		}
		
	}

}
