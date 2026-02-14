package day7;

public class Reverse_Word {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String Str= "today is rainy day";
		StringBuilder reverse= new StringBuilder();

		String[] word= Str.split(" ");
		for(String words:word) {
			StringBuilder sb= new StringBuilder(words);

			reverse.append(sb.reverse()).append(" ");
		}
		System.out.println(reverse.toString().trim());
		

	}

}
