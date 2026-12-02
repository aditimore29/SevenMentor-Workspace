package UPCasting_DownCasting;

public class child extends Father{
	public static void main() {
		Father fa=new child();  //upcasting
		fa.farm();
		fa.home();
	
		child ch=(child) new Father(); //Downcasting
		
		ch.farm();
		ch.home();
		
	}
	
	public void farm() {
		System.out.println("Son's farm");
	}
	
	public void home() {
		System.out.println("Son's home");
	}

	public void bike() {
		System.out.println("Son's bike");
	}
}
