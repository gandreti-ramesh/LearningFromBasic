package learnJava;

public class JavaConstructors {
	int x, y;

	public JavaConstructors() {
		x = 5;
		y = 30;
	}

	public static void main(String args[]) {
		JavaConstructors jc = new JavaConstructors();
		System.out.println("Valueof x:" + jc.x);
		System.out.println("Value of Y:" + jc.y);
	}
}
