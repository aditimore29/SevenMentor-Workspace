package Wrapper_Class;

public class Character_Wrapper_Class {

	 public static void main(String[] args) {
	        Character c = 'A';

	        System.out.println("Is Letter: " + Character.isLetter(c));     // true
	        System.out.println("Is Digit: " + Character.isDigit(c));       // false
	        System.out.println("Is Uppercase: " + Character.isUpperCase(c)); // true
	        System.out.println("Lowercase: " + Character.toLowerCase(c));  // 'a'
	        System.out.println("Uppercase: " + Character.toUpperCase('b')); // 'B'
	        System.out.println("Is Whitespace: " + Character.isWhitespace(' ')); // true
	    }
}
