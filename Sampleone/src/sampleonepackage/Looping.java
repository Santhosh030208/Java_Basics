package sampleonepackage;

public class Looping {
	
	public static void main (String [] args) {
		
//		int a = 100;
		
//		while (a <= 10) {
//			System.out.println(a);
//			a++;
//		}
		
		
//		do {
//			System.out.println(a);
//			a++;
//		}while (a <= 10);
		
		for(int a = 0; a <=10; a++) {
			
			if(a == 6){
				continue;
			}
			System.out.println(a);
		}
		
	}

}
	