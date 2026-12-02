package Tasks_Set;

import java.util.Scanner;

public class Complare_2_No_Q32 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter two numbers");
		Scanner sc=new Scanner(System.in);
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		
		if(num1!=num2) {
			System.out.println(num1+"!="+num2);
			if(num1<num2) {
				System.out.println(num1+"<"+num2);
				if(num1<=num2) {
					System.out.println(num1+"<="+num2);
				}
			}
		} else {
			System.out.println("Try Again!!!!!!");
		}
	}

}
