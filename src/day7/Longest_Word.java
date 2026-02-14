package day7;

public class Longest_Word {

	public static void main(String[] args) {
		String Str ="java is a very good language";
		// TODO Auto-generated method stub
		String[]words=  Str.split(" ");
		String longestWord=words[0];
		int len=words[0].length();
		for(String word:words) {
			if(word.length()>len) {
				len=word.length();
				longestWord=word;
			}
		}
		System.out.println("Longestword:  "+ longestWord);
	}

}
