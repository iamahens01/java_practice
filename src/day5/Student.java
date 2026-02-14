package day5;

public class Student {
	
	int rollno;
	String name;
	
	Student(float data){
		System.out.println("Float Constructor called!");
		
	}
	Student(int rollno,String name){
		this(12.5F);
		System.out.println("Parameterized constructor called!");
		this.rollno=rollno;
		this.name=name;
	}
	Student(){
		this(10, "Sneha");
		System.out.println("Default Constructor called!");
	}

}
