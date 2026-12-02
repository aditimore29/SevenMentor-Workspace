package JavaPrac;

public class Pallindrome_String {
	public static void main(String[] args) {
		String name="aaddaa",rev="";
		for(int i=name.length()-1;i>=0;i--) {
			rev += name.charAt(i);
		}
		 
		System.out.println(name.equals(rev)?"Pallindrome string":"Unpallindrome");
		
	}
}
