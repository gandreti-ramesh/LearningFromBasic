package learnJava;

public class JavamethodOverloading {
	public String BankName;

	public JavamethodOverloading(String BankName) {
		this.BankName = BankName;
	}

	public String PaymentMethod(int card, String name, int DOB) {
		return "Card: " + card + ", Name: " + name + ", DOB: " + DOB;

	}

	public String PaymentMethod(int UPI, String UpiID) {
		return "UPI:" + UPI + "," + "UPI_ID" + UpiID;
	}

	public String PaymentMethod(int Userid, String password, boolean isSecure) {
		return "Userid" + Userid + "," + "Passowrd:" + "," + isSecure;
	}

	public static void main(String args[]) {
		JavamethodOverloading jmv = new JavamethodOverloading("HSBC");
		System.out.println("Bank Name:" + jmv.BankName);
		System.out.println("Payment using UPI:" + "\n" + jmv.PaymentMethod(2345121, "ramesh@upid"));
		System.out.println("Payment using netbanking:" + "\n" + jmv.PaymentMethod(546721, "mypassword", true));
		System.out.println("Payment using Card" + "\n" + jmv.PaymentMethod(2342342, "RAMESH", 1979));

	}
}
