package ExceptionHandlingPac;

public class Throw_Keyword {

	 public static void main(String[] args) {
		    int age = 15 ;
		    if (age<18) {
		        throw new ArithmeticException("Age is less than 18");
		    }
		    System.out.println("Eligible");
		    }

}
 	