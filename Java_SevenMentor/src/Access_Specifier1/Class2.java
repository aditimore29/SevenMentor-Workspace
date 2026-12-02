package Access_Specifier1;

public class Class2 {

	private int Roll_No=32;
	protected String name="Neha";
	double fees =346.54;
	public char Grade= 'A';
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Class2 c2=new Class2();
		c2.printRoll_No();
		c2.printName();
		c2.printfees();
		c2.printGrade();
		
		Class1 c1=new Class1();
		System.out.println(c1.age);
		System.out.println(c1.Name);
		System.out.println(c1.Salary);
//		System.out.println(c1.EmpId); //Because private members not accessible outside of the class

		
		c1.printage();
		c1.printName();
		c1.printSalary();
//		c1.printEmpId();      //Because private members not accessible outside of the class
	}
	
	private void printRoll_No() {
		System.out.println("Roll No from class2 private is "+Roll_No);
	}
 
	protected void printName() {
		System.out.println("Name from class2 protected is " +name);
	}
	
	void printfees() {
		System.out.println("Fees from class2 default is " +fees);
	}
	
	public void printGrade() {
		System.out.println("Grade from class2 public is "+Grade);
	}
}
