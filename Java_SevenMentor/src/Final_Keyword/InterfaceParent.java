package Final_Keyword;

public interface InterfaceParent {
	int a=10; 	//Variables are by default static and final in interface
	
	public void m1(); //methods are by default public and abstract. Only incomplete methods can be declare inside interface
	public void m2();
	public void m3();
	
	public static void main(String[] args) {
		InterfaceParent Ip=new InterfaceParent(); // Object of interface cannot be created.
		
	}
	
	InterfaceParent(){	//Constructor cann't supported by interface
		
	}
}
