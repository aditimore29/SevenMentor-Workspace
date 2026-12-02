

package Basic_Program1;
import Basic_Program.Static_And_NonStatic;
import Basic_Program.Static_And_NonStatic2;
public class Static_And_NonStatic3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		calling static method of the class Static_And_NonStatic2 from another package.
		Static_And_NonStatic2.msg2();
		
//		calling non-static method of the class Static_And_NonStatic2 from another package.
		Static_And_NonStatic2 obj1= new Static_And_NonStatic2();
		obj1.msg3();
		
//		calling static method of the class Static_And_NonStatic from another package.
		Static_And_NonStatic.msg();
		
//		calling non-static method of the class Static_And_NonStatic from another package.
		Static_And_NonStatic obj2=new Static_And_NonStatic();
		obj2.msg1();

	}

}
