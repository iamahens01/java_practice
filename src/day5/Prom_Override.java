package day5;
class TestA{
	void hello() {
		System.out.println("Hello");
	}
}

class TestB extends TestA{
	void hello() {
		System.out.println("bye");
	}
}
public class Prom_Override {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TestB obj = new TestB();
		obj.hello();   

	}

}
