package Accenture_Prac;

import Basic_Program.Static_And_NonStatic;

public class static_not_static_var {
	static int student;
	int marks;
	static_not_static_var(int marks){
		this.marks=marks;
		student++;
	}
	
	public void show(){
		System.out.println("Students are "+student+ "Marks "+marks);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		static_not_static_var s1=new static_not_static_var(10);
		static_not_static_var s2=new static_not_static_var(40);
		static_not_static_var s3=new static_not_static_var(120);
		static_not_static_var s4=new static_not_static_var(14);
		static_not_static_var s5=new static_not_static_var(102);

		s1.show();
		s2.show();
		s3.show();
		s4.show();
		s5.show();
	}

}
