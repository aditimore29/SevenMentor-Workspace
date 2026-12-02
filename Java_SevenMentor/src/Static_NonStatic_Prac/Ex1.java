package Static_NonStatic_Prac;

public class Ex1 {

	static int a=10;
	String name="aditi";
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		meth1();
		Ex1 ex1=new Ex1();
//		meth2();	//can't use non static method in static method without object
		ex1.meth2();
		
	}
	public static void meth1() {
		System.out.println("###########################################");
		System.out.println("Printing from meth1 static meth from EX1 class");
		Ex1 ex1=new Ex1();
		System.out.println("My name " +ex1.name); //can't use non static variable in static method without object
		System.out.println("My age is "+a);		
		System.out.println("###########################################");
		
	}
	public void meth2() {
//		In non static we can use static and non static methods and variables
		System.out.println("###########################################");
		System.out.println("Printing from meth2 non-static meth from EX1 class");
		System.out.println("My name is " +name);
		System.out.println("My age is "+a) ;
		System.out.println("###########################################");
	}
}
