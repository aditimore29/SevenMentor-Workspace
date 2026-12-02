package Mock_Prac;

public class Parent1 extends GradF1{
	public int roll=2;
	static int salary=2000;
	String name="Patil";
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Parent1 p=new Parent1();
		p.Home();
		printSal(salary);
		
	}

	public static void printSal(int sal) {
		System.out.println("Salary of parent "+sal);
	}
	
	public void printName(String name) {
		System.out.println("Parent name"+ name);
	}
}
