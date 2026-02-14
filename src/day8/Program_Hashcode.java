package day8;

import java.util.*;
import java.util.Map.*;

public class Program_Hashcode {
	
	public static void main(String[] args) {
		Map<Integer,String> map= new HashMap<Integer,String>();
		map.put(10, "A");
		map.put(21, "C");
		map.put(11, "R");
		map.put(80, "F");
		
		for(Entry<Integer,String>e:map.entrySet()) {
			System.out.println(e.getKey()+":"+e.getValue());
		}
		
		String value=map.get(10);
		System.out.println(value);
		map.remove(21);
		System.out.println(map);
		System.out.println( map.containsKey(21));

		
		
	}

}
