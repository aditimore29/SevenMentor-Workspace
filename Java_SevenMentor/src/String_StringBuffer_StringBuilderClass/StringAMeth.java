package String_StringBuffer_StringBuilderClass;

public class StringAMeth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a1="aDiti", a2="more";
		System.out.println(a1.length());
		System.out.println(a1.toUpperCase());
		System.out.println(a1.toLowerCase());
		System.out.println(a1.equals(a2));
		System.out.println(a1.equalsIgnoreCase(a2));
		System.out.println(a1.contains("id"));
		System.out.println(a1.isEmpty());
		System.out.println(a1.isBlank());
		System.out.println(a1.charAt(3));
		System.out.println(a1.endsWith("ti"));
		System.out.println(a2.startsWith("om"));
		System.out.println(a1.concat(a2));
		System.out.println(a1.indexOf('t'));
		System.out.println(a1.lastIndexOf('i'));
		System.out.println(a1.replace('i', 'n'));
		
	}

}
