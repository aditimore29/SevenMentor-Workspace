package Multilevel_Inheritance_Using_Interface_Optional;

public class Child implements  Father{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child c=new Child();
		c.Farm();
		c.Home();
	}

	@Override
	public void Farm() {
		// TODO Auto-generated method stub
		System.out.println("Grandfather's farm");
	}

	@Override
	public void Home() {
		// TODO Auto-generated method stub
		System.out.println("father's home");
	}

}
