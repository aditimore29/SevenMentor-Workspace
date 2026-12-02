package ExceptionHandlingPac;

public class Arithmatic_Exception_Handling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		try {
//			int a=300/0;
//
//			
//		} catch (Exception e) {
//			// TODO: handle exception
//			System.out.println(e);
//		}
//		
//		System.out.println("Exception Handled");
//		
//		
//	
//			String n = null;
//	      try {
//	          System.out.println(n.length());
//	      } 
//	      catch (NullPointerException e) {
//	      System.out.println(e);
//	      }
//	      System.out.println("Java pro");
//	
	
	    int a[]=new int [5];
	    try {
	    
	    a[2]=78;
	    
	    }
	    catch (ArithmeticException e) {
	        System.out.println(e);
	    }
	    catch (ArrayIndexOutOfBoundsException e) {
	        System.out.println(e);
	    }
	    catch (Exception e) {
	        System.out.println(e);
	    }
	    finally {
	        System.out.println("Finally Executed");
	    }
}
}


