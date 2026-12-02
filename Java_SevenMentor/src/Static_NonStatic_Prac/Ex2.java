package Static_NonStatic_Prac;

public class Ex2 {

	static int a=10;
	String name="sneha";
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ex1.meth1(); 				//Calling static method of Ex1 class
		Ex1 ex1=new Ex1();			//Calling non-static method of Ex1 class using  object.
		ex1.meth2();
		meth3();
		Ex2 ex2=new Ex2();
		ex2.meth4();
		
	}
	public static void meth3() {
		System.out.println("###########################################");
		System.out.println("Printing from meth2 static meth");

		Ex2 ex2=new Ex2();
		System.out.println("My name " + ex2.name);
		System.out.println("Age is "+a);
		
		System.out.println("###########################################");

	}
	public void meth4() {
//		In non static we can use static and non static methods and variables
		System.out.println("###########################################");
		System.out.println("Printing from meth4 static meth");
		System.out.println("My name " +name);
		System.out.println("My age " +a);
		
		System.out.println("###########################################");


	}
}
