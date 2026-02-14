package day7;

public class String_Methods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String Str="Hello World Program";
		System.out.println(Str.charAt(0));
		System.out.println(Str.endsWith("am"));
		System.out.println(Str.indexOf('e'));
		System.out.println(Str.contains("el"));
		System.out.println(Str.toUpperCase());
		System.out.println(Str.replace(' ','-'));
		
		String str2= "  today is rainy day     ";
		System.out.println(str2.trim());
		System.out.println(str2.stripLeading());
		System.out.println(str2.stripTrailing());
		
		System.out.println(str2.substring(12,15));
		
		String[] word= Str.split(" ");
		System.out.println(word[1]);


	}

}
