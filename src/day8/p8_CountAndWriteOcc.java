package day8;
import java.util.Map.*;
import java.util.*;
public class p8_CountAndWriteOcc {

	public static void main(String[] args) {
		String str = "aaabbcca";
		Map<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		for(int i=0; i<str.length(); i++) {
			if(map.containsKey(str.charAt(i))) {
				int val = map.get(str.charAt(i));
				map.put(str.charAt(i), ++val);
			}else
				map.put(str.charAt(i), 1);
		}
		
		StringBuilder sb = new StringBuilder();
		for(Entry<Character, Integer>e : map.entrySet()) {
			sb.append(e.getKey()).append(e.getValue());
		}
		System.out.println(sb);

	}

}
