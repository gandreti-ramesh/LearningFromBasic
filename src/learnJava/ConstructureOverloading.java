package learnJava;

public class ConstructureOverloading {
	int x, y, z;

	public ConstructureOverloading(int x) {
		this.x = x;
	}

	public ConstructureOverloading(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public ConstructureOverloading(int x, int y, int z) {
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public void display() {
		System.out.println("x = " + x + ", y = " + y + ", z = " + z);
	}

	public static void main(String args[]) {
		ConstructureOverloading obj1 = new ConstructureOverloading(10);
		ConstructureOverloading obj2 = new ConstructureOverloading(10, 20);
		ConstructureOverloading obj3 = new ConstructureOverloading(10, 20, 30);
		obj1.display();
		obj2.display();
		obj3.display();

	}
}
