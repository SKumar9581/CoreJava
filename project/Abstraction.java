package project;

abstract class Vehical{
	abstract void start();
	void run() {
		System.out.println("running");
	}
}
class car extends Vehical{
	@Override
	void start() {
		System.out.println("car is Starting");
	}
}
class bike extends Vehical{
	@Override
	void start() {
		System.out.println("bike is Starting");
	}
}

public class Abstraction {
	public static void main(String[] args) {
		car c=new car();
		c.start();
		c.run();
		bike b=new bike();
		b.start();
	}
}
