package Basic_Program;

import java.util.Scanner;

public class EvenOddNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num = sc.nextInt();
		
		System.out.println((num%2==0)?"Even Number":"Odd Number");
	}

}
