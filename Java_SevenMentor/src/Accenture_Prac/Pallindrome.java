package Accenture_Prac;

public class Pallindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name="madam1";
		String reversestr = new StringBuffer(name).reverse().toString();
		if(name.equals(reversestr))
			System.out.println("Pallindrome");
		else
			System.out.println("Not Pallindrome"); 
		
		int num=434,reveerse = 0;
		while(num>=0) {
			int digit = num%10;
			reveerse=reveerse*10+digit;
		}
			if(num==reveerse)
				System.out.println("Pallindrome");
			else
				System.out.println("Not pallindrome");
	
		
	}

}
