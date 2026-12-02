package Tasks_Set;

import java.util.Scanner;

public class SumOfDigits {

	
	public static void main(String[] args) {
		int sum=0;
		// TODO Auto-generated method stub
		System.out.println("Enter number");
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		while(num!=0) {
			int rem=num%10;
			sum=sum+rem;
			num=num/10;
			
		}
		System.out.println("Sum of"+num + sum);
		
		
		
	}
	}
