package day8;
import java.util.*;

class Test implements Comparable<Test> {
	
	String name;
	int id;
	public Test(String name, int id) {
		this.name = name;
		this.id=id;  
		
	}
	public int compareTo(Test a) {
		return this.id-a.id;
	}
}

class TestComparator implements Comparator<Test>{
	public int compare(Test a, Test b) {
		return b.id-a.id;
	}
}
public class Program_Comparable{
	public static void main(String[] args) {
		List<Test> list= new ArrayList<Test>();
		list.add(new Test("TestA",103));
		list.add(new Test("TestB",101));
 
		list.add(new Test("TestC",102));
		Collections.sort(list, new TestComparator());
		for(Test obj:list) {
			System.out.println(obj.id+ " "+obj.name);
			

			
		}

		// TODO Auto-generated method stub

	}

}
