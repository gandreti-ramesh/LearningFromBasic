package learnJava;

public class JavaClassMethods_Car {

	public int speed(int speed_kmph) {
		return speed_kmph;

	}

	public String CarBrand(String Brand) {
		return Brand;
	}

//method with return String data as return type 
	public String Carcolor(String Color) {
		return Color;
	}

//method with no return type and static type method 
	public static void carType() {
		int length = 3000;
		if (length >= 3000) {
			System.out.println("Car is SUV");
		} else {
			System.out.println("Vehical is not SUV");
		}
	}

	public static void main(String args[]) {
		JavaClassMethods_Car car = new JavaClassMethods_Car();
		System.out.println("Car Speed in KMHPH:" + car.speed(300));
		System.out.println("Car Brand:" + car.CarBrand("Volvo"));
		System.out.println("Car color:" + car.Carcolor("Flash red"));
		// calling method directly as method is static type
		carType();
	}
}
