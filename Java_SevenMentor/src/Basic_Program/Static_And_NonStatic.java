package Basic_Program;

public class Static_And_NonStatic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//calling static method within class
		msg();
		
		//calling non-static method within class
		Static_And_NonStatic obj= new Static_And_NonStatic();
		obj.msg1();
		
	}

	//static method always calls with class name 
	public static void msg() {
		System.out.println("Static method From class Static_And_NonStatic");
	}
	
	//Non - static method always calls with object name 
	public void msg1() {
		System.out.println("Non static method From class Static_And_NonStatic");
	}
}
