package learnJava;

public class JavaRecusion_Sum {
	public int sum(int k) {
		if (k > 0) {
			return k + (k - 1);
		} else {
			return 0;
		}
	}

	// sum of natural numbers
	public static int FactorialRecursion(int n) {
		if (n == 0 || n == 1) {
			return 1;

		} else {
			return n * FactorialRecursion(n - 1);
		}

	}

	public static void main(String args[]) {
		JavaRecusion_Sum jsm = new JavaRecusion_Sum();
		int result = jsm.sum(4);
		System.out.println("Recursion:" + result);
			
		int n = 5; // You can change this to any number
		int result2 = FactorialRecursion(n);
		System.out.println("Factorial of " + n + " is: " + result2);

	}

}
