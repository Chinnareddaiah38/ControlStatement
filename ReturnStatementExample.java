package practice;

public class ReturnStatementExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("ATM Started");
		verifyPIN(1234);
		System.out.println("cash withdrawl sucessfull on screen");
	}
	public static void verifyPIN(int pin) {
		if(pin !=1234) {
			System.out.println("your payment will be failed!");
			return;
		}
		System.out.println("pin correct your payment will be processed");
	}
}
