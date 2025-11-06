package java_Abstraction;

public class WeInhertAbstractClass extends NewAbstraction {

	public WeInhertAbstractClass(int x, int y) {
		super(x, y);
		// TODO Auto-generated constructor stub
	}

	public static void main(String args[]) {
		WeInhertAbstractClass Child = new WeInhertAbstractClass(20, 30);
		System.out.println("value of x:" + Child.x + "," + "\n" + "Value of Y:" + Child.y);

	}
}
