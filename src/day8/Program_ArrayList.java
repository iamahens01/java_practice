package day8;
import java.util.*;
public class Program_ArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>listA = new ArrayList<Integer>();
		
		listA.add(10);
		listA.add(20);
		listA.add(30);
		
		System.out.println(listA);
		
		List<Integer> listB = new ArrayList<Integer>();
		listB.add(40);
		listB.add(50);
		
		listA.addAll(listB);
		System.out.println(listA);
		
		System.out.println(listA.contains(60));
		System.out.println(listA.indexOf(10));
		System.out.println(listA.isEmpty());
		listA.remove(0);
		System.out.println(listA);
		System.out.println(listA.size());
		System.out.println(listA.get(0));
		listA.set(0, 100);
		System.out.println(listA);
		
		
		ListIterator<Integer> it= listA.listIterator();
		
		System.out.println(it.nextIndex());
		System.out.println(it.nextIndex());
		System.out.println(it.previous());
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		Iterator<Integer> it2=listA.iterator(); 
	}

}
