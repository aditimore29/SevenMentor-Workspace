package Mock_Prac;

public class ConcreteCLass extends Abstract_Class{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConcreteCLass cc=new ConcreteCLass();
		cc.m2();
		cc.m1();
	}

	@Override
	public void m2() {
		// TODO Auto-generated method stub
		System.out.println("M2 method of concrete");
	}

}
