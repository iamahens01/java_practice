package day3;

public class Program_Random {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		for(int i=0;i<=20;i+=2) {
			if(i%10==0) {
				System.out.println("bye");
			}
			else if(i%4==0)
			{
				System.out.println("hello");
			}
			else {
				System.out.println(i);
			}
		}

	}

}
