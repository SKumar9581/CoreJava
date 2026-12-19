package project;
interface Anim{
	void sound();
	void eat();
}
class hen implements Anim{
	public void sound() {
		System.out.println("Hen sounds");
	}
	public void eat() {
		System.out.println("Hen eats");
	}
}
public class Interface {
	public static void main(String[] args) {
		hen h=new hen();
		h.sound();
		h.eat();
	}
}
