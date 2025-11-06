package learnJava;

import java.util.Scanner;

public class JavaUserInput {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String");
		String username = sc.nextLine();
		System.out.println("Entred user:" + username);
		String reverseduserName = new StringBuilder(username).reverse().toString();
		System.out.println("reversed username:" + reverseduserName);
	}

}
