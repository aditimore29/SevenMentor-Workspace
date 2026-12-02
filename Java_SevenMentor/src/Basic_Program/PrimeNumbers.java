package Basic_Program;

import java.util.Scanner;

public class PrimeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the number");
		int num = sc.nextInt();
		
		boolean isPrime = true;
		
		
		if(num<=1) {
			System.out.println("Num is not prime");   //0 and 1 are not prime numbers
		}
		
		else {
			for(int i=2;i<num;i++) {
				if(num%i==0) {
				 isPrime = false;
				 break;
				}
			}
		}
		if(isPrime) {
			System.out.println("Num is not prime");
		} else {
			System.out.println("Num is prime");
		}
	}

}
