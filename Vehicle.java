package practice;

public class Vehicle {
	void start() {
		System.out.println("Vehicle is started");
	}
}
	class Car extends Vehicle{
		void move() {
			System.out.println("It will move very speed");
		}
	}
	class Bike extends Vehicle{
		void kick() {
			System.out.println("Bike was kicked Very Hard!");
		}
	}

