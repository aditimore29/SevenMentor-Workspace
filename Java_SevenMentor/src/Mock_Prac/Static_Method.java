package Mock_Prac;

public class Static_Method {

	String name="Aditi";
	static String empid="12332";

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		M1();
		Static_Method sm=new Static_Method();
		sm.sub();
		System.out.println(sm.name);
		System.out.println(empid);

		
	}
	public static void M1() {
		int a=20,b=30,c=a+b;
//	 return c;
		System.out.println(c);
	}
	
	public void sub() {
		int x=50,y=42,c=x-y;
		System.out.println(c);
	}
	}
