package Basic_Program;

public class Prac_static_non_static1 {
	String name="Aditi"; 	//global non-static variable
	static int a=10;		//global static variable
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		getname();		//Can't use non static variables in static method
		getdata();
	}

	
	public void getname() {
		System.out.println("My name is " +name);
		Prac_static_non_static1 p1= new Prac_static_non_static1();
		System.out.println("My roll number is " +p1.a);
		
		Prac_static_non_static2 p2= new Prac_static_non_static2();
		System.out.println("My name is " +p2.Myname); //Non static variable of class Prac_static_non_static2
		System.out.println("My roll number is " +Prac_static_non_static2.a1); //static variable of class Prac_static_non_static2

		
	}
	
	public static void getdata() {
//		System.out.println("My name is " +name);	 //Can't use non static variables in static method
		Prac_static_non_static1 p1= new Prac_static_non_static1();
		System.out.println("My roll number is " +p1.a);
		
		Prac_static_non_static2 p2= new Prac_static_non_static2();
		System.out.println("My name is " +p2.Myname); //Non static variable of class Prac_static_non_static2
		System.out.println("My roll number is " +Prac_static_non_static2.a1); //static variable of class Prac_static_non_static2

	}
}
