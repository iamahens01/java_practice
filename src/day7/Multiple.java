package day7;

interface ItestA{
	int num=10;
	void methodA();
}

interface ItestB{
	int num=20;
	void methodB();
}

class TestF implements ItestA, ItestB{
	public void methodA() {
		System.out.println("Method A"+ ItestA.num);
	}
	public void methodB() {
		System.out.println("Methos B"+ ItestB.num);
		
	}
	
}
public class Multiple {

}
