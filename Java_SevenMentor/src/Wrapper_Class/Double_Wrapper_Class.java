package Wrapper_Class;

public class Double_Wrapper_Class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Double num1 = Double.valueOf(34.45);
		Double num2 = Double.parseDouble("32.43");
		
		System.out.println(num1.compareTo(num2));
		System.out.println(num1.equals(num2));
		System.out.println(Double.sum(num1, num2));
		System.out.println(Double.max(num1, num2));
		System.out.println(Double.min(num1, num2));
		System.out.println(Double.isNaN(num1));
	}

}
