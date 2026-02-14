package day2;

public class Program_Nested {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int age = 18;
		char gender ='F';
		if(age==18) {
			if(gender=='F')
				System.out.println("Congrats on your first vote girl");
			else
				System.out.println("Congrats on your first vote boy");
		}
		else if(age>=18){
			System.out.println("You can vote");
		}
		else {
			System.out.println("You cannot vote");
		}

	}

}
