package Final_Keyword;

public class ImplementationClass implements InterfaceParent{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ImplementationClass IC=new ImplementationClass();
		IC.m1();
		IC.m2();
		IC.m3();
	}

	@Override
	public void m1() {
		// TODO Auto-generated method stub
		System.out.println("I am complete m1 method of InterfaceParent interface incomplete method");
	}

	@Override
	public void m2() {
		// TODO Auto-generated method stub
		System.out.println("I am complete m2 method of InterfaceParent interface incomplete method");

	}

	@Override
	public void m3() {
		// TODO Auto-generated method stub
		System.out.println("I am complete m3 method of InterfaceParent interface incomplete method");

	}

}
