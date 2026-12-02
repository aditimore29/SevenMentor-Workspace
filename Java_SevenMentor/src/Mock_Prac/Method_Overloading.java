package Mock_Prac;

public class Method_Overloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int a=20,b=40,c=23;
		add(23,43);
		add(43,54,24);
	}
	public static void add(int a,int b) {
		System.out.println(a+b);
	}
	
	public static void add(int a, int b,int c) {
		System.out.println(a+b+c);
	}
}
