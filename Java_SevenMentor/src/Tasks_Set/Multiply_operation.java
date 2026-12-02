package Tasks_Set;

import java.util.Scanner;

public class Multiply_operation {

	
	public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter two integers:");

            int x = sc.nextInt();
            int y = sc.nextInt();

            int result = multiply(x, y);
            System.out.println("Result = " + result);
        }
    }
	
	public static int multiply(int a, int b) {
		
		return a*b;		
		
	}

}
