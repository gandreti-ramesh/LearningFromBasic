package learnJava;

public class JavaMethod {
	public static void mymethod() {
		System.out.println("mymethod is executed ");
	}

	public String mymethod1(String name) {
		return name = "ramesh";
	}

	public static void main(String args[]) {
		mymethod();
		JavaMethod jm = new JavaMethod();
		String result = jm.mymethod1("Rajesh");
		System.out.println("Creating object of class and calling method:" + result);

	}

}
