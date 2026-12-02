package MultipleInheritance_Using_Interface;

public class ImpClass1 implements Int1, Int2{

public static void main(String[] args) {
        
        Int1.Test();
        Int2.Test();
        ImpClass1 ob = new ImpClass1();
        ob.Demo();

    }

    @Override
    public void Demo() 
    {
    
        Int1.super.Demo();
        Int2.super.Demo();
        
    }
}
