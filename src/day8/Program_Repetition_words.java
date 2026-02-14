package day8;
import java.util.*;
import java.util.Map.*;
public class Program_Repetition_words {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="the day today is very very very cold day";
		String[] words= str.split(" ");
		Map<String,Integer>map= new HashMap<String,Integer>();
		for(String word:words) {
			if(map.containsKey(word)) {
				int value= map.get(word);
				map.put(word, ++value);
			}
			else
				map.put(word, 1);
			
		}
		System.out.println(map);
		

	}

}
