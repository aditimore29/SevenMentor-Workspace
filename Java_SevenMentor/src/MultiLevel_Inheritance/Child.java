package MultiLevel_Inheritance;

public class Child extends Father{
	int x=43;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child ch=new Child();
		System.out.println("Calling Grandfather's House from Child class");
		ch.House();
		System.out.println("Calling Father's Car from Child class");
		ch.car();
		
		ch.Farm();
	}

	Child(){
		System.out.println("Child Constructor");
	}
	public void Farm() {
		System.out.println("Child's Farm");
	}
}
