package Tasks_Set;

import java.util.Scanner;

public class Number_Conversion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter number");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		
//		Convert decimal to binary
		String binary=Integer.toBinaryString(a);
		System.out.println("Binary conversion of " +a +" is " +binary);

//		Convert decimal to Hexadecimal
		String HexaDec= Integer.toHexString(a);
		System.out.println("Hexa Decimal conversion of " +a +" is " +HexaDec);

//		Convert decimal to Octal
		String Octal= Integer.toOctalString(a);
		System.out.println("Hexa Decimal conversion of " +a +" is " +Octal);
		
//		Convert binary to decimal
		System.out.println("Enter binary number");
		String binary1 = sc.next();
		int decimal= Integer.parseInt(binary1, 2);
		System.out.println("Decimal conversion of " +binary1 +" is " +decimal);

//		Convert binary to hexadecimal
		int Decimal= Integer.parseInt(binary1, 2);
		String hex= Integer.toHexString(Decimal);
		System.out.println("Decimal conversion of " +binary1 +" is " +hex);

	}

}
