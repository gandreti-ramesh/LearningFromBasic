package learnJava;

public class JavaOperators {
	public static void main(String args[]) {
//Write a Java program to swap two numbers with using a third variable.
		int a = 30;
		int b = 40;
		int temp = 0;
		temp = b;
		b = a;
		a = temp;
		System.out.println("Check the value of a,b" + "Value a:" + a + "Value b:" + b);
		// without using third variable
		int a1 = 5;
		int b1 = 10;
		System.out.println(a1++ + ++b1);

	}
}
