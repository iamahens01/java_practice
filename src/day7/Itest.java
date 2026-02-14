package day7;

public interface Itest {
	public final static int num1=10;
	int num2=20;
	void hello();
	default void bye() {
		System.out.println("Bye");
	}
	static void welcome() {
		System.out.println("Welcome");
	}
	

}

class TestA implements Itest{
	public void hello() {
		System.out.println("Hello");
	}
}
