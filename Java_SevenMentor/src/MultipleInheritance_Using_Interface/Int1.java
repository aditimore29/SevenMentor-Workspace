package MultipleInheritance_Using_Interface;

public interface Int1 {

	 default void Demo() 
	    {
	        System.out.println("Int1 Demo");
	    }
	    
	    static void Test() {
	        System.out.println("Int1 Test");
	    }
}
