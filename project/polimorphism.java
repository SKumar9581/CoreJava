package project;

class Calc{
	void add(int a) {
		System.out.println("integer:"+a);
	}
	void add(float b) {
		System.out.println("float:"+b);
	}
	void add(double c) {
		System.out.println("double:"+c);
	}
}
public class polimorphism {
	public static void main(String[] args) {
		Calc c=new Calc();
		c.add(10);
		c.add(10.12f);
		c.add(10.123);
	}
}
