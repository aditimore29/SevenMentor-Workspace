package Final_Keyword;

public class Final_ChildClass extends Final_ParentClass{   //Can npt extends final class

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Final_ChildClass c1=new Final_ChildClass();
		c1.m1();
	}

// Can't override m1 method
//	public final void m1() {
//		System.out.println("M1 from Final_ChildClass");
//	}
 
}
