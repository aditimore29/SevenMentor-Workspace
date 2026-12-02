package Accenture_Prac;

public class static_variable {
	static int s=0;
	public static_variable() {
		
		// TODO Auto-generated constructor stub
		s++;
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		static_variable s1=new static_variable();
		static_variable s2=new static_variable();
		static_variable s3=new static_variable();
		static_variable s4=new static_variable();
		static_variable s5=new static_variable();

		System.out.println(s + " Students are created");
	}

}
