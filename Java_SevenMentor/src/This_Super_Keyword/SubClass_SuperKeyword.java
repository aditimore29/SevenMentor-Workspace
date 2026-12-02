package This_Super_Keyword;

public class SubClass_SuperKeyword extends SuperClass_SuperKeyword {

	    int a = 9876;
	    String City = "Mumbai";
	    public static void main(String[] args) 
	    {
	        
	    	SubClass_SuperKeyword sb = new SubClass_SuperKeyword();
	        System.out.println(sb.a);	
	        System.out.println(sb.City);
	        sb.M1();
	        sb.Add();

	    }
	    
	    public void M1() {
	        System.out.println(super.a);
	        System.out.println(super.City);
	    }
	    
	    public void Add() 
	    {
	        super.Add();
	        System.out.println("From sub class");
	        
	    }
	    
	    public SubClass_SuperKeyword() {
	    	System.out.println("Sub Class Constructor");
	        super();
	    }
}

