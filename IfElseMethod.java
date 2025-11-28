package practice;

public class IfElseMethod {
	static void checkAge(int age) {
		if(age<18) {
			System.out.println("Acess not granted ! you are not enough old");
		}else {
			System.out.println("Acess Granted! you are enough to old");
		}
	}
	public static void main(String[]args) {
		checkAge(22);
	}
}
