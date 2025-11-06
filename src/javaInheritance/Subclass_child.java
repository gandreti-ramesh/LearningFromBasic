package javaInheritance;

// Super class is being inherited by the subclass

public class Subclass_child extends SuperClass_Parent {
	String designation;

//child class method
	public void displayDesignation() {
		System.out.println("Designation: " + designation);
	}

	public static void main(String args[]) {
		Subclass_child JC = new Subclass_child();
		JC.age = 30;
		JC.name = "kUMAR";
		JC.designation = "DR";
		JC.displayDetails();
		JC.displayDesignation();
	}

}
