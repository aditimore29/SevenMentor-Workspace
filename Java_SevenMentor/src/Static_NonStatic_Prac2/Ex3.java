package Static_NonStatic_Prac2;
import Static_NonStatic_Prac.*;
public class Ex3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ex1.meth1();			//calling static method of Ex1 class
		Ex1 ex1=new Ex1();		//calling non static method of Ex1 class
		ex1.meth2();
		
		Ex2.meth3();			//calling static method of Ex2 class
		Ex2 ex2=new Ex2();		//calling static method of Ex2 class
		ex2.meth4();
	}

}
