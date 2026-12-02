package JavaPrac;

public class Reverse_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name="aditi", str1="";
		for(int i=name.length()-1;i>=0;i--) {
			str1 = str1 + name.charAt(i);
			
		}
		
		System.out.println(str1);
	}

}
