package MultiLevel_Inheritance;

public class Super_Keyword_Inheritance extends Child{
	int x=30;
	public static void main(String[] args) {
				
				Super_Keyword_Inheritance SKI = new Super_Keyword_Inheritance();
				SKI.display();
				
	}
	
	public void display() {
		
		System.out.println(super.x);
		System.out.println(x);
		super.Farm();

	}

}
