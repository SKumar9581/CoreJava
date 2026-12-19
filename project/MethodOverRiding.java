package project;

class A{
	void run() {
		System.out.println("Running");
	}
}
class B extends A{
	void run() {
		System.out.println("Stopped");
	}
	void show() {
		System.out.println("display");
	}
}

public class MethodOverRiding {
	public static void main(String[] args) {
	B b=new B();
	b.run();
	b.show();
	}
}
