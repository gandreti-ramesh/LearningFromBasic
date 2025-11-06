package javaPolymophism;

import learnJava.*;

public class methodOverloadingTest extends JavamethodOverloading {

	public methodOverloadingTest(String BankName) {
		super(BankName);
		// TODO Auto-generated constructor stub
	}

	public static void main(String args[]) {
		JavamethodOverloading JLR = new JavamethodOverloading("HDFC");
		System.out.println("Bank Name:" + JLR.BankName);
		System.out.println("Payment using UPI:" + "\n" + JLR.PaymentMethod(2345121, "ramesh@upid"));
		System.out.println("Payment using netbanking:" + "\n" + JLR.PaymentMethod(546721, "mypassword", true));
		System.out.println("Payment using Card" + "\n" + JLR.PaymentMethod(2342342, "RAMESH", 1979));
	}
}
