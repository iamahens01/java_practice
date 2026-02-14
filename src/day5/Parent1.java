package day5;
class Parent {
	
	String house;
	Parent(String house){
		this.house= house;
		System.out.println("Parent constructor called");
	}

}

class Child extends Parent{
	String car;
	
	
	void printChild() {
		System.out.println(this.car+""+super.house);
	}
	Child(String house){
		super(house);
		System.out.println("Child Constructor Called");
	}
}



public class Parent1{
	public static void main(String[] args) {
		Child child = new Child("3bhk");
	child.printChild();
	
	Access access = new Access();
	access.getPrivateNum();
	access.defaultNum=10;
	access.protectNum=20;
	}
	}

