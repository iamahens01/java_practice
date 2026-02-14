package day7;

public class Program_count {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int c=0;
		String Str="Today is a rainy day";
		String[] word= Str.split(" ");
		for(int i=0; i<word.length;i++)
		c++;
		System.out.println(c);

	}

}
