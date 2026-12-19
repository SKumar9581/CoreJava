package project;

interface calculator{
	double add();
	double sub();
	double mul();
}
class examp implements calculator{
	public double add() {
		double a=10.123;
		System.out.println("Addition");
		return a;
	}
	public double sub() {
		double b=20.123;
		System.out.println("Substraction");
		return b;
	}
	public double mul() {
		double c=30.123;
		System.out.println("Multiplication");
		return c;
	}
	public double add(double a,double b) {
		return a+b;
	}
}
public class exampleInterface {
	public static void main(String[] args) {
		examp e=new examp();
		System.out.println(e.add());
		System.out.println(e.sub());
		System.out.println(e.mul());
		System.out.println(e.add(10.123,20.123));
	}
}
