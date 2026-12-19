package project;
class D{
	void run() {
		System.out.println("Running");
	}
}
class E extends D{
	void show() {
		System.out.println("Display");
		super.run();
	}
}
public class Super {
	public static void main(String[] args) {
		E b=new E();
		b.show();
	}

}
