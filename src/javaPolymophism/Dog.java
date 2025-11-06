package javaPolymophism;

public class Dog extends Animal {
	// implementing Method Overriding (Runtime Polymorphism)
	// Here Sound already implemented in parent class Animal
	// it is being override in child class Dog as below
	@Override
	public void sound() {
		System.out.println("Dog Barks");
		 System.out.println(super.type); 
		
	}

	public static void main(String[] args) {
		Animal a = new Dog(); // Parent reference, child object
		a.sound(); // Calls Dog's overridden method
	}

}
