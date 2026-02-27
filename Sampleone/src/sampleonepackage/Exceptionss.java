package sampleonepackage;

import java.util.ArrayList;
import java.util.Scanner;

public class Exceptionss {
	
	public static void main(String[] args) {
		
//		System.out.println(100/0); 				Arithmetic Exception
		
		
		
//		int [] arr = {12,23,34,45,56};
//		System.out.println(arr[10]);            Array Index Out of Bounds Exception
		
		
		
//		ArrayList<String> obj = new ArrayList<String>();
//		obj.add("Dawg");						Index out of bounds Exception
//		System.out.println(obj.get(5));	
		
		
		
//		String a = null;
//		System.out.println(a.length()); 		Null Pointer Exception
		
		
		
//		String b = "Niiggggaaaaaaaa";
//		System.out.println(b.charAt(23));		String Index Out of bounds Exception
		
		
		
//		Scanner obj = new Scanner(System.in);
//		int age = obj.nextInt();				Input mismathc Exception
		
		
		
//		String a = "12353";
//		System.out.println(a + 6);
//		
//		int b = Integer.parseInt(a);
//		System.out.println(b + 6);
//		
//		String test = "123ss455";
//		int tester = Integer.parseInt(test);	Number format Exception
//		System.out.println(tester + 5);
		
		
		
//		System.out.println("Nigga");
//		try {
//			System.out.println(100/0);
//		}catch(Exception a) {
//			a.printStackTrace();
//		}										Try Catch is used to show the output even after error occurs
//		System.out.println("Chigga");
		
		
		
		Scanner scan = new Scanner(System.in);
		System.out.println("hello");
		try {
		System.out.println("enter a num");
		int a = scan.nextInt();
		}catch(Exception e ) {
			e.printStackTrace();
		}
		System.out.println("enter age");
		}
		}
