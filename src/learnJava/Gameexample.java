package learnJava;

public class Gameexample {
	// Double of given number method
	public int doublemethod(int x) {
		return x * 2;
	}

// Square root of given number
	public double sqareroot(double x) {
		return Math.sqrt(x);
	}

	public static void main(String args[]) {
		Gameexample gm = new Gameexample();
		int result = 0;
		for (int i = 1; i <= 5; i++) {
			result = gm.doublemethod(i);
			System.out.println("Given number:" + i + " its Double: " + result);
		}
		for (int i = 4; i < 100; i += 2) {
			double result1 = gm.sqareroot(i);
			System.out.println("Square root of:" + i + ":" + result1);

		}
	}
}
