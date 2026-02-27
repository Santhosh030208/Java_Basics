package sampleonepackage;

public class Stringmethods {
	
	public static void main (String [] args) {
		String a = "San";
		System.out.println(a.length());
		
		String ba = "San";
		String bb = "Lux";
		System.out.println(ba.concat(bb));
		
		String c = "Santozzz";
		System.out.println(c.charAt(6));
		
		String d = "evonwfji";
		System.out.println(d.toUpperCase());
		
		String e = "SDJIFBWEK";
		System.out.println(e.toLowerCase());
		
		String f = "I don't know Java so I wanna learn Java";
		System.out.println(f.replace("Java", "Python"));
		System.out.println(f.replaceFirst("Java", "Python"));
	}

}
