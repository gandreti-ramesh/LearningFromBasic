package learnJava;

public class JavaNestedClass {
	int x = 6;

	public class Javainnerclass {
		int y = 5;
	}

	public static void main(String args[]) {
		JavaNestedClass JO = new JavaNestedClass();
		JavaNestedClass.Javainnerclass Ji = JO.new Javainnerclass();
		System.out.println("Inner class value:" + Ji.y);
	}

}
