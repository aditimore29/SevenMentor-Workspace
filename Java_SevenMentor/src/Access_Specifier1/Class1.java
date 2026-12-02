package Access_Specifier1;

public class Class1 {
	
	private int EmpId = 123;
	protected int Salary=34000;
	int age=20;  //Default access specifier
	public String Name="Aditi";
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Class1 c1=new Class1();
		c1.printEmpId();
		c1.printSalary();
		c1.printage();
		c1.printName();
		
		Class2 c2=new Class2();
		System.out.println(c2.fees);
		System.out.println(c2.Grade);
		System.out.println(c2.name);
//		System.out.println(c2.Roll_No); //Because private members not accessible outside of the class

		
		c2.printfees();;
		c2.printGrade();;
		c2.printName();;
//		c1.printRoll_No();      //Because private members not accessible outside of the class

	}

	private void printEmpId() {
		System.out.println("EmpId from Class1 private is "+EmpId);
	}
	
	protected void printSalary() {
		System.out.println("Salary from Class1 protected is" +Salary);
	}
	
	void printage() {
		System.out.println("Age from Class1 default is " +age);
	}
	
	public void printName() {
		System.out.println("Name from Class1 public is " +Name);
	}
}
