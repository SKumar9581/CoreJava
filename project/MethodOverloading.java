package project;

public class MethodOverloading {
	static void show() {
		System.out.println("hello");
	}
	static void show(int a, int b) {
		System.out.println(b);
	}
	static void show(int a, float b) {
		System.out.println(b);
	}
public static void main(String[] args) {
	show();
	show(10,20);
	show(10,20f);
}
}
