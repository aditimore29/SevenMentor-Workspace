package Basic_Program;

public class Static_And_NonStatic2 {

	public static void main(String[] args) {
		//calling static method within class. static method always calls with class name
		msg2();
		
		//calling static method from another class static_And_NonStatic class
		Static_And_NonStatic.msg();
		
		//calling non-static method from static_And_NonStatic class2 means within a class.Non - static method always calls with object name 
		Static_And_NonStatic2 obj1= new Static_And_NonStatic2();
		obj1.msg3();
		
		//calling non-static method from another class static_And_NonStatic class. Non - static method always calls with object name 
		Static_And_NonStatic obj= new Static_And_NonStatic();
		obj.msg1();
		
		
	}

	//static method always calls with class name 
	public static void msg2() {
		System.out.println("Static method From class Static_And_NonStatic2");
	}
	
	//Non - static method always calls with object name 
	public void msg3() {
		System.out.println("Non static method From class Static_And_NonStatic2");
	}
	
	
}
