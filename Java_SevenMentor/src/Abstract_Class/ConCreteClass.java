package Abstract_Class;

public class ConCreteClass extends AbstractClass{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConCreteClass cc = new ConCreteClass();
        cc.M1();
        cc.M2();
        cc.m3();

	}

    @Override
    public void M2() 
    {
        System.out.println(120+890);
        
    }

    
    public void m3() 
    {
    System.out.println("M3 from Abs Method");
        
    }
}
