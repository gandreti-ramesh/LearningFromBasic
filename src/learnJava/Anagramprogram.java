package learnJava;

import java.util.Arrays;

public class Anagramprogram {
	public static boolean isAnagram(String s1, String s2) {
		// Remove spaces and convert to lowercase
		s1 = s1.replaceAll("\\s", "").toLowerCase();
		s2 = s2.replaceAll("\\s", "").toLowerCase();
		// If lengths are not equal, they can't be anagrams
		if (s1.length() != s2.length()) {
			return false;

		}
		// Convert strings to char arrays and sort them
		char[] arr1 = s1.toCharArray();
		char[] arr2 = s2.toCharArray();
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		// compare both arrays
		return Arrays.equals(arr1, arr2);

	}

	public static void main(String args[]) {
		// creating an object if the class
		String w1 = " BELOW";
		String w2 = "elbow";
		Boolean result = isAnagram(w1, w2);
		System.out.println("Are '" + w1 + "' and '" + w2 + "' anagrams? " + result);
	}

}
