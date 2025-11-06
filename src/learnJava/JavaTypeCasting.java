package learnJava;

public class JavaTypeCasting {
	public static void main(String args[]) {
		// Type casting converting bigger type to smaller type
		// example int to double
		// Widening casting Converting smaller type to bigger

		int i = 10;
		double h = i;
		System.out.println("Type Casting Converting Int to double:" + h);

		// Narrowing Casting
		double f = 236.234234d;
		// converting double to int
		int g = (int) f;
		System.out.println("Narrowing Casting:" + g);
		// Real time example
		int studentScore = 453;
		int maxScore = 500;
		float Percentage = (studentScore / (float) maxScore * 100);
		System.out.println("Student ScorePercentage:" + Percentage);
	}

}
