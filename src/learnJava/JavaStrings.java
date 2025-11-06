package learnJava;

public class JavaStrings {
	public static void main(String args[]) {
		// String concatenation
		String s1 = "Ramesh";
		String s2 = "Kumar";
		System.out.println("Both String contact:" + s1.concat(s2));
		System.out.println("String length of both:" + s1.length() + "," + s2.length());
		// Strign 1 to upper case
		System.out.println("Converting String 1 to upper:" + s1.toUpperCase());
		System.out.println("Converting String 2 to upper:" + s2.toUpperCase());
		// find index of character in a String
		System.out.println("Find the index of character:" + s1.indexOf("m"));
		System.out.println("Find the index of character:" + s1.indexOf("R"));
		// find character at the index of a string
		System.out.println("Find the character:" + s1.charAt(3));
		// trim method
		String s3 = " Hello";
		System.out.println("Trim the front:" + s3.trim());
	}

}
