package MultiLevel_Inheritance;

public class Father extends GrandFather{

	int x=40;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Father father=new Father();
		System.out.println("Calling Grandfather's House from Father class");
		father.House();
	}

	Father(){
		System.out.println("Father Constructor");
	}
	public void car() {
		System.out.println("Father's Class");
	}
}
