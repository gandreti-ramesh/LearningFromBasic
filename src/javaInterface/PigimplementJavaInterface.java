package javaInterface;

public class PigimplementJavaInterface implements JavaInterface, JavaSecondInterFace {

	@Override
	public void sound() {
		System.out.println("Ping Sounds ..oink..oink");

	}

	@Override
	public void legs() {
		System.out.println("Pig is 4 leg animal");

	}

	@Override
	public void color() {
		System.out.println("Color of the Animal");
	}

	@Override
	public void behaviour() {
		System.out.println("Wild behaviour");
	}

	public static void main(String args[]) {
		PigimplementJavaInterface PG = new PigimplementJavaInterface();
		PG.sound();
		PG.legs();
		PG.color();
		PG.behaviour();
	}

}
