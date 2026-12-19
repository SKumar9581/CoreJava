package project;

public class Employee {
  String name;
  int age=30;
  String clg="svpp";
  Employee(String name,int age){
	  this.name=name;
	  this.age=age;
  }
  void display() {
	System.out.println(""+name+"\n"+age+"\n"+clg);  
  }
	  public static void main(String[] args) {
		  Employee a=new Employee("Kumar",21);
		  a.display();
	  }
}
