package project;

class animal{
	void sound() {
		System.out.println("Animals make sound");
	}
}
class dog extends animal{
	@Override
	void sound() {
		System.out.println("Dog barks");
	}
}
class cat extends animal{
	@Override
	void sound() {
		System.out.println("Cat Meows");
	}
}
public class RuntimePolimorphism {
	public static void main(String[] args) {
		animal a;
		a=new dog();
		a.sound();
		a=new cat();
		a.sound();
	}
}
