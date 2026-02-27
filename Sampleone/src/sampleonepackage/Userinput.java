package sampleonepackage;
import java.util.Scanner;

public class Userinput {
	
	public static void main (String [] args) {
		
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter the details");
		
		String name = obj.nextLine();
		System.out.println("Your official name is " +name);
		
		int age = obj.nextInt();
		System.out.println("Your age is " +age);
	}

}
