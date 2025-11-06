package javaEncapsulation;

public class JavaEncpsulationClass {
	// to Achieve Encapsulation first make Make variables private
	private int Age;
	private int DOB;
	private String Name;

	// next Step is to access the above declared private variable we use Access
	// modifier public
	// get method for age
	public int getAge() {
		return Age;
	}

//set method for age
	public int SetAge(int Age) {
		return this.Age = Age;
	}

	public int GetDOB() {
		return DOB;
	}
// Set method for DOB

	public int SetDOB(int DOB) {
		return this.DOB = DOB;
	}

	public static void main(String args[]) {
		JavaEncpsulationClass jvf = new JavaEncpsulationClass();
		System.out.println("Age:" + jvf.SetAge(30));
		System.out.println("DOB:" + jvf.SetDOB(1979));
	}
}
