package day4;

public class Program_Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=121;
		int num = n;
		int d=0;
		
		while(num!=0) {
			int p =num%10;
			d= d*10+p;
			num=num/10;
		}
		if(d==n) {
			System.out.println("It is a Plaindrome Number");
		}
		else {
			System.out.println("It is not a palindrome Number");
		}

	}

}
