package practice;

public class MethodParameters {
	static void myMethod(String fname) {
		System.out.println(fname+" Stars!");
	}
	public static void main(String[]args) {
		myMethod(" Rebal");
		myMethod("  Super");
		myMethod("   Multi");
	}
}
