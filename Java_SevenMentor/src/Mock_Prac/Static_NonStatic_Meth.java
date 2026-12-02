package Mock_Prac;

public class Static_NonStatic_Meth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Static_Method.M1();
		Static_Method s1=new Static_Method();
		s1.sub();
		System.out.println(s1.name);
		System.out.println(Static_Method.empid);
	}

}
