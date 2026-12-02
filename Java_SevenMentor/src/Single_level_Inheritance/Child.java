package Single_level_Inheritance;

public class Child extends Father{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Child ch=new Child();
		ch.House();
		ch.Car();
	}

	public void House() {
		System.out.println("Childs House");
	}
}
