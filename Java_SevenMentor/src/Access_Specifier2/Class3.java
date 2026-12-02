package Access_Specifier2;

import Access_Specifier1.Class1;

public class Class3 {

	private int Acc_No=12345;
	protected String Name="Pankaj";
	int Balance=2000;
	public String Bank_Name="IDBI";
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Class3 c3=new Class3();
		System.out.println(c3.Acc_No);
		System.out.println(c3.Name);
		System.out.println(c3.Balance);
		System.out.println(c3.Bank_Name);
		
		c3.printAcc_No();
		c3.printBalance();
		c3.printName();
		c3.printBank_Name();
		
		
		Class1 c1=new Class1();
//		System.out.println(c1.age);   //Because default members not accessible outside of the package
		System.out.println(c1.Name);
//		System.out.println(c1.Salary); //Because protected members not accessible outside of the package
//		System.out.println(c1.EmpId); //Because private members not accessible outside of the class

		
//		c1.printage();		//Because default members not accessible outside of the package
		c1.printName();
//		c1.printSalary();	 //Because protected members not accessible outside of the package.
//		c1.printEmpId();      //Because private members not accessible outside of the class
		
	}
	
	private void printAcc_No() {
		System.out.println("Private account no from Class3 is " +Acc_No);
	}
	
	protected void printName() {
		System.out.println("Protected Name from class3 is "+Name);
	}

	void printBalance() {
		System.out.println("Default balance from class 3 is" +Balance);
	}
	
	public void printBank_Name() {
		System.out.println("Public Bank Name from class 3 is" +Bank_Name);
	}
}
