package practice;

public class ReturnMethods {
	static int myMethod(int x,int y) {
		return x+y;
	}
	public static void main(String []args) {
		int z= myMethod(12,12);
		System.out.println(z);
	}
}
