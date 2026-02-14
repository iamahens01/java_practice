package day6;
class UserA{
	int num1=10;
	static void hello() {
		System.out.println("hello");
	}
}
class UserB extends UserA{
	int num2=20;
	static void hello() {
		System.out.println("bye");
	}
}
public class Program_Polymorphism {
	public static void main(String[] args) {
		UserA obj= new UserB();
		obj.hello();
	}

	
}
