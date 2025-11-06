package learnJava;

public class JavaCallingConstructorfromAnotherConstructor {
	int yearManifacturing;
	String brandName;
	int Quantity;

	// Constructor Overloading with 2 parameters
	public JavaCallingConstructorfromAnotherConstructor(String brandName, int Quantity) {
		this.brandName = brandName;
		this.Quantity = Quantity;
	}

	// Constructor Overloading with 1 parameters and Calling a Constructor from
	// Another Constructor
	public JavaCallingConstructorfromAnotherConstructor(int Quantity) {
		// Call the two-parameter constructor to reuse code and set a default Quantity
		this("AUDI", Quantity);

	}

//Constructor Overloading with 3 parameters
	public JavaCallingConstructorfromAnotherConstructor(String brandName, int Quantity, int yearManifacturing) {
		this.brandName = brandName;
		this.Quantity = Quantity;
		this.yearManifacturing = yearManifacturing;
	}

	// Method to print car information
	public void display() {
		System.out.println(
				"Brand: " + brandName + ", Quantity: " + Quantity + " Year Of Manifacturing: " + yearManifacturing);
	}

	public static void main(String[] args) {
		JavaCallingConstructorfromAnotherConstructor obj = new JavaCallingConstructorfromAnotherConstructor("Suzuki",
				5);
		obj.display();
		JavaCallingConstructorfromAnotherConstructor obj1 = new JavaCallingConstructorfromAnotherConstructor("Suzuki",
				6, 1979);
		obj1.display();
	}

}
