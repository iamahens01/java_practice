package day4;

public class Program3_Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=0;
		int b=1;
		
		System.out.print(a + " "+b+ " ");
		for(int i=1; i<=10;i++) {
			int c=a+b;
			
			System.out.print(c+" ");
			
			a=b;
			b=c;
			
		}

	}

}
