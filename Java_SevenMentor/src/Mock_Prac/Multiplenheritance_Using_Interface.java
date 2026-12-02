package Mock_Prac;

public class Multiplenheritance_Using_Interface implements father,mother{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Multiplenheritance_Using_Interface mi=new Multiplenheritance_Using_Interface();
		mi.cook();
		mi.home();
		
	}

	@Override
	public void cook() {
		// TODO Auto-generated method stub
		System.out.println("Cook method");
	}

	@Override
	public void home() {
		// TODO Auto-generated method stub
		System.out.println("home method");
	}

	
	

	}
