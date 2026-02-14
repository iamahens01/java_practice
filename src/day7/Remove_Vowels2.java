package day7;
 
public class Remove_Vowels2 {
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "java is a good language";
		
		str = str.replace("a", "");
		str = str.replace("e", "");
		str = str.replace("i", "");
		str = str.replace("o", "");
		str = str.replace("u", "");
 
		System.out.println(str);
	}
 
}
 
 