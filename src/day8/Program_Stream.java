package day8;
import java.util.*;
import java.util.stream.*;


class Student5{
	int rollno;
		String name;
		String dept;
		int marks;
		public Student5(int rollno, String name,String dept,int marks) {
			super();
			this.rollno=rollno;
			this.name=name;
			this.dept=dept;
			this.marks=marks;
		}
		
		public int getRollno() {
			return rollno;
		}
		public String getName() {
			return name;
			}
		
			public String getDept() {
				return dept;
				}
			
				public int getMarks() {
					return marks;
				}
				
				 public void setName(String name) {
					this.name = name;
				}
				public void setMarks(int marks) {
					this.marks = marks;
				}
				public void setDept(String dept) {
					this.dept = dept;
				}
				public void setRollno(int rollno) {
					this.rollno=rollno;
				}

				@Override
				public int hashCode() {
					return Objects.hash(dept, marks, name, rollno);
				}

				@Override
				public boolean equals(Object obj) {
					if (this == obj)
						return true;
					if (obj == null)
						return false;
					if (getClass() != obj.getClass())
						return false;
					Student5 other = (Student5) obj;
					return Objects.equals(dept, other.dept) && marks == other.marks && Objects.equals(name, other.name)
							&& rollno == other.rollno;
				}
			}

			public class Program_Stream {
			 
				public static void main(String[] args) {
					// TODO Auto-generated method stub
					Student5 s1 = new Student5(1, "Rahul", "ECE", 75);
					Student5 s2 = new Student5(2, "Soumya", "ECE", 70);
					Student5 s3 = new Student5 (3,"Rohan", "CSE", 70);
					Student5 s4 = new Student5(4, "Pranay", "CSE", 70);
					
					List<Student5>list = new ArrayList<Student5>();
					list.add(s3); list.add(s2);list.add(s1);list.add(s4);
					
					//filter
					List<Student5>filterList = list.stream().filter(s->s.name.startsWith("S"))
							.collect(Collectors.toList());
					
					//for each
					filterList.stream().forEach(s->System.out.println(s.rollno+" "+s.name));
					System.out.println("*****************");
					
					//sort in ascending order
					list.stream().sorted(Comparator.comparingInt(s->s.marks))
					.forEach(s->System.out.println(s.name));
					System.out.println("**********************");
					
					//sort on marks in descending order
					list.stream().sorted(Comparator.comparingInt(Student5 :: getMarks).reversed())
					.forEach(s->System.out.println(s.name));
					System.out.println("*************");
					
					//sort on name in ascending
					list.stream().sorted((a,b)->a.getName().compareTo(b.getName()))
					.forEach(s->System.out.println(s.name));
					System.out.println("*************");
					
					
					System.out.print("MARKS TOTAL:");
					int sum = list.stream().map(Student5::getMarks).mapToInt(Integer::intValue).sum();
					System.out.println(sum);
					
					System.out.print("MAX MARKSS: ");
					Optional max = list.stream().map(Student5::getMarks).reduce(Integer::max);
					System.out.println(max.get());
					
					System.out.println("*****************");
					
					System.out.println("Max marks Name");
					Optional<Student5> max2=list.stream().max((a,b)->Integer.compare(a.getMarks(),b.getMarks()));
					max2.ifPresent(s->System.out.println(s.name));
					
					System.out.println("*****************");

					
					System.out.println("Count students scoring more than 70");
					long count= list.stream().filter(s->s.marks>=70).count();
					System.out.println(count);
					
					System.out.println("*****************");

					
					System.out.println("Greater than 70 first");
					Optional<Student5> opt1= list.stream().filter(s->s.marks>=70).findFirst();
					System.out.println(opt1.get().name);
					
					Map<String,Optional<Student5>>groupList=list.stream().collect(
							Collectors.groupingBy(Student5::getDept,
									Collectors.maxBy((a,b)->a.getMarks()-b.getMarks())));
					
					for(Map.Entry<String,Optional<Student5>>e:groupList.entrySet()) {
						System.out.println(e.getKey()+":"+e.getValue().get().marks);
					}
					
					System.out.println("*****************");

					System.out.println("Limit");
					list.stream().limit(3).forEach(s->System.out.println(s.name));
					
					System.out.println("*****************");

					System.out.println("distinct");
					list.stream().distinct().forEach(s->System.out.println(s.name));
					
					System.out.println("*****************");
 
					System.out.println("skip");
					list.stream().skip(1).forEach(s->System.out.println(s.name));
					
					
					System.out.println("*****************");

					
					System.out.println("FIBONACCI");
					
					Stream.iterate(new int[] {0,1},arr->new int[] {arr[1], arr[1]+arr[0]})
					.limit(10).forEach(s->System.out.print  (s[0]+" "));
					
					System.out.println("*****************");

					List<String>listStr= Arrays.asList("hello","all","how","are","you");
					List<String>output=listStr.stream().flatMap(s->Arrays.stream(s.split("")))
							.collect(Collectors.toList());
							output.forEach(s->System.out.print(s+" "));
							
							
							System.out.println("Sort on the basis of length");
							List<String>listStr2=Arrays.asList("hellooo","a","them","no","yes");
							listStr2.stream().sorted(Comparator.comparingInt(String::length)).
							forEach(s->System.out.println(s));
					
	}

}
