package Basic_Program;

public class Parametrized_Meth {

	String name,company;
	int salary,empid;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		getinfo("Aditi","ABC",4002,36000);
		getinfo("Neha","ABC",4005,36028);
		Parametrized_Meth m1=new Parametrized_Meth();
		m1.printinfo("Priya", 1);
		m1.printinfo("Shital",2);

	}
	
	public static void getinfo(String name,String company, int salary,int empid) {
		System.out.println("###################################");
		System.out.println("Name =" + name);
		System.out.println("Comapny name =" +company);
		System.out.println("Employee Id =" +empid);
		System.out.println("Salary =" +salary);
		System.out.println("###################################");

	}
	
	public void printinfo(String name,int roll_no) {
		System.out.println("Name =" +name);
		System.out.println("Roll no ="+roll_no);
	}
}
