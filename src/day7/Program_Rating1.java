package day7;

public abstract class Program_Rating1 {
	
	int userId;
	String userName;
	char grade;
	abstract void calRating();
	void greet() {
		System.out.println("Greet");
	}
	Program_Rating1{
		System.out.println("Parent Constructor");
	}
	
	public static void main(String args[]) {
		RiderRating obj= new RiderRating();
	}

}

class RiderRating extends Program_Rating1{
	void calRating() {
		this.grade='A';
		
	}
}
