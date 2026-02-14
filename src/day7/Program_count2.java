package day7;

public class Program_count2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char ch;
		int c=0;
		String Str="Today is a rainy day";
		for(int i=0;i<Str.length();i++) {
			 ch= Str.charAt(i);
			if(ch== ' ') {
				c++;
			}
			System.out.print(c+1);
				
				
			
		}

	}

}
