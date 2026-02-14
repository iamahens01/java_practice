package day7;

public class CamelCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str= "number of students today";
		String camelCase="";
		int index=0;
		String[] words= str.split(" ");
		for(String word:words) {
			if(index!=0) {
				String first= (word.charAt(0)+"").toUpperCase();
				String rest= word.substring(1,word.length());
				word=first+rest;
			}
			camelCase= camelCase+word;
			index++;
		}
		System.out.println(camelCase);
	}

}
