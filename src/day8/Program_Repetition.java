package day8;

import java.util.*;

public class Program_Repetition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str= "The today is very very very very cold day";
		String words[]=str.split(" ");
		Set<String>SetA= new LinkedHashSet<String>();
		for(String word: words) {
			SetA.add(word);
		}
		
		StringBuilder result=new StringBuilder();
		for(String word:SetA) {
			result.append(word).append(" ");
		}
		System.out.println(result.toString().trim());
	}

}
