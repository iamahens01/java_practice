package day8;
import java.util.*;
public class Program_Set {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<Integer>SetA= new HashSet<Integer>();
		SetA.add(10);
		SetA.add(20);
		SetA.add(50);
		SetA.add(40);
		Set<Integer>SetB= new LinkedHashSet<Integer>();
		SetB.add(60);
		SetB.add(50);
		SetB.add(40);
		SetB.add(40);
		Set<Integer>SetC= new TreeSet<Integer>();
		SetC.add(85);
		SetC.add(20);
		SetC.add(50);
		SetC.add(40);
		System.out.println(SetA);		
		System.out.println(SetB);
		System.out.println(SetC);
		
		for(Integer num:SetA) {
			System.out.println(num+ " ");
		}
System.out.println();
Iterator<Integer>it=SetA.iterator();
System.out.println(it);
while(it.hasNext()) {
	System.out.println(it.next()+" ");
}

		

	}

}
