package Constructor_Prac;

public class default_parameterised_contructor {
	String name;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		default_parameterised_contructor dc=new default_parameterised_contructor();
		default_parameterised_contructor dc1=new default_parameterised_contructor("Aditi");
		default_parameterised_contructor dc3=new default_parameterised_contructor(10,20);
	}
	
	public default_parameterised_contructor() {
		// TODO Auto-generated constructor stub
		System.out.println("default constructor");
	}

	public default_parameterised_contructor(String string) {
		// TODO Auto-generated constructor stub
		name=string;
		System.out.println("Parameterized constructor " +name);
	}

	public default_parameterised_contructor(int i, int j) {
		// TODO Auto-generated constructor stub
		System.out.println("addition is " +( i+j));
	}
	
}
