package day8;
import java.util.*;
public class Valid_Paranthesis {

	public static void main(String[] args) {
		
		String str="[[[[[]]]]]";
		boolean flag= false;
		Stack<Character>stack= new Stack<Character>();
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)=='[') {
				stack.push('[');
			}
			else {
				if(stack.isEmpty()) {
					flag= true;
					System.out.println("Not Balance");
					break;
				}
				stack.pop();
			}
			}
			if(stack.isEmpty()&& !flag) {
				System.out.println("Balanced");
			}
			else if(!flag) {
				System.out.println("Not balance");
			}
		}
		// TODO Auto-generated method stub

	}


