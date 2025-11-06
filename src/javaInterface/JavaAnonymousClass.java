package javaInterface;

public class JavaAnonymousClass {
	// we are implementing Anonymous Class here
	public static void main(String args[]) {
		// Anonymous Class
		Greeting g = new Greeting() {
			public void EnglishWish() {
				System.out.println("Happy new Year");
			}
		};
		g.EnglishWish();
	}

}
