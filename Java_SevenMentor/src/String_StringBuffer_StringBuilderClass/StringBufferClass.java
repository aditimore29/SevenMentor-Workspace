package String_StringBuffer_StringBuilderClass;


public class StringBufferClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer sb=new StringBuffer("Aditi");
		StringBuffer sb1=new StringBuffer("More");
		StringBuffer sb2=new StringBuffer("Aditi");
		StringBuffer sb3=new StringBuffer("");
		System.out.println(sb.append(sb1));
		System.out.println(sb);
		System.out.println(sb1);
		System.out.println(sb.equals(sb2));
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
