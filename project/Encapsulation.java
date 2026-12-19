package project;
class Demo1{
	private int age;
	void setAge(int age) {
		this.age=age;
	}
	int getAge() {
		return age;
	}
}
public class Encapsulation {
 public static void main(String[] args) {
	 Demo1 d=new Demo1();
	 d.setAge(21);
	 int a=d.getAge();
	 System.out.println(a);
 }
}
