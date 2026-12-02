package Casting;

public class Primitive_Casting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		byte a=10;
		short b=a;	//Implicit casting-convert smaller data type into bigger
		System.out.println(b); 
		
		double c=3982.932;
		int d=(int) c;
		System.out.println(d);  //Explicit Casting – Convert bigger data type into smaller.
	}

}
