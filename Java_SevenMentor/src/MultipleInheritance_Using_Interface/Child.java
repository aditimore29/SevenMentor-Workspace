package MultipleInheritance_Using_Interface;

public class Child implements Father, Mother{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child c=new Child();
		c.car();
		c.Look();
		c.Farm();
		c.Home();
	}

	@Override
	public void Look() {
		// TODO Auto-generated method stub
		System.out.println("Mother's Look");
	}

	@Override
	public void Cooking() {
		// TODO Auto-generated method stub
		System.out.println("Mother's Cooking");

	}

	@Override
	public void car() {
		// TODO Auto-generated method stub
		System.out.println("Father's car");

	}

	@Override
	public void Home() {
		// TODO Auto-generated method stub
		System.out.println("Father's home");

	}

	@Override
	public void Farm() {
		// TODO Auto-generated method stub
		System.out.println("Father's farm");

	}

}
