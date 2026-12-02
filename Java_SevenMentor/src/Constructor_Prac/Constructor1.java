package Constructor_Prac;

public class Constructor1 {

	  int b ;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Constructor1 c = new Constructor1();
	        c.Meth();
	        Constructor1 c1 = new Constructor1(100);
	        c1.Meth();
	        Constructor1 c2 = new Constructor1("Raman");
	        Constructor1 c3 = new Constructor1(10,10);
	        Constructor1 c4 = new Constructor1(120,40);
	}

	 public Constructor1() 
	    {
	        //a = 50;
	        System.out.println("Hii , I am Constructor");
	        
	    }
	    public Constructor1(int a ) 
	    {
	        b = 100;
	        System.out.println("Hii , I am Parameerized constructor 1");
	    }
	    public Constructor1(String name) 
	    {
	        System.out.println("Hii , I am Parameerized constructor 2");
	    }
	    public void Meth() 
	    {
	        
	        System.out.println("Hii");
	        System.out.println(b);
	    }
	    
	    public Constructor1(int a , int b ) 
	    {
	        System.out.println("The addition is "+(a + b) );
	    }
}
