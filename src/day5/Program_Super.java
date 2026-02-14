package day5;



class Parent2{
	String house;
	Parent2(String house){
		this();
		System.out.println("one");
	}
	Parent2(){
		System.out.println("Two");
	}
}

class Child1 extends Parent2{
	String car;
	Child1(){
		System.out.println("THREE");
	}
	Child1(String house){
		System.out.println("four");
		
	}
}
public class Program_Super {
	public static void main(String[] args) {
		Child1 child = new Child1("3bhk");
	}

}
