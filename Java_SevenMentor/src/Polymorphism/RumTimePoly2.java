package Polymorphism;

public class RumTimePoly2 extends RunTimePoly{

	public static void main(String[] args) {
		RunTimePoly R1=new RunTimePoly();
		RumTimePoly2 R2 = new RumTimePoly2();
		R2.Test1();
		
	}

	  public void Test1()   //Method overriding
	    {
	        System.out.println("GN");
	    }
	    
	    public void Demo1() {	//Method overriding
	        System.out.println("Bye");
	    }

}
