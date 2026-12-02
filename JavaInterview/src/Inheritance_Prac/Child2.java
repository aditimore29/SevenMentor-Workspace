package Inheritance_Prac;

public class Child2 extends Father{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Father f= new Child2();
		f.show();
	}

		public void show() {
			System.out.println("Child's show");
		}

//Reference type = Father
//Object type = Child
//Method call depends on object type.
		
}
