package Basic_Program;

public class Static_Non_Static_Variables {
	String n1="Global Var";
    static String name = "Pune";
    	
	    
	    public static void main(String[] args) {
	        
	        
	        int a = 100;
	        //System.out.println(a + b);
	        
	        
	        Static_Non_Static_Variables m1= new Static_Non_Static_Variables();
	        m1.Meth1();
	        Meth2();
	        
	    }

	    public void Meth1() {
	        int b = 20;
	        //System.out.println(a + b); 
	        System.out.println(n1);
	        System.out.println(name);// we can call static variable in non static scope
	        
	        
	    }
	    
	    public static void Meth2() 
	    {
	        
	        //static b1 = "Mumbai"; cant declare static var in local scope 
	        System.out.println(name);
	        
	        //System.out.println(n1); can't use non static var into static method
	    }

}

