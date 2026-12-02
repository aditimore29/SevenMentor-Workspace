package Tasks_Set;

import java.util.Scanner;

public class Arithmetic_Operations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a,b;
		
		System.out.println("Enter two numbers");
		try(Scanner sc=new Scanner(System.in)){
			a=sc.nextInt();
			b=sc.nextInt();
			System.out.println(Add(a,b));
			System.out.println(Sub(a,b));
			System.out.println(Mul(a,b));
			System.out.println(Div(a,b));
			System.out.println(Mod(a,b));

		}
	}
	
	public static int Add(int x,int y) {
		return x+y;
	}
	
	public static int Sub(int x,int y) {
		return x-y;
	}

	public static int Mul(int x,int y) {
		return x*y;
	}
	
	public static int Div(int x,int y) {
		return x/y;
	}
	
	public static int Mod(int x,int y) {
		return x%y;
	}
}
