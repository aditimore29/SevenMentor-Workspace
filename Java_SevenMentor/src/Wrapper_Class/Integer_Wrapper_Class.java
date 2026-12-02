package Wrapper_Class;

public class Integer_Wrapper_Class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer num1 = Integer.valueOf(100);
		Integer num2 = Integer.parseInt("200");
		System.out.println(num1.compareTo(num2));
		System.out.println(num1.equals(num2));
		System.out.println(Integer.max(num1, num2));
		System.out.println(Integer.min(num1, num2));
		System.out.println(Integer.toBinaryString(num1));
		System.out.println(Integer.toHexString(num1));
		System.out.println(Integer.toString(num1));
	}

}
