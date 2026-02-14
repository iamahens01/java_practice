package day4;

public class Program_Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=4;
		int c=0;
		for(int i=1;i<=a;i++) {
			if(a%i==0)
				c++;
		}
		if(c==2) {
			System.out.println("It is a Prime Number");
		}
		else {
			System.out.println("It is not a prime number");
		}

	}

}
