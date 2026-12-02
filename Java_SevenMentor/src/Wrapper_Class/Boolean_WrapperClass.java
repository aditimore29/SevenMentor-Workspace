package Wrapper_Class;

public class Boolean_WrapperClass {
	public static void main(String[] args) {
        Boolean b1 = Boolean.valueOf(true);
        Boolean b2 = Boolean.parseBoolean("false");

        System.out.println("Equals: " + b1.equals(b2));   // false
        System.out.println("Compare: " + Boolean.compare(b1, b2)); // 1
        System.out.println("Logical AND: " + (b1 && b2)); // false
        System.out.println("Logical OR: " + (b1 || b2));  // true
    }
	
}
