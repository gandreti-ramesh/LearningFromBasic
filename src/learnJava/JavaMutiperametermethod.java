package learnJava;

public class JavaMutiperametermethod {
	public static void mymethod(int age, String name) {
		System.out.println("Name:" + name + ", " + "Age:" + age);
		// return name;
	}

	public int Area(int length, int breath) {
		return length * breath;
	}

	public static void main(String args[]) {
		// JavaMutiperametermethod jm = new JavaMutiperametermethod();
		mymethod(40, "Ramesh");
		JavaMutiperametermethod jm = new JavaMutiperametermethod();
		int result = jm.Area(30, 40);
		System.out.println("Area of rectangle:" + result);
		// System.out.println("Result:" + result);
	}

}
