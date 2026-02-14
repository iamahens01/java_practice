package day10;
class Test{
	private static Test obj;
	private Test() {
		
	}
	
	static Test getObj() {
		return obj;
	}
}

public class SingleTon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test obj1= Test.getObj();
		Test obj2=Test.getObj();
		
		if(obj1==obj2) {
			System.out.println("Same Object");
		}
		
	}

}
