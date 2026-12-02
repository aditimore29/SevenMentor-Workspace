package Tasks_Set;

import java.util.Scanner;

public class Operations_With_BinayNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter two binary numbers");
		Scanner sc=new Scanner(System.in);
		String b1=sc.nextLine();
		String b2=sc.nextLine();
		
		//Convert binary strings to integers
		int num1=Integer.parseInt(b1, 2);
		int num2=Integer.parseInt(b2, 2);
		
//		Convert the result back to binary
		int sum=num1+num2;
		int multiply=num1*num2;
		int sub=num1-num2;
		
		
		String BinarySum=Integer.toBinaryString(sum);
		String BinaryMultiply=Integer.toBinaryString(multiply);
		String BinarySub = (sub >= 0) ? Integer.toBinaryString(sub) : "-" + Integer.toBinaryString(-sub);

		
		System.out.println("Sum is "+BinarySum);
		System.out.println("Substraction is "+BinarySub);
		System.out.println("Multiplication is "+BinaryMultiply);
		
		if (num2 != 0) {
            int div = num1 / num2;
            String  BinaryDiv = Integer.toBinaryString(div);
            System.out.println("Division is " + BinaryDiv + " (decimal " + div + ")");
        } else {
            System.out.println("Division not possible (divisor is 0)");
        }

        sc.close();

	}

}
