package Basic_Program;

import java.util.Scanner;

public class ScannerClassCode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two Digits");
		int a = sc.nextInt();
		int b=sc.nextInt();
		System.out.println("Sum="+ (a+b));
		
		sc.nextLine();
		
		System.out.println("Enter next string");
		String s = sc.nextLine();
		System.out.println(s);
		
		System.out.println("Enter character");
		String c = sc.next();
		System.out.println(c);
		
		System.out.println("Enter float");
		float f = sc.nextFloat();
		System.out.println(f);
	}

}
