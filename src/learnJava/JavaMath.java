package learnJava;

import java.util.Random;

public class JavaMath {
	public static void main(String args[]) {
		int x = 20, y = 50;
		System.out.println("Max of 2 integer:" + Math.max(x, y));
		System.out.println("Min of 2 integer:" + Math.min(x, y));
		System.out.println("Sqrt of x:" + Math.sqrt(x));
		int a = 2, b = 8;
		System.out.println("pow of:" + Math.pow(a, b));


Random random = new Random();
        int min = 50;
        int max = 100;
        int randomNumber = random.nextInt((max - min) + 1) + min; // 50 to 100 inclusive
        System.out.println("Random number: " + randomNumber);

	}

}
