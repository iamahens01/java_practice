package day3;

public class Program_Break_While {
	
	public static void main(String[] args) {
		System.out.println("hello");
		

int i = 0;

while (i < 10) {
    i++;
    if (i == 5) {
        continue;   // skip printing 3
    }
    System.out.print(i+  " ");
}
System.out.println("\nbye");
	}

}
