package sampleonepackage;

public class Sampleoneclass {
	
	public void age () {
		System.out.println("Older than Yoda");
	}
	public void name () {
		System.out.println("Niggesh");
	}
	public void dob () {
		System.out.println(20030208);
	}
	
	public static void main (String [] args) {
		Sampleoneclass objectnamehere = new Sampleoneclass();
		objectnamehere.name();
		objectnamehere.age();
		objectnamehere.dob();
	}
}
