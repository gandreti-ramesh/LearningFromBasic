package learnJava;

public class ConstructorParameters {
	int modelyear;
	String modelName;

	public ConstructorParameters(int s1, String s2) {
		modelyear = s1;
		modelName = s2;
	}

	public static void main(String[] args) {
		ConstructorParameters myCar = new ConstructorParameters(1969, "Mustang");
		System.out.println(myCar.modelyear + " " + myCar.modelName);
	}
}
