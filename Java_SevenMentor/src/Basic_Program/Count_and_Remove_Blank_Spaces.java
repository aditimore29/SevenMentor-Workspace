package Basic_Program;

public class Count_and_Remove_Blank_Spaces {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "P  U   N     E   ";
		String strWithoutSpace=str.replaceAll(" ","");
		char c;
		int count=0;
		for(int i=0;i<=str.length()-1;i++) {
			c=str.charAt(i);
			if(c==' ') {
				count++;
			}
		}
		System.out.println("Total blank spaces are "+count);
		System.err.println("String without space "+strWithoutSpace);
	}

}
