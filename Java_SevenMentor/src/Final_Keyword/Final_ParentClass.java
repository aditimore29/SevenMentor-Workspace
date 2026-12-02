package Final_Keyword;

public final class Final_ParentClass {

	static int a=10;
	final int b=20;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println(a++);
//		System.out.println(b++);  //Can't change value of final keyword
		Final_ParentClass p1= new Final_ParentClass();
		p1.m1();

	}
	
	public final void m1() {
		System.out.println("M1 from Final_ParentClass");
	}

}
