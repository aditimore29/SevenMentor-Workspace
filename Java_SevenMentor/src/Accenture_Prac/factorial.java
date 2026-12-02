package Accenture_Prac;

public class factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		long num=12;
		long fact=factorial(num);
		System.out.println(fact);
	}

	public static long factorial(long num) {
		if(num==1||num==0)
			return 1;
		return num*factorial(num-1);
		
	}

}
