package sampleonepackage;
import java.util.Arrays;

public class Array {
	public static void main (String [] args) {
		String [] color = {"Blue", "Green", "Red"};
		Integer [] numbers = {69, 420, 67, 1};
		
		System.out.println(Arrays.toString(color));
		System.out.println(Arrays.toString(numbers));
		
		System.out.println(color[2]);
		System.out.println(numbers[1]);
 	}
}
