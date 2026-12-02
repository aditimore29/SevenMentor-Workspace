package Constructor_Prac;

public class Copy_Constructor {

	private String name;
	private int marks;
	Copy_Constructor(String name,int marks){
		this.name=name;
			this.marks=marks;
	}
	
	Copy_Constructor(Copy_Constructor c){
		this.name=c.name;
		this.marks=c.marks;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Copy_Constructor c1=new Copy_Constructor("aditi", 43);
		Copy_Constructor c2=new Copy_Constructor(c1);
		System.out.println(c2.name+" "+c2.marks);
	}

}
