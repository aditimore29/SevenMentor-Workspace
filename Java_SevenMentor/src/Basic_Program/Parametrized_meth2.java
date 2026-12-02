package Basic_Program;

public class Parametrized_meth2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	
		Parametrized_Meth.getinfo("Pooja", "ABC", 40021, 7836833);  //Calling getinfo static method of Parametrized_Meth class
		Parametrized_Meth m1=new Parametrized_Meth();
		m1.printinfo("pritam", 4);       //Calling printinfo non-static method of Parametrized_Meth class
	}

}
