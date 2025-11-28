package practice;

public class WhileLoopExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int battery=20;
		while(battery > 0) {
			System.out.println("Slowly Battery was dead :"+battery+"%");
			battery-= 1;
			
		}
		System.out.println("Your phone will be off");
	}

}
