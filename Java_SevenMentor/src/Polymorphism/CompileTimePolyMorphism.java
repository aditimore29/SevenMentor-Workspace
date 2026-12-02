package Polymorphism;

public class CompileTimePolyMorphism {
	  public static void main(String[] args) {
	        CompileTimePolyMorphism ob = new CompileTimePolyMorphism();
	        
	        ob.Add(10.10,20.30);
	        ob.sub(40,50);
	        ob.sub();
	    }
	    
	    
	    public void Add() 
	    {
	        int a = 20 ; int b = 30 ;
	        System.out.println(a + b );
	    }
	    
	    public void Add(int a ) 
	    {
	        int b = 60;
	        System.out.println(a + b );
	    }
	    
	    public void Add(int a , int b ) 
	    {
	        System.out.println(a + b );
	    }
	    
	    public void Add(double a, double b) {
	    	System.out.println(a +b );
	    }
	    
	    public void sub(int a, int b) {
	    	System.out.println(a-b);
	    }
	    
	    public void sub() {
	    	int a=43,b=42;
	    	System.out.println(b-a);
	    }
}
