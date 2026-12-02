package String_StringBuffer_StringBuilderClass;

public class StringBuilderClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuilder sb=new StringBuilder("Aditi");
		StringBuilder sb1=new StringBuilder("More");
		StringBuilder sb2=new StringBuilder("Aditi");
		StringBuilder sb3=new StringBuilder("");
		StringBuilder sb4=new StringBuilder("Aditi");
		StringBuilder sb5=new StringBuilder("Aditi");

		System.out.println(sb.append(sb1));
		System.out.println("sb5 is "+sb5);
		System.out.println("sb4 is "+sb4);
		System.out.println(sb5.equals(sb4)); //checks memory locations
		System.out.println(sb.reverse());
		System.out.println(sb.charAt(3));
		System.out.println(sb.indexOf("i"));
		System.out.println(sb.isEmpty());
		System.out.println(sb3.isEmpty());
		System.out.println(sb.lastIndexOf("i"));
		System.out.println(sb.length());
		System.out.println(sb.substring(2));  //taking digits from specified index to last index
		System.out.println(sb.substring(4, 8));
		System.out.println(sb.insert(0, "q"));
		System.out.println(sb.delete(7, 9));
		System.out.println(sb.replace(3, 5, "Neha"));
		System.out.println(sb1.repeat(0, 4));
		System.out.println(sb.capacity());
		
	}

}
