package day7;

@FunctionalInterface
interface IUser{
	int add(int num1, int num2);
}
public class Program_FunctionalInterface {
 
	public static void main(String[] args) {
		IUser user=(a,b)->
		{
			return a+b;
		};
		System.out.println(user.add(10,20));
		// TODO Auto-generated method stub

	}

}
