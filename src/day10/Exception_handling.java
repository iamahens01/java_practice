package day10;

public class Exception_handling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			System.out.println("hello");
			int num=10/0;
			System.out.println("bye");
		}
		
		catch(ArithmeticException ex){
			System.out.println("Arithmetic Exception occurs");
			
		}
		catch(Exception ex) {
			System.out.println(ex.getMessage());
		}

	}

}
