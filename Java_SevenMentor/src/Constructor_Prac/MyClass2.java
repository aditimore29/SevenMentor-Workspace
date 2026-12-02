package Constructor_Prac;

public class MyClass2 {

    
    int a ;
    int b ;
    
    public static void main(String[] args) {
        MyClass2 c1 = new MyClass2();
        c1.Method1();
        c1.Method1();
        c1.Addd();

    }
    
    public MyClass2 ()
    {
        a=30;
        b=50;
        System.out.println(a+b);
    }
    public void Method1() 
    {
        a=20;
        b=30;
        
        System.out.println(a+b);
    }
    
    public void Addd() {
        System.out.println(a + b );
    }

}
