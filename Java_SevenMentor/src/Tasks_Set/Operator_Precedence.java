package Tasks_Set;

import java.util.Scanner;

public class Operator_Precedence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(-5 + 8 * 6);
		System.out.println((55+9) % 9);
		System.out.println(20 + -3*5 / 8);
		System.out.println(5 + 15 / 3 * 2 - 8 % 3);
		System.out.println(((25.5 * 3.5 - 3.5 * 3.5) / (40.5 - 4.5)));
		System.out.println(4.0 * (1 - (1.0/3) + (1.0/5) - (1.0/7) + (1.0/9) - (1.0/11)));
		
		System.out.println("Parameter of Circle= "+ 3.14*7.5*7.5);
		System.out.println("Area of Circle = "+ 2*3.14*7.5);
		
		int a,b,c;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter three integers");
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		
		System.out.println("Avarage =" + avarage(a,b,c));

	}
	
	public static int avarage(int x,int y,int z) {
		return ((x+y+z)/3);
	}

}
