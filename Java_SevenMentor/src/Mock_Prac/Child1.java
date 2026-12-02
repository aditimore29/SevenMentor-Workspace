package Mock_Prac;

public class Child1 extends Parent1{
	public int roll=1;
	public static void main(String[] args) {

		Parent1.printSal(3000);
		Child1 ch=new Child1();
		ch.printName("shankar");
		ch.Home();
		System.out.println(ch.ch);
		
		Parent1 p=new Child1();
		p.printName("Vinod");
		
	}
	
	public Child1() {
		// TODO Auto-generated constructor stub
		System.out.println("Child1 contructor");
		System.out.println(super.roll);
	}
	
	public Child1(int no) {
		System.out.println("Parametrised contructor");
		
	}
	public void printName(String name) {
		System.out.println("Parent name --"+ name);
	}

}
