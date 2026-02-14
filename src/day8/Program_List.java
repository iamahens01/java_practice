package day8;
import java.util.*;


	
	class Student{
		int rollNo;
		String name;
		public Student(int rollNo, String name) {
			this.rollNo=rollNo;
			this.name= name;
		}
	}
	public class Program_List {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Student>list=new ArrayList<Student>();
		Student s1=new Student(101,"Rahul");
		Student s2=new Student(102,"Shreya");
		list.add(s1);
		list.add(s2);
			
		for(Student s:list) {
			System.out.println(s.rollNo+":"+s.name);
		}

		
		

	}

}
