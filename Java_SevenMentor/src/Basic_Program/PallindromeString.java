package Basic_Program;

import java.util.Scanner;

public class PallindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the string");
		String orignal=sc.nextLine();
		String Reverse="";
		for(int i=orignal.length()-1;i>=0;i--) {
			Reverse=Reverse+orignal.charAt(i);
		}
		
		System.out.println(Reverse);
		if(Reverse.equals(orignal)) {
		System.out.println("Given string is Pallindrome");
	}else {
		System.out.println("Given string is not pallindrome");
	}
	}
	
	

}
