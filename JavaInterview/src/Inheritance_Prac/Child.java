package Inheritance_Prac;

public class Child extends Father{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Father p = new Child();
        Child c = (Child)p;
        c.show();
	}

	public void show() {
		System.out.println("Child's show method");
	}
	
}
