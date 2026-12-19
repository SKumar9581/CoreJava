package project;

class Animal{
	void eat() {
		System.out.println("Eating");
	}
}
class Cat extends Animal{
	void name() {
		System.out.println("Cat");
		super.eat();
	}
}
class Dog extends Animal{
	void name() {
		System.out.println("Dog");
		super.eat();
	}
}

public class HyrachicalInheritance {
 public static void main(String[] args) {
	 Cat c=new Cat();
	 Dog d=new Dog();
	 c.name();
	 d.name();
 }
}
