package Accenture_Prac;

public class Instance_Variable {

	private int marks;

	Instance_Variable(int marks){
		this.marks=marks;
	}
	
	public void show() {
		System.out.println(marks);
	}
	public static void main(String[] args) {
		Instance_Variable i1=new Instance_Variable(20);
		Instance_Variable i2=new Instance_Variable(50);

		i1.show();
		i2.show();
	}

}
