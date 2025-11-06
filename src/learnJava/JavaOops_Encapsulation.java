package learnJava;

public class JavaOops_Encapsulation {
	// Declaring class variable with Access modifier as below
	private int Age;
	private String MaritalStatus;
	private String Designation;

	// we implements Encapsulation with get and set method

	// set method for age
	public int setAge(int Age) {
		return this.Age = Age;
	}

	// Get method
	public int getAge() {
		return Age;
	}

	// set method for MaritalStatus
	public String SetMaritalStatus(String MaritalStatus) {
		return this.MaritalStatus = MaritalStatus;
	}

	// Get method for MaritalStatus
	public String GetMaritalStatus() {
		return MaritalStatus;
	}

	public String GetDesignation() {
		return Designation;
	}

	public String SetDesignation(String Designation) {
		return this.Designation = Designation;
	}

	public static void main(String args[]) {
		JavaOops_Encapsulation JE = new JavaOops_Encapsulation();
		JE.setAge(30);
		JE.SetDesignation("A Catogory");
		JE.SetMaritalStatus("Married");
		System.out.println("Age:" + JE.getAge());
		System.out.println("Material Statu:" + JE.GetMaritalStatus());
		System.out.println("Designation:" + JE.GetDesignation());
	}
}
