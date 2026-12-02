package This_Super_Keyword;

public class This_Study {
    
    String name = "Pune";
    
    int a =1000;
    public static void main(String[] args) {
        
        This_Study ob = new This_Study();
        ob.M1();
        ob.Add();
        

    }
    
    public void M1() {
        String name= "Mumbai";
        int a = 50;
        
        System.out.println(this.a);		//refers global variable
        
        
        System.out.println("My City name is " + this.name);		//refers global variable
        
    }
    
    public void Add() 
    {
        int a = 100;
        int b = 200;
        System.out.println(a + b );
        Add(20, 30);
    }
    
    public void Add(int a, int b ) {
        System.out.println( a + b );
    }
    
    public This_Study() 
    {
    
        System.out.println("Non Parameterized Constructor");
        this(100);
    }
    
    public This_Study(int a ) 
    {
        System.out.println("Parametrized Constructor");
    }
}
